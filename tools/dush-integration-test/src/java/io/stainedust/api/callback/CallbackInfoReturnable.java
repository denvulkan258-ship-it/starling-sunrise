package io.stainedust.api.callback;

public class CallbackInfoReturnable<T> extends CallbackInfo {
    private T returnValue;
    public T getReturnValue() { return returnValue; }
    public void setReturnValue(T value) { this.returnValue = value; }
}
