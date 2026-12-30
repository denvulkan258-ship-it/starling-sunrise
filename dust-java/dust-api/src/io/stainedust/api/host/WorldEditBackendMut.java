package io.stainedust.api.host;

/**
 * Sunrise host area interface: WorldEditBackendMut (2 methods).
 */
public interface WorldEditBackendMut {
    /** Side: server | Area: world_edit | Rust: {@code fn level_edit_blocks( &mut self, level: LevelRef, edit: &BlockEdit, ) -> Result<u64, BlockEditError>;} */
    Object level_edit_blocks(Object... args);

    /** Side: server | Area: world_edit | Rust: {@code fn level_visit_structure_template( &mut self, level: LevelRef, id: &str, at: [i32; 3], rotation: StructureRotation, mirror: StructureMirror, visit: &mut dyn for<'a> FnMut(StructureTemplateBlockView<'a>) -> core::ops::ControlFlow<()>, ) -> Result<[i32; 3], StructureTemplateError>; /// Side: server. /// Places structure template `source` at `at` in this server level (active or parked) the /// way `/place template` and a structure block's load place one, with `rotation`, `mirror` /// and `pivot`, the level position the turn and mirroring go around (`at`, which /// `/place template` uses, turns the template about its own origin). Blocks, block-entity /// data and the template's own entities go through vanilla placement, so states are mirrored /// then turned, block entities keep their data and get the loot seed a placement gives them, /// and entities are spawned as the game spawns them: no processor runs, nothing is `strict`, /// and neighbours of a replaced block are not told. A template read from structure NBT is /// read by the game's own loader within vanilla's limits (`NbtAccounter.unlimitedHeap`, /// gzipped or plain). Refuses with nothing placed via a typed [`StructureTemplateError`]. /// API @API:structure_template@. fn level_place_template( &mut self, level: LevelRef, source: &StructureTemplateSource, at: [i32; 3], pivot: [i32; 3], rotation: StructureRotation, mirror: StructureMirror, ) -> Result<(), StructureTemplateError>;} */
    Object level_visit_structure_template(Object... args);
}
