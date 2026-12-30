package io.stainedust.api;

import io.stainedust.api.callback.CallbackInfo;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class DustApi {
    private static final List<ModContainer> MODS = new ArrayList<>();
    private static final Map<String, List<RegisteredHook>> HOOKS = new ConcurrentHashMap<>();

    private record RegisteredHook(Object target, Method method, int priority) {}

    private DustApi() {}

    public static void registerMod(ModContainer container) {
        MODS.add(container);
        Object instance = container.instance();
        for (Method m : instance.getClass().getDeclaredMethods()) {
            DustHook ann = m.getAnnotation(DustHook.class);
            if (ann != null) {
                m.setAccessible(true);
                List<RegisteredHook> list = HOOKS.computeIfAbsent(ann.value(), k -> new ArrayList<>());
                list.add(new RegisteredHook(instance, m, ann.priority()));
                list.sort(Comparator.comparingInt(RegisteredHook::priority).reversed());
            }
        }
    }

    public static List<ModContainer> getMods() {
        return List.copyOf(MODS);
    }

    public static CallbackInfo dispatch(String hookName, Object... args) {
        CallbackInfo ci = new CallbackInfo(hookName);
        List<RegisteredHook> list = HOOKS.get(hookName);
        if (list == null) return ci;

        for (RegisteredHook h : list) {
            try {
                Class<?>[] ptypes = h.method().getParameterTypes();
                if (ptypes.length == 1 && ptypes[0] == CallbackInfo.class) {
                    h.method().invoke(h.target(), ci);
                } else if (ptypes.length == 2 && ptypes[0] == CallbackInfo.class && args.length >= 1) {
                    h.method().invoke(h.target(), ci, args[0]);
                } else {
                    h.method().invoke(h.target(), args);
                }
                if (ci.isCancelled()) break;
            } catch (Exception e) {
                System.err.println("[DustApi] Error invoking hook '" + hookName + "': " + e.getMessage());
            }
        }
        return ci;
    }
}
