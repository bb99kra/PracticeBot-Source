/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.command;

import com.sheldera.nexusnpc.api.command.Arg$CompletionsProvider;
import com.sheldera.nexusnpc.api.command.Arg$CompletionsProvider$Identity;
import com.sheldera.nexusnpc.api.command.Arg$FlagValidator;
import com.sheldera.nexusnpc.api.command.Arg$FlagValidator$Identity;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.PARAMETER})
public @interface Flag {
    public String[] ki() default {};

    public Class<? extends Arg$CompletionsProvider> kj() default Arg$CompletionsProvider$Identity.class;

    public String kk() default "";

    public String fO() default "";

    public Class<? extends Arg$FlagValidator<?>> kl() default Arg$FlagValidator$Identity.class;

    public String[] kL();
}

