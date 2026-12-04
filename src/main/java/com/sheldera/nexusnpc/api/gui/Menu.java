/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.inventory.ClickType
 *  org.bukkit.event.inventory.InventoryType
 */
package com.sheldera.nexusnpc.api.gui;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryType;

@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.TYPE})
public @interface Menu {
    public int[] mk() default {3, 3};

    public ClickType[] ml() default {};

    public String mm() default "";

    public InventoryType mn() default InventoryType.CHEST;
}

