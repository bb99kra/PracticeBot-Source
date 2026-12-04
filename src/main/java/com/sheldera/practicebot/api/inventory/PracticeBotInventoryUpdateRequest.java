package com.sheldera.practicebot.api.inventory;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import org.bukkit.inventory.ItemStack;

public final class PracticeBotInventoryUpdateRequest {
   private final boolean clearStorage;
   private final boolean clearArmor;
   private final Map<Integer, ItemStack> storageItems;
   private final boolean helmetSet;
   private final ItemStack helmet;
   private final boolean chestplateSet;
   private final ItemStack chestplate;
   private final boolean leggingsSet;
   private final ItemStack leggings;
   private final boolean bootsSet;
   private final ItemStack boots;
   private final boolean offHandSet;
   private final ItemStack offHand;
   private final Integer heldHotbarSlot;

   PracticeBotInventoryUpdateRequest(PracticeBotInventoryUpdateRequest$Builder var1) {
      this.clearStorage = var1.clearStorage;
      this.clearArmor = var1.clearArmor;
      this.storageItems = immutableClone(var1.storageItems);
      this.helmetSet = var1.helmetSet;
      this.helmet = cloneOrNull(var1.helmet);
      this.chestplateSet = var1.chestplateSet;
      this.chestplate = cloneOrNull(var1.chestplate);
      this.leggingsSet = var1.leggingsSet;
      this.leggings = cloneOrNull(var1.leggings);
      this.bootsSet = var1.bootsSet;
      this.boots = cloneOrNull(var1.boots);
      this.offHandSet = var1.offHandSet;
      this.offHand = cloneOrNull(var1.offHand);
      this.heldHotbarSlot = var1.heldHotbarSlot;
   }

   public static PracticeBotInventoryUpdateRequest$Builder builder() {
      return new PracticeBotInventoryUpdateRequest$Builder();
   }

   public boolean clearStorage() {
      return this.clearStorage;
   }

   public boolean clearArmor() {
      return this.clearArmor;
   }

   public Map<Integer, ItemStack> storageItems() {
      return immutableClone(this.storageItems);
   }

   public boolean helmetSet() {
      return this.helmetSet;
   }

   public ItemStack helmet() {
      return cloneOrNull(this.helmet);
   }

   public boolean chestplateSet() {
      return this.chestplateSet;
   }

   public ItemStack chestplate() {
      return cloneOrNull(this.chestplate);
   }

   public boolean leggingsSet() {
      return this.leggingsSet;
   }

   public ItemStack leggings() {
      return cloneOrNull(this.leggings);
   }

   public boolean bootsSet() {
      return this.bootsSet;
   }

   public ItemStack boots() {
      return cloneOrNull(this.boots);
   }

   public boolean offHandSet() {
      return this.offHandSet;
   }

   public ItemStack offHand() {
      return cloneOrNull(this.offHand);
   }

   public Integer heldHotbarSlot() {
      return this.heldHotbarSlot;
   }

   public boolean hasChanges() {
      return this.clearStorage
         || this.clearArmor
         || !this.storageItems.isEmpty()
         || this.helmetSet
         || this.chestplateSet
         || this.leggingsSet
         || this.bootsSet
         || this.offHandSet
         || this.heldHotbarSlot != null;
   }

   private static Map<Integer, ItemStack> immutableClone(Map<Integer, ItemStack> var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      var0.forEach((var1x, var2) -> var1.put(var1x, cloneOrNull(var2)));
      return Collections.unmodifiableMap(var1);
   }

   static ItemStack cloneOrNull(ItemStack var0) {
      return var0 != null && !var0.getType().isAir() ? var0.clone() : null;
   }

   static void checkStorageSlot(int var0) {
      if (var0 < 0 || var0 >= 36) {
         throw new IllegalArgumentException("Storage slot must be between 0 and 35.");
      }
   }

   static void checkArmorItem(ItemStack var0, String var1) {
      if (var0 != null && !var0.getType().isAir()) {
         String var2 = var0.getType().name();
         if (!isArmorMaterialCompatible(var2, var1)) {
            throw new IllegalArgumentException(var1.toLowerCase() + " slot only accepts its matching armor item.");
         }
      }
   }

   static boolean isArmorMaterialCompatible(String var0, String var1) {
      if (var0 != null && var1 != null) {
         return switch (var1) {
            case "HELMET" -> var0.endsWith("_HELMET");
            case "CHESTPLATE" -> var0.endsWith("_CHESTPLATE") || "ELYTRA".equals(var0);
            case "LEGGINGS" -> var0.endsWith("_LEGGINGS");
            case "BOOTS" -> var0.endsWith("_BOOTS");
            default -> false;
         };
      } else {
         return false;
      }
   }
}
