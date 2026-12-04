/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  org.bukkit.NamespacedKey
 */
package com.sheldera.practicebot.x;

import com.mojang.authlib.GameProfile;
import com.sheldera.practicebot.x.hS;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.ib;
import com.sheldera.practicebot.x.ln;
import org.bukkit.NamespacedKey;

public interface ia
extends hZ {
    @Override
    default public void applyTexture(ln ln2) {
        this.getUnderlying().applyTexture(ln2);
    }

    @Override
    default public GameProfile gameProfile() {
        return this.getUnderlying().gameProfile();
    }

    @Override
    default public hS getSkinTracker() {
        return this.getUnderlying().getSkinTracker();
    }

    public hZ getUnderlying();

    @Override
    default public void setSkinFlags(byte by2) {
        this.getUnderlying().setSkinFlags(by2);
    }

    @Override
    default public void setSkinPatch(ib ib2, NamespacedKey namespacedKey, NamespacedKey namespacedKey2, NamespacedKey namespacedKey3) {
        this.getUnderlying().setSkinPatch(ib2, namespacedKey, namespacedKey2, namespacedKey3);
    }
}

