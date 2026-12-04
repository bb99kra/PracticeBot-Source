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
import com.sheldera.practicebot.x.tc;
import com.sheldera.practicebot.x.ti;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import com.sheldera.practicebot.x.vv;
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

public class vu
implements Listener {
    private static final long dCs = 250L;
    private final PracticeBotPlugin dCt;
    private final Map<UUID, Integer> dCu = new ConcurrentHashMap<UUID, Integer>();
    private final Map<UUID, Integer> dCv = new ConcurrentHashMap<UUID, Integer>();
    private final Map<UUID, Long> dCw = new ConcurrentHashMap<UUID, Long>();

    public vu(PracticeBotPlugin practiceBotPlugin) {
        this.dCt = practiceBotPlugin;
    }

    public boolean cy(int n2) {
        return this.dCu.containsValue(n2) || this.dCv.containsValue(n2);
    }

    public void b(UUID uUID, int n2) {
        this.dCv.put(uUID, n2);
    }

    public void af(UUID uUID) {
        this.dCv.remove(uUID);
    }

    public void a(Player player, ud ud2, nM nM2) {
        if (!this.dCt.Bf()) {
            player.sendMessage(this.dCt.Bo());
            return;
        }
        sV sV2 = this.dCt.Bt().LX();
        int n2 = sV2 != null ? sV2.getSize() : 54;
        String string = sV2 != null ? sV2.getTitle() : "\u00a7b\u00a7lUHC Settings";
        Inventory inventory = Bukkit.createInventory((InventoryHolder)new vv(ud2.mY()), (int)n2, (String)string);
        if (sV2 == null || sV2.LI()) {
            ItemStack itemStack = sV2 != null ? sV2.LD() : this.b(Material.GRAY_STAINED_GLASS_PANE, " ", new String[0]);
            for (int i2 = 0; i2 < n2; ++i2) {
                inventory.setItem(i2, itemStack);
            }
        }
        this.a(inventory, nM2, sV2);
        this.dCu.put(player.getUniqueId(), ud2.mY());
        ti.f(inventory);
        this.dCt.BH().b(player, inventory, true);
    }

    private void a(Inventory inventory, nM nM2, sV sV2) {
        if (sV2 != null) {
            HashSet<Integer> hashSet = new HashSet<Integer>();
            for (tc tc2 : sV2.LJ().values()) {
                int n2 = tc2.Mp();
                if (n2 < 0 || n2 >= inventory.getSize() || !hashSet.add(n2) || "fullbox_frequency".equals(tc2.getKey())) continue;
                Map<String, String> map = this.a(nM2, tc2.getKey());
                ItemStack itemStack = sV2.a(tc2, this.a(tc2.getKey(), nM2), map);
                inventory.setItem(n2, itemStack);
            }
            return;
        }
        inventory.setItem(4, this.b(Material.GOLDEN_APPLE, "\u00a7b\u00a7lUHC Settings", "\u00a77Status: " + this.D(nM2.vy()), "\u00a77Skill: \u00a7f" + this.cA(nM2.vz()), "\u00a77Aggression: \u00a7f" + this.cC(nM2.vA())));
        inventory.setItem(10, this.b(nM2.vy() ? Material.LIME_DYE : Material.RED_DYE, "\u00a7eUHC PvP: " + this.D(nM2.vy()), "\u00a7eClick to toggle"));
        inventory.setItem(12, this.b(Material.EXPERIENCE_BOTTLE, "\u00a7bSkill: \u00a7f" + this.cA(nM2.vz()), "\u00a7eClick to cycle"));
        inventory.setItem(14, this.b(Material.IRON_SWORD, "\u00a7cAggression: \u00a7f" + this.cC(nM2.vA()), "\u00a7eClick to cycle"));
        inventory.setItem(16, this.b(Material.ENDER_EYE, "Adaptive Mind Games", nM2.vQ()));
        inventory.setItem(19, this.b(Material.BOW, "Bow", nM2.vD()));
        inventory.setItem(20, this.b(Material.CROSSBOW, "Crossbow", nM2.vE()));
        inventory.setItem(21, this.a(Material.ARROW, "Ranged Frequency", nM2.vP()));
        inventory.setItem(22, this.b(Material.LAVA_BUCKET, "Lava Plays", nM2.vF()));
        inventory.setItem(23, this.b(Material.COBWEB, "Cobweb Traps", nM2.vH()));
        inventory.setItem(24, this.b(Material.WATER_BUCKET, "Water Plays", nM2.vG()));
        inventory.setItem(25, this.b(Material.GOLDEN_APPLE, "Golden Apples", nM2.vI()));
        inventory.setItem(26, this.b(Material.SHIELD, "Shield Defense", nM2.vR()));
        inventory.setItem(28, this.a(Material.COBWEB, "Cobweb Frequency", nM2.vL()));
        inventory.setItem(29, this.a(Material.LAVA_BUCKET, "Lava / Web+Lava Frequency", nM2.vM()));
        inventory.setItem(30, this.a(Material.IRON_SWORD, "Melee Accuracy", nM2.vO()));
        inventory.setItem(31, this.b(Material.DIAMOND_AXE, "Axe Disable", nM2.vJ()));
        inventory.setItem(32, this.b(Material.IRON_AXE, "Shield Stun", nM2.vK()));
        inventory.setItem(33, this.b(Material.ENDER_CHEST, "Infinite Inventory", nM2.vS()));
        inventory.setItem(34, this.b(Material.BLAZE_POWDER, nY.z("uhc.rage", "Rage"), nM2.vT()));
        inventory.setItem(35, this.b(Material.STRUCTURE_VOID, "\u00a7c\u00a7lReset Settings", "\u00a77Reset all UHC settings.", "\u00a7eClick to reset"));
        inventory.setItem(47, this.b(Material.CHEST, "\u00a76Bot Inventory", "\u00a77Open equipment settings."));
        inventory.setItem(49, this.b(Material.BARRIER, "\u00a7cClose", "\u00a77Close this menu."));
        inventory.setItem(51, this.b(Material.REDSTONE_BLOCK, "\u00a7cDespawn Bot", "\u00a77Remove this bot."));
    }

    private Map<String, String> a(nM nM2, String string) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("{status}", this.D(nM2.vy()));
        hashMap.put("{skill}", this.cA(nM2.vz()));
        hashMap.put("{skill_color}", this.cB(nM2.vz()));
        hashMap.put("{aggression}", this.cC(nM2.vA()));
        hashMap.put("{aggression_color}", this.cD(nM2.vA()));
        hashMap.put("{bow_chance}", String.valueOf(nM2.vB()));
        hashMap.put("{web_trap_frequency}", String.valueOf(nM2.vL()));
        hashMap.put("{web_lava_frequency}", String.valueOf(nM2.vM()));
        hashMap.put("{fullbox_frequency}", "0");
        hashMap.put("{melee_accuracy}", String.valueOf(nM2.vO()));
        hashMap.put("{ranged_frequency}", String.valueOf(nM2.vP()));
        hashMap.put("{state}", switch (string) {
            case "enabled" -> this.D(nM2.vy());
            case "bow" -> this.D(nM2.vD());
            case "crossbow" -> this.D(nM2.vE());
            case "lava" -> this.D(nM2.vF());
            case "water" -> this.D(nM2.vG());
            case "webs" -> this.D(nM2.vH());
            case "gapples" -> this.D(nM2.vI());
            case "axe_disable" -> this.D(nM2.vJ());
            case "shield_stun" -> this.D(nM2.vK());
            case "adaptive_mind_games" -> this.D(nM2.vQ());
            case "shield_defense" -> this.D(nM2.vR());
            case "infinite_inventory" -> this.D(nM2.vS());
            case "rage" -> this.D(nM2.vT());
            default -> "";
        });
        return hashMap;
    }

    private String a(String string, nM nM2) {
        return switch (string) {
            case "enabled" -> vu.C(nM2.vy());
            case "bow" -> vu.C(nM2.vD());
            case "crossbow" -> vu.C(nM2.vE());
            case "lava" -> vu.C(nM2.vF());
            case "water" -> vu.C(nM2.vG());
            case "webs" -> vu.C(nM2.vH());
            case "gapples" -> vu.C(nM2.vI());
            case "axe_disable" -> vu.C(nM2.vJ());
            case "shield_stun" -> vu.C(nM2.vK());
            case "adaptive_mind_games" -> vu.C(nM2.vQ());
            case "shield_defense" -> vu.C(nM2.vR());
            case "infinite_inventory" -> vu.C(nM2.vS());
            case "rage" -> vu.C(nM2.vT());
            case "skill" -> "level_" + Math.max(0, nM2.vz());
            case "aggression" -> "level_" + Math.max(0, nM2.vA());
            default -> null;
        };
    }

    private static String C(boolean bl2) {
        return bl2 ? "enabled" : "disabled";
    }

    private ItemStack b(Material material, String string, boolean bl2) {
        return this.b(bl2 ? material : Material.RED_DYE, "\u00a7e" + string + ": " + this.D(bl2), "\u00a7eClick to toggle");
    }

    private ItemStack a(Material material, String string, int n2) {
        return this.b(material, "\u00a7e" + string + ": \u00a7f" + n2 + "%", "\u00a7eLeft-click: +5%", "\u00a7eRight-click: -5%");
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
        if (!(inventoryHolder instanceof vv)) {
            return;
        }
        object = (vv)inventoryHolder;
        if (this.dCt.BH().b(player, inventoryClickEvent.getInventory())) {
            inventoryClickEvent.setCancelled(true);
            return;
        }
        inventoryClickEvent.setCancelled(true);
        if (!this.dCt.Bf()) {
            player.closeInventory();
            player.sendMessage(this.dCt.Bo());
            return;
        }
        long l2 = System.currentTimeMillis();
        Long l3 = this.dCw.get(player.getUniqueId());
        if (l3 != null && l2 - l3 < 250L) {
            return;
        }
        this.dCw.put(player.getUniqueId(), l2);
        int n2 = inventoryClickEvent.getRawSlot();
        if (n2 < 0 || n2 >= inventoryClickEvent.getInventory().getSize()) {
            return;
        }
        ud ud2 = uk.Oa().getById(((vv)object).Fq());
        if (ud2 == null || !ud2.o(nM.class)) {
            player.closeInventory();
            return;
        }
        nM nM2 = ud2.ah(nM.class);
        if (nM2 == null || !nM2.uu()) {
            player.closeInventory();
            return;
        }
        sV sV2 = this.dCt.Bt().LX();
        tc tc3 = tc2 = sV2 == null ? null : sV2.cZ(n2);
        if (!this.dCt.BH().b(player, tc2)) {
            return;
        }
        String string = this.cz(n2);
        if (string == null || string.equals("none")) {
            return;
        }
        boolean bl2 = this.a(string, player, ud2, nM2, inventoryClickEvent);
        if (bl2) {
            this.a(inventoryClickEvent.getInventory(), nM2, this.dCt.Bt().LX());
            ti.f(inventoryClickEvent.getInventory());
            this.dCt.BH().a(player, tc2, this.dCt.Bs().yQ());
        } else if (!(string.equals("open_bot_inventory") || string.equals("close") || tc2 == null || tc2.Mw() == null || tc2.Mw().isBlank())) {
            this.dCt.BH().a(player, tc2, null);
        }
    }

    private String cz(int n2) {
        sV sV2 = this.dCt.Bt().LX();
        if (sV2 != null) {
            tc tc2 = sV2.cZ(n2);
            return tc2 != null ? tc2.Mu() : null;
        }
        return switch (n2) {
            case 10 -> "toggle_enabled";
            case 12 -> "cycle_skill";
            case 14 -> "cycle_aggression";
            case 16 -> "toggle_adaptive_mind_games";
            case 19 -> "toggle_bow";
            case 20 -> "toggle_crossbow";
            case 21 -> "adjust_ranged_frequency";
            case 22 -> "toggle_lava";
            case 23 -> "toggle_webs";
            case 24 -> "toggle_water";
            case 25 -> "toggle_gapples";
            case 26 -> "toggle_shield_defense";
            case 28 -> "adjust_web_trap_frequency";
            case 29 -> "adjust_web_lava_frequency";
            case 30 -> "adjust_melee_accuracy";
            case 31 -> "toggle_axe_disable";
            case 32 -> "toggle_shield_stun";
            case 33 -> "toggle_infinite_inventory";
            case 34 -> "toggle_rage";
            case 35 -> "reset_settings";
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
                this.dCt.BH().d(player, ud2, nM2);
                return false;
            }
            case "despawn_bot": {
                player.closeInventory();
                this.dCu.remove(player.getUniqueId());
                this.dCv.remove(player.getUniqueId());
                this.dCt.BE().a(ud2, oi.MANUAL);
                player.sendMessage(this.dCt.BE().j(nM2));
                player.playSound(player.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 0.45f, 1.2f);
                return false;
            }
            case "toggle_enabled": {
                Entity entity;
                nM2.m0(!nM2.vy());
                nM2.bb(false);
                nM2.bd(false);
                nM2.be(false);
                nM2.bc(false);
                nM2.y1(false);
                nM2.bq(false);
                nM2.d1(false);
                this.dCt.BE().b(ud2, nM2);
                if (ud2.nv() && (entity = ud2.jw()) instanceof Player) {
                    Player player2 = (Player)entity;
                    if (this.dCt.BB() != null) {
                        if (nM2.vy()) {
                            this.dCt.BB().as(player2, nM2);
                        } else {
                            this.dCt.BB().s(ud2, player2, nM2);
                        }
                    }
                }
                this.dCt.BN().aq(ud2);
                return true;
            }
            case "cycle_skill": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bN(this.b(nM2.vB(), inventoryClickEvent));
                } else {
                    nM2.bL(this.a(nM2.vz(), inventoryClickEvent));
                }
                return true;
            }
            case "cycle_aggression": {
                nM2.bM(this.a(nM2.vA(), inventoryClickEvent));
                nM2.cf(Math.min(2, nM2.vA()));
                return true;
            }
            case "toggle_bow": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bN(this.b(nM2.vB(), inventoryClickEvent));
                } else {
                    nM2.m1(!nM2.vD());
                }
                return true;
            }
            case "toggle_crossbow": {
                nM2.n0(!nM2.vE());
                return true;
            }
            case "toggle_lava": {
                nM2.n1(!nM2.vF());
                return true;
            }
            case "toggle_water": {
                nM2.o0(!nM2.vG());
                return true;
            }
            case "toggle_webs": {
                nM2.o1(!nM2.vH());
                return true;
            }
            case "toggle_gapples": {
                nM2.p0(!nM2.vI());
                return true;
            }
            case "toggle_axe_disable": {
                nM2.p1(!nM2.vJ());
                return true;
            }
            case "toggle_shield_stun": {
                nM2.q0(!nM2.vK());
                return true;
            }
            case "adjust_web_trap_frequency": {
                nM2.bO(this.b(nM2.vL(), inventoryClickEvent));
                return true;
            }
            case "adjust_web_lava_frequency": {
                nM2.bP(this.b(nM2.vM(), inventoryClickEvent));
                return true;
            }
            case "adjust_fullbox_frequency": {
                nM2.bQ(0);
                return false;
            }
            case "adjust_melee_accuracy": {
                nM2.bR(this.b(nM2.vO(), inventoryClickEvent));
                return true;
            }
            case "adjust_ranged_frequency": {
                nM2.bS(this.b(nM2.vP(), inventoryClickEvent));
                return true;
            }
            case "toggle_adaptive_mind_games": {
                nM2.q1(!nM2.vQ());
                return true;
            }
            case "toggle_shield_defense": {
                nM2.r0(!nM2.vR());
                return true;
            }
            case "toggle_infinite_inventory": {
                nM2.r1(!nM2.vS());
                return true;
            }
            case "toggle_rage": {
                nM2.s0(!nM2.vT());
                return true;
            }
            case "reset_settings": {
                Entity entity;
                this.dCt.Bs().c(nM2);
                if (ud2.nv() && (entity = ud2.jw()) instanceof Player) {
                    Player player3 = (Player)entity;
                    if (this.dCt.BB() != null) {
                        this.dCt.BB().as(player3, nM2);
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
        if (inventoryCloseEvent.getInventory().getHolder() instanceof vv) {
            this.dCu.remove(player.getUniqueId());
            this.dCw.remove(player.getUniqueId());
        }
        this.dCv.remove(player.getUniqueId());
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

