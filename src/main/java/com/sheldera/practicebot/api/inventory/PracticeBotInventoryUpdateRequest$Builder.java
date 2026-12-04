package com.sheldera.practicebot.api.inventory;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.inventory.ItemStack;

public final class PracticeBotInventoryUpdateRequest$Builder {
   boolean clearStorage;
   boolean clearArmor;
   final Map<Integer, ItemStack> storageItems = new LinkedHashMap<>();
   boolean helmetSet;
   ItemStack helmet;
   boolean chestplateSet;
   ItemStack chestplate;
   boolean leggingsSet;
   ItemStack leggings;
   boolean bootsSet;
   ItemStack boots;
   boolean offHandSet;
   ItemStack offHand;
   Integer heldHotbarSlot;

   public PracticeBotInventoryUpdateRequest$Builder clearStorage() {
      this.clearStorage = true;
      this.storageItems.clear();
      return this;
   }

   public PracticeBotInventoryUpdateRequest$Builder clearArmor() {
      this.clearArmor = true;
      return this;
   }

   public PracticeBotInventoryUpdateRequest$Builder clearAll() {
      this.clearStorage();
      this.clearArmor();
      return this.offHand(null);
   }

   public PracticeBotInventoryUpdateRequest$Builder storageItem(int var1, ItemStack var2) {
      PracticeBotInventoryUpdateRequest.checkStorageSlot(var1);
      this.storageItems.put(var1, PracticeBotInventoryUpdateRequest.cloneOrNull(var2));
      return this;
   }

   public PracticeBotInventoryUpdateRequest$Builder storageContents(List<ItemStack> var1) {
      if (var1 != null && var1.size() <= 36) {
         this.clearStorage();

         for (int var2 = 0; var2 < var1.size(); var2++) {
            this.storageItems.put(var2, PracticeBotInventoryUpdateRequest.cloneOrNull((ItemStack)var1.get(var2)));
         }

         return this;
      } else {
         throw new IllegalArgumentException("Storage contents must contain at most 36 slots.");
      }
   }

   public PracticeBotInventoryUpdateRequest$Builder helmet(ItemStack var1) {
      PracticeBotInventoryUpdateRequest.checkArmorItem(var1, "HELMET");
      this.helmetSet = true;
      this.helmet = PracticeBotInventoryUpdateRequest.cloneOrNull(var1);
      return this;
   }

   public PracticeBotInventoryUpdateRequest$Builder chestplate(ItemStack var1) {
      PracticeBotInventoryUpdateRequest.checkArmorItem(var1, "CHESTPLATE");
      this.chestplateSet = true;
      this.chestplate = PracticeBotInventoryUpdateRequest.cloneOrNull(var1);
      return this;
   }

   public PracticeBotInventoryUpdateRequest$Builder leggings(ItemStack var1) {
      PracticeBotInventoryUpdateRequest.checkArmorItem(var1, "LEGGINGS");
      this.leggingsSet = true;
      this.leggings = PracticeBotInventoryUpdateRequest.cloneOrNull(var1);
      return this;
   }

   public PracticeBotInventoryUpdateRequest$Builder boots(ItemStack var1) {
      PracticeBotInventoryUpdateRequest.checkArmorItem(var1, "BOOTS");
      this.bootsSet = true;
      this.boots = PracticeBotInventoryUpdateRequest.cloneOrNull(var1);
      return this;
   }

   public PracticeBotInventoryUpdateRequest$Builder offHand(ItemStack var1) {
      this.offHandSet = true;
      this.offHand = PracticeBotInventoryUpdateRequest.cloneOrNull(var1);
      return this;
   }

   public PracticeBotInventoryUpdateRequest$Builder heldHotbarSlot(int var1) {
      if (var1 >= 0 && var1 <= 8) {
         this.heldHotbarSlot = var1;
         return this;
      } else {
         throw new IllegalArgumentException("Held hotbar slot must be between 0 and 8.");
      }
   }

   public PracticeBotInventoryUpdateRequest build() {
      PracticeBotInventoryUpdateRequest var1 = new PracticeBotInventoryUpdateRequest(this);
      if (!var1.hasChanges()) {
         throw new IllegalArgumentException("Inventory update request contains no changes.");
      } else {
         return var1;
      }
   }
}
