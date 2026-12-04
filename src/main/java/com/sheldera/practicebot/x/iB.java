package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.PercentageSlotHandler;
import com.sheldera.nexusnpc.core.trait.DropsTrait;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

@Menu(
   mm = "Add items for drops",
   mn = InventoryType.CHEST,
   mk = {5, 9}
)
public class iB extends InventoryMenuPage {
   private final Map<Integer, Double> bov = new HashMap<>();
   private Inventory QE;
   private DropsTrait bow;

   private iB() {
      throw new UnsupportedOperationException();
   }

   public iB(DropsTrait var1) {
      this.bow = var1;
   }

   @Override
   public void a(MenuContext var1) {
      this.QE = var1.getInventory();
      int var2 = 0;

      for (byte var3 = 1; var3 < 5; var3 += 2) {
         for (int var4 = 0; var4 < 9; var4++) {
            int var5 = (var3 - 1) * 9 + var4;
            int var7 = 100;
            if (var2 < this.bow.drops.size()) {
               iC var6 = this.bow.drops.get(var2++);
               var7 = (int)Math.floor(var6.chance * 100.0);
               this.bov.put(var5, var6.chance);
               var1.getInventory().setItem(var5, var6.drop.clone());
            }

            InventoryMenuSlot var8 = var1.K(var3 * 9 + var4);
            var8.a(new ItemStack(lp.c(box, boy)), boz + var7 + boA);
            var8.b(new PercentageSlotHandler(var2x -> {
               if (this.bov.containsKey(var5)) {
                  this.bov.put(var5, var2x.intValue() / 100.0);
               }

               return boz + var2x + boA;
            }, var7));
         }
      }
   }

   @Override
   public void a(InventoryMenuSlot var1, InventoryClickEvent var2) {
      if (var1.getCurrentItem() == null || !var1.getCurrentItem().getType().name().equals(box)) {
         var2.setCancelled(false);
         if (var2.getAction().name().contains(boB)) {
            this.bov.remove(var2.getSlot());
         } else if (var2.getAction().name().contains(boC)) {
            this.bov.putIfAbsent(var2.getSlot(), 1.0);
         }
      }
   }

   @Override
   public void a(HumanEntity var1) {
      ArrayList var2 = new ArrayList();

      for (byte var3 = 0; var3 < 5; var3 += 2) {
         for (int var4 = 0; var4 < 9; var4++) {
            int var5 = var3 * 9 + var4;
            ItemStack var6 = this.QE.getItem(var5);
            if (var6 != null && var6.getType() != Material.AIR) {
               var2.add(new iC(var6.clone(), this.bov.getOrDefault(var5, 1.0)));
            }
         }
      }

      this.bow.drops = var2;
   }
}
