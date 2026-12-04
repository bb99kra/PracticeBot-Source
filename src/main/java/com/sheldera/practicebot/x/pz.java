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
import com.sheldera.practicebot.x.pA;
import com.sheldera.practicebot.x.sV;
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

public class pz
implements Listener {
    private static final long cEz = 250L;
    private final PracticeBotPlugin cEA;
    private final Map<UUID, Integer> cEB = new ConcurrentHashMap<UUID, Integer>();
    private final Map<UUID, Integer> cEC = new ConcurrentHashMap<UUID, Integer>();
    private final Map<UUID, Long> cED = new ConcurrentHashMap<UUID, Long>();

    public pz(PracticeBotPlugin practiceBotPlugin) {
        this.cEA = practiceBotPlugin;
    }

    public boolean cy(int n2) {
        return this.cEB.containsValue(n2) || this.cEC.containsValue(n2);
    }

    public void b(UUID uUID, int n2) {
        this.cEC.put(uUID, n2);
    }

    public void af(UUID uUID) {
        this.cEC.remove(uUID);
    }

    public void a(Player player, ud ud2, nM nM2) {
        if (!this.cEA.Bf()) {
            player.sendMessage(this.cEA.Bo());
            return;
        }
        sV sV2 = this.cEA.Bt().LW();
        int n2 = sV2 != null ? sV2.getSize() : 54;
        String string = sV2 != null ? sV2.getTitle() : "\u00a7c\u00a7lCart PvP Settings";
        Inventory inventory = Bukkit.createInventory((InventoryHolder)new pA(ud2.mY()), (int)n2, (String)string);
        if (sV2 == null || sV2.LI()) {
            ItemStack itemStack = sV2 != null ? sV2.LD() : this.b(Material.GRAY_STAINED_GLASS_PANE, " ", new String[0]);
            for (int i2 = 0; i2 < n2; ++i2) {
                inventory.setItem(i2, itemStack);
            }
        }
        this.a(inventory, nM2, sV2);
        this.cEB.put(player.getUniqueId(), ud2.mY());
        ti.f(inventory);
        this.cEA.BH().b(player, inventory, true);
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
        inventory.setItem(4, this.b(Material.TNT_MINECART, "\u00a7c\u00a7lCart PvP Settings", "\u00a77Status: " + this.D(nM2.uQ()), "\u00a77Skill: \u00a7f" + this.cA(nM2.uR()), "\u00a77Aggression: \u00a7f" + this.cC(nM2.uS())));
        inventory.setItem(10, this.b(nM2.uQ() ? Material.LIME_DYE : Material.RED_DYE, "\u00a7eCart PvP: " + this.D(nM2.uQ()), "\u00a7eClick to toggle"));
        inventory.setItem(12, this.b(Material.EXPERIENCE_BOTTLE, "\u00a7bSkill: \u00a7f" + this.cA(nM2.uR()), "\u00a7eClick to cycle"));
        inventory.setItem(14, this.b(Material.IRON_SWORD, "\u00a7cAggression: \u00a7f" + this.cC(nM2.uS()), "\u00a7eClick to cycle"));
        inventory.setItem(16, this.b(Material.CLOCK, "\u00a7dHumanization: \u00a7f" + nM2.vw() + "%", "\u00a7eLeft/Right: +/- 5%"));
        inventory.setItem(19, this.b(Material.RAIL, "Pre-Cart", nM2.vc()));
        inventory.setItem(20, this.b(Material.BOW, "Pre-Rail", nM2.vd()));
        inventory.setItem(21, this.b(Material.TNT_MINECART, "True Insta-Cart", nM2.ve()));
        inventory.setItem(22, this.b(Material.CROSSBOW, "Crossbow Cart", nM2.vf()));
        inventory.setItem(23, this.b(Material.ENDER_PEARL, "Pearl Cart", nM2.vg()));
        inventory.setItem(24, this.b(Material.OBSIDIAN, "Block Cart", nM2.vh()));
        inventory.setItem(25, this.b(Material.FEATHER, "Ledge Cart", nM2.vi()));
        inventory.setItem(26, this.b(Material.MINECART, "Chain Cart", nM2.vj()));
        inventory.setItem(28, this.b(Material.ENDER_PEARL, "General Pearls", nM2.uX()));
        inventory.setItem(29, this.b(Material.GOLDEN_APPLE, "Golden Apples", nM2.uY()));
        inventory.setItem(30, this.b(Material.NETHERITE_SWORD, "Melee Pressure", nM2.uZ()));
        inventory.setItem(31, this.b(Material.OBSIDIAN, "Obsidian Platforms", nM2.va()));
        inventory.setItem(32, this.b(Material.TARGET, "Defensive Awareness", nM2.vb()));
        inventory.setItem(33, this.b(Material.ENDER_CHEST, "Infinite Inventory", nM2.vt()));
        inventory.setItem(34, this.b(Material.RECOVERY_COMPASS, "Adaptive Mind Games", nM2.vv()));
        inventory.setItem(40, this.b(Material.STRUCTURE_VOID, "\u00a7c\u00a7lReset Settings", "\u00a77Reset all Cart settings.", "\u00a7eClick to reset"));
        inventory.setItem(47, this.b(Material.CHEST, "\u00a76Bot Inventory", "\u00a77Open equipment settings."));
        inventory.setItem(49, this.b(Material.BARRIER, "\u00a7cClose", "\u00a77Close this menu."));
        inventory.setItem(51, this.b(Material.REDSTONE_BLOCK, "\u00a7cDespawn Bot", "\u00a77Remove this bot."));
    }

    private Map<String, String> a(nM nM2, String string) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("{status}", this.D(nM2.uQ()));
        hashMap.put("{skill}", this.cA(nM2.uR()));
        hashMap.put("{skill_color}", this.cB(nM2.uR()));
        hashMap.put("{aggression}", this.cC(nM2.uS()));
        hashMap.put("{aggression_color}", this.cD(nM2.uS()));
        hashMap.put("{place_chance}", String.valueOf(nM2.uT()));
        hashMap.put("{ignite_chance}", String.valueOf(nM2.uU()));
        hashMap.put("{pre_cart_frequency}", String.valueOf(nM2.vk()));
        hashMap.put("{pre_rail_frequency}", String.valueOf(nM2.vl()));
        hashMap.put("{insta_frequency}", String.valueOf(nM2.vm()));
        hashMap.put("{crossbow_frequency}", String.valueOf(nM2.vn()));
        hashMap.put("{pearl_cart_frequency}", String.valueOf(nM2.vo()));
        hashMap.put("{block_cart_frequency}", String.valueOf(nM2.vp()));
        hashMap.put("{ledge_cart_frequency}", String.valueOf(nM2.vq()));
        hashMap.put("{chain_cart_frequency}", String.valueOf(nM2.vr()));
        hashMap.put("{defense_chance}", String.valueOf(nM2.vs()));
        hashMap.put("{humanization}", String.valueOf(nM2.vw()));
        hashMap.put("{state}", switch (string) {
            case "enabled" -> this.D(nM2.uQ());
            case "stacking" -> this.D(nM2.uW());
            case "pearls" -> this.D(nM2.uX());
            case "gapples" -> this.D(nM2.uY());
            case "melee" -> this.D(nM2.uZ());
            case "obsidian" -> this.D(nM2.va());
            case "avoid_carts" -> this.D(nM2.vb());
            case "pre_cart" -> this.D(nM2.vc());
            case "pre_rail" -> this.D(nM2.vd());
            case "insta_cart" -> this.D(nM2.ve());
            case "crossbow" -> this.D(nM2.vf());
            case "pearl_cart" -> this.D(nM2.vg());
            case "block_cart" -> this.D(nM2.vh());
            case "ledge_cart" -> this.D(nM2.vi());
            case "chain_cart" -> this.D(nM2.vj());
            case "defensive_awareness" -> this.D(nM2.vb());
            case "infinite_inventory" -> this.D(nM2.vt());
            case "adaptive_mind_games" -> this.D(nM2.vv());
            default -> "";
        });
        return hashMap;
    }

    private String a(String string, nM nM2) {
        return switch (string) {
            case "enabled" -> pz.C(nM2.uQ());
            case "stacking" -> pz.C(nM2.uW());
            case "pearls" -> pz.C(nM2.uX());
            case "gapples" -> pz.C(nM2.uY());
            case "melee", "melee_pressure" -> pz.C(nM2.uZ());
            case "obsidian", "obsidian_platform" -> pz.C(nM2.va());
            case "avoid_carts", "defensive_awareness" -> pz.C(nM2.vb());
            case "pre_cart" -> pz.C(nM2.vc());
            case "pre_rail" -> pz.C(nM2.vd());
            case "insta_cart" -> pz.C(nM2.ve());
            case "crossbow" -> pz.C(nM2.vf());
            case "pearl_cart" -> pz.C(nM2.vg());
            case "block_cart" -> pz.C(nM2.vh());
            case "ledge_cart" -> pz.C(nM2.vi());
            case "chain_cart" -> pz.C(nM2.vj());
            case "infinite_inventory" -> pz.C(nM2.vt());
            case "adaptive_mind_games" -> pz.C(nM2.vv());
            case "skill" -> "level_" + Math.max(0, nM2.uR());
            case "aggression" -> "level_" + Math.max(0, nM2.uS());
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
        if (!(inventoryHolder instanceof pA)) {
            return;
        }
        object = (pA)inventoryHolder;
        if (this.cEA.BH().b(player, inventoryClickEvent.getInventory())) {
            inventoryClickEvent.setCancelled(true);
            return;
        }
        inventoryClickEvent.setCancelled(true);
        if (!this.cEA.Bf()) {
            player.closeInventory();
            player.sendMessage(this.cEA.Bo());
            return;
        }
        long l2 = System.currentTimeMillis();
        Long l3 = this.cED.get(player.getUniqueId());
        if (l3 != null && l2 - l3 < 250L) {
            return;
        }
        this.cED.put(player.getUniqueId(), l2);
        int n2 = inventoryClickEvent.getRawSlot();
        if (n2 < 0 || n2 >= inventoryClickEvent.getInventory().getSize()) {
            return;
        }
        ud ud2 = uk.Oa().getById(((pA)object).Fq());
        if (ud2 == null || !ud2.o(nM.class)) {
            player.closeInventory();
            return;
        }
        nM nM2 = ud2.ah(nM.class);
        if (nM2 == null || !nM2.ut()) {
            player.closeInventory();
            return;
        }
        sV sV2 = this.cEA.Bt().LW();
        tc tc3 = tc2 = sV2 == null ? null : sV2.cZ(n2);
        if (!this.cEA.BH().b(player, tc2)) {
            return;
        }
        String string = this.cz(n2);
        if (string == null || string.equals("none")) {
            return;
        }
        boolean bl2 = this.a(string, player, ud2, nM2, inventoryClickEvent);
        if (bl2) {
            this.a(inventoryClickEvent.getInventory(), nM2, this.cEA.Bt().LW());
            ti.f(inventoryClickEvent.getInventory());
            this.cEA.BH().a(player, tc2, this.cEA.Bs().yQ());
        } else if (!(string.equals("open_bot_inventory") || string.equals("close") || tc2 == null || tc2.Mw() == null || tc2.Mw().isBlank())) {
            this.cEA.BH().a(player, tc2, null);
        }
    }

    private String cz(int n2) {
        sV sV2 = this.cEA.Bt().LW();
        if (sV2 != null) {
            tc tc2 = sV2.cZ(n2);
            return tc2 != null ? tc2.Mu() : null;
        }
        return switch (n2) {
            case 10 -> "toggle_enabled";
            case 12 -> "cycle_skill";
            case 14 -> "cycle_aggression";
            case 16 -> "adjust_humanization";
            case 19 -> "toggle_pre_cart";
            case 20 -> "toggle_pre_rail";
            case 21 -> "toggle_insta_cart";
            case 22 -> "toggle_crossbow";
            case 23 -> "toggle_pearl_cart";
            case 24 -> "toggle_block_cart";
            case 25 -> "toggle_ledge_cart";
            case 26 -> "toggle_chain_cart";
            case 28 -> "toggle_pearls";
            case 29 -> "toggle_gapples";
            case 30 -> "toggle_melee";
            case 31 -> "toggle_obsidian";
            case 32 -> "toggle_defensive_awareness";
            case 33 -> "toggle_infinite_inventory";
            case 34 -> "toggle_adaptive_mind_games";
            case 40 -> "reset_settings";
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
                this.cEA.BH().d(player, ud2, nM2);
                return false;
            }
            case "despawn_bot": {
                player.closeInventory();
                this.cEB.remove(player.getUniqueId());
                this.cEC.remove(player.getUniqueId());
                this.cEA.BE().a(ud2, oi.MANUAL);
                player.sendMessage(this.cEA.BE().j(nM2));
                player.playSound(player.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 0.45f, 1.2f);
                return false;
            }
            case "toggle_enabled": {
                Entity entity;
                nM2.d1(!nM2.uQ());
                nM2.bb(false);
                nM2.bd(false);
                nM2.be(false);
                nM2.bc(false);
                nM2.y1(false);
                nM2.bq(false);
                nM2.m0(false);
                nM2.bg(false);
                this.cEA.BE().b(ud2, nM2);
                if (ud2.nv() && (entity = ud2.jw()) instanceof Player) {
                    Player player2 = (Player)entity;
                    if (this.cEA.Bz() != null) {
                        this.cEA.Bz().i(player2, nM2);
                        this.cEA.Bz().h(player2, nM2);
                    }
                }
                return true;
            }
            case "cycle_skill": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.aX(this.b(nM2.uT(), inventoryClickEvent));
                } else {
                    nM2.aV(this.a(nM2.uR(), inventoryClickEvent));
                }
                return true;
            }
            case "cycle_aggression": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.aY(this.b(nM2.uU(), inventoryClickEvent));
                } else {
                    nM2.aW(this.a(nM2.uS(), inventoryClickEvent));
                    nM2.cf(Math.min(2, nM2.uS()));
                }
                return true;
            }
            case "toggle_pearls": {
                nM2.e1(!nM2.uX());
                return true;
            }
            case "toggle_gapples": {
                nM2.f0(!nM2.uY());
                return true;
            }
            case "toggle_melee": {
                nM2.f1(!nM2.uZ());
                return true;
            }
            case "toggle_obsidian": {
                nM2.g0(!nM2.va());
                return true;
            }
            case "toggle_avoid_carts": {
                nM2.g1(!nM2.vb());
                return true;
            }
            case "adjust_humanization": {
                nM2.bI(this.b(nM2.vw(), inventoryClickEvent));
                return true;
            }
            case "toggle_pre_cart": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.aZ(this.b(nM2.vk(), inventoryClickEvent));
                } else {
                    nM2.h0(!nM2.vc());
                }
                return true;
            }
            case "toggle_pre_rail": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bA(this.b(nM2.vl(), inventoryClickEvent));
                } else {
                    nM2.h1(!nM2.vd());
                }
                return true;
            }
            case "toggle_insta_cart": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bB(this.b(nM2.vm(), inventoryClickEvent));
                } else {
                    nM2.i0(!nM2.ve());
                }
                return true;
            }
            case "toggle_crossbow": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bC(this.b(nM2.vn(), inventoryClickEvent));
                } else {
                    nM2.i1(!nM2.vf());
                }
                return true;
            }
            case "toggle_pearl_cart": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bD(this.b(nM2.vo(), inventoryClickEvent));
                } else {
                    nM2.j0(!nM2.vg());
                }
                return true;
            }
            case "toggle_block_cart": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bE(this.b(nM2.vp(), inventoryClickEvent));
                } else {
                    nM2.j1(!nM2.vh());
                }
                return true;
            }
            case "toggle_ledge_cart": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bF(this.b(nM2.vq(), inventoryClickEvent));
                } else {
                    nM2.k0(!nM2.vi());
                }
                return true;
            }
            case "toggle_chain_cart": 
            case "toggle_stacking": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bG(this.b(nM2.vr(), inventoryClickEvent));
                } else {
                    nM2.k1(!nM2.vj());
                }
                return true;
            }
            case "toggle_defensive_awareness": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bH(this.b(nM2.vs(), inventoryClickEvent));
                } else {
                    nM2.g1(!nM2.vb());
                }
                return true;
            }
            case "toggle_infinite_inventory": {
                nM2.l0(!nM2.vt());
                return true;
            }
            case "toggle_adaptive_mind_games": {
                nM2.l1(!nM2.vv());
                return true;
            }
            case "reset_settings": {
                Entity entity;
                this.cEA.Bs().b(nM2);
                if (ud2.nv() && (entity = ud2.jw()) instanceof Player) {
                    Player player3 = (Player)entity;
                    if (this.cEA.Bz() != null) {
                        this.cEA.Bz().i(player3, nM2);
                        this.cEA.Bz().h(player3, nM2);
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
        if (inventoryCloseEvent.getInventory().getHolder() instanceof pA) {
            this.cEB.remove(player.getUniqueId());
            this.cED.remove(player.getUniqueId());
        }
        this.cEC.remove(player.getUniqueId());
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

