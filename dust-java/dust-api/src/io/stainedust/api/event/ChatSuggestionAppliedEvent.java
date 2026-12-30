package io.stainedust.api.event;

/**
 * O que `Hooks::<hook>` recebe; cada campo e o argumento de mesmo nome.
 */
public class ChatSuggestionAppliedEvent {
    public static final String EVENT_ID = "ChatSuggestionAppliedEvent";
    public static final boolean NON_EXHAUSTIVE = true;

    /** Rust: {@code & 'a str} */
    public String original;
    /** Rust: {@code usize} */
    public int start;
    /** Rust: {@code usize} */
    public int end;
    /** Rust: {@code & 'a str} */
    public String suggestion;
    /** Rust: {@code & 'a str} */
    public String input;

    public ChatSuggestionAppliedEvent() {}
}
