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
 *  org.bukkit.event.Listener
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.oi;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.qV;
import com.sheldera.practicebot.x.sV;
import com.sheldera.practicebot.x.tc;
import com.sheldera.practicebot.x.ti;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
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
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class qU
implements Listener {
    private final PracticeBotPlugin cLV;
    private final Map<UUID, Integer> cLW = new ConcurrentHashMap<UUID, Integer>();
    private final Map<UUID, Integer> cLX = new ConcurrentHashMap<UUID, Integer>();
    private static final long cLY = 250L;
    private final Map<UUID, Long> cLZ = new ConcurrentHashMap<UUID, Long>();

    public qU(PracticeBotPlugin practiceBotPlugin) {
        this.cLV = practiceBotPlugin;
    }

    public boolean c(UUID uUID, int n2) {
        Integer n3 = this.cLW.get(uUID);
        if (n3 != null && n3 == n2) {
            return true;
        }
        Integer n4 = this.cLX.get(uUID);
        return n4 != null && n4 == n2;
    }

    public boolean aj(UUID uUID) {
        return this.cLW.containsKey(uUID) || this.cLX.containsKey(uUID);
    }

    public boolean cy(int n2) {
        return this.cLW.containsValue(n2) || this.cLX.containsValue(n2);
    }

    public int ak(UUID uUID) {
        return this.cLW.getOrDefault(uUID, -1);
    }

    public void b(UUID uUID, int n2) {
        this.cLX.put(uUID, n2);
    }

    public void af(UUID uUID) {
        this.cLX.remove(uUID);
    }

    public void a(Player player, ud ud2, nM nM2) {
        sV sV2 = this.cLV.Bt().LU();
        int n2 = 45;
        String string = "\u00a7d\u00a7lCrystal PvP Settings";
        if (sV2 != null) {
            n2 = sV2.getSize();
            string = sV2.getTitle();
        }
        Inventory inventory = Bukkit.createInventory((InventoryHolder)new qV(ud2.mY()), (int)n2, (String)string);
        if (sV2 == null || sV2.LI()) {
            ItemStack itemStack = sV2 != null ? sV2.LD() : this.a(Material.GRAY_STAINED_GLASS_PANE, " ", Collections.emptyList());
            for (int i2 = 0; i2 < n2; ++i2) {
                inventory.setItem(i2, itemStack);
            }
        }
        this.a(inventory, nM2, sV2);
        this.cLW.put(player.getUniqueId(), ud2.mY());
        ti.f(inventory);
        this.cLV.BH().b(player, inventory, true);
    }

    private void a(Inventory inventory, nM nM2, sV sV2) {
        qQ qQ2 = nM2.wQ();
        if (sV2 != null) {
            for (tc tc2 : sV2.LJ().values()) {
                Map<String, String> map = this.a(nM2, qQ2, tc2.getKey());
                ItemStack itemStack = sV2.a(tc2, this.a(tc2.getKey(), qQ2, nM2), map);
                inventory.setItem(tc2.Mp(), itemStack);
            }
        } else {
            this.a(inventory, nM2, qQ2);
        }
    }

    private String a(String string, qQ qQ2, nM nM2) {
        return switch (string) {
            case "enabled" -> qU.C(nM2.wP());
            case "pearls" -> qU.C(qQ2.Hx());
            case "mace" -> qU.C(qQ2.Hy());
            case "gapples" -> qU.C(qQ2.Hz());
            case "shield_breaker" -> qU.C(nM2.wy());
            case "strafe" -> qU.C(qQ2.HC());
            case "obsidian" -> qU.C(qQ2.HA());
            case "anchoring" -> qU.C(qQ2.HD());
            case "skill_level" -> "level_" + qQ2.Ht().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "_");
            default -> null;
        };
    }

    private static String C(boolean bl2) {
        return bl2 ? "enabled" : "disabled";
    }

    private Map<String, String> a(nM nM2, qQ qQ2, String string) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("{status}", this.N(nM2.wP()));
        hashMap.put("{state}", this.b(string, qQ2, nM2));
        String string2 = qQ2.Ht();
        hashMap.put("{skill_level}", this.dS(string2));
        hashMap.put("{skill_color}", this.dR(string2));
        hashMap.put("{easy_marker}", string2.equals("EASY") ? "\u00a7a\u25ba " : "\u00a78  ");
        hashMap.put("{medium_marker}", string2.equals("MEDIUM") ? "\u00a7e\u25ba " : "\u00a78  ");
        hashMap.put("{hard_marker}", string2.equals("HARD") ? "\u00a76\u25ba " : "\u00a78  ");
        hashMap.put("{pro_marker}", string2.equals("PRO") ? "\u00a7c\u25ba " : "\u00a78  ");
        hashMap.put("{place_delay}", this.ae(qQ2.HJ(), qQ2.HK()));
        hashMap.put("{break_delay}", this.ae(qQ2.HM(), qQ2.HN()));
        hashMap.put("{realism_profile}", this.b(qQ2));
        hashMap.put("{fov_degrees}", String.format(Locale.US, "%.1f", qQ2.HH()));
        hashMap.put("{value}", this.a(string, qQ2));
        hashMap.put("{bar}", this.b(string, qQ2));
        return hashMap;
    }

    private String ae(long l2, long l3) {
        long l4;
        long l5 = Math.max(1L, Math.min(l2, l3));
        return l5 == (l4 = Math.max(1L, Math.max(l2, l3))) ? String.valueOf(l5) : l5 + "-" + l4;
    }

    private String b(qQ qQ2) {
        if (qQ2 == null) {
            return nY.z("default", "Default");
        }
        if (!qQ2.HV()) {
            return nY.z("clean-no-misses", "Clean / no misses");
        }
        return qQ2.HO() + "% hesitate, " + qQ2.HR() + "% miss, " + qQ2.HU() + "% pearl restraint";
    }

    private String dR(String string) {
        if (string == null) {
            return "\u00a77";
        }
        return switch (string.toUpperCase()) {
            case "EASY" -> "\u00a7a";
            case "MEDIUM" -> "\u00a7e";
            case "HARD" -> "\u00a76";
            case "PRO" -> "\u00a7c";
            default -> "\u00a7d";
        };
    }

    private String b(String string, qQ qQ2, nM nM2) {
        return switch (string) {
            case "enabled" -> this.n(nM2.wP());
            case "pearls" -> this.n(qQ2.Hx());
            case "mace" -> this.n(qQ2.Hy());
            case "gapples" -> this.n(qQ2.Hz());
            case "shield_breaker" -> this.n(nM2.wy());
            case "strafe" -> this.n(qQ2.HC());
            case "obsidian" -> this.n(qQ2.HA());
            case "anchoring" -> this.n(qQ2.HD());
            default -> "";
        };
    }

    private String n(boolean bl2) {
        return bl2 ? nY.z("on", "&aON") : nY.z("off", "&cOFF");
    }

    private String N(boolean bl2) {
        return bl2 ? nY.z("enabled", "&a&lENABLED") : nY.z("disabled", "&c&lDISABLED");
    }

    private String dS(String string) {
        if (string == null) {
            return "";
        }
        return switch (string.toUpperCase(Locale.ROOT)) {
            case "EASY" -> nY.z("skill.easy", "EASY");
            case "MEDIUM" -> nY.z("skill.medium", "MEDIUM");
            case "HARD" -> nY.z("skill.hard", "HARD");
            case "PRO" -> nY.z("skill.pro", "PRO");
            default -> string;
        };
    }

    private String a(String string, qQ qQ2) {
        return switch (string) {
            case "aggression" -> String.format("%.1f", qQ2.Hv());
            case "pearl_cooldown" -> String.format("%.1f", (double)qQ2.HG() / 1000.0);
            case "heal_threshold" -> String.valueOf((int)(qQ2.HE() * 100.0));
            default -> "";
        };
    }

    private String b(String string, qQ qQ2) {
        String string2;
        double d2;
        double d3;
        double d4;
        switch (string) {
            case "aggression": {
                d4 = qQ2.Hv();
                d3 = 0.5;
                d2 = 2.0;
                string2 = "\u00a76";
                break;
            }
            case "heal_threshold": {
                d4 = qQ2.HE();
                d3 = 0.2;
                d2 = 0.8;
                string2 = "\u00a7c";
                break;
            }
            default: {
                return "";
            }
        }
        return this.b(d4, d3, d2, string2);
    }

    private String b(double d2, double d3, double d4, String string) {
        int n2 = 20;
        double d5 = (d2 - d3) / (d4 - d3);
        int n3 = (int)Math.round(d5 * (double)n2);
        n3 = Math.max(0, Math.min(n2, n3));
        StringBuilder stringBuilder = new StringBuilder("\u00a78[");
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 < n3) {
                stringBuilder.append(string).append("|");
                continue;
            }
            stringBuilder.append("\u00a77|");
        }
        stringBuilder.append("\u00a78]");
        return stringBuilder.toString();
    }

    private ItemStack a(tc tc2, Map<String, String> map, Material material) {
        ItemStack itemStack = new ItemStack(material, tc2.Ms());
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            String string2 = tc2.jx();
            ArrayList<String> arrayList = new ArrayList<String>(tc2.Mr());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                string2 = string2.replace(entry.getKey(), entry.getValue());
                arrayList.replaceAll(string -> string.replace((CharSequence)entry.getKey(), (CharSequence)entry.getValue()));
            }
            itemMeta.setDisplayName(string2);
            itemMeta.setLore(arrayList);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS});
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private void a(Inventory inventory, nM nM2, qQ qQ2) {
        inventory.setItem(4, this.a(Material.END_CRYSTAL, "\u00a7d\u00a7lCrystal PvP Settings", Arrays.asList("\u00a77Configure Crystal PvP combat")));
        inventory.setItem(10, this.a(nM2.wP() ? Material.LIME_DYE : Material.RED_DYE, "\u00a7eCrystal PvP: " + (nM2.wP() ? "\u00a7a\u00a7lON" : "\u00a7c\u00a7lOFF"), Arrays.asList("\u00a7eClick to toggle")));
        inventory.setItem(16, this.a(qQ2.HD() ? Material.RESPAWN_ANCHOR : Material.RED_DYE, "\u00a75Anchoring Mode: " + (qQ2.HD() ? "\u00a7aON" : "\u00a7cOFF"), Arrays.asList("\u00a77Use glowstone and respawn anchors", "\u00a77when they beat crystals.")));
        inventory.setItem(34, this.a(Material.STRUCTURE_VOID, "\u00a7c\u00a7lReset Settings", Arrays.asList("\u00a77Reset all settings to", "\u00a77default values")));
        inventory.setItem(40, this.a(Material.BARRIER, "\u00a7c\u00a7lClose", Arrays.asList("\u00a77Close this menu")));
    }

    private ItemStack a(Material material, String string, List<String> list) {
        ItemStack itemStack = new ItemStack(material);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName(string);
            itemMeta.setLore(list);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS});
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent inventoryClickEvent) {
        tc tc2;
        Object object = inventoryClickEvent.getWhoClicked();
        if (!(object instanceof Player)) {
            return;
        }
        Player player = (Player)object;
        InventoryHolder inventoryHolder = inventoryClickEvent.getInventory().getHolder();
        if (!(inventoryHolder instanceof qV)) {
            return;
        }
        object = (qV)inventoryHolder;
        if (this.cLV.BH().b(player, inventoryClickEvent.getInventory())) {
            inventoryClickEvent.setCancelled(true);
            return;
        }
        inventoryClickEvent.setCancelled(true);
        long l2 = System.currentTimeMillis();
        Long l3 = this.cLZ.get(player.getUniqueId());
        if (l3 != null && l2 - l3 < 250L) {
            return;
        }
        this.cLZ.put(player.getUniqueId(), l2);
        int n2 = inventoryClickEvent.getRawSlot();
        if (n2 < 0 || n2 >= inventoryClickEvent.getInventory().getSize()) {
            return;
        }
        ud ud2 = uk.Oa().getById(((qV)object).Fq());
        if (ud2 == null || !ud2.o(nM.class)) {
            player.closeInventory();
            return;
        }
        nM nM2 = ud2.ah(nM.class);
        if (nM2 == null) {
            player.closeInventory();
            return;
        }
        qQ qQ2 = nM2.wQ();
        sV sV2 = this.cLV.Bt().LU();
        String string = null;
        if (n2 == 38) {
            string = "open_bot_inventory";
        } else if (n2 == 42) {
            string = "despawn_bot";
        } else if (sV2 == null && n2 == 16) {
            string = "toggle_anchoring";
        } else if (sV2 == null && n2 == 34) {
            string = "reset_settings";
        } else if (sV2 == null && n2 == 10) {
            string = "toggle_enabled";
        } else if (sV2 != null && (tc2 = sV2.cZ(n2)) != null) {
            string = tc2.Mu();
        }
        if (string == null || string.equals("none")) {
            return;
        }
        boolean bl2 = this.a(string, player, ud2, nM2, qQ2, inventoryClickEvent);
        if (bl2) {
            this.a(inventoryClickEvent.getInventory(), nM2, sV2);
            ti.f(inventoryClickEvent.getInventory());
            player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 0.5f, 1.2f);
        }
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent inventoryCloseEvent) {
        HumanEntity humanEntity = inventoryCloseEvent.getPlayer();
        if (!(humanEntity instanceof Player)) {
            return;
        }
        Player player = (Player)humanEntity;
        if (inventoryCloseEvent.getInventory().getHolder() instanceof qV) {
            this.cLW.remove(player.getUniqueId());
            this.cLZ.remove(player.getUniqueId());
        }
        this.cLX.remove(player.getUniqueId());
    }

    private boolean a(String string, Player player, ud ud2, nM nM2, qQ qQ2, InventoryClickEvent inventoryClickEvent) {
        switch (string) {
            case "close": {
                player.closeInventory();
                return false;
            }
            case "despawn_bot": {
                player.closeInventory();
                this.cLW.remove(player.getUniqueId());
                this.cLX.remove(player.getUniqueId());
                this.cLV.BE().a(ud2, oi.MANUAL);
                player.sendMessage(this.cLV.BE().j(nM2));
                player.playSound(player.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 0.5f, 1.2f);
                return false;
            }
            case "open_bot_inventory": {
                this.cLV.BH().d(player, ud2, nM2);
                return false;
            }
            case "toggle_enabled": {
                Entity entity;
                boolean bl2 = !nM2.wP();
                nM2.y1(bl2);
                this.cLV.BE().b(ud2, nM2);
                if (ud2.nv() && (entity = ud2.jw()) instanceof Player) {
                    Player player2 = (Player)entity;
                    if (bl2) {
                        this.cLV.Bv().r(player2, nM2);
                    } else {
                        this.cLV.Bv().s(player2, nM2);
                    }
                }
                return true;
            }
            case "cycle_skill": {
                qQ2.Hu();
                return true;
            }
            case "adjust_aggression": {
                double d2 = qQ2.Hv();
                d2 = inventoryClickEvent.isShiftClick() ? 1.0 : (inventoryClickEvent.isRightClick() ? Math.max(0.5, d2 - 0.1) : Math.min(2.0, d2 + 0.1));
                qQ2.ai(d2);
                return true;
            }
            case "toggle_pearls": {
                qQ2.G(!qQ2.Hx());
                return true;
            }
            case "adjust_pearl_cooldown": {
                long l2 = qQ2.HG();
                l2 = inventoryClickEvent.isShiftClick() ? 1800L : (inventoryClickEvent.isRightClick() ? Math.max(1000L, l2 - 250L) : Math.min(3000L, l2 + 250L));
                qQ2.bn(l2);
                return true;
            }
            case "toggle_mace": {
                qQ2.H(!qQ2.Hy());
                return true;
            }
            case "toggle_gapples": {
                qQ2.I(!qQ2.Hz());
                return true;
            }
            case "toggle_shield_breaker": {
                nM2.v0(!nM2.wy());
                return true;
            }
            case "adjust_heal_threshold": {
                double d3 = qQ2.HE();
                d3 = inventoryClickEvent.isShiftClick() ? 0.4 : (inventoryClickEvent.isRightClick() ? Math.max(0.2, d3 - 0.1) : Math.min(0.8, d3 + 0.1));
                qQ2.aj(d3);
                return true;
            }
            case "toggle_strafe": {
                qQ2.L(!qQ2.HC());
                return true;
            }
            case "toggle_obsidian": {
                qQ2.J(!qQ2.HA());
                return true;
            }
            case "toggle_anchoring": {
                Entity entity;
                qQ2.M(!qQ2.HD());
                if (ud2.nv() && (entity = ud2.jw()) instanceof Player) {
                    Player player3 = (Player)entity;
                    if (nM2.wP()) {
                        this.cLV.Bv().r(player3, nM2);
                    }
                }
                return true;
            }
            case "reset_settings": {
                Entity entity;
                qQ2.HX();
                if (ud2.nv() && (entity = ud2.jw()) instanceof Player) {
                    Player player4 = (Player)entity;
                    if (nM2.wP()) {
                        this.cLV.Bv().r(player4, nM2);
                    }
                }
                player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.8f, 0.5f);
                return true;
            }
        }
        return false;
    }
}

