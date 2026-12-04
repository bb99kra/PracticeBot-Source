/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.api.inventory;

import com.sheldera.practicebot.api.inventory.PracticeBotInventoryUpdateRequest$Builder;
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

    PracticeBotInventoryUpdateRequest(PracticeBotInventoryUpdateRequest$Builder practiceBotInventoryUpdateRequest$Builder) {
        this.clearStorage = practiceBotInventoryUpdateRequest$Builder.clearStorage;
        this.clearArmor = practiceBotInventoryUpdateRequest$Builder.clearArmor;
        this.storageItems = PracticeBotInventoryUpdateRequest.immutableClone(practiceBotInventoryUpdateRequest$Builder.storageItems);
        this.helmetSet = practiceBotInventoryUpdateRequest$Builder.helmetSet;
        this.helmet = PracticeBotInventoryUpdateRequest.cloneOrNull(practiceBotInventoryUpdateRequest$Builder.helmet);
        this.chestplateSet = practiceBotInventoryUpdateRequest$Builder.chestplateSet;
        this.chestplate = PracticeBotInventoryUpdateRequest.cloneOrNull(practiceBotInventoryUpdateRequest$Builder.chestplate);
        this.leggingsSet = practiceBotInventoryUpdateRequest$Builder.leggingsSet;
        this.leggings = PracticeBotInventoryUpdateRequest.cloneOrNull(practiceBotInventoryUpdateRequest$Builder.leggings);
        this.bootsSet = practiceBotInventoryUpdateRequest$Builder.bootsSet;
        this.boots = PracticeBotInventoryUpdateRequest.cloneOrNull(practiceBotInventoryUpdateRequest$Builder.boots);
        this.offHandSet = practiceBotInventoryUpdateRequest$Builder.offHandSet;
        this.offHand = PracticeBotInventoryUpdateRequest.cloneOrNull(practiceBotInventoryUpdateRequest$Builder.offHand);
        this.heldHotbarSlot = practiceBotInventoryUpdateRequest$Builder.heldHotbarSlot;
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
        return PracticeBotInventoryUpdateRequest.immutableClone(this.storageItems);
    }

    public boolean helmetSet() {
        return this.helmetSet;
    }

    public ItemStack helmet() {
        return PracticeBotInventoryUpdateRequest.cloneOrNull(this.helmet);
    }

    public boolean chestplateSet() {
        return this.chestplateSet;
    }

    public ItemStack chestplate() {
        return PracticeBotInventoryUpdateRequest.cloneOrNull(this.chestplate);
    }

    public boolean leggingsSet() {
        return this.leggingsSet;
    }

    public ItemStack leggings() {
        return PracticeBotInventoryUpdateRequest.cloneOrNull(this.leggings);
    }

    public boolean bootsSet() {
        return this.bootsSet;
    }

    public ItemStack boots() {
        return PracticeBotInventoryUpdateRequest.cloneOrNull(this.boots);
    }

    public boolean offHandSet() {
        return this.offHandSet;
    }

    public ItemStack offHand() {
        return PracticeBotInventoryUpdateRequest.cloneOrNull(this.offHand);
    }

    public Integer heldHotbarSlot() {
        return this.heldHotbarSlot;
    }

    public boolean hasChanges() {
        return this.clearStorage || this.clearArmor || !this.storageItems.isEmpty() || this.helmetSet || this.chestplateSet || this.leggingsSet || this.bootsSet || this.offHandSet || this.heldHotbarSlot != null;
    }

    private static Map<Integer, ItemStack> immutableClone(Map<Integer, ItemStack> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        map.forEach((n2, itemStack) -> linkedHashMap.put(n2, PracticeBotInventoryUpdateRequest.cloneOrNull(itemStack)));
        return Collections.unmodifiableMap(linkedHashMap);
    }

    static ItemStack cloneOrNull(ItemStack itemStack) {
        return itemStack == null || itemStack.getType().isAir() ? null : itemStack.clone();
    }

    static void checkStorageSlot(int n2) {
        if (n2 < 0 || n2 >= 36) {
            throw new IllegalArgumentException("Storage slot must be between 0 and 35.");
        }
    }

    static void checkArmorItem(ItemStack itemStack, String string) {
        if (itemStack == null || itemStack.getType().isAir()) {
            return;
        }
        String string2 = itemStack.getType().name();
        if (!PracticeBotInventoryUpdateRequest.isArmorMaterialCompatible(string2, string)) {
            throw new IllegalArgumentException(string.toLowerCase() + " slot only accepts its matching armor item.");
        }
    }

    static boolean isArmorMaterialCompatible(String string, String string2) {
        if (string == null || string2 == null) {
            return false;
        }
        boolean bl2 = switch (string2) {
            case "HELMET" -> string.endsWith("_HELMET");
            case "CHESTPLATE" -> {
                if (string.endsWith("_CHESTPLATE") || "ELYTRA".equals(string)) {
                    yield true;
                }
                yield false;
            }
            case "LEGGINGS" -> string.endsWith("_LEGGINGS");
            case "BOOTS" -> string.endsWith("_BOOTS");
            default -> false;
        };
        return bl2;
    }
}

