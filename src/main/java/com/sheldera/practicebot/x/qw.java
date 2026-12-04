/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.bukkit.inventory.ItemStack;

final class qw
extends Record {
    private final int cJE;
    private final String cJF;
    private final ItemStack[] cJG;
    private final ItemStack[] cJH;
    private final ItemStack cJI;

    qw(int n2, String string, ItemStack[] itemStackArray, ItemStack[] itemStackArray2, ItemStack itemStack) {
        this.cJE = n2;
        this.cJF = string;
        this.cJG = itemStackArray;
        this.cJH = itemStackArray2;
        this.cJI = itemStack;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{qw.class, "id;name;storage;armor;offhand", "cJE", "cJF", "cJG", "cJH", "cJI"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{qw.class, "id;name;storage;armor;offhand", "cJE", "cJF", "cJG", "cJH", "cJI"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{qw.class, "id;name;storage;armor;offhand", "cJE", "cJF", "cJG", "cJH", "cJI"}, this, object);
    }

    public int id() {
        return this.cJE;
    }

    public String name() {
        return this.cJF;
    }

    public ItemStack[] GY() {
        return this.cJG;
    }

    public ItemStack[] GZ() {
        return this.cJH;
    }

    public ItemStack Ha() {
        return this.cJI;
    }
}

