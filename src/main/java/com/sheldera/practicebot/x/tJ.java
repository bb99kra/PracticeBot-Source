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
import com.sheldera.practicebot.x.sV;
import com.sheldera.practicebot.x.tK;
import com.sheldera.practicebot.x.tc;
import com.sheldera.practicebot.x.ti;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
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

public class tJ
implements Listener {
    private static final long dlr = 250L;
    private final PracticeBotPlugin dls;
    private final Map<UUID, Integer> dlt = new ConcurrentHashMap<UUID, Integer>();
    private final Map<UUID, Integer> dlu = new ConcurrentHashMap<UUID, Integer>();
    private final Map<UUID, Long> dlv = new ConcurrentHashMap<UUID, Long>();

    public tJ(PracticeBotPlugin practiceBotPlugin) {
        this.dls = practiceBotPlugin;
    }

    public boolean cy(int n2) {
        return this.dlt.containsValue(n2) || this.dlu.containsValue(n2);
    }

    public void b(UUID uUID, int n2) {
        this.dlu.put(uUID, n2);
    }

    public void af(UUID uUID) {
        this.dlu.remove(uUID);
    }

    public void a(Player player, ud ud2, nM nM2) {
        if (!this.dls.Bf()) {
            player.sendMessage(this.dls.Bo());
            return;
        }
        sV sV2 = this.dls.Bt().LV();
        int n2 = sV2 != null ? sV2.getSize() : 54;
        String string = sV2 != null ? sV2.getTitle() : "\u00a76\u00a7lMace PvP Settings";
        Inventory inventory = Bukkit.createInventory((InventoryHolder)new tK(ud2.mY()), (int)n2, (String)string);
        if (sV2 == null || sV2.LI()) {
            ItemStack itemStack = sV2 != null ? sV2.LD() : this.b(Material.GRAY_STAINED_GLASS_PANE, " ", new String[0]);
            for (int i2 = 0; i2 < n2; ++i2) {
                inventory.setItem(i2, itemStack);
            }
        }
        this.a(inventory, nM2, sV2);
        this.dlt.put(player.getUniqueId(), ud2.mY());
        ti.f(inventory);
        this.dls.BH().b(player, inventory, true);
    }

    private void a(Inventory inventory, nM nM2, sV sV2) {
        if (sV2 != null) {
            HashSet<Integer> hashSet = new HashSet<Integer>();
            for (tc tc2 : sV2.LJ().values()) {
                int n2 = tc2.Mp();
                if (n2 < 0 || n2 >= inventory.getSize() || !hashSet.add(n2)) continue;
                Map<String, String> map = this.a(nM2, tc2.getKey());
                ItemStack itemStack = sV2.a(tc2, this.a(tc2.getKey(), nM2), map);
                inventory.setItem(n2, itemStack);
            }
            return;
        }
        inventory.setItem(4, this.b(Material.MACE, "\u00a76\u00a7lMace PvP Settings", "\u00a77Status: " + this.D(nM2.uv()), "\u00a77Skill: \u00a7f" + this.cA(nM2.ux()), "\u00a77Aggression: \u00a7f" + this.cC(nM2.uy())));
        inventory.setItem(10, this.b(nM2.uv() ? Material.LIME_DYE : Material.RED_DYE, "\u00a7eMace PvP: " + this.D(nM2.uv()), "\u00a7eClick to toggle"));
        inventory.setItem(12, this.b(Material.EXPERIENCE_BOTTLE, "\u00a7bSkill: \u00a7f" + this.cA(nM2.ux()), "\u00a7eClick to cycle"));
        inventory.setItem(14, this.b(Material.IRON_SWORD, "\u00a7cAggression: \u00a7f" + this.cC(nM2.uy()), "\u00a7eClick to cycle"));
        inventory.setItem(19, this.b(Material.WIND_CHARGE, "Wind Takeoff", nM2.uE()));
        inventory.setItem(20, this.b(Material.ENDER_PEARL, "Pearl + Wind Reset", nM2.uF()));
        inventory.setItem(21, this.b(Material.ELYTRA, "Elytra", nM2.uG()));
        inventory.setItem(22, this.b(Material.SHIELD, "Shield Defense", nM2.uH()));
        inventory.setItem(23, this.b(Material.MACE, "Wind Burst Chain", nM2.uN()));
        inventory.setItem(24, this.b(Material.MACE, "Ground Breach Swapping", nM2.uM()));
        inventory.setItem(16, this.b(Material.PHANTOM_MEMBRANE, "\u00a7bLanding Chance: \u00a7f" + nM2.uO() + "%", "\u00a77Chance to land for ground combat.", "\u00a7eClick to cycle"));
        inventory.setItem(25, this.b(Material.NETHERITE_AXE, "Axe Disable", nM2.uL()));
        inventory.setItem(28, this.b(Material.GOLDEN_APPLE, "Golden Apples", nM2.uJ()));
        inventory.setItem(30, this.b(Material.SPLASH_POTION, "Potions", nM2.uK()));
        inventory.setItem(32, this.b(Material.FEATHER, "Counter Slam", nM2.uI()));
        inventory.setItem(34, this.b(Material.STRUCTURE_VOID, "\u00a7c\u00a7lReset Settings", "\u00a77Reset all Mace settings.", "\u00a7eClick to reset"));
        inventory.setItem(47, this.b(Material.CHEST, "\u00a76Bot Inventory", "\u00a77Open equipment settings."));
        inventory.setItem(49, this.b(Material.BARRIER, "\u00a7cClose", "\u00a77Close this menu."));
        inventory.setItem(51, this.b(Material.REDSTONE_BLOCK, "\u00a7cDespawn Bot", "\u00a77Remove this bot."));
    }

    private Map<String, String> a(nM nM2, String string) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("{status}", this.D(nM2.uv()));
        hashMap.put("{skill}", this.cA(nM2.ux()));
        hashMap.put("{skill_color}", this.cB(nM2.ux()));
        hashMap.put("{aggression}", this.cC(nM2.uy()));
        hashMap.put("{aggression_color}", this.cD(nM2.uy()));
        hashMap.put("{landing_chance}", String.valueOf(nM2.uO()));
        hashMap.put("{aim_chance}", String.valueOf(nM2.uz()));
        hashMap.put("{stun_chance}", String.valueOf(nM2.uA()));
        hashMap.put("{breach_chance}", String.valueOf(nM2.uB()));
        hashMap.put("{pearl_chance}", String.valueOf(nM2.uC()));
        hashMap.put("{state}", (String)(switch (string) {
            case "enabled" -> this.D(nM2.uv());
            case "ground_pop" -> this.D(nM2.uE());
            case "pearls" -> this.D(nM2.uF());
            case "elytra" -> this.D(nM2.uG());
            case "shield_defense" -> this.D(nM2.uH());
            case "counter_slam" -> this.D(nM2.uI());
            case "gapples" -> this.D(nM2.uJ());
            case "potions" -> this.D(nM2.uK());
            case "axe_disable" -> this.D(nM2.uL());
            case "breach_swap" -> this.D(nM2.uM());
            case "wind_burst_chain" -> this.D(nM2.uN());
            case "landing_chance" -> nM2.uO() + "%";
            default -> "";
        }));
        return hashMap;
    }

    private String a(String string, nM nM2) {
        return switch (string) {
            case "enabled" -> tJ.C(nM2.uv());
            case "ground_pop" -> tJ.C(nM2.uE());
            case "pearls" -> tJ.C(nM2.uF());
            case "elytra" -> tJ.C(nM2.uG());
            case "shield_defense" -> tJ.C(nM2.uH());
            case "counter_slam" -> tJ.C(nM2.uI());
            case "gapples" -> tJ.C(nM2.uJ());
            case "potions" -> tJ.C(nM2.uK());
            case "axe_disable" -> tJ.C(nM2.uL());
            case "breach_swap" -> tJ.C(nM2.uM());
            case "wind_burst_chain" -> tJ.C(nM2.uN());
            case "skill" -> "level_" + Math.max(0, nM2.ux());
            case "aggression" -> "level_" + Math.max(0, nM2.uy());
            default -> null;
        };
    }

    private static String C(boolean bl2) {
        return bl2 ? "enabled" : "disabled";
    }

    private ItemStack b(Material material, String string, boolean bl2) {
        return this.b(bl2 ? material : Material.RED_DYE, "\u00a7e" + string + ": " + this.D(bl2), "\u00a7eClick to toggle");
    }

    private ItemStack b(Material material, String string, String ... stringArray) {
        ItemStack itemStack = new ItemStack(material);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName(string);
            itemMeta.setLore(Arrays.asList(stringArray));
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_UNBREAKABLE});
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
        if (!(inventoryHolder instanceof tK)) {
            return;
        }
        object = (tK)inventoryHolder;
        if (this.dls.BH().b(player, inventoryClickEvent.getInventory())) {
            inventoryClickEvent.setCancelled(true);
            return;
        }
        inventoryClickEvent.setCancelled(true);
        if (!this.dls.Bf()) {
            player.closeInventory();
            player.sendMessage(this.dls.Bo());
            return;
        }
        long l2 = System.currentTimeMillis();
        Long l3 = this.dlv.get(player.getUniqueId());
        if (l3 != null && l2 - l3 < 250L) {
            return;
        }
        this.dlv.put(player.getUniqueId(), l2);
        int n2 = inventoryClickEvent.getRawSlot();
        if (n2 < 0 || n2 >= inventoryClickEvent.getInventory().getSize()) {
            return;
        }
        ud ud2 = uk.Oa().getById(((tK)object).Fq());
        if (ud2 == null || !ud2.o(nM.class)) {
            player.closeInventory();
            return;
        }
        nM nM2 = ud2.ah(nM.class);
        if (nM2 == null || !nM2.us()) {
            player.closeInventory();
            return;
        }
        sV sV2 = this.dls.Bt().LV();
        tc tc3 = tc2 = sV2 == null ? null : sV2.cZ(n2);
        if (!this.dls.BH().b(player, tc2)) {
            return;
        }
        String string = this.cz(n2);
        if (string == null || string.equals("none")) {
            return;
        }
        boolean bl2 = this.a(string, player, ud2, nM2, inventoryClickEvent);
        if (bl2) {
            this.a(inventoryClickEvent.getInventory(), nM2, this.dls.Bt().LV());
            ti.f(inventoryClickEvent.getInventory());
            this.dls.BH().a(player, tc2, this.dls.Bs().yQ());
        } else if (!(string.equals("open_bot_inventory") || string.equals("close") || tc2 == null || tc2.Mw() == null || tc2.Mw().isBlank())) {
            this.dls.BH().a(player, tc2, null);
        }
    }

    private String cz(int n2) {
        sV sV2 = this.dls.Bt().LV();
        if (sV2 != null) {
            tc tc2 = sV2.cZ(n2);
            return tc2 != null ? tc2.Mu() : null;
        }
        return switch (n2) {
            case 10 -> "toggle_enabled";
            case 12 -> "cycle_skill";
            case 14 -> "cycle_aggression";
            case 19 -> "toggle_ground_pop";
            case 20 -> "toggle_pearls";
            case 21 -> "toggle_elytra";
            case 22 -> "toggle_shield_defense";
            case 23 -> "toggle_wind_burst_chain";
            case 24 -> "toggle_breach_swap";
            case 16 -> "cycle_landing_chance";
            case 25 -> "toggle_axe_disable";
            case 28 -> "toggle_gapples";
            case 30 -> "toggle_potions";
            case 32 -> "toggle_counter_slam";
            case 34 -> "reset_settings";
            case 47 -> "open_bot_inventory";
            case 49 -> "close";
            case 51 -> "despawn_bot";
            default -> null;
        };
    }

    private boolean a(String string, Player player, ud ud2, nM nM2, InventoryClickEvent inventoryClickEvent) {
        switch (string) {
            case "close": {
                player.closeInventory();
                return false;
            }
            case "open_bot_inventory": {
                this.dls.BH().d(player, ud2, nM2);
                return false;
            }
            case "despawn_bot": {
                player.closeInventory();
                this.dlt.remove(player.getUniqueId());
                this.dlu.remove(player.getUniqueId());
                this.dls.BE().a(ud2, oi.MANUAL);
                player.sendMessage(this.dls.BE().j(nM2));
                player.playSound(player.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 0.45f, 1.2f);
                return false;
            }
            case "toggle_enabled": {
                Entity entity;
                nM2.bq(!nM2.uv());
                nM2.bb(false);
                nM2.bd(false);
                nM2.be(false);
                nM2.bc(false);
                nM2.y1(false);
                nM2.bg(false);
                this.dls.BE().b(ud2, nM2);
                if (ud2.nv() && (entity = ud2.jw()) instanceof Player) {
                    Player player2 = (Player)entity;
                    if (this.dls.Bx() != null) {
                        this.dls.Bx().v(player2, nM2);
                        this.dls.Bx().u(player2, nM2);
                    }
                }
                return true;
            }
            case "cycle_skill": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.aQ(this.b(nM2.uz(), inventoryClickEvent));
                } else {
                    nM2.aO(this.a(nM2.ux(), inventoryClickEvent));
                }
                return true;
            }
            case "cycle_aggression": {
                nM2.aP(this.a(nM2.uy(), inventoryClickEvent));
                return true;
            }
            case "toggle_ground_pop": {
                nM2.bs(!nM2.uE());
                return true;
            }
            case "toggle_pearls": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.aT(this.b(nM2.uC(), inventoryClickEvent));
                } else {
                    nM2.bt(!nM2.uF());
                }
                return true;
            }
            case "toggle_elytra": {
                nM2.bu(!nM2.uG());
                return true;
            }
            case "toggle_shield_defense": {
                nM2.bv(!nM2.uH());
                return true;
            }
            case "toggle_counter_slam": {
                nM2.bw(!nM2.uI());
                return true;
            }
            case "toggle_gapples": {
                nM2.bx(!nM2.uJ());
                return true;
            }
            case "toggle_potions": {
                nM2.by(!nM2.uK());
                return true;
            }
            case "toggle_axe_disable": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.aR(this.b(nM2.uA(), inventoryClickEvent));
                } else {
                    nM2.bz(!nM2.uL());
                }
                return true;
            }
            case "toggle_breach_swap": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.aS(this.b(nM2.uB(), inventoryClickEvent));
                } else {
                    nM2.c0(!nM2.uM());
                }
                return true;
            }
            case "toggle_wind_burst_chain": {
                nM2.c1(!nM2.uN());
                return true;
            }
            case "cycle_landing_chance": {
                nM2.d0(inventoryClickEvent.isRightClick());
                return true;
            }
            case "reset_settings": {
                Entity entity;
                this.dls.Bs().a(nM2);
                if (ud2.nv() && (entity = ud2.jw()) instanceof Player) {
                    Player player3 = (Player)entity;
                    if (this.dls.Bx() != null) {
                        this.dls.Bx().v(player3, nM2);
                        this.dls.Bx().u(player3, nM2);
                    }
                }
                player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 0.8f, 0.5f);
                return true;
            }
        }
        return false;
    }

    private int a(int n2, InventoryClickEvent inventoryClickEvent) {
        return inventoryClickEvent.isRightClick() ? (n2 + 3) % 4 : (n2 + 1) % 4;
    }

    private int b(int n2, InventoryClickEvent inventoryClickEvent) {
        int n3 = inventoryClickEvent.isRightClick() ? -5 : 5;
        return Math.max(0, Math.min(100, n2 + n3));
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent inventoryCloseEvent) {
        HumanEntity humanEntity = inventoryCloseEvent.getPlayer();
        if (!(humanEntity instanceof Player)) {
            return;
        }
        Player player = (Player)humanEntity;
        if (inventoryCloseEvent.getInventory().getHolder() instanceof tK) {
            this.dlt.remove(player.getUniqueId());
            this.dlv.remove(player.getUniqueId());
        }
        this.dlu.remove(player.getUniqueId());
    }

    private String D(boolean bl2) {
        return bl2 ? nY.z("on", "&aON") : nY.z("off", "&cOFF");
    }

    private String cA(int n2) {
        return switch (n2) {
            case 0 -> nY.z("skill.beginner", "Beginner");
            case 1 -> nY.z("skill.normal", "Normal");
            case 2 -> nY.z("skill.advanced", "Advanced");
            default -> nY.z("combat.pro", "Pro");
        };
    }

    private String cB(int n2) {
        return switch (n2) {
            case 0 -> "\u00a7a";
            case 1 -> "\u00a7e";
            case 2 -> "\u00a76";
            default -> "\u00a7c";
        };
    }

    private String cC(int n2) {
        return switch (n2) {
            case 0 -> nY.z("combat.careful", "Careful");
            case 1 -> nY.z("combat.normal", "Normal");
            case 2 -> nY.z("combat.aggressive", "Aggressive");
            default -> nY.z("combat.relentless", "Relentless");
        };
    }

    private String cD(int n2) {
        return switch (n2) {
            case 0 -> "\u00a7a";
            case 1 -> "\u00a7e";
            case 2 -> "\u00a76";
            default -> "\u00a7c";
        };
    }
}

