/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.papermc.paper.datacomponent.DataComponentBuilder
 *  io.papermc.paper.datacomponent.DataComponentType
 *  io.papermc.paper.datacomponent.DataComponentTypes
 *  io.papermc.paper.datacomponent.item.TooltipDisplay
 *  org.bukkit.Material
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package com.sheldera.practicebot.x;

import io.papermc.paper.datacomponent.DataComponentBuilder;
import io.papermc.paper.datacomponent.DataComponentType;
import io.papermc.paper.datacomponent.DataComponentTypes;
import io.papermc.paper.datacomponent.item.TooltipDisplay;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public final class ti {
    private static final Set<DataComponentType> djI = Arrays.stream(DataComponentTypes.class.getFields()).filter(field -> Modifier.isStatic(field.getModifiers())).filter(field -> DataComponentType.class.isAssignableFrom(field.getType())).map(ti::d).filter(dataComponentType -> dataComponentType != DataComponentTypes.CUSTOM_NAME).filter(dataComponentType -> dataComponentType != DataComponentTypes.ITEM_NAME).filter(dataComponentType -> dataComponentType != DataComponentTypes.LORE).filter(dataComponentType -> dataComponentType != DataComponentTypes.TOOLTIP_DISPLAY).collect(Collectors.toUnmodifiableSet());

    private ti() {
    }

    public static void b(ItemMeta itemMeta) {
        if (itemMeta != null) {
            itemMeta.addItemFlags(ItemFlag.values());
        }
    }

    public static void ad(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType().isAir()) {
            return;
        }
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            ti.b(itemMeta);
            itemStack.setItemMeta(itemMeta);
        }
        itemStack.setData(DataComponentTypes.TOOLTIP_DISPLAY, (DataComponentBuilder)TooltipDisplay.tooltipDisplay().hideTooltip(false).hiddenComponents(djI));
    }

    public static void c(ItemMeta itemMeta) {
        if (itemMeta != null) {
            ti.b(itemMeta);
            itemMeta.setHideTooltip(true);
        }
    }

    public static ItemStack ae(Material material) {
        ItemStack itemStack = new ItemStack(material);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName(" ");
            ti.c(itemMeta);
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    public static void f(Inventory inventory) {
        if (inventory == null) {
            return;
        }
        for (int i2 = 0; i2 < inventory.getSize(); ++i2) {
            ItemMeta itemMeta;
            ItemStack itemStack = inventory.getItem(i2);
            if (itemStack == null || itemStack.getType().isAir() || (itemMeta = itemStack.getItemMeta()) == null) continue;
            if (ti.a(itemStack, itemMeta)) {
                ti.c(itemMeta);
                itemStack.setItemMeta(itemMeta);
            } else {
                ti.ad(itemStack);
            }
            inventory.setItem(i2, itemStack);
        }
    }

    private static DataComponentType d(Field field) {
        try {
            return (DataComponentType)field.get(null);
        }
        catch (IllegalAccessException illegalAccessException) {
            throw new ExceptionInInitializerError(illegalAccessException);
        }
    }

    private static boolean a(ItemStack itemStack, ItemMeta itemMeta) {
        if (!itemStack.getType().name().endsWith("_STAINED_GLASS_PANE")) {
            return false;
        }
        String string = itemMeta.hasDisplayName() ? itemMeta.getDisplayName() : "";
        boolean bl2 = string == null || string.trim().isEmpty();
        boolean bl3 = !itemMeta.hasLore() || itemMeta.getLore() == null || itemMeta.getLore().isEmpty();
        return bl2 && bl3;
    }
}

