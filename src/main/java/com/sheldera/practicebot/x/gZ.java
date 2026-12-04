package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.SheepTrait;
import com.sheldera.nexusnpc.core.trait.WoolColor;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.entity.Sheep;
import org.bukkit.inventory.ItemStack;
import org.bukkit.material.Dye;

public class gZ implements gU {
   @Override
   public void k(Player var1, NPC var2) {
      ItemStack var3 = var1.getInventory().getItemInHand();
      Sheep var4 = (Sheep)var2.jw();
      if (var3.getType() == Material.SHEARS) {
         Messaging.b(var1, var2.l(SheepTrait.class).toggleSheared() ? bfH : bfI, var2.jx());
      } else if (var3.getType() != null && var3.getType().name().contains(bfJ)) {
         Dye var5 = (Dye)var3.getData();
         if (var4.getColor() == var5.getColor()) {
            return;
         }

         DyeColor var6 = var5.getColor();
         var2.l(WoolColor.class).setColor(var6);
         Messaging.b(var1, bfK, var2.jx(), lp.a(var6));
         var3.setAmount(var3.getAmount() - 1);
      } else {
         var2.l(WoolColor.class).setColor(DyeColor.WHITE);
         Messaging.b(var1, bfK, var2.jx(), bfL);
      }

      var1.getInventory().setItemInHand(var3);
   }
}
