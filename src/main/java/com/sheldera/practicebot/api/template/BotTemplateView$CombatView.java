/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.api.template;

public record BotTemplateView$CombatView(boolean strafe, boolean wTap, boolean sTap, boolean crits, boolean shieldBreaker, boolean retreat, int reachMode, int aggression, int critChance, int critSpeed, boolean gappleEnabled, double gappleHealthHearts, int potionMode) {
    public BotTemplateView$CombatView(boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7, int n2, int n3, int n4, int n5) {
        this(bl2, bl3, bl4, bl5, bl6, bl7, n2, n3, n4, n5, true, 4.5, 2);
    }
}

