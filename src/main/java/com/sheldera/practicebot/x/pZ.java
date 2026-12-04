/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.qa;
import org.bukkit.entity.Player;

public final class pZ {
    public static final int cGp = 20;
    public static final float cGq = 5.0f;
    public static final int cGr = 4;
    public static final float cGs = 9.6f;

    private pZ() {
    }

    public static qa a(int n2, float f2) {
        int n3 = Math.min(20, Math.max(0, n2) + 4);
        float f3 = Math.max(0.0f, f2);
        float f4 = Math.min((float)n3, f3 + 9.6f);
        return new qa(n3, f4);
    }

    public static void bv(Player player) {
        qa qa2 = pZ.a(player.getFoodLevel(), player.getSaturation());
        player.setFoodLevel(qa2.Gt());
        player.setSaturation(qa2.Gu());
    }

    public static void bw(Player player) {
        player.setFoodLevel(20);
        player.setSaturation(5.0f);
        pZ.bx(player);
    }

    public static void bx(Player player) {
        player.setExhaustion(0.0f);
        player.setSaturatedRegenRate(10);
        player.setUnsaturatedRegenRate(80);
    }

    public static void by(Player player) {
        if (player.getFoodLevel() != 20) {
            player.setFoodLevel(20);
        }
        if (Float.compare(player.getSaturation(), 5.0f) != 0) {
            player.setSaturation(5.0f);
        }
        if (Float.compare(player.getExhaustion(), 0.0f) != 0) {
            player.setExhaustion(0.0f);
        }
        if (player.getSaturatedRegenRate() != 10) {
            player.setSaturatedRegenRate(10);
        }
        if (player.getUnsaturatedRegenRate() != 80) {
            player.setUnsaturatedRegenRate(80);
        }
    }
}

