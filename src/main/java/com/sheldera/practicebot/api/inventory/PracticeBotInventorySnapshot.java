package com.sheldera.practicebot.api.inventory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bukkit.inventory.ItemStack;

public final class PracticeBotInventorySnapshot {
   public static final int STORAGE_SIZE = 36;
   private final List<ItemStack> storageContents;
   private final ItemStack helmet;
   private final ItemStack chestplate;
   private final ItemStack leggings;
   private final ItemStack boots;
   private final ItemStack offHand;
   private final int heldHotbarSlot;
   private final boolean customOverride;

   public PracticeBotInventorySnapshot(
      List<ItemStack> var1, ItemStack var2, ItemStack var3, ItemStack var4, ItemStack var5, ItemStack var6, int var7, boolean var8
   ) {
      if (var1 == null || var1.size() != 36) {
         throw new IllegalArgumentException("Storage contents must contain exactly 36 slots.");
      } else if (var7 >= 0 && var7 <= 8) {
         this.storageContents = immutableClone(var1);
         this.helmet = cloneOrNull(var2);
         this.chestplate = cloneOrNull(var3);
         this.leggings = cloneOrNull(var4);
         this.boots = cloneOrNull(var5);
         this.offHand = cloneOrNull(var6);
         this.heldHotbarSlot = var7;
         this.customOverride = var8;
      } else {
         throw new IllegalArgumentException("Held hotbar slot must be between 0 and 8.");
      }
   }

   public List<ItemStack> storageContents() {
      return immutableClone(this.storageContents);
   }

   public ItemStack storageItem(int var1) {
      checkStorageSlot(var1);
      return cloneOrNull(this.storageContents.get(var1));
   }

   public ItemStack helmet() {
      return cloneOrNull(this.helmet);
   }

   public ItemStack chestplate() {
      return cloneOrNull(this.chestplate);
   }

   public ItemStack leggings() {
      return cloneOrNull(this.leggings);
   }

   public ItemStack boots() {
      return cloneOrNull(this.boots);
   }

   public ItemStack offHand() {
      return cloneOrNull(this.offHand);
   }

   public int heldHotbarSlot() {
      return this.heldHotbarSlot;
   }

   public boolean customOverride() {
      return this.customOverride;
   }

   private static List<ItemStack> immutableClone(List<ItemStack> var0) {
      ArrayList var1 = new ArrayList(var0.size());

      for (ItemStack var3 : var0) {
         var1.add(cloneOrNull(var3));
      }

      return Collections.unmodifiableList(var1);
   }

   private static ItemStack cloneOrNull(ItemStack var0) {
      return var0 != null && !var0.getType().isAir() ? var0.clone() : null;
   }

   private static void checkStorageSlot(int var0) {
      if (var0 < 0 || var0 >= 36) {
         throw new IllegalArgumentException("Storage slot must be between 0 and 35.");
      }
   }
}
