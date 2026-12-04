/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.gui.MenuPatterns;
import com.sheldera.nexusnpc.api.gui.MenuSlot;
import com.sheldera.nexusnpc.api.gui.MenuTransition;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.TYPE, ElementType.FIELD, ElementType.CONSTRUCTOR, ElementType.METHOD})
@Repeatable(value=MenuPatterns.class)
public @interface MenuPattern {
    public int[] mr();

    public MenuSlot[] ms() default {};

    public MenuTransition[] mt() default {};

    public String value();
}

