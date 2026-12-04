package com.sheldera.nexusnpc.api.command;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface Flag {
   String[] ki() default {};

   Class<? extends Arg$CompletionsProvider> kj() default Arg$CompletionsProvider$Identity.class;

   String kk() default "";

   String fO() default "";

   Class<? extends Arg$FlagValidator<?>> kl() default Arg$FlagValidator$Identity.class;

   String[] kL();
}
