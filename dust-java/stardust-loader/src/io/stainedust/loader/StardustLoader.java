package io.stainedust.loader;

import io.stainedust.api.DustApi;
import io.stainedust.api.DustMod;
import io.stainedust.api.Host;
import io.stainedust.api.ModContainer;
import io.stainedust.api.hook.GameStart;
import io.stainedust.api.hook.PlayerTick;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public final class StardustLoader {
    private static boolean initialized = false;
    private static URLClassLoader modClassLoader;

    private StardustLoader() {}

    /**
     * Entry point called from Rust (DustBrige.so) via JNI.
     */
    public static int init(String modsDirPath) {
        if (initialized) return DustApi.getMods().size();

        Host.sendMessage("[StardustLoader] Initializing...");
        File modsDir = new File(modsDirPath);
        if (!modsDir.exists() || !modsDir.isDirectory()) {
            Host.sendMessage("[StardustLoader] Mods directory not found: " + modsDirPath);
            initialized = true;
            return 0;
        }

        File[] jars = modsDir.listFiles((dir, name) -> name.endsWith(".jar"));
        if (jars == null || jars.length == 0) {
            Host.sendMessage("[StardustLoader] No mod JARs found in " + modsDirPath);
            initialized = true;
            return 0;
        }

        try {
            List<URL> urls = new ArrayList<>();
            for (File jar : jars) {
                urls.add(jar.toURI().toURL());
            }

            modClassLoader = new URLClassLoader(urls.toArray(new URL[0]), StardustLoader.class.getClassLoader());

            for (File jar : jars) {
                loadModJar(jar, modClassLoader);
            }

            initialized = true;
            Host.sendMessage("[StardustLoader] Loaded " + DustApi.getMods().size() + " mod(s).");
            GameStart.fire();
            return DustApi.getMods().size();
        } catch (Exception e) {
            Host.sendMessage("[StardustLoader] Fatal error: " + e);
            e.printStackTrace();
            return -1;
        }
    }

    private static void loadModJar(File jarFile, URLClassLoader loader) throws Exception {
        try (JarFile jf = new JarFile(jarFile)) {
            Enumeration<JarEntry> entries = jf.entries();
            while (entries.hasMoreElements()) {
                JarEntry entry = entries.nextElement();
                String name = entry.getName();
                if (!name.endsWith(".class") || name.contains("$")) continue;

                String className = name.substring(0, name.length() - 6).replace('/', '.');
                Class<?> cls = loader.loadClass(className);
                DustMod ann = cls.getAnnotation(DustMod.class);
                if (ann != null) {
                    Object instance = cls.getDeclaredConstructor().newInstance();
                    ModContainer container = new ModContainer(
                            ann.id(), ann.name(), ann.version(), ann.side(), instance
                    );
                    DustApi.registerMod(container);
                    Host.sendMessage("[StardustLoader] Registered mod: " + container);
                }
            }
        }
    }

    /**
     * Called every tick from Rust (DustBrige.so) via JNI.
     */
    public static void dispatchPlayerTick(double x, double y, double z, long tick) {
        PlayerTick.fire(x, y, z, tick);
    }

    public static boolean dispatchHook(String hookName) {
        return DustApi.dispatch(hookName).isCancelled();
    }

    public static boolean dispatchHookJson(String hookName, String payloadJson) {
        return DustApi.dispatch(hookName, payloadJson).isCancelled();
    }

    /**
     * Returns the mods loaded so far (for the Mods screen), one per line.
     */
    public static String getLoadedMods() {
        List<ModContainer> mods = DustApi.getMods();
        StringBuilder sb = new StringBuilder();
        for (ModContainer m : mods) {
            if (sb.length() > 0) sb.append('\n');
            sb.append(m.id()).append(' ').append(m.name()).append(' ').append(m.version());
        }
        return sb.toString();
    }
}
