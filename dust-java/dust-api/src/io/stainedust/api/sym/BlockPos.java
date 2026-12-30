package io.stainedust.api.sym;

/**
 * Immutable block coordinate matching the Rust `handles.rs` codec ("x,y,z").
 */
public record BlockPos(int x, int y, int z) {
    public String encode() {
        return x + "," + y + "," + z;
    }

    public static BlockPos decode(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new IllegalArgumentException("BlockPos string is empty");
        }
        String[] parts = raw.trim().split(",");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid BlockPos: " + raw);
        }
        return new BlockPos(
            Integer.parseInt(parts[0].trim()),
            Integer.parseInt(parts[1].trim()),
            Integer.parseInt(parts[2].trim())
        );
    }

    public BlockPos offset(int dx, int dy, int dz) {
        return new BlockPos(x + dx, y + dy, z + dz);
    }

    public Vec3 toVec3() {
        return new Vec3(x + 0.5, y + 0.5, z + 0.5);
    }

    public String toJson() {
        return "{\"x\":" + x + ",\"y\":" + y + ",\"z\":" + z + "}";
    }
}
