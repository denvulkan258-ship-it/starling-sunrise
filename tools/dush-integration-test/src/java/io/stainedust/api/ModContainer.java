package io.stainedust.api;

public class ModContainer {
    public final String id;
    public final String version;
    public final String name;
    public final Class<?> clazz;
    public ModContainer(String id, String version, String name, Class<?> clazz) {
        this.id = id; this.version = version; this.name = name; this.clazz = clazz;
    }
    @Override public String toString() {
        return "ModContainer[id=" + id + ", version=" + version + ", name=" + name + "]";
    }
}
