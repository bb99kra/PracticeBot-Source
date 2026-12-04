/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 */
package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.gui.MenuSlots;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.bukkit.Material;

@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.TYPE, ElementType.FIELD, ElementType.CONSTRUCTOR, ElementType.METHOD})
@Repeatable(value=MenuSlots.class)
public @interface MenuSlot {
    public int mv() default 1;

    public String[] mw() default {};

    public String mx() default "EMPTY";

    public Material my() default Material.AIR;

    public char mz() default 48;

    public int[] lX() default {0, 0};

    public String mm() default "EMPTY";
}

