package com.sheldera.practicebot.x;

public enum tg {
   ENCHANTMENT("enchantment", "BLOCK_ENCHANTMENT_TABLE_USE", 0.5, 1.2),
   MATERIAL("material", "BLOCK_CHAIN_PLACE", 0.45, 1.18),
   SWORD("sword", "ENTITY_PLAYER_ATTACK_CRIT", 0.48, 1.12);

   final String configKey;
   final String defaultSound;
   final double defaultVolume;
   final double defaultPitch;

   private tg(String var3, String var4, double var5, double var7) {
      this.configKey = var3;
      this.defaultSound = var4;
      this.defaultVolume = var5;
      this.defaultPitch = var7;
   }
}
