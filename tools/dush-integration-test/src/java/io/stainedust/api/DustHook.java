package io.stainedust.api;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface DustHook {
    enum Phase { LISTEN, CANCEL, REPLACE, COLLECT }
    String value() default "";
    Phase phase() default Phase.LISTEN;
    Side side() default Side.BOTH;
    int version() default 2;
}
