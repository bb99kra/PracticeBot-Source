/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.sV;
import com.sheldera.practicebot.x.sW;
import com.sheldera.practicebot.x.sY;
import com.sheldera.practicebot.x.sZ;
import com.sheldera.practicebot.x.ta;
import com.sheldera.practicebot.x.tb;
import com.sheldera.practicebot.x.tc;
import com.sheldera.practicebot.x.ti;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class sX
implements Listener {
    private final PracticeBotPlugin dhZ;
    private final sW dia;
    private final Map<UUID, ta> dib = new ConcurrentHashMap<UUID, ta>();
    private final Map<UUID, ItemStack[]> dic = new ConcurrentHashMap<UUID, ItemStack[]>();

    public sX(PracticeBotPlugin practiceBotPlugin, sW sW2) {
        this.dhZ = practiceBotPlugin;
        this.dia = sW2;
    }

    public void aC(Player player) {
        Object object;
        this.aD(player);
        sV sV2 = this.dia.LT();
        int n2 = 54;
        String string = "\u00a7d\u00a7lGUI Editor";
        if (sV2 != null) {
            n2 = sV2.getSize();
            string = sV2.getTitle();
        }
        Inventory inventory = Bukkit.createInventory((InventoryHolder)new sZ(), (int)n2, (String)string);
        ItemStack itemStack = null;
        if (sV2 != null) {
            if (sV2.LI()) {
                itemStack = sV2.LD();
            }
        } else {
            itemStack = new ItemStack(Material.PURPLE_STAINED_GLASS_PANE);
            object = itemStack.getItemMeta();
            if (object != null) {
                object.setDisplayName(" ");
                itemStack.setItemMeta((ItemMeta)object);
            }
        }
        if (itemStack != null) {
            for (int i2 = 0; i2 < n2; ++i2) {
                inventory.setItem(i2, itemStack);
            }
        }
        if (sV2 != null) {
            for (tc tc2 : sV2.LJ().values()) {
                int n3 = tc2.Mp();
                if (n3 < 0 || n3 >= n2) continue;
                HashMap<String, String> hashMap = new HashMap<String, String>();
                hashMap.put("{gui_name}", this.dia.em(tc2.getKey()));
                hashMap.put("{gui_desc}", "Click to edit");
                ItemStack itemStack2 = sV2.a(tc2, hashMap);
                inventory.setItem(n3, itemStack2);
            }
        } else {
            ItemStack itemStack3;
            object = new String[]{"spawn_selection", "settings_menu", "pvp_settings", "cpvp_settings", "mace_settings", "cart_settings", "uhc_settings", "bot_inventory", "admin_inventory", "template_editor_main", "template_editor_behavior", "template_editor_combat", "template_editor_inventory", "template_editor_cpvp", "template_editor_mace", "template_editor_cart", "template_editor_uhc", "editor_menu"};
            int[] nArray = new int[]{23, 19, 20, 21, 11, 12, 13, 24, 25, 28, 29, 30, 31, 32, 33, 34, 35, 36};
            Material[] materialArray = new Material[]{Material.NETHER_STAR, Material.CRAFTING_TABLE, Material.DIAMOND_SWORD, Material.END_CRYSTAL, Material.MACE, Material.TNT_MINECART, Material.GOLDEN_APPLE, Material.CHEST, Material.ENDER_CHEST, Material.WRITABLE_BOOK, Material.COMPASS, Material.IRON_SWORD, Material.CHEST, Material.END_CRYSTAL, Material.MACE, Material.TNT_MINECART, Material.GOLDEN_APPLE, Material.COMMAND_BLOCK};
            for (int i3 = 0; i3 < ((Object)object).length; ++i3) {
                itemStack3 = this.b(materialArray[i3], "\u00a7e" + this.dia.em((String)object[i3]), Arrays.asList("\u00a77" + this.dia.en((String)object[i3]), "", "\u00a7eClick to edit"));
                this.b(itemStack3, "action", "edit:" + (String)object[i3]);
                inventory.setItem(nArray[i3], itemStack3);
            }
            ItemStack itemStack4 = this.b(Material.LIME_DYE, "\u00a7a\u00a7lReload All GUIs", Arrays.asList("\u00a77Reload all GUI configurations", "", "\u00a7eClick to reload"));
            this.b(itemStack4, "action", "reload");
            inventory.setItem(48, itemStack4);
            itemStack3 = this.b(Material.BARRIER, "\u00a7c\u00a7lClose", Collections.singletonList("\u00a77Close the GUI Editor"));
            this.b(itemStack3, "action", "close");
            inventory.setItem(50, itemStack3);
        }
        object = new ta(player.getUniqueId());
        ((ta)object).a(tb.SELECTING_GUI);
        this.dib.put(player.getUniqueId(), (ta)object);
        ti.f(inventory);
        this.dhZ.BH().b(player, inventory, true);
    }

    public void l(Player player, String string) {
        this.e(player, string, true);
    }

    public void e(Player player, String string, boolean bl2) {
        sV sV2 = this.dia.ej(string);
        if (sV2 == null) {
            return;
        }
        if (bl2) {
            sV2.hs();
        }
        int n2 = sV2.getSize();
        Inventory inventory = Bukkit.createInventory((InventoryHolder)new sY(string), (int)n2, (String)("\u00a7c\u00a7lEDITING: " + this.dia.em(string)));
        for (int i2 = 0; i2 < n2; ++i2) {
            inventory.setItem(i2, this.db(i2));
        }
        for (tc tc2 : sV2.LJ().values()) {
            int n3 = tc2.Mp();
            if (n3 < 0 || n3 >= n2) continue;
            ItemStack itemStack = sV2.a(tc2, this.a(player, string, tc2));
            this.aa(itemStack);
            this.c(itemStack, tc2.getKey(), n3);
            inventory.setItem(n3, itemStack);
        }
        this.m(player, string);
        ta ta2 = this.dib.computeIfAbsent(player.getUniqueId(), uUID -> new ta(player.getUniqueId()));
        ta2.a(tb.EDITING_GUI);
        ta2.er(string);
        ta2.Mn();
        ti.f(inventory);
        this.dhZ.BH().b(player, inventory, bl2);
    }

    private void m(Player player, String string) {
        ItemStack itemStack;
        if (!this.dic.containsKey(player.getUniqueId())) {
            ItemStack[] itemStackArray = new ItemStack[9];
            for (int i2 = 0; i2 < 9; ++i2) {
                itemStack = player.getInventory().getItem(i2);
                itemStackArray[i2] = itemStack != null ? itemStack.clone() : null;
            }
            this.dic.put(player.getUniqueId(), itemStackArray);
        }
        for (int i3 = 0; i3 < 9; ++i3) {
            player.getInventory().setItem(i3, null);
        }
        ItemStack itemStack2 = this.b(Material.ARROW, "\u00a7c\u00a7l\u00ab Back", Arrays.asList("\u00a77Return to GUI selection", "", "\u00a7eClick to go back"));
        this.b(itemStack2, "action", "back");
        player.getInventory().setItem(0, itemStack2);
        ItemStack itemStack3 = this.b(Material.LIME_CONCRETE, "\u00a7a\u00a7lSave Changes", Arrays.asList("\u00a77Save all changes to config", "", "\u00a7eClick to save"));
        this.b(itemStack3, "action", "save:" + string);
        player.getInventory().setItem(4, itemStack3);
        itemStack = this.b(Material.TNT, "\u00a7c\u00a7lReset to Default", Arrays.asList("\u00a77Reset this GUI to defaults", "", "\u00a7eClick to reset"));
        this.b(itemStack, "action", "reset:" + string);
        player.getInventory().setItem(8, itemStack);
        ItemStack itemStack4 = this.b(Material.BARRIER, "\u00a7c\u00a7lCancel Move", Arrays.asList("\u00a77Cancel current move", "", "\u00a7eClick to cancel"));
        this.b(itemStack4, "action", "cancel_move");
        player.getInventory().setItem(2, itemStack4);
        ItemStack itemStack5 = this.b(Material.BOOK, "\u00a7b\u00a7lHelp", Arrays.asList("\u00a7eHow to use:", "\u00a77\u2022 Click an item to select it", "\u00a77\u2022 Click another slot to move/swap", "\u00a77\u2022 Item material/name/lore are config-only", "", "\u00a7eHotbar:", "\u00a77[1] Back  [3] Cancel", "\u00a77[5] Save  [9] Reset"));
        player.getInventory().setItem(6, itemStack5);
    }

    private Map<String, String> a(Player player, String string, tc tc2) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = player != null ? player.getName() : "Player";
        String string3 = tc2 != null ? tc2.getKey() : "item";
        hashMap.put("{player_name}", string2);
        hashMap.put("{player}", string2);
        hashMap.put("{gui}", string != null ? this.dia.em(string) : "GUI");
        hashMap.put("{gui_name}", string != null ? this.dia.em(string) : "GUI");
        hashMap.put("{gui_desc}", string != null ? this.dia.en(string) : "Layout preview");
        hashMap.put("{key}", string3);
        hashMap.put("{slot}", tc2 != null ? String.valueOf(tc2.Mp()) : "0");
        hashMap.put("{material}", tc2 != null ? this.eq(tc2.Mq().name()) : "Item");
        hashMap.put("{amount}", tc2 != null ? String.valueOf(tc2.Ms()) : "1");
        String string4 = "\u00a7aON";
        String string5 = "\u00a7cOFF";
        hashMap.put("{status}", string4);
        hashMap.put("{value}", "\u00a7fCurrent");
        hashMap.put("{state}", string4);
        hashMap.put("{look_status}", string4);
        hashMap.put("{pvp_status}", string4);
        hashMap.put("{follow_status}", string4);
        hashMap.put("{random_status}", string5);
        hashMap.put("{shield_status}", string4);
        hashMap.put("{use_shield_status}", string4);
        hashMap.put("{resistance_status}", string5);
        hashMap.put("{strafe_status}", string4);
        hashMap.put("{wtap_status}", string4);
        hashMap.put("{stap_status}", string5);
        hashMap.put("{crit_status}", string4);
        hashMap.put("{shield_breaker_status}", string4);
        hashMap.put("{retreat_status}", string5);
        hashMap.put("{shield_hand}", "\u00a77Off Hand");
        hashMap.put("{armor_type}", "\u00a75Netherite");
        hashMap.put("{helmet_material}", "\u00a75Netherite");
        hashMap.put("{chestplate_material}", "\u00a75Netherite");
        hashMap.put("{leggings_material}", "\u00a75Netherite");
        hashMap.put("{boots_material}", "\u00a75Netherite");
        hashMap.put("{helmet_enchant}", "\u00a7fProtection");
        hashMap.put("{chestplate_enchant}", "\u00a7fProtection");
        hashMap.put("{leggings_enchant}", "\u00a7fBlast Protection");
        hashMap.put("{boots_enchant}", "\u00a7fProtection");
        hashMap.put("{mainhand_type}", "Netherite Sword");
        hashMap.put("{mainhand_item}", "Netherite Sword");
        hashMap.put("{mainhand_name}", "\u00a7fNetherite Sword");
        hashMap.put("{totem_count}", "64");
        hashMap.put("{offhand_count}", "64");
        hashMap.put("{offhand_type}", "Totem of Undying");
        hashMap.put("{offhand_amount}", "64");
        hashMap.put("{offhand_summary}", "\u00a7e64 \u00a77Totem(s)");
        hashMap.put("{offhand_title}", "\u00a76\u00a7lOff Hand - Totems");
        hashMap.put("{offhand_current}", "\u00a77Totem Count: \u00a7e64");
        hashMap.put("{offhand_status}", "\u00a7aTotem enabled");
        hashMap.put("{offhand_action}", "\u00a7eClick \u00a77to cycle, \u00a7eShift + Left-click \u00a77for shield");
        hashMap.put("{offhand_cycle}", "\u00a772 \u2192 4 \u2192 8 \u2192 16 \u2192 32 \u2192 64 \u2192 99");
        hashMap.put("{restore_kit_name}", "UHC / Cart Inventory");
        hashMap.put("{skill_level}", "PRO");
        hashMap.put("{skill_color}", "\u00a7c");
        hashMap.put("{place_delay}", "3-14ms");
        hashMap.put("{break_delay}", "2-18ms");
        hashMap.put("{realism_profile}", "\u00a77Clean / competitive");
        hashMap.put("{fov_degrees}", "100\u00b0");
        hashMap.put("{reach}", "3.0");
        hashMap.put("{crit_chance}", "50%");
        hashMap.put("{crit_speed}", "Normal");
        hashMap.put("{aggression}", "Balanced");
        hashMap.put("{death_mode}", "Remove");
        hashMap.put("{kill_mode}", "Despawn");
        hashMap.put("{target_binding}", "Required");
        hashMap.put("{bot_type}", "NORMAL");
        hashMap.put("{respawn_delay}", "60s");
        hashMap.put("{warmup}", "0 ticks");
        hashMap.put("{template}", "Template");
        hashMap.put("{name}", "Name");
        hashMap.put("{display_name}", "Display Name");
        hashMap.put("{author}", "Author");
        hashMap.put("{skin}", "Default");
        hashMap.put("{world}", player != null && player.getWorld() != null ? player.getWorld().getName() : "world");
        hashMap.put("{target}", string2);
        hashMap.put("{bot}", "PracticeBot");
        hashMap.put("{count}", "0");
        hashMap.put("{version}", this.dhZ.getDescription().getVersion());
        hashMap.put("{npc_engine_status}", this.dhZ.Br() ? string4 : string5);
        hashMap.put("{citizens_status}", this.dhZ.Br() ? string4 : string5);
        hashMap.put("{easy_marker}", "");
        hashMap.put("{medium_marker}", "");
        hashMap.put("{hard_marker}", "");
        hashMap.put("{pro_marker}", "\u00a7a\u2713");
        hashMap.put("{settings_name}", "Setting");
        hashMap.put("{settings_description}", "Configurable setting");
        hashMap.put("{placeholder}", "Value");
        hashMap.put("{field}", "Field");
        hashMap.put("{color}", "Color");
        hashMap.put("{bar}", "||||||||||");
        hashMap.put("{brackets}", "[]");
        hashMap.put("{last}", "Never");
        hashMap.put("{time}", "0s");
        hashMap.put("{frozen}", string5);
        hashMap.put("{respawns}", "0");
        hashMap.put("{look}", string4);
        hashMap.put("{follow}", string4);
        hashMap.put("{random}", string5);
        hashMap.put("{hold_shield}", string4);
        hashMap.put("{use_shield}", string4);
        hashMap.put("{resistance}", string5);
        hashMap.put("{pvp}", string4);
        hashMap.put("{strafe}", string4);
        hashMap.put("{wtap}", string4);
        hashMap.put("{stap}", string5);
        hashMap.put("{crits}", string4);
        hashMap.put("{shield_breaker}", string4);
        hashMap.put("{retreat}", string5);
        hashMap.put("{normal_name}", "\u00a7a\u00a7lNormal PvP Bot");
        hashMap.put("{normal_status}", "\u00a7aAvailable");
        hashMap.put("{normal_permission}", "\u00a7aAllowed");
        hashMap.put("{normal_click}", "\u00a7eClick to spawn!");
        hashMap.put("{cpvp_name}", "\u00a7d\u00a7lCrystal PvP Bot");
        hashMap.put("{cpvp_status}", "\u00a7aAvailable");
        hashMap.put("{cpvp_permission}", "\u00a7aAllowed");
        hashMap.put("{cpvp_click}", "\u00a7eClick to spawn!");
        hashMap.put("{mace_name}", "\u00a76\u00a7lMace PvP Bot");
        hashMap.put("{mace_status}", "\u00a7aAvailable");
        hashMap.put("{mace_permission}", "\u00a7aAllowed");
        hashMap.put("{mace_click}", "\u00a7eClick to spawn!");
        hashMap.put("{cart_name}", "\u00a7c\u00a7lCart PvP Bot");
        hashMap.put("{cart_status}", "\u00a7aAvailable");
        hashMap.put("{cart_permission}", "\u00a7aAllowed");
        hashMap.put("{cart_click}", "\u00a7eClick to spawn!");
        hashMap.put("{uhc_name}", "\u00a7b\u00a7lUHC PvP Bot");
        hashMap.put("{uhc_status}", "\u00a7aAvailable");
        hashMap.put("{uhc_permission}", "\u00a7aAllowed");
        hashMap.put("{uhc_click}", "\u00a7eClick to spawn!");
        hashMap.put("{skill}", "Pro");
        hashMap.put("{aggression_color}", "\u00a76");
        hashMap.put("{landing_chance}", "15");
        hashMap.put("{aim_chance}", "94");
        hashMap.put("{stun_chance}", "88");
        hashMap.put("{breach_chance}", "94");
        hashMap.put("{pearl_chance}", "95");
        hashMap.put("{mace_elytra_unbreaking}", "\u00a7cNone");
        hashMap.put("{place_chance}", "98");
        hashMap.put("{ignite_chance}", "97");
        hashMap.put("{pre_cart_frequency}", "55");
        hashMap.put("{pre_rail_frequency}", "62");
        hashMap.put("{insta_frequency}", "82");
        hashMap.put("{crossbow_frequency}", "45");
        hashMap.put("{pearl_cart_frequency}", "30");
        hashMap.put("{block_cart_frequency}", "45");
        hashMap.put("{ledge_cart_frequency}", "35");
        hashMap.put("{chain_cart_frequency}", "40");
        hashMap.put("{defense_chance}", "94");
        hashMap.put("{humanization}", "80");
        hashMap.put("{bow_chance}", "95");
        hashMap.put("{web_trap_frequency}", "85");
        hashMap.put("{web_lava_frequency}", "90");
        hashMap.put("{fullbox_frequency}", "0");
        hashMap.put("{melee_accuracy}", "94");
        hashMap.put("{ranged_frequency}", "60");
        hashMap.put("{uhc_arrows}", "64");
        hashMap.put("{uhc_gapples}", "16");
        hashMap.put("{uhc_webs}", "64");
        hashMap.put("{uhc_lava}", "2");
        hashMap.put("{uhc_water}", "2");
        hashMap.put("{uhc_blocks}", "64");
        return hashMap;
    }

    private void aa(ItemStack itemStack) {
        List list;
        if (itemStack == null || !itemStack.hasItemMeta()) {
            return;
        }
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta == null) {
            return;
        }
        if (itemMeta.hasDisplayName()) {
            itemMeta.setDisplayName(this.ep(itemMeta.getDisplayName()));
        }
        if (itemMeta.hasLore() && (list = itemMeta.getLore()) != null) {
            list.replaceAll(this::ep);
            itemMeta.setLore(list);
        }
        itemStack.setItemMeta(itemMeta);
    }

    private String ep(String string) {
        int n2;
        int n3;
        if (string == null || string.indexOf(123) < 0) {
            return string;
        }
        String string2 = string;
        int n4 = 0;
        while (n4++ < 32 && (n3 = string2.indexOf(123)) >= 0 && (n2 = string2.indexOf(125, n3 + 1)) > n3) {
            String string3 = string2.substring(n3, n2 + 1);
            String string4 = string2.substring(n3 + 1, n2);
            if (string4.isEmpty() || !string4.matches("[A-Za-z0-9_-]+")) break;
            string2 = string2.replace(string3, "\u00a7f" + this.eq(string4));
        }
        return string2;
    }

    private String eq(String string) {
        if (string == null || string.isBlank()) {
            return "Value";
        }
        String[] stringArray = string.toLowerCase(Locale.ROOT).replace('-', '_').split("_");
        StringBuilder stringBuilder = new StringBuilder();
        for (String string2 : stringArray) {
            if (string2.isEmpty()) continue;
            if (!stringBuilder.isEmpty()) {
                stringBuilder.append(' ');
            }
            stringBuilder.append(Character.toUpperCase(string2.charAt(0))).append(string2.substring(1));
        }
        return stringBuilder.isEmpty() ? "Value" : stringBuilder.toString();
    }

    private void aD(Player player) {
        ItemStack[] itemStackArray = this.dic.remove(player.getUniqueId());
        if (itemStackArray != null) {
            for (int i2 = 0; i2 < 9; ++i2) {
                player.getInventory().setItem(i2, itemStackArray[i2]);
            }
        }
    }

    @EventHandler(priority=EventPriority.HIGHEST)
    public void onInventoryClick(InventoryClickEvent inventoryClickEvent) {
        HumanEntity humanEntity = inventoryClickEvent.getWhoClicked();
        if (!(humanEntity instanceof Player)) {
            return;
        }
        Player player = (Player)humanEntity;
        humanEntity = inventoryClickEvent.getInventory();
        InventoryHolder inventoryHolder = humanEntity.getHolder();
        if (this.dhZ.BH().b(player, (Inventory)humanEntity)) {
            inventoryClickEvent.setCancelled(true);
            return;
        }
        if (inventoryHolder instanceof sZ) {
            inventoryClickEvent.setCancelled(true);
            this.a(player, inventoryClickEvent);
            return;
        }
        if (inventoryHolder instanceof sY) {
            sY sY2 = (sY)inventoryHolder;
            inventoryClickEvent.setCancelled(true);
            this.a(player, inventoryClickEvent, sY2, (Inventory)humanEntity);
            return;
        }
    }

    private void a(Player player, InventoryClickEvent inventoryClickEvent) {
        tc tc2;
        Object object;
        ItemStack itemStack = inventoryClickEvent.getCurrentItem();
        if (itemStack == null || itemStack.getType() == Material.AIR) {
            return;
        }
        String string = this.d(itemStack, "action");
        if (string == null && (object = this.dia.LT()) != null && (tc2 = ((sV)object).cZ(inventoryClickEvent.getRawSlot())) != null) {
            string = tc2.Mu();
        }
        if (string == null) {
            return;
        }
        if (string.startsWith("edit:")) {
            object = string.substring(5);
            this.e(player, (String)object, true);
        } else if (string.equals("reload")) {
            this.dia.LN();
            this.aC(player);
        } else if (string.equals("close")) {
            player.closeInventory();
            this.aD(player);
            this.dib.remove(player.getUniqueId());
        }
    }

    private void a(Player player, InventoryClickEvent inventoryClickEvent, sY sY2, Inventory inventory) {
        boolean bl2;
        int n2;
        int n3 = inventoryClickEvent.getRawSlot();
        String string = sY2.LF();
        sV sV2 = this.dia.ej(string);
        if (sV2 == null) {
            return;
        }
        ta ta2 = this.dib.get(player.getUniqueId());
        if (ta2 == null) {
            ta2 = new ta(player.getUniqueId());
            this.dib.put(player.getUniqueId(), ta2);
        }
        if (n3 >= (n2 = inventory.getSize())) {
            String string2;
            ItemStack itemStack = inventoryClickEvent.getCurrentItem();
            if (itemStack != null && (string2 = this.d(itemStack, "action")) != null) {
                this.a(player, string2, string, ta2);
            }
            return;
        }
        int n4 = n3;
        if (n4 < 0 || n4 >= n2) {
            return;
        }
        tc tc2 = sV2.cZ(n4);
        boolean bl3 = bl2 = tc2 != null;
        if (ta2.Mj() == tb.MOVING_ITEM) {
            String string3 = ta2.Ml();
            int n5 = ta2.Mm();
            if (string3 == null || n5 < 0) {
                ta2.Mn();
                ta2.a(tb.EDITING_GUI);
                return;
            }
            tc tc3 = sV2.ee(string3);
            if (tc3 == null) {
                ta2.Mn();
                ta2.a(tb.EDITING_GUI);
                return;
            }
            if (n4 == n5) {
                ta2.Mn();
                ta2.a(tb.EDITING_GUI);
                player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 0.5f, 0.8f);
                this.e(player, string, false);
                return;
            }
            if (bl2 && tc2 != null) {
                tc2.dd(n5);
                tc3.dd(n4);
            } else {
                tc3.dd(n4);
            }
            ta2.Mn();
            ta2.a(tb.EDITING_GUI);
            player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 0.5f, 1.8f);
            this.e(player, string, false);
            return;
        }
        if (bl2 && tc2 != null) {
            ta2.a(tb.MOVING_ITEM);
            ta2.es(tc2.getKey());
            ta2.dc(n4);
            player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_HAT, 0.5f, 1.5f);
        }
    }

    private void a(Player player, String string, String string2, ta ta2) {
        if (string.equals("back")) {
            ta2.Mn();
            this.aC(player);
        } else if (string.startsWith("save:")) {
            sV sV2 = this.dia.ej(string2);
            if (sV2 != null) {
                sV2.save();
                player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 0.5f, 1.5f);
            }
        } else if (string.startsWith("reset:")) {
            this.n(player, string2);
        } else if (string.equals("cancel_move") && ta2.Mj() == tb.MOVING_ITEM) {
            ta2.Mn();
            ta2.a(tb.EDITING_GUI);
            player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 0.5f, 0.8f);
            this.e(player, string2, false);
        }
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent inventoryCloseEvent) {
        HumanEntity humanEntity = inventoryCloseEvent.getPlayer();
        if (!(humanEntity instanceof Player)) {
            return;
        }
        Player player = (Player)humanEntity;
        humanEntity = inventoryCloseEvent.getInventory().getHolder();
        if (humanEntity instanceof sZ || humanEntity instanceof sY) {
            this.dhZ.BD().b((Entity)player, () -> {
                InventoryHolder inventoryHolder = player.getOpenInventory().getTopInventory().getHolder();
                if (!(inventoryHolder instanceof sZ) && !(inventoryHolder instanceof sY)) {
                    this.aD(player);
                    this.dib.remove(player.getUniqueId());
                }
            }, 5L);
        }
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent playerQuitEvent) {
        UUID uUID = playerQuitEvent.getPlayer().getUniqueId();
        this.aD(playerQuitEvent.getPlayer());
        this.dib.remove(uUID);
    }

    private void n(Player player, String string) {
        this.dia.el(string);
        player.playSound(player.getLocation(), Sound.ENTITY_ITEM_BREAK, 0.5f, 1.0f);
        this.dhZ.BD().b((Entity)player, () -> this.e(player, string, true), 3L);
    }

    private ItemStack db(int n2) {
        ItemStack itemStack = new ItemStack(Material.LIGHT_GRAY_STAINED_GLASS_PANE);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00a77Slot \u00a78[" + n2 + "]");
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private ItemStack b(Material material, String string, List<String> list) {
        ItemStack itemStack = new ItemStack(material);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName(string);
            itemMeta.setLore(list);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES});
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private void c(ItemStack itemStack, String string, int n2) {
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            ArrayList<String> arrayList = itemMeta.getLore();
            if (arrayList == null) {
                arrayList = new ArrayList<String>();
            }
            arrayList.add("");
            arrayList.add("\u00a78\u00a7m                    ");
            arrayList.add("\u00a77Key: \u00a7f" + string);
            arrayList.add("\u00a77Slot: \u00a7f" + n2);
            arrayList.add("");
            arrayList.add("\u00a7eClick \u00a77to move/swap");
            arrayList.add("\u00a78Item details are edited in config files");
            itemMeta.setLore(arrayList);
            itemStack.setItemMeta(itemMeta);
        }
    }

    private void b(ItemStack itemStack, String string, String string2) {
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            ArrayList<CallSite> arrayList = itemMeta.getLore();
            if (arrayList == null) {
                arrayList = new ArrayList<CallSite>();
            }
            arrayList.add((CallSite)((Object)("\u00a70" + string + ":" + string2)));
            itemMeta.setLore(arrayList);
            itemStack.setItemMeta(itemMeta);
        }
    }

    private String d(ItemStack itemStack, String string) {
        if (itemStack == null) {
            return null;
        }
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta == null || !itemMeta.hasLore()) {
            return null;
        }
        String string2 = "\u00a70" + string + ":";
        for (String string3 : itemMeta.getLore()) {
            if (!string3.startsWith(string2)) continue;
            return string3.substring(string2.length());
        }
        return null;
    }

    public boolean aE(Player player) {
        return this.dib.containsKey(player.getUniqueId());
    }
}

