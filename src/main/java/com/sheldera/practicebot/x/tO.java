package com.sheldera.practicebot.x;

import org.bukkit.inventory.ItemStack;

record tO(ItemStack dnA, ItemStack dnB) {
   public ItemStack ND() {
      return this.dnA;
   }

   public ItemStack offHand() {
      return this.dnB;
   }
}
