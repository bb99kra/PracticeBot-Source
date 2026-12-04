/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.command;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(value=RetentionPolicy.RUNTIME)
public @interface Command {
    public String[] km();

    public String kn();

    public String ko() default "";

    public String kp() default "";

    public int kq() default -1;

    public int kr() default 0;

    public String[] ks() default {""};

    public boolean kt() default false;

    public String fO() default "";

    public boolean ku() default false;

    public String kv() default "";

    public String[] kw() default {};
}

