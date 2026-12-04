/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.vb;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

final class vf
extends Record
implements InventoryHolder {
    final UUID dBk;
    final vb dBl;

    vf(UUID uUID, vb vb2) {
        this.dBk = uUID;
        this.dBl = vb2;
    }

    public Inventory getInventory() {
        return null;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vf.class, "ownerId;page", "dBk", "dBl"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vf.class, "ownerId;page", "dBk", "dBl"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vf.class, "ownerId;page", "dBk", "dBl"}, this, object);
    }

    public UUID QG() {
        return this.dBk;
    }

    public vb QJ() {
        return this.dBl;
    }
}

