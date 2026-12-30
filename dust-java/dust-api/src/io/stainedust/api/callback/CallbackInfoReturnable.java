package io.stainedust.api.callback;

public class CallbackInfoReturnable<T> extends CallbackInfo {
    private T returnValue;

    public CallbackInfoReturnable(String id, T defaultValue) {
        super(id);
        this.returnValue = defaultValue;
    }

    public T getReturnValue() {
        return returnValue;
    }

    public void setReturnValue(T returnValue) {
        this.returnValue = returnValue;
    }
}
