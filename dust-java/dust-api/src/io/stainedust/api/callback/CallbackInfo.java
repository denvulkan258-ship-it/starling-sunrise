package io.stainedust.api.callback;

public class CallbackInfo {
    private final String id;
    private boolean cancelled;

    public CallbackInfo(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void cancel() {
        this.cancelled = true;
    }
}
