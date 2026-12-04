package com.sheldera.practicebot.x;

import org.bukkit.inventory.ItemStack;
import team.unnamed.mocha.runtime.value.Value;

public class hI implements Value {
   private final ItemStack bkp;

   public hI(ItemStack var1) {
      this.bkp = var1;
   }

   public ItemStack getItemStack() {
      return this.bkp;
   }
}
