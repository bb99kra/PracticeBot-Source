package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.Persist;
import org.bukkit.inventory.ItemStack;

public class iC {
   @Persist
   public double chance;
   @Persist
   public ItemStack drop;

   public iC() {
   }

   public iC(ItemStack var1, double var2) {
      this.drop = var1;
      this.chance = var2;
   }
}
