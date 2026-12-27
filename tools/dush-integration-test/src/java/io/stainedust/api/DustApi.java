package io.stainedust.api;

import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.callback.CallbackInfoReturnable;
import io.stainedust.api.hook.Hooks;
import io.stainedust.api.host.Hosts;

import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.*;

public class DustApi {
    private final Map<String, List<Object>> hookListeners = new ConcurrentHashMap<>();
    private final Map<Class<?>, Object> hosts = new ConcurrentHashMap<>();
    private final List<ModContainer> mods = new CopyOnWriteArrayList<>();

    public DustApi() {}

    public <T> void registerHook(Class<T> hookClass, T listener) {
        String id = hookClass.getSimpleName();
        hookListeners.computeIfAbsent(id, k -> new CopyOnWriteArrayList<>()).add(listener);
    }

    public void registerHook(String hookName, Object listener) {
        hookListeners.computeIfAbsent(hookName, k -> new CopyOnWriteArrayList<>()).add(listener);
    }

    public void registerAllHooks() {
        Hooks.registerAll(this);
    }

    /** Registra apenas a classe de um gancho (sem listener ainda). */
    public <T> void registerHookClass(Class<T> hookClass) {
        String id = hookClass.getSimpleName();
        hookListeners.computeIfAbsent(id, k -> new CopyOnWriteArrayList<>());
    }

    public <H extends Host> void registerHost(Class<H> hostClass, H instance) {
        hosts.put(hostClass, instance);
    }

    @SuppressWarnings("unchecked")
    public <H extends Host> H getHost(Class<H> hostClass) {
        return (H) hosts.get(hostClass);
    }

    public List<ModContainer> getMods() {
        return Collections.unmodifiableList(mods);
    }

    public void addMod(ModContainer mod) {
        mods.add(mod);
    }

    public void dispatch(String hookName, Object... args) {
        List<Object> listeners = hookListeners.get(hookName);
        if (listeners == null || listeners.isEmpty()) {
            return;
        }
        for (Object listener : listeners) {
            for (Method m : listener.getClass().getMethods()) {
                if (m.isAnnotationPresent(DustHook.class)) {
                    try {
                        m.invoke(listener, args);
                    } catch (Exception e) {
                        throw new RuntimeException(
                            "Falha ao despachar gancho DUSH '" + hookName + "'", e);
                    }
                }
            }
        }
    }

    public Set<Class<? extends Host>> availableHosts() {
        Set<Class<? extends Host>> out = new HashSet<>();
        for (Class<?> c : hosts.keySet()) {
            out.add((Class<? extends Host>) c);
        }
        return out;
    }
}
