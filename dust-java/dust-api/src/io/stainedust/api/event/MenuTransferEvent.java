package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class MenuTransferEvent {
    public static final String EVENT_ID = "MenuTransferEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code u128} */
    public Object player;
    /** Rust: {@code & 'a str} */
    public String menu;
    /** Rust: {@code Option < [i32 ; 3] >} */
    public Object pos;
    /** Rust: {@code & 'a str} */
    public String recipe;
    /** Rust: {@code bool} */
    public boolean max;
    /** Rust: {@code bool} */
    public boolean dry_run;
    /** Rust: {@code mut & 'a mut Vec < u32 >} */
    public Object missing_cells;
    /** Rust: {@code mut & 'a mut Vec < u32 >} */
    public Object craftable_cells;

    public MenuTransferEvent() {}
}
