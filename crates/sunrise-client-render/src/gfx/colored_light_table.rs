//! Tabela de cores RGB para blocos emissores de luz (inspirada no rethinking-voxels).
//! Blocos de mods sem cor explícita usam fallback neutro quente proporcional ao nível de luz.

#[derive(Clone, Copy, Debug)]
pub struct LightColor {
    pub r: u8, // 0..15
    pub g: u8, // 0..15
    pub b: u8, // 0..15
}

impl LightColor {
    pub const fn new(r: u8, g: u8, b: u8) -> Self {
        Self { r, g, b }
    }

    /// Empacota R4 G4 B4 Sky4 AO2 num único u32 para o vértice do terreno.
    #[inline]
    pub const fn pack(self, sky: u8, ao: u8) -> u32 {
        ((self.r as u32) & 0xF)
            | (((self.g as u32) & 0xF) << 4)
            | (((self.b as u32) & 0xF) << 8)
            | (((sky as u32) & 0xF) << 12)
            | (((ao as u32) & 0x3) << 16)
    }
}

/// Retorna a cor RGB (0..15) para um bloco pelo seu ID/nome, ou fallback se for de mod.
pub fn color_for_block(block_id: &str, light_level: u8) -> LightColor {
    if light_level == 0 {
        return LightColor::new(0, 0, 0);
    }
    let lvl = light_level.min(15);
    match block_id {
        id if id.contains("soul_fire")
            || id.contains("soul_torch")
            || id.contains("soul_lantern")
            || id.contains("soul_campfire") =>
        {
            LightColor::new(2, 13, 13)
        }
        id if id.contains("lava") || id.contains("magma") => LightColor::new(15, 5, 1),
        id if id.contains("fire")
            || id.contains("campfire")
            || id.contains("torch")
            || id.contains("lantern") =>
        {
            LightColor::new(15, 9, 2)
        }
        id if id.contains("redstone") => LightColor::new(15, 1, 1),
        id if id.contains("diamond") => LightColor::new(10, 13, 15),
        id if id.contains("emerald") => LightColor::new(8, 15, 6),
        id if id.contains("lapis") => LightColor::new(3, 8, 15),
        // Fallback automático para qualquer bloco luminoso de mod
        _ => LightColor::new(lvl, (lvl * 13) / 15, (lvl * 10) / 15),
    }
}
