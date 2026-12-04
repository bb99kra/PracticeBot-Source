/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

public enum tg {
    ENCHANTMENT("enchantment", "BLOCK_ENCHANTMENT_TABLE_USE", 0.5, 1.2),
    MATERIAL("material", "BLOCK_CHAIN_PLACE", 0.45, 1.18),
    SWORD("sword", "ENTITY_PLAYER_ATTACK_CRIT", 0.48, 1.12);

    final String configKey;
    final String defaultSound;
    final double defaultVolume;
    final double defaultPitch;

    private tg(String string2, String string3, double d2, double d3) {
        this.configKey = string2;
        this.defaultSound = string3;
        this.defaultVolume = d2;
        this.defaultPitch = d3;
    }
}

