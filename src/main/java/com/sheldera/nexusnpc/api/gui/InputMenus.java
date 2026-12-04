/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.ChatColor
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.event.Listener
 *  org.bukkit.event.inventory.InventoryClickEvent
 */
package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.gui.InputMenus$1;
import com.sheldera.nexusnpc.api.gui.InputMenus$BooleanSlotHandler;
import com.sheldera.nexusnpc.api.gui.InputMenus$Choice;
import com.sheldera.nexusnpc.api.gui.InputMenus$Choice$Type;
import com.sheldera.nexusnpc.api.gui.InputMenus$ChoiceInputMenu;
import com.sheldera.nexusnpc.api.gui.InputMenus$StringInputMenu;
import com.sheldera.nexusnpc.api.gui.InventoryMenu;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class InputMenus {
    private static final /* synthetic */ String aBq;
    private static final /* synthetic */ String aBr;

    public static InputMenus$BooleanSlotHandler a(Function<Boolean, String> function, boolean bl2) {
        return new InputMenus$BooleanSlotHandler(function, bl2);
    }

    public static InventoryMenuPage a(String string, Supplier<String> supplier, Function<String, Boolean> function) {
        return new InputMenus$StringInputMenu(string, supplier, function);
    }

    public static InventoryMenuPage a(Supplier<String> supplier, Function<String, Boolean> function) {
        return InputMenus.a("", supplier, function);
    }

    public static <T> InventoryMenuPage a(String string, Consumer<InputMenus$Choice<T>> consumer, InputMenus$Choice<T> ... inputMenus$ChoiceArray) {
        return new InputMenus$ChoiceInputMenu(string, InputMenus$Choice$Type.PICKER, list -> consumer.accept(list.size() > 0 ? (InputMenus$Choice)list.get(0) : null), inputMenus$ChoiceArray);
    }

    public static void a(InventoryMenu inventoryMenu, InventoryClickEvent inventoryClickEvent, String string, Consumer<String> consumer) {
        inventoryClickEvent.setCancelled(true);
        HumanEntity humanEntity = inventoryClickEvent.getWhoClicked();
        inventoryMenu.b(humanEntity);
        Messaging.a((CommandSender)humanEntity, string);
        Bukkit.getPluginManager().registerEvents((Listener)new InputMenus$1(humanEntity, consumer, inventoryMenu), NexusCoreAPI.im());
    }

    public static InventoryMenuPage a(String string2, Supplier<String> supplier, Consumer<String> consumer) {
        return new InputMenus$StringInputMenu(string2, supplier, string -> {
            consumer.accept((String)string);
            return true;
        });
    }

    public static InventoryMenuPage a(Supplier<String> supplier, Consumer<String> consumer) {
        return InputMenus.a("", supplier, consumer);
    }

    public static <T> InventoryMenuPage b(String string, Consumer<List<InputMenus$Choice<T>>> consumer, InputMenus$Choice<T> ... inputMenus$ChoiceArray) {
        return new InputMenus$ChoiceInputMenu<T>(string, InputMenus$Choice$Type.TOGGLE, consumer, inputMenus$ChoiceArray);
    }

    public static InputMenus$BooleanSlotHandler a(Consumer<Boolean> consumer, boolean bl3) {
        return new InputMenus$BooleanSlotHandler(bl2 -> {
            consumer.accept((Boolean)bl2);
            return bl2 != false ? ChatColor.GREEN + aBq : ChatColor.RED + aBr;
        }, bl3);
    }

    static {
        aBq = nL.h("2HE=", -1543290463);
        aBr = nL.h("lR4q", -115986140);
    }
}

