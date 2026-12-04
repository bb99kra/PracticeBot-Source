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

final class tO
extends Record {
    private final ItemStack dnA;
    private final ItemStack dnB;

    tO(ItemStack itemStack, ItemStack itemStack2) {
        this.dnA = itemStack;
        this.dnB = itemStack2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{tO.class, "mainHand;offHand", "dnA", "dnB"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{tO.class, "mainHand;offHand", "dnA", "dnB"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{tO.class, "mainHand;offHand", "dnA", "dnB"}, this, object);
    }

    public ItemStack ND() {
        return this.dnA;
    }

    public ItemStack offHand() {
        return this.dnB;
    }
}

