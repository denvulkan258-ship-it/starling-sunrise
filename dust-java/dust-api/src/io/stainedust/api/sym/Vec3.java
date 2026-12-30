package io.stainedust.api.sym;

/**
 * Immutable 3D vector matching the Rust `handles.rs` codec ("x,y,z").
 */
public record Vec3(double x, double y, double z) {
    public String encode() {
        return x + "," + y + "," + z;
    }

    public static Vec3 decode(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new IllegalArgumentException("Vec3 string is empty");
        }
        String[] parts = raw.trim().split(",");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid Vec3: " + raw);
        }
        return new Vec3(
            Double.parseDouble(parts[0].trim()),
            Double.parseDouble(parts[1].trim()),
            Double.parseDouble(parts[2].trim())
        );
    }

    public Vec3 add(double dx, double dy, double dz) {
        return new Vec3(x + dx, y + dy, z + dz);
    }

    public double lengthSquared() {
        return x * x + y * y + z * z;
    }

    public BlockPos toBlockPos() {
        return new BlockPos((int) Math.floor(x), (int) Math.floor(y), (int) Math.floor(z));
    }

    public String toJson() {
        return "{\"x\":" + x + ",\"y\":" + y + ",\"z\":" + z + "}";
    }
}
