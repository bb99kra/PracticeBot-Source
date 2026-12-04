package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.persistence.Persist;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;

public class jj {
   @Persist
   private double balance;
   @Persist
   List<ItemStack> inventory = new ArrayList<>();
   @Persist
   private int inventorySizeLimit = -1;
   @Persist
   private boolean unlimited = true;

   public boolean aH(int var1) {
      return this.inventorySizeLimit == -1 || this.inventory.size() + var1 < this.inventorySizeLimit;
   }

   public InventoryMenuPage e(HumanEntity var1) {
      return new jk(this);
   }

   public double rc() {
      return this.balance;
   }

   public ItemStack[] rd() {
      return this.inventory.toArray(new ItemStack[0]);
   }

   public int re() {
      return this.inventorySizeLimit;
   }

   public boolean rf() {
      return this.unlimited;
   }

   public void s(double var1) {
      if (!this.rf()) {
         this.balance = var1;
      }
   }

   public void l(List<ItemStack> var1) {
      this.inventory = var1;
   }

   public void aI(int var1) {
      this.inventorySizeLimit = var1;
   }

   public void aq(boolean var1) {
      this.unlimited = var1;
   }

   public void e(Consumer<ItemStack[]> var1) {
      this.a(var1, 0);
   }

   public void a(Consumer<ItemStack[]> var1, int var2) {
      if (!this.rf()) {
         ItemStack[] var3 = this.inventory.toArray(new ItemStack[0]);
         var1.accept(var3);
         this.inventory = Arrays.stream(var3)
            .filter(var0 -> var0 != null && var0.getAmount() > 0 && var0.getType() != Material.AIR)
            .collect(Collectors.toList());
      }
   }
}
