/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.persistence;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collection;

@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.FIELD})
public @interface Persist {
    public Class<?> nE() default Collection.class;

    public Class<?> nF() default String.class;

    public String namespace() default "";

    public boolean nG() default false;

    public boolean required() default false;

    public String value() default "UNINITIALISED";

    public Class<?> nH() default Object.class;
}

