/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.api.inventory;

import com.sheldera.practicebot.api.inventory.PracticeBotInventoryUpdateRequest;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.inventory.ItemStack;

public final class PracticeBotInventoryUpdateRequest$Builder {
    boolean clearStorage;
    boolean clearArmor;
    final Map<Integer, ItemStack> storageItems = new LinkedHashMap<Integer, ItemStack>();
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

    public PracticeBotInventoryUpdateRequest$Builder storageItem(int n2, ItemStack itemStack) {
        PracticeBotInventoryUpdateRequest.checkStorageSlot(n2);
        this.storageItems.put(n2, PracticeBotInventoryUpdateRequest.cloneOrNull(itemStack));
        return this;
    }

    public PracticeBotInventoryUpdateRequest$Builder storageContents(List<ItemStack> list) {
        if (list == null || list.size() > 36) {
            throw new IllegalArgumentException("Storage contents must contain at most 36 slots.");
        }
        this.clearStorage();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            this.storageItems.put(i2, PracticeBotInventoryUpdateRequest.cloneOrNull(list.get(i2)));
        }
        return this;
    }

    public PracticeBotInventoryUpdateRequest$Builder helmet(ItemStack itemStack) {
        PracticeBotInventoryUpdateRequest.checkArmorItem(itemStack, "HELMET");
        this.helmetSet = true;
        this.helmet = PracticeBotInventoryUpdateRequest.cloneOrNull(itemStack);
        return this;
    }

    public PracticeBotInventoryUpdateRequest$Builder chestplate(ItemStack itemStack) {
        PracticeBotInventoryUpdateRequest.checkArmorItem(itemStack, "CHESTPLATE");
        this.chestplateSet = true;
        this.chestplate = PracticeBotInventoryUpdateRequest.cloneOrNull(itemStack);
        return this;
    }

    public PracticeBotInventoryUpdateRequest$Builder leggings(ItemStack itemStack) {
        PracticeBotInventoryUpdateRequest.checkArmorItem(itemStack, "LEGGINGS");
        this.leggingsSet = true;
        this.leggings = PracticeBotInventoryUpdateRequest.cloneOrNull(itemStack);
        return this;
    }

    public PracticeBotInventoryUpdateRequest$Builder boots(ItemStack itemStack) {
        PracticeBotInventoryUpdateRequest.checkArmorItem(itemStack, "BOOTS");
        this.bootsSet = true;
        this.boots = PracticeBotInventoryUpdateRequest.cloneOrNull(itemStack);
        return this;
    }

    public PracticeBotInventoryUpdateRequest$Builder offHand(ItemStack itemStack) {
        this.offHandSet = true;
        this.offHand = PracticeBotInventoryUpdateRequest.cloneOrNull(itemStack);
        return this;
    }

    public PracticeBotInventoryUpdateRequest$Builder heldHotbarSlot(int n2) {
        if (n2 < 0 || n2 > 8) {
            throw new IllegalArgumentException("Held hotbar slot must be between 0 and 8.");
        }
        this.heldHotbarSlot = n2;
        return this;
    }

    public PracticeBotInventoryUpdateRequest build() {
        PracticeBotInventoryUpdateRequest practiceBotInventoryUpdateRequest = new PracticeBotInventoryUpdateRequest(this);
        if (!practiceBotInventoryUpdateRequest.hasChanges()) {
            throw new IllegalArgumentException("Inventory update request contains no changes.");
        }
        return practiceBotInventoryUpdateRequest;
    }
}

