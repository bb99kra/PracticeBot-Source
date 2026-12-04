package com.sheldera.practicebot.x;

import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.function.Consumer;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class kZ {
   private final ItemStack[] bzJ;
   private final Collection<Inventory> bzK;

   public kZ(Collection<Inventory> var1) {
      this.bzK = var1;
      int var2 = var1.stream().mapToInt(Inventory::getSize).sum();
      this.bzJ = new ItemStack[var2];
      this.refresh();
   }

   public kZ(Inventory... var1) {
      this(ImmutableList.copyOf(var1));
   }

   public ItemStack[] rd() {
      return this.bzJ;
   }

   public void refresh() {
      int var1 = 0;

      for (Inventory var3 : this.bzK) {
         ItemStack[] var4 = var3.getContents();
         System.arraycopy(var4, 0, this.bzJ, var1, var4.length);
         var1 += var4.length;
      }
   }

   public void e(Consumer<ItemStack[]> var1) {
      var1.accept(this.bzJ);
      int var2 = 0;

      for (Inventory var4 : this.bzK) {
         ItemStack[] var5 = new ItemStack[var4.getSize()];
         System.arraycopy(this.bzJ, var2, var5, 0, var5.length);
         var4.setContents(var5);
         var2 += var5.length;
      }
   }
}
