/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.Material
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import java.util.Arrays;
import java.util.Locale;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class InputMenus$Choice<T> {
    private boolean aBA;
    private String description;
    private Material aBB;
    private T value;
    private static final /* synthetic */ String aBC;

    public ItemStack lZ() {
        ItemStack itemStack = new ItemStack(this.ma(), 1);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (this.as().contains(aBC)) {
            String[] stringArray = this.as().split(aBC, 2);
            itemMeta.setDisplayName(stringArray[0]);
            itemMeta.setLore(Arrays.asList(stringArray[1].split(aBC)));
        } else if (this.ag() instanceof Enum) {
            String string = ((Enum)this.ag()).name();
            itemMeta.setDisplayName(string.charAt(0) + string.substring(1).toLowerCase(Locale.ROOT));
            itemMeta.setLore(Arrays.asList(this.as().split(aBC)));
        }
        itemMeta.setDisplayName((this.isActive() ? ChatColor.GREEN : ChatColor.RED) + itemMeta.getDisplayName());
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    public String as() {
        return Messaging.H(this.description);
    }

    public Material ma() {
        return this.aBB;
    }

    public T ag() {
        return this.value;
    }

    public boolean isActive() {
        return this.aBA;
    }

    public void z(boolean bl2) {
        this.aBA = bl2;
    }

    public static <T> InputMenus$Choice<T> a(T t2, Material material, String string, boolean bl2) {
        InputMenus$Choice<T> inputMenus$Choice = new InputMenus$Choice<T>();
        inputMenus$Choice.aBA = bl2;
        inputMenus$Choice.aBB = material;
        inputMenus$Choice.value = t2;
        inputMenus$Choice.description = string;
        return inputMenus$Choice;
    }

    static {
        aBC = nL.h("9g==", 1434542777);
    }
}

