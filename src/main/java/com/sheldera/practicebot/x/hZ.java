/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  org.bukkit.NamespacedKey
 *  org.bukkit.entity.LivingEntity
 */
package com.sheldera.practicebot.x;

import com.mojang.authlib.GameProfile;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import com.sheldera.practicebot.x.hS;
import com.sheldera.practicebot.x.hz;
import com.sheldera.practicebot.x.ib;
import com.sheldera.practicebot.x.jo;
import com.sheldera.practicebot.x.ln;
import java.util.Locale;
import java.util.Set;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.LivingEntity;

public interface hZ
extends hz {
    public void applyTexture(ln var1);

    public GameProfile gameProfile();

    default public LivingEntity getBukkitEntity() {
        return (LivingEntity)this.getNPC().jw();
    }

    default public String getSkinName() {
        String string = this.getNPC().l(SkinTrait.class).getSkinName();
        if (string == null) {
            string = this.getNPC().jx();
        }
        return string.toLowerCase(Locale.ROOT);
    }

    public hS getSkinTracker();

    public void setSkinFlags(byte var1);

    default public void d(Set<jo> set) {
        this.setSkinFlags(jo.toByte(set));
    }

    default public void setSkinPatch(ib ib2, NamespacedKey namespacedKey, NamespacedKey namespacedKey2, NamespacedKey namespacedKey3) {
    }
}

