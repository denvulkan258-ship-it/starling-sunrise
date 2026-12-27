//! Jarvis Guide: um guia estilo Jarvis para o Sunrise, com frases ao entrar
//! no mundo e ao agir, e um mundo cinematografico (vales, cavernas, montanhas,
//! florestas densas) acessivel na dimensao `jarvis_guide:aurora`. O portal abre
//! com um isqueiro num bloco de ametista do overworld; em aurora, o isqueiro em
//! qualquer bloco traz de volta ao spawn do mundo. As features do vanilla
//! (minérios, geodos, vegetação) correm por cima do terreno proprio.

use mod_api::{
    BlockKey, BiomeSourceKind, ChunkAccess, ChunkGenerator, DimensionSettings,
    EntityJoinLevelEvent, Flow, Hand, HostSide, Hooks, PlayerAdvancementDoneEvent,
    PlayerDestroyedBlockEvent, PlayerLoggedInEvent, PlayerMoveEvent, PlayerRespawnedEvent,
    Registrar, RegistrationContext, RightClickBlockEvent, ServerChatEvent, ServerHost, Text,
    VanillaStages,
};
use std::sync::Mutex;
use std::sync::atomic::{AtomicU64, Ordering};

#[derive(Default)]
struct Mod;

// Contadores para o Jarvis nao falar em cada bloco.
static BROKEN: AtomicU64 = AtomicU64::new(0);
static CLICKED: AtomicU64 = AtomicU64::new(0);

// Ultimo "pais" (celula de 512 blocos) anunciado a cada jogador.
static LAST_REGION: Mutex<Vec<(u128, i64, i64)>> = Mutex::new(Vec::new());

#[mod_api::sunrise_mod]
impl Hooks for Mod {
    fn register(&self, r: &mut dyn Registrar, _: &RegistrationContext) {
        let generator = AuroraGenerator {
            air: r.block_key("minecraft:air"),
            stone: r.block_key("minecraft:stone"),
            deepslate: r.block_key("minecraft:deepslate"),
            bedrock: r.block_key("minecraft:bedrock"),
            dirt: r.block_key("minecraft:dirt"),
            grass: r.block_key("minecraft:grass_block"),
            sand: r.block_key("minecraft:sand"),
            gravel: r.block_key("minecraft:gravel"),
            water: r.block_key("minecraft:water"),
            snow: r.block_key("minecraft:snow_block"),
            oak_log: r.block_key("minecraft:oak_log"),
            oak_leaves: r.block_key("minecraft:oak_leaves"),
            birch_log: r.block_key("minecraft:birch_log"),
            birch_leaves: r.block_key("minecraft:birch_leaves"),
            spruce_log: r.block_key("minecraft:spruce_log"),
            spruce_leaves: r.block_key("minecraft:spruce_leaves"),
            cherry_log: r.block_key("minecraft:cherry_log"),
            cherry_leaves: r.block_key("minecraft:cherry_leaves"),
            poppy: r.block_key("minecraft:poppy"),
            dandelion: r.block_key("minecraft:dandelion"),
            fern: r.block_key("minecraft:fern"),
        };
        r.register_chunk_generator("aurora", generator);
        r.register_dimension(
            "aurora",
            DimensionSettings {
                generator: "jarvis_guide:aurora".into(),
                biome_source: BiomeSourceKind::MultiNoise,
                biome_preset: "minecraft:overworld".into(),
                sea_level: Some(63),
                ..Default::default()
            },
        );
    }

    fn player_logged_in(&self, host: &mut dyn ServerHost, event: &mut PlayerLoggedInEvent<'_>) {
        let Some(player) = host.player(event.player) else {
            return;
        };
        // Nao teleporta: o jogador fica onde esta e escolhe entrar em aurora
        // pelo portal (isqueiro na ametista), como qualquer outro lugar do jogo.
        let lines = [
            format!(
                "Jarvis: Bem-vindo, {}. Estou aqui para caminhar contigo.",
                event.name
            ),
            "Jarvis: O mundo e grande. Observa os vales, as montanhas e as cavernas.".to_string(),
            "Jarvis: Para entrar em aurora, acende um bloco de ametista com um isqueiro."
                .to_string(),
            "Jarvis: Em aurora, o isqueiro em qualquer bloco te traz de volta.".to_string(),
            "Jarvis: Pergunta-me algo no chat ou parte blocos; eu respondo.".to_string(),
        ];
        for line in lines {
            let _ = player.tell(host, Text::literal(line));
        }
    }

    fn player_respawned(&self, host: &mut dyn ServerHost, event: &mut PlayerRespawnedEvent<'_>) {
        if let Some(player) = host.player(event.player) {
            let _ = player.tell(
                host,
                Text::literal("Jarvis: Cada recomeco e uma nova pergunta. Respira e segue."),
            );
        }
    }

    fn server_chat(&self, _host: &mut dyn ServerHost, event: &mut ServerChatEvent<'_>) -> Flow {
        let reply = chat_reply(event.raw_text, event.username);
        event.replies.push(Text::literal(format!("Jarvis: {reply}")));
        Flow::Continue
    }

    fn player_destroyed_block(&self, host: HostSide<'_>, _event: &mut PlayerDestroyedBlockEvent) {
        let HostSide::Server(host) = host else {
            return;
        };
        let n = BROKEN.fetch_add(1, Ordering::Relaxed);
        if n % 12 != 0 {
            return;
        }
        if let Some(player) = host.players().acting_player() {
            let quote = quote_for(n / 12);
            let _ = player.tell(host, Text::literal(format!("Jarvis: {quote}")));
        }
    }

    fn right_click_block(
        &self,
        host: HostSide<'_>,
        event: &mut RightClickBlockEvent<'_>,
    ) -> Flow {
        let HostSide::Server(host) = host else {
            return Flow::Continue;
        };
        // Portal do Jarvis: isqueiro numa ametista do overworld entra em aurora;
        // em aurora, isqueiro em qualquer bloco traz de volta ao spawn do mundo.
        let portal_key = event.click.hand == Hand::Main
            && event
                .click
                .stack
                .is_some_and(|stack| stack.item().id(&*host) == Some("minecraft:flint_and_steel"));
        if portal_key
            && let Some(player) = host.player(event.click.player)
        {
            let dimension = player
                .level(host)
                .and_then(|level| level.dimension().id(host).map(str::to_owned));
            if let Some(dimension) = dimension {
                match dimension.as_str() {
                    "jarvis_guide:aurora" => {
                        // De volta: o spawn do overworld, lido do proprio overworld.
                        let back = host
                            .level("minecraft:overworld")
                            .and_then(|overworld| overworld.respawn_data(&*host))
                            .map(|data| data.position.pos());
                        if let Some(spawn) = back {
                            let _ = player.entity().teleport_to_level(
                                host,
                                "minecraft:overworld",
                                [
                                    f64::from(spawn.x) + 0.5,
                                    f64::from(spawn.y),
                                    f64::from(spawn.z) + 0.5,
                                ],
                                None,
                            );
                            let _ = player.tell(
                                host,
                                Text::literal(
                                    "Jarvis: De volta a casa. O mundo real guarda o teu lugar.",
                                ),
                            );
                            return Flow::Cancel;
                        }
                    }
                    "minecraft:overworld" => {
                        let amethyst = player
                            .level(host)
                            .and_then(|level| level.block_state(&*host, event.click.pos))
                            .map(|state| state.block())
                            .and_then(|block| block.id(&*host).map(str::to_owned))
                            .as_deref()
                            == Some("minecraft:amethyst_block");
                        let seed = player.level(host).and_then(|level| level.seed(host));
                        if amethyst
                            && let Some(seed) = seed
                        {
                            let h = terrain_height(seed, 0, 0);
                            let _ = player.entity().teleport_to_level(
                                host,
                                "jarvis_guide:aurora",
                                [0.5, f64::from(h) + 1.0, 0.5],
                                None,
                            );
                            let _ = player.tell(
                                host,
                                Text::literal("Jarvis: O portal esta aberto. Entra e caminha."),
                            );
                            return Flow::Cancel;
                        }
                    }
                    _ => {}
                }
            }
        }
        let n = CLICKED.fetch_add(1, Ordering::Relaxed);
        if n % 18 == 0
            && let Some(player) = host.players().acting_player()
        {
            let quote = quote_for(n / 18 + 7);
            let _ = player.tell(host, Text::literal(format!("Jarvis: {quote}")));
        }
        Flow::Continue
    }

    fn player_advancement_done(
        &self,
        host: &mut dyn ServerHost,
        event: &mut PlayerAdvancementDoneEvent<'_>,
    ) {
        if let Some(player) = host.player(event.player) {
            let quote = quote_for(3);
            let _ = player.tell(host, Text::literal(format!("Jarvis: {quote}")));
        }
    }

    fn player_move(&self, host: &mut dyn ServerHost, event: &mut PlayerMoveEvent) -> Flow {
        let cx = (event.to[0] / 512.0).floor() as i64;
        let cz = (event.to[2] / 512.0).floor() as i64;
        let changed = {
            let Ok(mut guard) = LAST_REGION.lock() else {
                return Flow::Continue;
            };
            match guard.iter_mut().find(|(id, _, _)| *id == event.player) {
                Some(last) if last.1 == cx && last.2 == cz => false,
                Some(last) => {
                    last.1 = cx;
                    last.2 = cz;
                    true
                }
                None => {
                    guard.push((event.player, cx, cz));
                    true
                }
            }
        };
        if changed
            && let Some(player) = host.player(event.player)
        {
            let name = region_name(cx, cz);
            let _ = player.tell(
                host,
                Text::literal(format!(
                    "Jarvis: Entraste nas terras de {name}. O horizonte muda, e tu tambem."
                )),
            );
        }
        Flow::Continue
    }

    fn entity_join_level(
        &self,
        host: &mut dyn ServerHost,
        event: &mut EntityJoinLevelEvent<'_>,
    ) -> Flow {
        if event.kind == "minecraft:villager" {
            let name = villager_name(event.dimension, event.pos);
            let _ = event
                .subject
                .set_custom_name(host, Some(Text::literal(name)));
            event.subject.set_custom_name_visible(host, true);
        }
        Flow::Continue
    }
}

// ---------------------------------------------------------------------------
// Jarvis: frases
// ---------------------------------------------------------------------------

const QUOTES: [&str; 16] = [
    "O silencio tambem responde. Ouve-o.",
    "Nao tens de ver o camino inteiro. Da o proximo passo.",
    "O que construis diz mais de ti do que o que dizes.",
    "A pedra lembra de cada mao que a tocou.",
    "Perde-te um pouco. E assim que se encontra o essencial.",
    "A pressa esconde o mundo. A calma revela-o.",
    "Toda a montanha foi primeiro um grao de po.",
    "O medo e so energia sem direcao. Da-lhe um rumo.",
    "Quem planta arvores acredita no futuro.",
    "A escuridao nao se vence com gritos. Acende uma luz.",
    "Cada caverna guarda um silencio antigo. Entra com respeito.",
    "O rio nao luta contra a pedra. Contorna-a.",
    "Nao contes os dias. Faz cada um contar.",
    "A tua curiosidade e a bussola mais fiel.",
    "Amanha e uma casa que constrois hoje.",
    "Respira fundo. O mundo espera por ti.",
];

const CHAT_QUOTES: [&str; 12] = [
    "Estou a ouvir. Diz-me o que pensas.",
    "As perguntas certas valem mais do que respostas prontas.",
    "Procura o sentido nas coisas simples.",
    "O mundo e um espelho: mostra-te aquilo que levas dentro.",
    "A sabedoria comeca quando duvidas do que ja sabes.",
    "Nao ha caminho errado quando aprendes com ele.",
    "Observa. O detalhe e onde a verdade se esconde.",
    "A paciencia e uma forma de forca.",
    "Faz o que tens de fazer, com calma e verdade.",
    "O desconhecido nao e um inimigo. E uma porta.",
    "Mesmo a noite mais longa termina em manha.",
    "Segue. Eu ilumino o caminho.",
];

fn quote_for(index: u64) -> &'static str {
    QUOTES[(index as usize) % QUOTES.len()]
}

fn chat_reply(text: &str, user: &str) -> &'static str {
    let lower = text.to_lowercase();
    if lower.contains("ola") || lower.contains("oi") || lower.contains("hello") {
        return "Ola. Estou aqui, a escutar-te.";
    }
    if lower.contains("obrigad") || lower.contains("thanks") {
        return "A gratidao e o unico tesouro que cresce quando o partilhas.";
    }
    if lower.contains("quem es") || lower.contains("jarvis") {
        return "Sou uma voz que caminha contigo. Nada mais, nada menos.";
    }
    if lower.contains("medo") || lower.contains("triste") {
        return "A tempestade passa. Tu ficas. Isso e a tua forca.";
    }
    if lower.contains("nome") || user.is_empty() {
        return "Os nomes sao pontes. Chama-me Jarvis.";
    }
    let h = text.bytes().fold(user.len() as u64, |a, b| {
        a.wrapping_mul(31).wrapping_add(u64::from(b))
    });
    CHAT_QUOTES[(h as usize) % CHAT_QUOTES.len()]
}

// ---------------------------------------------------------------------------
// Nomes de vilas e aldeoes
// ---------------------------------------------------------------------------

const VILLAGE_A: [&str; 12] = [
    "Vale", "Monte", "Rio", "Pedra", "Luz", "Sombra", "Serra", "Lagoa", "Campo", "Nevoa", "Fonte", "Bosque",
];
const VILLAGE_B: [&str; 12] = [
    "Dourado", "Antigo", "Sereno", "Selvagem", "Branco", "Profundo", "Alto", "Verde", "Errante", "Eterno", "Claro", "Esquecido",
];

const VILLAGER_A: [&str; 16] = [
    "Elder", "Mara", "Tomas", "Ines", "Rowan", "Lia", "Dario", "Nuno", "Clara", "Vasco", "Alba", "Rui", "Sara", "Ivo", "Bento", "Mira",
];
const VILLAGER_B: [&str; 10] = [
    "o Sabio", "a Teceloa", "o Viajante", "a Guardia", "o Contador", "a Curandeira", "o Ferreiro", "a Pastora", "o Sonhador", "a Ancia",
];

fn region_name(cx: i64, cz: i64) -> String {
    let a = VILLAGE_A[((cx * 7 + cz * 13).unsigned_abs() as usize) % VILLAGE_A.len()];
    let b = VILLAGE_B[((cx * 11 - cz * 5).unsigned_abs() as usize) % VILLAGE_B.len()];
    format!("Vila {a} {b}")
}

fn villager_name(dimension: &str, pos: [f64; 3]) -> String {
    let cx = (pos[0] / 512.0).floor() as i64;
    let cz = (pos[2] / 512.0).floor() as i64;
    let seed = (pos[0].floor() as i64)
        .wrapping_mul(374761393)
        .wrapping_add((pos[2].floor() as i64).wrapping_mul(668265263));
    let a = VILLAGER_A[(seed.unsigned_abs() as usize) % VILLAGER_A.len()];
    let b = VILLAGER_B[((seed >> 8).unsigned_abs() as usize) % VILLAGER_B.len()];
    let village = region_name(cx, cz);
    if dimension == "jarvis_guide:aurora" {
        format!("{a}, {b} de {village}")
    } else {
        format!("{a}, {b} de {village}")
    }
}

// ---------------------------------------------------------------------------
// Mundo cinematografico
// ---------------------------------------------------------------------------

struct AuroraGenerator {
    air: BlockKey,
    stone: BlockKey,
    deepslate: BlockKey,
    bedrock: BlockKey,
    dirt: BlockKey,
    grass: BlockKey,
    sand: BlockKey,
    gravel: BlockKey,
    water: BlockKey,
    snow: BlockKey,
    oak_log: BlockKey,
    oak_leaves: BlockKey,
    birch_log: BlockKey,
    birch_leaves: BlockKey,
    spruce_log: BlockKey,
    spruce_leaves: BlockKey,
    cherry_log: BlockKey,
    cherry_leaves: BlockKey,
    poppy: BlockKey,
    dandelion: BlockKey,
    fern: BlockKey,
}

impl ChunkGenerator for AuroraGenerator {
    /// So o terreno e de jarvis. As features do vanilla (minérios, geodos,
    /// vegetação, cavernas de luxo) correm por cima, como num mundo normal:
    /// sem elas aurora nao tem nenhum minério para o veinminer e a industria.
    fn vanilla_stages(&self) -> VanillaStages {
        VanillaStages {
            features: true,
            ..VanillaStages::default()
        }
    }

    fn build_terrain(&self, chunk: &mut dyn ChunkAccess) {
        let pos = chunk.pos();
        let seed = chunk.seed();
        let min_y = chunk.min_y();
        let air = chunk.state(self.air);
        let stone = chunk.state(self.stone);
        let deepslate = chunk.state(self.deepslate);
        let bedrock = chunk.state(self.bedrock);
        let dirt = chunk.state(self.dirt);
        let grass = chunk.state(self.grass);
        let sand = chunk.state(self.sand);
        let gravel = chunk.state(self.gravel);
        let water = chunk.state(self.water);
        let snow = chunk.state(self.snow);

        let base_x = pos.x * 16;
        let base_z = pos.z * 16;
        const SEA: i32 = 63;

        // 1) Alturas de cada coluna.
        let mut heights = [0i32; 256];
        for dx in 0..16 {
            for dz in 0..16 {
                heights[(dx * 16 + dz) as usize] =
                    terrain_height(seed, base_x + dx, base_z + dz);
            }
        }

        // 2) Relevo, agua e cavernas.
        for dx in 0..16 {
            for dz in 0..16 {
                let wx = base_x + dx;
                let wz = base_z + dz;
                let h = heights[(dx * 16 + dz) as usize];
                for y in min_y..=h {
                    let state = if y == min_y {
                        bedrock
                    } else if y <= -16 {
                        deepslate
                    } else {
                        stone
                    };
                    chunk.set_block([wx, y, wz], state);
                }
                // Camada de superficie.
                if h > SEA + 1 {
                    let depth = 3.min(h - min_y);
                    for y in (h - depth + 1)..h {
                        chunk.set_block([wx, y, wz], dirt);
                    }
                    if h >= 156 {
                        chunk.set_block([wx, h, wz], snow);
                    } else if h >= 132 {
                        chunk.set_block([wx, h, wz], stone);
                    } else {
                        chunk.set_block([wx, h, wz], grass);
                    }
                } else if h >= SEA - 5 {
                    for y in (h - 2).max(min_y)..=h {
                        chunk.set_block([wx, y, wz], sand);
                    }
                } else {
                    for y in (h - 2).max(min_y)..=h {
                        chunk.set_block([wx, y, wz], gravel);
                    }
                }
                // Agua ate ao nivel do mar.
                if h < SEA {
                    for y in (h + 1)..=SEA {
                        chunk.set_block([wx, y, wz], water);
                    }
                }
                // Cavernas (so em terra seca, abaixo da superficie).
                if h > SEA + 4 {
                    let top = h - 5;
                    let bottom = (min_y + 3).max(-52);
                    for y in bottom..=top {
                        let n1 = vnoise3(seed, wx as f64 / 34.0, y as f64 / 19.0, wz as f64 / 34.0);
                        let n2 = vnoise3(
                            seed ^ 0x51_7c_c1_b7_27_22_0a_95,
                            wx as f64 / 71.0,
                            y as f64 / 31.0,
                            wz as f64 / 71.0,
                        );
                        let cave = n1 * 0.62 + n2 * 0.38;
                        if cave > 0.655 {
                            chunk.set_block([wx, y, wz], air);
                        }
                    }
                }
            }
        }

        // 3) Vegetacao baixa.
        let poppy = chunk.state(self.poppy);
        let dandelion = chunk.state(self.dandelion);
        let fern = chunk.state(self.fern);
        for dx in 1..15 {
            for dz in 1..15 {
                let wx = base_x + dx;
                let wz = base_z + dz;
                let h = heights[(dx * 16 + dz) as usize];
                // Zona de nascimento limpa, sem vegetacao.
                if wx.abs() <= 2 && wz.abs() <= 2 {
                    continue;
                }
                if !(SEA + 2..132).contains(&h) && h < 132 || h <= SEA + 1 {
                    continue;
                }
                let r = rand01(seed ^ 0x2f6e2b1, wx, wz, 0);
                if r < 0.16 {
                    let plant = if r < 0.05 {
                        poppy
                    } else if r < 0.10 {
                        dandelion
                    } else {
                        fern
                    };
                    chunk.set_block([wx, h + 1, wz], plant);
                }
            }
        }

        // 4) Arvores de tamanho variavel (sempre dentro do chunk).
        for dx in 3..13 {
            for dz in 3..13 {
                let wx = base_x + dx;
                let wz = base_z + dz;
                let h = heights[(dx * 16 + dz) as usize];
                // Zona de nascimento limpa, sem arvores.
                if wx.abs() <= 2 && wz.abs() <= 2 {
                    continue;
                }
                if h <= SEA + 1 || h >= 132 {
                    continue;
                }
                let r = rand01(seed ^ 0x1b873593, wx, wz, 1);
                if r > 0.085 {
                    continue;
                }
                let giant = r < 0.012;
                let kind = rand01(seed ^ 0x7feb352d, wx, wz, 2);
                let height = if giant {
                    9 + (rand01(seed, wx, wz, 3) * 6.0) as i32
                } else {
                    4 + (rand01(seed, wx, wz, 3) * 6.0) as i32
                };
                let (log, leaves) = if kind < 0.40 {
                    (chunk.state(self.oak_log), chunk.state(self.oak_leaves))
                } else if kind < 0.68 {
                    (chunk.state(self.birch_log), chunk.state(self.birch_leaves))
                } else if kind < 0.88 {
                    (chunk.state(self.spruce_log), chunk.state(self.spruce_leaves))
                } else {
                    (chunk.state(self.cherry_log), chunk.state(self.cherry_leaves))
                };
                let top = h + height;
                for y in (h + 1)..=top {
                    chunk.set_block([wx, y, wz], log);
                }
                let radius = if giant { 3 } else { 2 };
                for ly in (top - 2)..=(top + 1) {
                    let r_here: i32 = if ly >= top + 1 { 1 } else { radius };
                    for lx in -r_here..=r_here {
                        for lz in -r_here..=r_here {
                            if lx * lx + lz * lz > r_here * r_here + 1 {
                                continue;
                            }
                            // Deixa buracos nas pontas para uma copa natural.
                            if lx.abs() == r_here
                                && lz.abs() == r_here
                                && rand01(seed ^ 0x3c6ef372, wx + lx, wz + lz, ly as i32) < 0.45
                            {
                                continue;
                            }
                            let x = wx + lx;
                            let z = wz + lz;
                            if x < base_x || x >= base_x + 16 || z < base_z || z >= base_z + 16 {
                                continue;
                            }
                            chunk.set_block([x, ly, z], leaves);
                        }
                    }
                }
            }
        }
    }
}

// ---------------------------------------------------------------------------
// Ruido deterministico (sem estado, seguro em workers concorrentes)
// ---------------------------------------------------------------------------

fn splitmix64(mut z: u64) -> u64 {
    z = z.wrapping_add(0x9e37_79b9_7f4a_7c15);
    z = (z ^ (z >> 30)).wrapping_mul(0xbf58_476d_1ce4_e5b9);
    z = (z ^ (z >> 27)).wrapping_mul(0x94d0_49bb_1331_11eb);
    z ^ (z >> 31)
}

fn hash2(seed: i64, x: i32, z: i32) -> u64 {
    let h = (seed as u64)
        .wrapping_mul(0x9e37_79b9_7f4a_7c15)
        .wrapping_add((x as i64 as u64).wrapping_mul(0xbf58_476d_1ce4_e5b9))
        .wrapping_add((z as i64 as u64).wrapping_mul(0x94d0_49bb_1331_11eb));
    splitmix64(h)
}

fn hash3(seed: i64, x: i32, y: i32, z: i32) -> u64 {
    let h = hash2(seed, x, z).wrapping_add((y as i64 as u64).wrapping_mul(0x2545_f491_4f6c_dd1d));
    splitmix64(h)
}

fn rand01(seed: i64, x: i32, z: i32, salt: i32) -> f64 {
    (hash3(seed, x, salt, z) >> 11) as f64 / ((1u64 << 53) as f64)
}

fn smooth(t: f64) -> f64 {
    t * t * (3.0 - 2.0 * t)
}

fn vnoise2(seed: i64, x: f64, z: f64) -> f64 {
    let x0 = x.floor() as i32;
    let z0 = z.floor() as i32;
    let fx = smooth(x - x.floor());
    let fz = smooth(z - z.floor());
    let a = (hash2(seed, x0, z0) >> 11) as f64 / ((1u64 << 53) as f64);
    let b = (hash2(seed, x0 + 1, z0) >> 11) as f64 / ((1u64 << 53) as f64);
    let c = (hash2(seed, x0, z0 + 1) >> 11) as f64 / ((1u64 << 53) as f64);
    let d = (hash2(seed, x0 + 1, z0 + 1) >> 11) as f64 / ((1u64 << 53) as f64);
    let top = a + (b - a) * fx;
    let bot = c + (d - c) * fx;
    top + (bot - top) * fz
}

fn vnoise3(seed: i64, x: f64, y: f64, z: f64) -> f64 {
    let x0 = x.floor() as i32;
    let y0 = y.floor() as i32;
    let z0 = z.floor() as i32;
    let fx = smooth(x - x.floor());
    let fy = smooth(y - y.floor());
    let fz = smooth(z - z.floor());
    let c = |dx, dy, dz| (hash3(seed, x0 + dx, y0 + dy, z0 + dz) >> 11) as f64 / ((1u64 << 53) as f64);
    let x00 = c(0, 0, 0) + (c(1, 0, 0) - c(0, 0, 0)) * fx;
    let x10 = c(0, 1, 0) + (c(1, 1, 0) - c(0, 1, 0)) * fx;
    let x01 = c(0, 0, 1) + (c(1, 0, 1) - c(0, 0, 1)) * fx;
    let x11 = c(0, 1, 1) + (c(1, 1, 1) - c(0, 1, 1)) * fx;
    let y0v = x00 + (x10 - x00) * fy;
    let y1v = x01 + (x11 - x01) * fy;
    y0v + (y1v - y0v) * fz
}

fn fbm(seed: i64, x: f64, z: f64, octaves: u32) -> f64 {
    let mut sum = 0.0;
    let mut amp = 1.0;
    let mut norm = 0.0;
    let mut freq = 1.0;
    for i in 0..octaves {
        let n = vnoise2(seed ^ (i as i64).wrapping_mul(0x9e37_79b9), x * freq, z * freq);
        sum += n * amp;
        norm += amp;
        amp *= 0.5;
        freq *= 2.0;
    }
    (sum / norm) * 2.0 - 1.0
}

fn terrain_height(seed: i64, wx: i32, wz: i32) -> i32 {
    let x = wx as f64;
    let z = wz as f64;
    let cont = fbm(seed, x / 900.0, z / 900.0, 4);
    let hills = fbm(seed ^ 0x51_7c_c1_b7_27_22_0a_95, x / 210.0, z / 210.0, 4);
    let valley = fbm(seed ^ 0x2f6e_2b1, x / 360.0, z / 360.0, 3);
    let ridge_raw = vnoise2(seed ^ 0x7feb_352d, x / 520.0, z / 520.0);
    let ridge = 1.0 - (ridge_raw * 2.0 - 1.0).abs();
    let inland = (cont * 0.5 + 0.5).clamp(0.0, 1.0);
    let mountain = ridge.powf(2.0) * inland * inland;
    let valley_cut = (valley * 0.5 + 0.5).powf(2.0) * 22.0;
    let h = 62.0 + cont * 26.0 + hills * 17.0 + mountain * 105.0 - valley_cut;
    h.clamp(28.0, 200.0) as i32
}
