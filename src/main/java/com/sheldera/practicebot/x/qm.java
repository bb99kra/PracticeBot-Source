/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 */
package com.sheldera.practicebot.x;

import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

final class qm {
    static final int cHT = 1;
    static final int cHU = 2;
    static final int cHV = 4;
    private static final int cHW = 200;
    private static final float cHX = 16.0f;
    private static final long cHY = 300L;
    private static final double cHZ = 0.24;

    private qm() {
    }

    static boolean a(boolean bl2, double d2, double d3, double d4, long l2, long l3) {
        return bl2 && l2 >= l3 && d3 < 0.5 && d2 <= qm.ag(d4) * 2.0;
    }

    static double ag(double d2) {
        return Math.max(1.0, Math.min(10.0, (double)Math.round(d2 * 2.0) / 2.0));
    }

    static int b(int n2, float f2) {
        float f3 = Math.max(0.0f, Math.min(20.0f, (float)n2));
        float f4 = Math.max(0.0f, Math.min(f3, f2));
        return f4 < 16.0f ? 3 : 2;
    }

    static boolean a(boolean bl2, long l2, boolean bl3, double d2) {
        if (!bl2 || l2 < 0L) {
            return false;
        }
        return l2 < 300L || !bl3 || d2 > 0.24;
    }

    static int a(Player player, boolean bl2, boolean bl3, boolean bl4) {
        if (player == null) {
            return 0;
        }
        int n2 = 0;
        if (bl2 && !qm.d(player, PotionEffectType.STRENGTH)) {
            n2 |= 1;
        }
        if (bl3 && !qm.d(player, PotionEffectType.SPEED)) {
            n2 |= 2;
        }
        if (bl4 && !qm.d(player, PotionEffectType.FIRE_RESISTANCE)) {
            n2 |= 4;
        }
        return n2;
    }

    static boolean d(Player player, PotionEffectType potionEffectType) {
        PotionEffect potionEffect = player.getPotionEffect(potionEffectType);
        return potionEffect != null && potionEffect.getDuration() > 200;
    }
}

