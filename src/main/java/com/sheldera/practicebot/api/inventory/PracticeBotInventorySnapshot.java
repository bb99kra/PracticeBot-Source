/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.ItemStack
 */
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

    public PracticeBotInventorySnapshot(List<ItemStack> list, ItemStack itemStack, ItemStack itemStack2, ItemStack itemStack3, ItemStack itemStack4, ItemStack itemStack5, int n2, boolean bl2) {
        if (list == null || list.size() != 36) {
            throw new IllegalArgumentException("Storage contents must contain exactly 36 slots.");
        }
        if (n2 < 0 || n2 > 8) {
            throw new IllegalArgumentException("Held hotbar slot must be between 0 and 8.");
        }
        this.storageContents = PracticeBotInventorySnapshot.immutableClone(list);
        this.helmet = PracticeBotInventorySnapshot.cloneOrNull(itemStack);
        this.chestplate = PracticeBotInventorySnapshot.cloneOrNull(itemStack2);
        this.leggings = PracticeBotInventorySnapshot.cloneOrNull(itemStack3);
        this.boots = PracticeBotInventorySnapshot.cloneOrNull(itemStack4);
        this.offHand = PracticeBotInventorySnapshot.cloneOrNull(itemStack5);
        this.heldHotbarSlot = n2;
        this.customOverride = bl2;
    }

    public List<ItemStack> storageContents() {
        return PracticeBotInventorySnapshot.immutableClone(this.storageContents);
    }

    public ItemStack storageItem(int n2) {
        PracticeBotInventorySnapshot.checkStorageSlot(n2);
        return PracticeBotInventorySnapshot.cloneOrNull(this.storageContents.get(n2));
    }

    public ItemStack helmet() {
        return PracticeBotInventorySnapshot.cloneOrNull(this.helmet);
    }

    public ItemStack chestplate() {
        return PracticeBotInventorySnapshot.cloneOrNull(this.chestplate);
    }

    public ItemStack leggings() {
        return PracticeBotInventorySnapshot.cloneOrNull(this.leggings);
    }

    public ItemStack boots() {
        return PracticeBotInventorySnapshot.cloneOrNull(this.boots);
    }

    public ItemStack offHand() {
        return PracticeBotInventorySnapshot.cloneOrNull(this.offHand);
    }

    public int heldHotbarSlot() {
        return this.heldHotbarSlot;
    }

    public boolean customOverride() {
        return this.customOverride;
    }

    private static List<ItemStack> immutableClone(List<ItemStack> list) {
        ArrayList<ItemStack> arrayList = new ArrayList<ItemStack>(list.size());
        for (ItemStack itemStack : list) {
            arrayList.add(PracticeBotInventorySnapshot.cloneOrNull(itemStack));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private static ItemStack cloneOrNull(ItemStack itemStack) {
        return itemStack == null || itemStack.getType().isAir() ? null : itemStack.clone();
    }

    private static void checkStorageSlot(int n2) {
        if (n2 < 0 || n2 >= 36) {
            throw new IllegalArgumentException("Storage slot must be between 0 and 35.");
        }
    }
}

