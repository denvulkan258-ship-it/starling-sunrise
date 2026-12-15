// Funções auxiliares para iluminação colorida na malha, escurecimento progressivo
// e emissão por pixel (alpha == 255 / >= 0.996) em baixa intensidade.

fn unpack_mesh_lighting(packed: u32) -> vec4<f32> {
    let r = f32(packed & 0xFu) / 15.0;
    let g = f32((packed >> 4u) & 0xFu) / 15.0;
    let b = f32((packed >> 8u) & 0xFu) / 15.0;
    let sky = f32((packed >> 12u) & 0xFu) / 15.0;
    return vec4<f32>(r, g, b, sky);
}

fn apply_colored_lighting(
    albedo_srgb: vec4<f32>,
    packed_light: u32,
    ao_factor: f32,
    face_shade: f32,
    dynamic_rgb: vec3<f32>,
    emissive_intensity: f32
) -> vec4<f32> {
    let albedo = pow(albedo_srgb.rgb, vec3<f32>(2.2));
    let static_l = unpack_mesh_lighting(packed_light);
    let block_rgb = pow(static_l.rgb, vec3<f32>(2.2));
    let sky_rgb = vec3<f32>(pow(static_l.w, 2.2));

    let total_light = (max(block_rgb, sky_rgb) + dynamic_rgb) * ao_factor * face_shade;
    var color = albedo * total_light;

    let is_emissive = select(0.0, 1.0, albedo_srgb.a >= 0.996);
    color += albedo * (is_emissive * emissive_intensity);

    color = color / (color + vec3<f32>(1.0));
    return vec4<f32>(pow(color, vec3<f32>(1.0 / 2.2)), albedo_srgb.a);
}