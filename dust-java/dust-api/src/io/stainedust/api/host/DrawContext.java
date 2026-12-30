package io.stainedust.api.host;

/**
 * Sunrise host area interface: DrawContext (31 methods).
 */
public interface DrawContext {
    /** Side: server | Area: draw | Rust: {@code fn size(&self) -> [f32; 2] { unimplemented!("DrawContext::size") } /// Item `item`'s icon drawn with model `model` (`minecraft:paper` as /// `mymod:wheel_icon`, an `item_model` of a content mod's), as [`Self::item`] /// draws one; false for an unknown item. fn item_model(&mut self, item: ItemKey, model: &str, at: [f32; 2], size: f32) -> bool;} */
    Object size(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn quad(&mut self, points: [[f32; 2]; 4], argb: u32);} */
    Object quad(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn fill(&mut self, rect: [f32; 4], argb: u32);} */
    Object fill(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn fill_gradient(&mut self, rect: [f32; 4], top: u32, bottom: u32);} */
    Object fill_gradient(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn sprite(&mut self, name: &str, src: [f32; 4], dst: [f32; 4], tint: Option<u32>) -> bool;} */
    Object sprite(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn item(&mut self, item: ItemKey, at: [f32; 2], size: f32) -> bool;} */
    Object item(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn text(&mut self, text: &str, at: [f32; 2], argb: u32, shadow: bool);} */
    Object text(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn text_with_font( &mut self, font: &Identifier, text: &Text, at: [f32; 2], argb: u32, shadow: bool, ) -> Result<f32, TextFormError>;} */
    Object text_with_font(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn with_tooltip_font_raw(&self, font: &Identifier, f: &mut dyn FnMut(&dyn TooltipFont));} */
    Object with_tooltip_font_raw(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn text_scaled(&mut self, text: &str, at: [f32; 2], scale: f32, argb: u32, shadow: bool);} */
    Object text_scaled(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn item_stack(&mut self, stack: &ItemStack, at: [f32; 2], size: f32) -> bool;} */
    Object item_stack(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn draw_gui( &mut self, draw: &mut dyn FnMut(&mut dyn GuiCanvas) -> Result<(), GuiDrawError>, ) -> Result<(), GuiDrawError>;} */
    Object draw_gui(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn gui_nine_slice(&mut self, sprite: &str, rect: [f32; 4], color: u32);} */
    Object gui_nine_slice(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn gui_tooltip(&mut self, lines: &[Text], at: [f32; 2]) -> Result<(), TextFormError>;} */
    Object gui_tooltip(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn text_width(&self, text: &str) -> f32;} */
    Object text_width(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn fluid(&mut self, fluid: &str, at: [f32; 2], size: f32);} */
    Object fluid(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn draw_scene( &mut self, rect: [f32; 4], scene: &Scene, view: SceneView, ) -> Result<(), SceneError>;} */
    Object draw_scene(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn with_scissor( &mut self, rect: [f32; 4], draw: &mut dyn FnMut(&mut dyn DrawContext), ) -> Result<(), GuiClipRefusal>;} */
    Object with_scissor(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn entity(&mut self, entity: &GuiEntity, view: GuiEntityView) -> Result<(), GuiEntityError>;} */
    Object entity(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn model_3d(&mut self, subject: Gui3dSubject<'_>, view: Gui3dView) -> Result<(), Gui3dError>;} */
    Object model_3d(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn draw_menu_background(&mut self, rect: [f32; 4], in_world: bool);} */
    Object draw_menu_background(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn draw_menu_background_with_piping(&mut self, rect: [f32; 4], in_world: bool, piping: bool);} */
    Object draw_menu_background_with_piping(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn scrolling_text( &mut self, text: &Text, rect: [f32; 4], argb: u32, ) -> Result<(), TextFormError>;} */
    Object scrolling_text(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn ellipsize(&self, text: &Text, width: f32) -> Result<Text, TextFormError>;} */
    Object ellipsize(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn wrap_text(&self, text: &Text, width: f32) -> Result<Vec<Text>, TextFormError>;} */
    Object wrap_text(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn text_width_styled(&self, text: &Text) -> f32;} */
    Object text_width_styled(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn sprite_inscribed(&mut self, name: &str, rect: [f32; 4]) -> bool;} */
    Object sprite_inscribed(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn sprite_whole(&mut self, name: &str, dst: [f32; 4], tint: Option<u32>) -> bool;} */
    Object sprite_whole(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn sprite_region( &mut self, name: &str, src: [f32; 4], dst: [f32; 4], tint: Option<u32>, ) -> bool;} */
    Object sprite_region(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn tiled_sprite(&mut self, sprite: &str, rect: [f32; 4], size: f32, argb: u32) -> bool;} */
    Object tiled_sprite(Object... args);

    /** Side: server | Area: draw | Rust: {@code fn gui_draw_item_with(&mut self, stack: &ItemStack, at: [f32; 2], text: Option<&str>);} */
    Object gui_draw_item_with(Object... args);
}
