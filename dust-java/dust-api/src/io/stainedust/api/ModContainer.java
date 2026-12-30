package io.stainedust.api;

public record ModContainer(String id, String name, String version, Side side, Object instance) {
    @Override
    public String toString() {
        return name + " (" + id + " v" + version + ", " + side + ")";
    }
}
