package io.stainedust.api.loader;

import io.stainedust.api.*;
import io.stainedust.api.HookListener;
import io.stainedust.api.callback.CallbackInfo;
import io.stainedust.api.callback.CallbackInfoReturnable;
import io.stainedust.api.hook.Hooks;
import io.stainedust.api.host.Hosts;

import java.io.*;
import java.lang.reflect.*;
import java.net.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import java.util.stream.*;

public class StaineLoader {
    private final Path modsDir;
    private final DustApi api = new DustApi();
    private final List<ModContainer> mods = new ArrayList<>();
    private final URLClassLoader modClassLoader;

    public StaineLoader(Path modsDir) throws Exception {
        this.modsDir = modsDir;
        List<URL> urls = new ArrayList<>();
        if (modsDir.toFile().exists()) {
            File[] jars = modsDir.toFile().listFiles((dir, name) -> name.endsWith(".jar"));
            if (jars != null) {
                for (File jar : jars) {
                    urls.add(jar.toURI().toURL());
                }
            }
        }
        this.modClassLoader = new URLClassLoader(
            urls.toArray(new URL[0]), StaineLoader.class.getClassLoader());
    }

    public DustApi api() { return api; }
    public Path modsDir() { return modsDir; }

    public void loadMods() throws Exception {
        if (!modsDir.toFile().exists()) {
            modsDir.toFile().mkdirs();
            return;
        }
        File[] jars = modsDir.toFile().listFiles((dir, name) -> name.endsWith(".jar"));
        if (jars == null) return;
        Arrays.sort(jars, Comparator.comparing(File::getName));
        for (File jar : jars) {
            loadMod(jar);
        }
        api.registerAllHooks();
        Hooks.registerAll(api);
        Hosts.registerAll(api);
        System.out.println("[STAINE_LOADER] " + mods.size() + " mod(s) carregado(s).");
    }

    private void loadMod(File jar) throws Exception {
        try (JarFile jf = new JarFile(jar)) {
            Enumeration<JarEntry> entries = jf.entries();
            while (entries.hasMoreElements()) {
                JarEntry entry = entries.nextElement();
                if (!entry.getName().endsWith(".class") || entry.isDirectory()) continue;
                String className = entry.getName()
                    .replace('/', '.')
                    .substring(0, entry.getName().length() - 6);
                if (className.contains("$")) continue;
                try {
                    Class<?> clazz = modClassLoader.loadClass(className);
                    DustMod ann = clazz.getAnnotation(DustMod.class);
                    if (ann == null) continue;
                    Object instance = clazz.getDeclaredConstructor().newInstance();
                    ModContainer container =
                        new ModContainer(ann.id(), ann.version(), ann.name(), clazz);
                    api.addMod(container);
                    mods.add(container);
                    bindModHooks(instance);
                    System.out.println("[STAINE_LOADER] Mod carregado: " +
                        ann.id() + " v" + ann.version() + " (" + jar.getName() + ")");
                } catch (NoClassDefFoundError | ClassNotFoundException e) {
                    System.err.println("[STAINE_LOADER] Classe ignorada (dependencia ausente): " +
                        className + " em " + jar.getName());
                } catch (Throwable t) {
                    System.err.println("[STAINE_LOADER] Falha ao carregar classe " +
                        className + " de " + jar.getName());
                    t.printStackTrace();
                }
            }
        }
    }

    private void bindModHooks(Object instance) {
        Class<?> clazz = instance.getClass();
        for (Method m : clazz.getDeclaredMethods()) {
            DustHook ann = m.getAnnotation(DustHook.class);
            if (ann == null) continue;
            String hookName = ann.value().isEmpty() ? m.getName() : ann.value();
            m.setAccessible(true);
            Object listener = new Object() {
                public void onHook(Object... args) {
                    try {
                        m.invoke(instance, args);
                    } catch (IllegalAccessException | IllegalArgumentException e) {
                        throw new RuntimeException(
                            "Erro de assinatura no gancho DUSH '" + hookName + "'", e);
                    } catch (InvocationTargetException e) {
                        throw new RuntimeException(
                            "Excecao no gancho DUSH '" + hookName + "'", e.getCause());
                    }
                }
            };
            api.registerHook(hookName, new HookListenerAdapter(listener));
        }
    }

    public List<ModContainer> getMods() {
        return Collections.unmodifiableList(mods);
    }

    public void close() throws IOException {
        modClassLoader.close();
    }
}

class HookListenerAdapter implements HookListener {
    private final Object target;
    HookListenerAdapter(Object target) { this.target = target; }
    @Override public void onHook(Object... args) {
        try {
            Method m = target.getClass().getMethod("onHook", Object[].class);
            m.invoke(target, (Object) args);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao invocar listener de gancho DUSH", e);
        }
    }
}
