package com.sheldera.practicebot.x;

import org.bukkit.inventory.ItemStack;

record qw(int cJE, String cJF, ItemStack[] cJG, ItemStack[] cJH, ItemStack cJI) {
   public int id() {
      return this.cJE;
   }

   public String name() {
      return this.cJF;
   }

   public ItemStack[] GY() {
      return this.cJG;
   }

   public ItemStack[] GZ() {
      return this.cJH;
   }

   public ItemStack Ha() {
      return this.cJI;
   }
}
