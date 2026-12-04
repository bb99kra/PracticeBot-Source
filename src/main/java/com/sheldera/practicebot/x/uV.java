/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.destroystokyo.paper.profile.PlayerProfile
 *  com.destroystokyo.paper.profile.ProfileProperty
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.Sound
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.attribute.AttributeInstance
 *  org.bukkit.command.CommandSender
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.HumanEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.inventory.ClickType
 *  org.bukkit.event.inventory.InventoryAction
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryCloseEvent
 *  org.bukkit.event.player.AsyncPlayerChatEvent
 *  org.bukkit.event.player.PlayerChangedWorldEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.event.world.WorldUnloadEvent
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.InventoryHolder
 *  org.bukkit.inventory.ItemFlag
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.inventory.meta.SkullMeta
 *  org.bukkit.inventory.meta.trim.TrimMaterial
 *  org.bukkit.inventory.meta.trim.TrimPattern
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.ob;
import com.sheldera.practicebot.x.oi;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.sV;
import com.sheldera.practicebot.x.tc;
import com.sheldera.practicebot.x.tg;
import com.sheldera.practicebot.x.ti;
import com.sheldera.practicebot.x.uH;
import com.sheldera.practicebot.x.uI;
import com.sheldera.practicebot.x.uJ;
import com.sheldera.practicebot.x.uK;
import com.sheldera.practicebot.x.uL;
import com.sheldera.practicebot.x.uM;
import com.sheldera.practicebot.x.uN;
import com.sheldera.practicebot.x.uO;
import com.sheldera.practicebot.x.uP;
import com.sheldera.practicebot.x.uQ;
import com.sheldera.practicebot.x.uR;
import com.sheldera.practicebot.x.uS;
import com.sheldera.practicebot.x.uX;
import com.sheldera.practicebot.x.uY;
import com.sheldera.practicebot.x.uZ;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.uc;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import com.sheldera.practicebot.x.un;
import com.sheldera.practicebot.x.uo;
import com.sheldera.practicebot.x.va;
import com.sheldera.practicebot.x.vb;
import com.sheldera.practicebot.x.vc;
import com.sheldera.practicebot.x.vd;
import com.sheldera.practicebot.x.ve;
import com.sheldera.practicebot.x.vf;
import com.sheldera.practicebot.x.vg;
import com.sheldera.practicebot.x.vh;
import com.sheldera.practicebot.x.vm;
import com.sheldera.practicebot.x.wc;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.command.CommandSender;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Entity;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.world.WorldUnloadEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.meta.trim.TrimMaterial;
import org.bukkit.inventory.meta.trim.TrimPattern;
import org.bukkit.util.Vector;

public class uV
implements Listener {
    private static final int dAQ = 40;
    private static final long dAR = 200L;
    private static final long dAS = 5000000000L;
    private static final double dAT = 2.0;
    private static final double dAU = 1.0E-4;
    private static final float dAV = 1.0f;
    private static final long dAW = 250L;
    private static final List<String> dAX = List.of("protection", "blast_protection", "none");
    private static final List<Integer> dAY = List.of(Integer.valueOf(0), Integer.valueOf(1), Integer.valueOf(2), Integer.valueOf(4), Integer.valueOf(8), Integer.valueOf(16), Integer.valueOf(32), Integer.valueOf(64), Integer.valueOf(99));
    private final PracticeBotPlugin dAZ;
    private final Map<UUID, vg> dBa = new ConcurrentHashMap<UUID, vg>();
    private final Map<Integer, UUID> dBb = new ConcurrentHashMap<Integer, UUID>();
    private final Map<UUID, uY> dBc = new ConcurrentHashMap<UUID, uY>();

    public uV(PracticeBotPlugin practiceBotPlugin) {
        this.dAZ = practiceBotPlugin;
    }

    public void De() {
    }

    public void shutdown() {
        ArrayList<vg> arrayList = new ArrayList<vg>(this.dBa.values());
        for (vg vg2 : arrayList) {
            this.a(vg2, false, false, null);
        }
        this.dBa.clear();
        this.dBb.clear();
        this.dBc.clear();
    }

    public boolean aE(Player player) {
        return this.dAZ.Bf() && player != null && this.dBa.containsKey(player.getUniqueId());
    }

    public boolean r(Player player, String string) {
        if (!this.dAZ.Bf()) {
            if (player != null) {
                player.sendMessage(this.dAZ.Bo());
            }
            return true;
        }
        if (!this.bS(player)) {
            return true;
        }
        vg vg2 = this.dBa.get(player.getUniqueId());
        if (vg2 != null) {
            player.sendMessage(nY.cK("template-editor.session-active"));
            this.a(player, vg2, vb.MAIN, true);
            return true;
        }
        String string2 = this.dAZ.BJ().normalizeTemplateKey(string);
        if (!this.dAZ.BJ().eV(string2)) {
            player.sendMessage(nY.d("template-editor.invalid-key", "{key}", string));
            return true;
        }
        if (this.dAZ.BJ().eT(string2)) {
            player.sendMessage(nY.d("template-editor.key-exists", "{key}", string2));
            return true;
        }
        if (this.a(null, string2)) {
            player.sendMessage(nY.d("template-editor.key-reserved", "{key}", string2));
            return true;
        }
        uH uH2 = this.dAZ.BJ().eW(string2);
        return this.a(player, null, uH2, "template-editor.created");
    }

    public boolean s(Player player, String string) {
        if (!this.dAZ.Bf()) {
            if (player != null) {
                player.sendMessage(this.dAZ.Bo());
            }
            return true;
        }
        if (!this.bS(player)) {
            return true;
        }
        vg vg2 = this.dBa.get(player.getUniqueId());
        if (vg2 != null) {
            player.sendMessage(nY.cK("template-editor.session-active"));
            this.a(player, vg2, vb.MAIN, true);
            return true;
        }
        uH uH2 = this.dAZ.BJ().eS(string);
        if (uH2 == null) {
            player.sendMessage(nY.d("errors.template-not-found", "{template}", string));
            return true;
        }
        if (this.a(null, uH2.getKey())) {
            player.sendMessage(nY.d("template-editor.key-reserved", "{key}", uH2.getKey()));
            return true;
        }
        return this.a(player, uH2.getKey(), uH2, "template-editor.loaded");
    }

    public boolean g(Player player, boolean bl2) {
        if (player == null) {
            return true;
        }
        vg vg2 = this.dBa.get(player.getUniqueId());
        if (vg2 == null) {
            player.sendMessage(nY.cK("template-editor.no-session"));
            return true;
        }
        this.a(vg2, bl2, true, nY.cK("template-editor.cancelled"));
        return true;
    }

    public boolean v(CommandSender commandSender, String string) {
        if (!this.dAZ.Bf()) {
            commandSender.sendMessage(this.dAZ.Bo());
            return true;
        }
        String string2 = this.dAZ.BJ().normalizeTemplateKey(string);
        if (!this.dAZ.BJ().eT(string2)) {
            commandSender.sendMessage(nY.d("errors.template-not-found", "{template}", string));
            return true;
        }
        if (this.a(null, string2)) {
            commandSender.sendMessage(nY.d("template-editor.delete-active", "{key}", string2));
            return true;
        }
        if (!this.dAZ.BJ().eX(string2)) {
            commandSender.sendMessage(nY.d("template-editor.delete-failed", "{key}", string2));
            return true;
        }
        this.dAZ.BE().a(string2, oi.TEMPLATE_DESPAWN);
        commandSender.sendMessage(nY.d("template-editor.deleted", "{key}", string2));
        return true;
    }

    public boolean a(Player player, ud ud2) {
        if (!this.dAZ.Bf()) {
            if (player != null) {
                player.sendMessage(this.dAZ.Bo());
            }
            return true;
        }
        vg vg2 = this.be(ud2);
        if (vg2 == null) {
            return false;
        }
        if (!this.b(player, vg2)) {
            player.sendMessage(nY.cK("no-permission"));
            return true;
        }
        this.a(player, vg2, vb.MAIN, true);
        return true;
    }

    private boolean a(Player player, String string, uH uH2, String string2) {
        Location location = this.bT(player);
        ud ud2 = this.dAZ.BE().a(uH2, location, player.getUniqueId());
        if (ud2 == null) {
            player.sendMessage(nY.cK("template-editor.preview-spawn-failed"));
            return true;
        }
        String string3 = uH2.getSkinName() == null ? "" : uH2.getSkinName().trim();
        String string4 = string3.isEmpty() ? "SHELDERA" : string3;
        vg vg2 = new vg(player.getUniqueId(), string, uH2.getKey(), uH2.jx(), uH2.iA(), uH2.getSkinName(), uH2.tp(), uH2.OG(), uH2.OH(), uH2.OI(), uH2.OJ(), uH2.OK(), uH2.OL(), uH2.OM(), ud2.mY(), location, string4);
        this.a(vg2, uH2);
        this.dBa.put(player.getUniqueId(), vg2);
        this.dBb.put(ud2.mY(), player.getUniqueId());
        this.a(vg2, ud2);
        player.sendMessage(nY.d(string2, "{key}", vg2.key));
        this.d(vg2);
        this.a(player, vg2, string4);
        return true;
    }

    private boolean bS(Player player) {
        if (!this.dAZ.Br()) {
            player.sendMessage(nY.cK("npc-engine-not-ready"));
            return false;
        }
        return true;
    }

    private void a(vg vg2, ud ud2) {
        Entity entity = ud2.jw();
        if (!(entity instanceof Player)) {
            if (vg2.PY) {
                return;
            }
            ++vg2.dBz;
            if (vg2.dBz >= 40) {
                this.a(vg2, true, true, nY.cK("template-editor.preview-lost"));
                return;
            }
            vg2.dBB = this.dAZ.BD().b(vg2.dBp, () -> this.a(vg2, ud2), 1L);
            return;
        }
        Player player = (Player)entity;
        vg2.dBz = 0;
        vg2.dBB = this.dAZ.BD().b((Entity)player, () -> this.a(vg2, ud2, player), () -> this.a(vg2), 1L, 1L);
    }

    private void a(vg vg2, ud ud2, Player player) {
        boolean bl2;
        Location location;
        uc uc2;
        if (vg2.PY) {
            if (vg2.dBB != null) {
                vg2.dBB.cancel();
            }
            return;
        }
        if (!ud2.nv() || ud2.jw() != player) {
            ++vg2.dBz;
            if (vg2.dBz >= 40) {
                this.a(vg2, true, true, nY.cK("template-editor.preview-lost"));
            }
            return;
        }
        vg2.dBz = 0;
        if (vg2.dBv && vg2.dBw != null && vg2.dBw.intValue() != player.getEntityId()) {
            vg2.dBv = false;
            vg2.dBw = null;
        } else if (vg2.dBv && System.nanoTime() >= vg2.dBx) {
            vg2.dBv = false;
            vg2.dBw = null;
        }
        ud2.NX().cancelNavigation();
        ub ub2 = ud2.ah(ub.class);
        if (ub2 != null) {
            ub2.follow(null);
        }
        if ((uc2 = ud2.ah(uc.class)) != null) {
            uc2.lookClose(false);
            uc2.setRandomLook(false);
        }
        ud2.NZ();
        player.setInvulnerable(true);
        player.setCollidable(false);
        player.setGravity(false);
        player.setVelocity(new Vector(0, 0, 0));
        player.setFireTicks(0);
        player.setFallDistance(0.0f);
        AttributeInstance attributeInstance = player.getAttribute(Attribute.MAX_HEALTH);
        if (attributeInstance != null && player.getHealth() < attributeInstance.getBaseValue()) {
            player.setHealth(attributeInstance.getBaseValue());
        }
        if ((location = vg2.dBp).getWorld() == null) {
            return;
        }
        boolean bl3 = bl2 = vg2.dBy == null || !vg2.dBy.equals(player.getEntityId());
        if (vg2.dBA || bl2 || this.ah(player.getLocation(), location)) {
            this.a(vg2, ud2, player, vg2.dBA || bl2);
        } else {
            player.setRotation(location.getYaw(), location.getPitch());
        }
    }

    private void a(vg vg2) {
        if (vg2.PY) {
            return;
        }
        if (vg2.dBv && System.nanoTime() < vg2.dBx) {
            vg2.dBB = null;
            this.a(vg2, 0);
            return;
        }
        Player player = Bukkit.getPlayer((UUID)vg2.dBm);
        Runnable runnable = () -> this.a(vg2, true, true, nY.cK("template-editor.preview-lost"));
        if (player != null) {
            this.dAZ.BD().c((Entity)player, runnable);
        } else {
            this.dAZ.BD().n(runnable);
        }
    }

    private void a(vg vg2, int n2) {
        if (vg2.PY || this.dBa.get(vg2.dBm) != vg2) {
            return;
        }
        ud ud2 = this.l(vg2);
        if (ud2 != null && ud2.nv() && ud2.jw() instanceof Player) {
            vg2.dBv = false;
            vg2.dBw = null;
            vg2.dBz = 0;
            vg2.dBA = true;
            vg2.dBy = null;
            this.dAZ.BE().m(ud2);
            this.a(vg2, ud2);
            return;
        }
        if (n2 >= 40 || System.nanoTime() >= vg2.dBx) {
            vg2.dBv = false;
            this.a(vg2, true, true, nY.cK("template-editor.preview-lost"));
            return;
        }
        vg2.dBB = this.dAZ.BD().b(vg2.dBp, () -> this.a(vg2, n2 + 1), 1L);
    }

    private Location bT(Player player) {
        Location location = player.getLocation().clone();
        Vector vector = location.getDirection();
        vector.setY(0.0);
        if (vector.lengthSquared() < 1.0E-6) {
            vector = new Vector(0, 0, 1);
        }
        Location location2 = location.clone().add(vector.normalize().multiply(2.0));
        Location location3 = location2.clone().add(0.0, player.getEyeHeight(), 0.0);
        Vector vector2 = player.getEyeLocation().toVector().subtract(location3.toVector());
        if (vector2.lengthSquared() < 1.0E-6) {
            vector2 = location.getDirection().clone().multiply(-1);
            vector2.setY(0.0);
        }
        location2.setDirection(vector2);
        return location2;
    }

    private boolean ah(Location location, Location location2) {
        return !location.getWorld().getUID().equals(location2.getWorld().getUID()) || location.distanceSquared(location2) > 1.0E-4 || this.g(location.getYaw(), location2.getYaw()) > 1.0f || this.g(location.getPitch(), location2.getPitch()) > 1.0f;
    }

    private float g(float f2, float f3) {
        float f4 = (f2 - f3) % 360.0f;
        if (f4 < -180.0f) {
            f4 += 360.0f;
        } else if (f4 > 180.0f) {
            f4 -= 360.0f;
        }
        return Math.abs(f4);
    }

    private void a(vg vg2, ud ud2, Player player, boolean bl2) {
        Location location;
        nM nM2 = ud2.ah(nM.class);
        if (nM2 == null) {
            return;
        }
        this.dAZ.BE().b(ud2, nM2);
        if (bl2) {
            this.dAZ.BE().c(ud2, nM2);
        }
        player.setInvulnerable(true);
        player.setCollidable(false);
        player.setGravity(false);
        player.setVelocity(new Vector(0, 0, 0));
        player.setFireTicks(0);
        player.setFallDistance(0.0f);
        AttributeInstance attributeInstance = player.getAttribute(Attribute.MAX_HEALTH);
        if (attributeInstance != null && player.getHealth() < attributeInstance.getBaseValue()) {
            player.setHealth(attributeInstance.getBaseValue());
        }
        if ((location = vg2.dBp).getWorld() != null) {
            player.teleportAsync(location.clone());
        }
        vg2.dBA = false;
        vg2.dBy = player.getEntityId();
    }

    private void a(Player player, vg vg2, vb vb2, boolean bl2) {
        vb2 = this.a(vg2, vb2);
        sV sV2 = this.dAZ.Bt().ej(vb2.guiId);
        int n2 = sV2 != null ? sV2.getSize() : vb2.defaultSize;
        String string = sV2 != null ? sV2.getTitle() : vb2.defaultTitle;
        Inventory inventory = Bukkit.createInventory((InventoryHolder)new vf(vg2.dBm, vb2), (int)n2, (String)string);
        this.a(inventory, vg2, vb2);
        ti.f(inventory);
        this.dAZ.BH().b(player, inventory, bl2);
    }

    private void a(Player player, vg vg2, vb vb2) {
        this.b(player, vg2, vb2, true);
    }

    private void b(Player player, vg vg2, vb vb2, boolean bl2) {
        vb2 = this.a(vg2, vb2);
        InventoryHolder inventoryHolder = player.getOpenInventory().getTopInventory().getHolder();
        if (inventoryHolder instanceof vf) {
            vf vf2 = (vf)inventoryHolder;
            if (vf2.dBk.equals(vg2.dBm) && vf2.dBl == vb2) {
                this.a(player.getOpenInventory().getTopInventory(), vg2, vb2);
                player.updateInventory();
                if (bl2) {
                    this.bU(player);
                }
                return;
            }
        }
        this.a(player, vg2, vb2, false);
        if (bl2) {
            this.bU(player);
        }
    }

    private void a(Inventory inventory, vg vg2, vb vb2) {
        sV sV2 = this.dAZ.Bt().ej(vb2.guiId);
        ItemStack itemStack = sV2 != null ? (sV2.LI() ? sV2.LD() : null) : this.a(Material.GRAY_STAINED_GLASS_PANE, " ", List.of(), false);
        for (int i2 = 0; i2 < inventory.getSize(); ++i2) {
            inventory.setItem(i2, itemStack);
        }
        if (sV2 != null) {
            HashSet<Integer> hashSet = new HashSet<Integer>();
            for (tc tc2 : sV2.LJ().values()) {
                ItemStack itemStack2;
                if (tc2.Mp() < 0 || tc2.Mp() >= inventory.getSize() || !hashSet.add(tc2.Mp()) || (itemStack2 = this.a(vg2, vb2, tc2)) == null) continue;
                inventory.setItem(tc2.Mp(), itemStack2);
            }
        }
        ti.f(inventory);
    }

    private ItemStack a(vg vg2, vb vb2, tc tc2) {
        return switch (vb2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> this.a(vg2, tc2);
            case 1 -> this.b(vg2, tc2);
            case 2 -> this.c(vg2, tc2);
            case 3 -> this.d(vg2, tc2);
            case 4 -> this.e(vg2, tc2);
            case 5 -> this.f(vg2, tc2);
            case 6 -> this.g(vg2, tc2);
            case 7 -> this.h(vg2, tc2);
        };
    }

    private ItemStack a(vg vg2, tc tc2) {
        if ("gui_enabled".equals(tc2.getKey()) || "behavior_menu".equals(tc2.getKey()) || "cpvp_menu".equals(tc2.getKey())) {
            return null;
        }
        Map<String, String> map = this.b(vg2);
        map.put("{name}", this.am(vg2.name, vg2.key));
        map.put("{display_name}", this.am(vg2.abW, vg2.key));
        map.put("{skin}", vg2.skinName == null || vg2.skinName.isBlank() ? this.z("auto", "Auto") : vg2.skinName);
        map.put("{bot_type}", vg2.cco.name());
        map.put("{target_binding}", this.d(vg2.dqH));
        map.put("{death_mode}", vg2.dqI.name());
        map.put("{kill_mode}", this.b(vg2.dqJ));
        map.put("{respawn_delay}", this.c0(vg2.respawnDelayTicks));
        map.put("{warmup}", this.c0(vg2.warmupTicks));
        map.put("{settings_name}", switch (vg2.cco) {
            case nN.CPVP -> this.z("template.cpvp-settings", "CPvP Settings");
            case nN.MACE -> this.z("template.mace-settings", "Mace Settings");
            case nN.CART -> this.z("template.cart-settings", "Cart PvP Settings");
            case nN.UHC -> this.z("template.uhc-settings", "UHC Settings");
            case nN.DUMMY -> this.z("template.behavior-settings", "Behavior Settings");
            default -> this.z("template.combat-settings", "Combat Settings");
        });
        map.put("{settings_description}", switch (vg2.cco) {
            case nN.CPVP -> this.z("template.edit-cpvp-settings", "Edit Crystal PvP settings");
            case nN.MACE -> this.z("template.edit-mace-settings", "Edit Mace PvP settings");
            case nN.CART -> this.z("template.edit-cart-settings", "Edit Cart PvP settings");
            case nN.UHC -> this.z("template.edit-uhc-settings", "Edit UHC combat settings");
            case nN.DUMMY -> this.z("template.edit-dummy-behavior", "Edit dummy behavior settings");
            default -> this.z("template.edit-combat-settings", "Edit reach, crit, and combat logic");
        });
        String string = switch (tc2.getKey()) {
            case "bot_type", "combat_menu" -> vg2.cco.name().toLowerCase(Locale.ROOT);
            case "target_binding" -> vg2.dqH.name().toLowerCase(Locale.ROOT);
            case "death_mode" -> vg2.dqI.name().toLowerCase(Locale.ROOT);
            case "kill_mode" -> vg2.dqJ.name().toLowerCase(Locale.ROOT);
            case "warmup" -> uV.C(vg2.warmupTicks > 0L);
            default -> null;
        };
        String string2 = this.b(tc2, string, map);
        if ("skin_name".equals(tc2.getKey()) || "target_binding".equals(tc2.getKey()) && vg2.dqH == uR.REQUIRED) {
            this.a((ItemStack)string2, this.e(vg2), vg2.dBr);
        }
        return string2;
    }

    private ItemStack b(vg vg2, tc tc2) {
        if ("pvp_enabled".equals(tc2.getKey())) {
            return null;
        }
        nM nM2 = this.m(vg2);
        if (nM2 == null) {
            return this.b(tc2, this.b(vg2), tc2.Mq());
        }
        Map<String, String> map = this.b(vg2);
        map.put("{look}", this.aC(nM2.tN()));
        map.put("{follow}", this.aC(nM2.tX()));
        map.put("{random}", this.aC(nM2.tY()));
        map.put("{hold_shield}", this.aC(nM2.tZ()));
        map.put("{use_shield}", this.aC(nM2.ua()));
        map.put("{resistance}", this.aC(nM2.ub()));
        map.put("{frozen}", this.aC(nM2.uc()));
        map.put("{shield_hand}", nM2.ue() ? this.z("main-hand-upper", "&6MAIN HAND") : this.z("off-hand-upper", "&7OFF HAND"));
        map.put("{pvp_enabled}", this.aC(nM2.tO()));
        String string = switch (tc2.getKey()) {
            case "look" -> uV.C(nM2.tN());
            case "follow" -> uV.C(nM2.tX());
            case "random" -> uV.C(nM2.tY());
            case "hold_shield" -> uV.C(nM2.tZ());
            case "use_shield" -> uV.C(nM2.ua());
            case "resistance" -> uV.C(nM2.ub());
            case "frozen" -> uV.C(nM2.uc());
            case "shield_hand" -> {
                if (nM2.ue()) {
                    yield "main_hand";
                }
                yield "off_hand";
            }
            case "pvp_enabled" -> uV.C(nM2.tO());
            default -> null;
        };
        return this.b(tc2, string, map);
    }

    private ItemStack c(vg vg2, tc tc2) {
        nM nM2 = this.m(vg2);
        if (nM2 == null) {
            return this.b(tc2, this.b(vg2), tc2.Mq());
        }
        Map<String, String> map = this.b(vg2);
        map.put("{strafe}", this.aC(nM2.wu()));
        map.put("{wtap}", this.aC(nM2.wv()));
        map.put("{stap}", this.aC(nM2.ww()));
        map.put("{crits}", this.aC(nM2.wx()));
        map.put("{shield_breaker}", this.aC(nM2.wy()));
        map.put("{retreat}", this.aC(nM2.wz()));
        map.put("{reach}", switch (nM2.wL()) {
            case 0 -> this.z("pvp.short", "SHORT");
            case 2 -> this.z("pvp.extended", "EXTENDED");
            case 3 -> this.z("pvp.advanced", "ADVANCED");
            default -> this.z("pvp.normal", "NORMAL");
        });
        map.put("{aggression}", switch (nM2.wM()) {
            case 0 -> this.z("pvp.low-upper", "LOW");
            case 2 -> this.z("pvp.high-upper", "HIGH");
            default -> this.z("pvp.medium-upper", "MEDIUM");
        });
        map.put("{crit_chance}", switch (nM2.wN()) {
            case 0 -> "25%";
            case 1 -> "50%";
            case 3 -> "100%";
            default -> "75%";
        });
        map.put("{crit_speed}", switch (nM2.wO()) {
            case 1 -> this.z("pvp.normal", "NORMAL");
            case 2 -> this.z("pvp.fast-upper", "FAST");
            default -> this.z("pvp.slow-upper", "SLOW");
        });
        map.put("{gapple_enabled}", this.aC(nM2.wA()));
        map.put("{gapple_hearts}", String.format(Locale.US, "%.1f", nM2.wC()));
        map.put("{potion_mode}", this.dv(nM2.wD()));
        String string = switch (tc2.getKey()) {
            case "strafe" -> uV.C(nM2.wu());
            case "wtap" -> uV.C(nM2.wv());
            case "stap" -> uV.C(nM2.ww());
            case "crits" -> uV.C(nM2.wx());
            case "shield_breaker" -> uV.C(nM2.wy());
            case "retreat" -> uV.C(nM2.wz());
            case "gapple_enabled" -> uV.C(nM2.wA());
            case "potion_effects" -> {
                switch (nM2.wD()) {
                    case 0: {
                        yield "disabled";
                    }
                    case 1: {
                        yield "strength";
                    }
                    case 2: {
                        yield "strength_speed";
                    }
                }
                yield "all";
            }
            case "reach" -> "level_" + Math.max(0, Math.min(3, nM2.wL()));
            case "crit_chance" -> "level_" + Math.max(0, Math.min(3, nM2.wN()));
            case "crit_speed" -> "level_" + Math.max(0, Math.min(2, nM2.wO()));
            case "aggression" -> "level_" + Math.max(0, Math.min(2, nM2.wM()));
            default -> null;
        };
        return this.b(tc2, string, map);
    }

    private ItemStack d(vg vg2, tc tc2) {
        nM nM2 = this.m(vg2);
        if (nM2 == null) {
            return this.b(tc2, this.b(vg2), tc2.Mq());
        }
        boolean bl2 = nM2.us();
        boolean bl3 = nM2.uu();
        boolean bl4 = vg2.cco == nN.NORMAL;
        String string = bl3 ? vm.ft(nM2.wb()) : nM2.wb();
        String string2 = bl3 ? vm.ft(nM2.wc()) : nM2.wc();
        String string3 = bl3 ? vm.ft(nM2.wd()) : nM2.wd();
        String string4 = bl3 ? vm.ft(nM2.we()) : nM2.we();
        String string5 = bl3 ? vm.fv(nM2.vZ()) : nM2.vZ();
        String string6 = bl3 ? vm.fv(nM2.wa()) : nM2.wa();
        String string7 = bl3 ? vm.fv(nM2.wf()) : nM2.wf();
        String string8 = bl3 ? vm.fv(nM2.wg()) : nM2.wg();
        return switch (tc2.getKey()) {
            case "helmet_pattern" -> this.a(tc2, Map.of("{value}", this.fm(nM2.wm())), this.dAZ.BH().i("pattern", this.dAZ.BE().Cn().cX(nM2.wm())));
            case "helmet_material" -> this.a(tc2, Map.of("{value}", this.fm(nM2.wn())), this.dAZ.BH().i("material", this.dAZ.BE().Cn().cY(nM2.wn())));
            case "chest_pattern" -> this.a(tc2, Map.of("{value}", this.fm(nM2.wo())), this.dAZ.BH().i("pattern", this.dAZ.BE().Cn().cX(nM2.wo())));
            case "chest_material" -> this.a(tc2, Map.of("{value}", this.fm(nM2.wp())), this.dAZ.BH().i("material", this.dAZ.BE().Cn().cY(nM2.wp())));
            case "legs_pattern" -> this.a(tc2, Map.of("{value}", this.fm(nM2.wq())), this.dAZ.BH().i("pattern", this.dAZ.BE().Cn().cX(nM2.wq())));
            case "legs_material" -> this.a(tc2, Map.of("{value}", this.fm(nM2.wr())), this.dAZ.BH().i("material", this.dAZ.BE().Cn().cY(nM2.wr())));
            case "boots_pattern" -> this.a(tc2, Map.of("{value}", this.fm(nM2.ws())), this.dAZ.BH().i("pattern", this.dAZ.BE().Cn().cX(nM2.ws())));
            case "boots_material" -> this.a(tc2, Map.of("{value}", this.fm(nM2.wt())), this.dAZ.BH().i("material", this.dAZ.BE().Cn().cY(nM2.wt())));
            case "helmet_display" -> this.a(tc2, this.b(string5, string, nM2.wm(), nM2.wn()), this.dAZ.BE().Cn().a(string5, string, this.dAZ.BE().Cn().cX(nM2.wm()), this.dAZ.BE().Cn().cY(nM2.wn())));
            case "chest_display" -> this.a(tc2, this.b(string6, string2, nM2.wo(), nM2.wp()), this.dAZ.BE().Cn().b(string6, string2, this.dAZ.BE().Cn().cX(nM2.wo()), this.dAZ.BE().Cn().cY(nM2.wp())));
            case "legs_display" -> this.a(tc2, this.b(string7, string3, nM2.wq(), nM2.wr()), this.dAZ.BE().Cn().c(string7, string3, this.dAZ.BE().Cn().cX(nM2.wq()), this.dAZ.BE().Cn().cY(nM2.wr())));
            case "boots_display" -> this.a(tc2, this.b(string8, string4, nM2.ws(), nM2.wt()), this.dAZ.BE().Cn().d(string8, string4, this.dAZ.BE().Cn().cX(nM2.ws()), this.dAZ.BE().Cn().cY(nM2.wt())));
            case "main_hand" -> {
                ItemStack var17_17 = bl3 ? this.ay(nM2) : this.c(nM2, bl2);
                yield this.a(tc2, Map.of("{value}", this.dAZ.BE().Cn().l(var17_17.getType()), "{main_hand_rule}", bl2 || bl3 ? "\u00a7eSelect a sword from cursor, hotbar or hand" : "\u00a7eSelect any item from cursor, hotbar or hand"), var17_17);
            }
            case "totem_count" -> {
                boolean var17_18 = bl3 || this.e(nM2, bl4);
                ItemStack var18_19 = bl3 ? this.QE() : this.d(nM2, bl4);
                yield this.a(tc2, Map.of("{offhand_title}", var17_18 ? "\u00a76\u00a7lOff Hand - Shield" : "\u00a7e\u00a7lTotem Count", "{value}", var17_18 ? "Shield" : String.valueOf(nM2.wj()), "{offhand_status}", bl3 ? "\u00a78Locked by the UHC equipment profile" : (var17_18 ? "\u00a7aShield equipped" : (nM2.wj() > 0 ? "\u00a7aTotem enabled" : "\u00a7cNo totem in offhand")), "{offhand_action}", bl3 ? "" : (var17_18 ? "\u00a7eShift + Left-click to equip a totem" : (bl4 ? "\u00a7eClick to adjust; Shift + Left-click for shield" : "\u00a7eLeft/right-click to adjust"))), var18_19);
            }
            case "helmet_piece_material" -> this.c(tc2, Map.of("{value}", this.fn(string5)), this.dAZ.BE().Cn().aa(string5, "HELMET"));
            case "chest_piece_material" -> this.c(tc2, Map.of("{value}", this.fn(string6)), this.dAZ.BE().Cn().aa(string6, "CHESTPLATE"));
            case "legs_piece_material" -> this.c(tc2, Map.of("{value}", this.fn(string7)), this.dAZ.BE().Cn().aa(string7, "LEGGINGS"));
            case "boots_piece_material" -> this.c(tc2, Map.of("{value}", this.fn(string8)), this.dAZ.BE().Cn().aa(string8, "BOOTS"));
            default -> this.b(tc2, this.b(vg2), tc2.Mq());
        };
    }

    private ItemStack e(vg vg2, tc tc2) {
        if ("enabled".equals(tc2.getKey())) {
            return null;
        }
        nM nM2 = this.m(vg2);
        if (nM2 == null) {
            return this.b(tc2, this.b(vg2), tc2.Mq());
        }
        qQ qQ2 = nM2.wQ();
        Map<String, String> map = this.a(vg2, nM2, qQ2, tc2.getKey());
        return this.b(tc2, this.c(tc2.getKey(), qQ2, nM2), map);
    }

    private ItemStack f(vg vg2, tc tc2) {
        if ("enabled".equals(tc2.getKey())) {
            return null;
        }
        nM nM2 = this.m(vg2);
        if (nM2 == null) {
            return this.b(tc2, this.b(vg2), tc2.Mq());
        }
        Map<String, String> map = this.b(vg2);
        map.put("{status}", this.N(nM2.uv()));
        map.put("{state}", this.h(tc2.getKey(), nM2));
        map.put("{skill}", this.dr(nM2.ux()));
        map.put("{skill_color}", this.ds(nM2.ux()));
        map.put("{aggression}", this.dt(nM2.uy()));
        map.put("{aggression_color}", this.du(nM2.uy()));
        map.put("{landing_chance}", String.valueOf(nM2.uO()));
        map.put("{aim_chance}", String.valueOf(nM2.uz()));
        map.put("{stun_chance}", String.valueOf(nM2.uA()));
        map.put("{breach_chance}", String.valueOf(nM2.uB()));
        map.put("{pearl_chance}", String.valueOf(nM2.uC()));
        return this.b(tc2, this.e(tc2.getKey(), nM2), map);
    }

    private ItemStack g(vg vg2, tc tc2) {
        if ("enabled".equals(tc2.getKey())) {
            return null;
        }
        nM nM2 = this.m(vg2);
        if (nM2 == null) {
            return this.b(tc2, this.b(vg2), tc2.Mq());
        }
        Map<String, String> map = this.b(vg2);
        map.put("{status}", this.N(nM2.uQ()));
        map.put("{state}", this.i(tc2.getKey(), nM2));
        map.put("{skill}", this.dr(nM2.uR()));
        map.put("{skill_color}", this.ds(nM2.uR()));
        map.put("{aggression}", this.dt(nM2.uS()));
        map.put("{aggression_color}", this.du(nM2.uS()));
        map.put("{place_chance}", String.valueOf(nM2.uT()));
        map.put("{ignite_chance}", String.valueOf(nM2.uU()));
        map.put("{pre_cart_frequency}", String.valueOf(nM2.vk()));
        map.put("{pre_rail_frequency}", String.valueOf(nM2.vl()));
        map.put("{insta_frequency}", String.valueOf(nM2.vm()));
        map.put("{crossbow_frequency}", String.valueOf(nM2.vn()));
        map.put("{pearl_cart_frequency}", String.valueOf(nM2.vo()));
        map.put("{block_cart_frequency}", String.valueOf(nM2.vp()));
        map.put("{ledge_cart_frequency}", String.valueOf(nM2.vq()));
        map.put("{chain_cart_frequency}", String.valueOf(nM2.vr()));
        map.put("{defense_chance}", String.valueOf(nM2.vs()));
        map.put("{humanization}", String.valueOf(nM2.vw()));
        return this.b(tc2, this.f(tc2.getKey(), nM2), map);
    }

    private ItemStack h(vg vg2, tc tc2) {
        nM nM2 = this.m(vg2);
        if (nM2 == null) {
            return this.b(tc2, this.b(vg2), tc2.Mq());
        }
        Map<String, String> map = this.b(vg2);
        map.put("{status}", this.N(true));
        map.put("{state}", this.j(tc2.getKey(), nM2));
        map.put("{skill}", this.dr(nM2.vz()));
        map.put("{skill_color}", this.ds(nM2.vz()));
        map.put("{aggression}", this.dt(nM2.vA()));
        map.put("{aggression_color}", this.du(nM2.vA()));
        map.put("{bow_chance}", String.valueOf(nM2.vB()));
        map.put("{web_trap_frequency}", String.valueOf(nM2.vL()));
        map.put("{web_lava_frequency}", String.valueOf(nM2.vM()));
        map.put("{fullbox_frequency}", "0");
        map.put("{melee_accuracy}", String.valueOf(nM2.vO()));
        map.put("{ranged_frequency}", String.valueOf(nM2.vP()));
        return this.b(tc2, this.g(tc2.getKey(), nM2), map);
    }

    private Map<String, String> b(vg vg2) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("{key}", vg2.key);
        hashMap.put("{display_name}", this.am(vg2.abW, vg2.key));
        hashMap.put("{template_name}", this.am(vg2.name, vg2.key));
        hashMap.put("{target_binding}", this.d(vg2.dqH));
        hashMap.put("{death_mode}", vg2.dqI.name());
        hashMap.put("{kill_mode}", this.b(vg2.dqJ));
        return hashMap;
    }

    private String d(uR uR2) {
        return switch (uR2) {
            default -> throw new MatchException(null, null);
            case uR.NONE -> this.z("template.auto-player", "AUTO PLAYER");
            case uR.BOT -> this.z("template.auto-bot", "AUTO BOT");
            case uR.REQUIRED -> this.z("template.required-player", "REQUIRED PLAYER");
        };
    }

    private String b(uP uP2) {
        return switch (uP2) {
            default -> throw new MatchException(null, null);
            case uP.DESPAWN -> this.z("template.remove", "REMOVE");
            case uP.RESPAWN -> this.z("template.respawn", "RESPAWN");
            case uP.NONE -> this.z("template.none", "NONE");
        };
    }

    private String ae(long l2, long l3) {
        long l4;
        long l5 = Math.max(1L, Math.min(l2, l3));
        return l5 == (l4 = Math.max(1L, Math.max(l2, l3))) ? String.valueOf(l5) : l5 + "-" + l4;
    }

    private String t(qQ qQ2) {
        if (qQ2 == null) {
            return this.z("default", "Default");
        }
        if (!qQ2.HV()) {
            return this.z("clean-no-misses", "Clean / no misses");
        }
        return qQ2.HO() + "% hesitate, " + qQ2.HR() + "% miss, " + qQ2.HU() + "% pearl restraint";
    }

    private Map<String, String> a(vg vg2, nM nM2, qQ qQ2, String string) {
        Map<String, String> map = this.b(vg2);
        String string2 = qQ2.Ht();
        map.put("{enabled}", this.aC(nM2.wP()));
        map.put("{status}", this.N(nM2.wP()));
        map.put("{state}", this.d(string, qQ2, nM2));
        map.put("{skill}", this.dS(string2));
        map.put("{skill_level}", this.dS(string2));
        map.put("{skill_color}", this.fk(string2));
        map.put("{easy_marker}", string2.equalsIgnoreCase("EASY") ? "\u00a7a\u25b6 " : "\u00a78  ");
        map.put("{medium_marker}", string2.equalsIgnoreCase("MEDIUM") ? "\u00a7e\u25b6 " : "\u00a78  ");
        map.put("{hard_marker}", string2.equalsIgnoreCase("HARD") ? "\u00a76\u25b6 " : "\u00a78  ");
        map.put("{pro_marker}", string2.equalsIgnoreCase("PRO") ? "\u00a7c\u25b6 " : "\u00a78  ");
        map.put("{place_delay}", this.ae(qQ2.HJ(), qQ2.HK()));
        map.put("{break_delay}", this.ae(qQ2.HM(), qQ2.HN()));
        map.put("{realism_profile}", this.t(qQ2));
        map.put("{fov_degrees}", String.format(Locale.US, "%.1f", qQ2.HH()));
        map.put("{value}", this.c(string, qQ2));
        map.put("{bar}", this.d(string, qQ2));
        map.put("{aggression}", String.format(Locale.US, "%.1f", qQ2.Hv()));
        map.put("{pearls}", this.aC(qQ2.Hx()));
        map.put("{mace}", this.aC(qQ2.Hy()));
        map.put("{gapples}", this.aC(qQ2.Hz()));
        map.put("{obsidian}", this.aC(qQ2.HA()));
        map.put("{shield_breaker}", this.aC(nM2.wy()));
        map.put("{strafe}", this.aC(qQ2.HC()));
        map.put("{anchoring}", this.aC(qQ2.HD()));
        map.put("{heal_threshold}", String.valueOf((int)Math.round(qQ2.HE() * 100.0)));
        map.put("{pearl_cooldown}", String.format(Locale.US, "%.1f", (double)qQ2.HG() / 1000.0));
        return map;
    }

    private String c(String string, qQ qQ2, nM nM2) {
        return switch (string) {
            case "enabled" -> uV.C(nM2.wP());
            case "pearls" -> uV.C(qQ2.Hx());
            case "mace" -> uV.C(qQ2.Hy());
            case "gapples" -> uV.C(qQ2.Hz());
            case "shield_breaker" -> uV.C(nM2.wy());
            case "strafe" -> uV.C(qQ2.HC());
            case "obsidian" -> uV.C(qQ2.HA());
            case "anchoring" -> uV.C(qQ2.HD());
            case "skill", "skill_level" -> "level_" + qQ2.Ht().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]+", "_");
            default -> null;
        };
    }

    private String e(String string, nM nM2) {
        return switch (string) {
            case "enabled" -> uV.C(nM2.uv());
            case "ground_pop" -> uV.C(nM2.uE());
            case "pearls" -> uV.C(nM2.uF());
            case "elytra" -> uV.C(nM2.uG());
            case "shield_defense" -> uV.C(nM2.uH());
            case "counter_slam" -> uV.C(nM2.uI());
            case "gapples" -> uV.C(nM2.uJ());
            case "potions" -> uV.C(nM2.uK());
            case "axe_disable" -> uV.C(nM2.uL());
            case "breach_swap" -> uV.C(nM2.uM());
            case "wind_burst_chain" -> uV.C(nM2.uN());
            case "skill" -> "level_" + Math.max(0, nM2.ux());
            case "aggression" -> "level_" + Math.max(0, nM2.uy());
            default -> null;
        };
    }

    private String f(String string, nM nM2) {
        return switch (string) {
            case "enabled" -> uV.C(nM2.uQ());
            case "stacking" -> uV.C(nM2.uW());
            case "pearls" -> uV.C(nM2.uX());
            case "gapples" -> uV.C(nM2.uY());
            case "melee", "melee_pressure" -> uV.C(nM2.uZ());
            case "obsidian", "obsidian_platform" -> uV.C(nM2.va());
            case "avoid_carts", "defensive_awareness" -> uV.C(nM2.vb());
            case "pre_cart" -> uV.C(nM2.vc());
            case "pre_rail" -> uV.C(nM2.vd());
            case "insta_cart" -> uV.C(nM2.ve());
            case "crossbow" -> uV.C(nM2.vf());
            case "pearl_cart" -> uV.C(nM2.vg());
            case "block_cart" -> uV.C(nM2.vh());
            case "ledge_cart" -> uV.C(nM2.vi());
            case "chain_cart" -> uV.C(nM2.vj());
            case "infinite_inventory" -> uV.C(nM2.vt());
            case "adaptive_mind_games" -> uV.C(nM2.vv());
            case "skill" -> "level_" + Math.max(0, nM2.uR());
            case "aggression" -> "level_" + Math.max(0, nM2.uS());
            default -> null;
        };
    }

    private String g(String string, nM nM2) {
        return switch (string) {
            case "enabled" -> uV.C(nM2.vy());
            case "bow" -> uV.C(nM2.vD());
            case "crossbow" -> uV.C(nM2.vE());
            case "lava" -> uV.C(nM2.vF());
            case "water" -> uV.C(nM2.vG());
            case "webs" -> uV.C(nM2.vH());
            case "gapples" -> uV.C(nM2.vI());
            case "axe_disable" -> uV.C(nM2.vJ());
            case "shield_stun" -> uV.C(nM2.vK());
            case "adaptive_mind_games" -> uV.C(nM2.vQ());
            case "shield_defense" -> uV.C(nM2.vR());
            case "infinite_inventory" -> uV.C(nM2.vS());
            case "rage" -> uV.C(nM2.vT());
            case "skill" -> "level_" + Math.max(0, nM2.vz());
            case "aggression" -> "level_" + Math.max(0, nM2.vA());
            default -> null;
        };
    }

    private String h(String string, nM nM2) {
        boolean bl2;
        switch (string) {
            case "enabled": {
                boolean bl3 = nM2.uv();
                break;
            }
            case "ground_pop": {
                boolean bl3 = nM2.uE();
                break;
            }
            case "pearls": {
                boolean bl3 = nM2.uF();
                break;
            }
            case "elytra": {
                boolean bl3 = nM2.uG();
                break;
            }
            case "shield_defense": {
                boolean bl3 = nM2.uH();
                break;
            }
            case "counter_slam": {
                boolean bl3 = nM2.uI();
                break;
            }
            case "gapples": {
                boolean bl3 = nM2.uJ();
                break;
            }
            case "potions": {
                boolean bl3 = nM2.uK();
                break;
            }
            case "axe_disable": {
                boolean bl3 = nM2.uL();
                break;
            }
            case "breach_swap": {
                boolean bl3 = nM2.uM();
                break;
            }
            case "wind_burst_chain": {
                boolean bl3 = nM2.uN();
                break;
            }
            case "elytra_unbreaking": {
                boolean bl3 = nM2.uw();
                break;
            }
            default: {
                boolean bl3 = bl2 = false;
            }
        }
        if ("landing_chance".equals(string)) {
            return nM2.uO() + "%";
        }
        return this.aC(bl2);
    }

    private String i(String string, nM nM2) {
        boolean bl2 = switch (string) {
            case "enabled" -> nM2.uQ();
            case "stacking" -> nM2.uW();
            case "pearls" -> nM2.uX();
            case "gapples" -> nM2.uY();
            case "melee_pressure" -> nM2.uZ();
            case "obsidian_platform" -> nM2.va();
            case "avoid_carts" -> nM2.vb();
            case "pre_cart" -> nM2.vc();
            case "pre_rail" -> nM2.vd();
            case "insta_cart" -> nM2.ve();
            case "crossbow" -> nM2.vf();
            case "pearl_cart" -> nM2.vg();
            case "block_cart" -> nM2.vh();
            case "ledge_cart" -> nM2.vi();
            case "chain_cart" -> nM2.vj();
            case "defensive_awareness" -> nM2.vb();
            case "infinite_inventory" -> nM2.vt();
            case "adaptive_mind_games" -> nM2.vv();
            default -> false;
        };
        return this.aC(bl2);
    }

    private String j(String string, nM nM2) {
        boolean bl2 = switch (string) {
            case "enabled" -> nM2.vy();
            case "bow" -> nM2.vD();
            case "crossbow" -> nM2.vE();
            case "lava" -> nM2.vF();
            case "water" -> nM2.vG();
            case "webs" -> nM2.vH();
            case "gapples" -> nM2.vI();
            case "axe_disable" -> nM2.vJ();
            case "shield_stun" -> nM2.vK();
            case "adaptive_mind_games" -> nM2.vQ();
            case "shield_defense" -> nM2.vR();
            case "infinite_inventory" -> nM2.vS();
            case "rage" -> nM2.vT();
            default -> false;
        };
        return this.aC(bl2);
    }

    private String dr(int n2) {
        return switch (n2) {
            case 0 -> this.z("skill.beginner", "Beginner");
            case 1 -> this.z("skill.normal", "Normal");
            case 3 -> this.z("combat.pro", "Pro");
            default -> this.z("skill.advanced", "Advanced");
        };
    }

    private String ds(int n2) {
        return switch (n2) {
            case 0 -> "\u00a7a";
            case 1 -> "\u00a7e";
            case 3 -> "\u00a7c";
            default -> "\u00a76";
        };
    }

    private String dt(int n2) {
        return switch (n2) {
            case 0 -> this.z("combat.careful", "Careful");
            case 1 -> this.z("combat.normal", "Normal");
            case 3 -> this.z("combat.relentless", "Relentless");
            default -> this.z("combat.aggressive", "Aggressive");
        };
    }

    private String du(int n2) {
        return switch (n2) {
            case 0 -> "\u00a7a";
            case 1 -> "\u00a7e";
            case 3 -> "\u00a7c";
            default -> "\u00a76";
        };
    }

    private String d(String string, qQ qQ2, nM nM2) {
        return switch (string) {
            case "enabled" -> this.aC(nM2.wP());
            case "pearls" -> this.aC(qQ2.Hx());
            case "mace" -> this.aC(qQ2.Hy());
            case "gapples" -> this.aC(qQ2.Hz());
            case "strafe" -> this.aC(qQ2.HC());
            case "obsidian" -> this.aC(qQ2.HA());
            case "shield_breaker" -> this.aC(nM2.wy());
            case "anchoring" -> this.aC(qQ2.HD());
            default -> "";
        };
    }

    private String c(String string, qQ qQ2) {
        return switch (string) {
            case "aggression" -> String.format(Locale.US, "%.1f", qQ2.Hv());
            case "pearl_cooldown" -> String.format(Locale.US, "%.1f", (double)qQ2.HG() / 1000.0);
            case "heal_threshold" -> String.valueOf((int)Math.round(qQ2.HE() * 100.0));
            default -> "";
        };
    }

    private String d(String string, qQ qQ2) {
        return switch (string) {
            case "aggression" -> this.c(qQ2.Hv(), 0.5, 2.0, "\u00a76");
            case "heal_threshold" -> this.c(qQ2.HE(), 0.2, 0.8, "\u00a7c");
            default -> "";
        };
    }

    private String fk(String string) {
        if (string == null) {
            return "\u00a77";
        }
        return switch (string.toUpperCase(Locale.ROOT)) {
            case "EASY" -> "\u00a7a";
            case "MEDIUM" -> "\u00a7e";
            case "HARD" -> "\u00a76";
            case "PRO" -> "\u00a7c";
            default -> "\u00a7d";
        };
    }

    private String c(double d2, double d3, double d4, String string) {
        int n2 = 20;
        double d5 = (d2 - d3) / (d4 - d3);
        int n3 = (int)Math.round(d5 * (double)n2);
        n3 = Math.max(0, Math.min(n2, n3));
        StringBuilder stringBuilder = new StringBuilder("\u00a78[");
        for (int i2 = 0; i2 < n2; ++i2) {
            stringBuilder.append(i2 < n3 ? string : "\u00a77").append("|");
        }
        stringBuilder.append("\u00a78]");
        return stringBuilder.toString();
    }

    @EventHandler(priority=EventPriority.HIGHEST)
    public void onInventoryClick(InventoryClickEvent inventoryClickEvent) {
        if (!this.dAZ.Bf()) {
            if (inventoryClickEvent.getInventory().getHolder() instanceof vf) {
                inventoryClickEvent.setCancelled(true);
                inventoryClickEvent.getWhoClicked().closeInventory();
            }
            return;
        }
        Object object = inventoryClickEvent.getWhoClicked();
        if (!(object instanceof Player)) {
            return;
        }
        Player player = (Player)object;
        InventoryHolder inventoryHolder = inventoryClickEvent.getInventory().getHolder();
        if (!(inventoryHolder instanceof vf)) {
            return;
        }
        object = (vf)inventoryHolder;
        if (this.dAZ.BH().b(player, inventoryClickEvent.getInventory())) {
            inventoryClickEvent.setCancelled(true);
            return;
        }
        int n2 = inventoryClickEvent.getView().getTopInventory().getSize();
        if (inventoryClickEvent.getRawSlot() < 0) {
            return;
        }
        if (inventoryClickEvent.getRawSlot() >= n2) {
            if (this.c(inventoryClickEvent)) {
                inventoryClickEvent.setCancelled(true);
            }
            return;
        }
        inventoryClickEvent.setCancelled(true);
        vg vg2 = this.dBa.get(object.dBk);
        if (vg2 == null) {
            player.closeInventory();
            return;
        }
        if (!this.b(player, vg2)) {
            player.sendMessage(nY.cK("no-permission"));
            return;
        }
        long l2 = System.currentTimeMillis();
        Long l3 = this.dAZ.BS().get(player.getUniqueId());
        if (l3 != null && l2 - l3 < 250L) {
            return;
        }
        this.dAZ.BS().put(player.getUniqueId(), l2);
        switch (object.dBl.ordinal()) {
            case 0: {
                this.a(player, vg2, inventoryClickEvent);
                break;
            }
            case 1: {
                this.b(player, vg2, inventoryClickEvent);
                break;
            }
            case 2: {
                this.c(player, vg2, inventoryClickEvent);
                break;
            }
            case 3: {
                this.d(player, vg2, inventoryClickEvent);
                break;
            }
            case 4: {
                this.e(player, vg2, inventoryClickEvent);
                break;
            }
            case 5: {
                this.f(player, vg2, inventoryClickEvent);
                break;
            }
            case 6: {
                this.g(player, vg2, inventoryClickEvent);
                break;
            }
            case 7: {
                this.h(player, vg2, inventoryClickEvent);
            }
        }
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent inventoryCloseEvent) {
        if (!(inventoryCloseEvent.getInventory().getHolder() instanceof vf)) {
            return;
        }
        HumanEntity humanEntity = inventoryCloseEvent.getPlayer();
        if (!(humanEntity instanceof Player)) {
            return;
        }
        Player player = (Player)humanEntity;
        if (!this.dBc.containsKey(player.getUniqueId())) {
            this.dAZ.BD().c((Entity)player, () -> {
                if (!(player.getOpenInventory().getTopInventory().getHolder() instanceof vf)) {
                    try {
                        player.clearActiveItem();
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                }
            });
        }
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent playerQuitEvent) {
        this.dBc.remove(playerQuitEvent.getPlayer().getUniqueId());
        vg vg2 = this.dBa.get(playerQuitEvent.getPlayer().getUniqueId());
        if (vg2 != null) {
            this.a(vg2, false, true, null);
        }
    }

    @EventHandler
    public void onPlayerChangedWorld(PlayerChangedWorldEvent playerChangedWorldEvent) {
        vg vg2 = this.dBa.get(playerChangedWorldEvent.getPlayer().getUniqueId());
        if (vg2 != null) {
            this.a(vg2, true, true, nY.cK("template-editor.cancelled-world"));
        }
    }

    @EventHandler
    public void onWorldUnload(WorldUnloadEvent worldUnloadEvent) {
        ArrayList<vg> arrayList = new ArrayList<vg>(this.dBa.values());
        for (vg vg2 : arrayList) {
            if (vg2.dBp.getWorld() == null || !vg2.dBp.getWorld().getUID().equals(worldUnloadEvent.getWorld().getUID())) continue;
            this.a(vg2, true, true, nY.cK("template-editor.preview-lost"));
        }
    }

    @EventHandler(priority=EventPriority.LOWEST)
    public void onAsyncChat(AsyncPlayerChatEvent asyncPlayerChatEvent) {
        if (!this.dAZ.Bf()) {
            this.dBc.remove(asyncPlayerChatEvent.getPlayer().getUniqueId());
            return;
        }
        uY uY2 = this.dBc.remove(asyncPlayerChatEvent.getPlayer().getUniqueId());
        if (uY2 == null) {
            return;
        }
        asyncPlayerChatEvent.setCancelled(true);
        String string = asyncPlayerChatEvent.getMessage();
        this.dAZ.BD().c((Entity)asyncPlayerChatEvent.getPlayer(), () -> {
            vg vg2 = this.dBa.get(uY2.dBh);
            Player player = asyncPlayerChatEvent.getPlayer();
            if (vg2 == null) {
                return;
            }
            if ("cancel".equalsIgnoreCase(string)) {
                this.a(player, vg2, uY2.dBj, true);
                return;
            }
            this.a(player, vg2, uY2, string);
        });
    }

    private void a(Player player, vg vg2, InventoryClickEvent inventoryClickEvent) {
        String string = this.a(vb.MAIN, inventoryClickEvent.getRawSlot());
        if (string == null) {
            return;
        }
        switch (string) {
            case "template_name": {
                this.a(player, vg2, ve.NAME, vb.MAIN);
                break;
            }
            case "display_name": {
                this.a(player, vg2, ve.DISPLAY_NAME, vb.MAIN);
                break;
            }
            case "skin_name": {
                this.a(player, vg2, ve.SKIN_NAME, vb.MAIN);
                break;
            }
            case "bot_type": {
                nM nM2 = this.m(vg2);
                if (nM2 == null) {
                    return;
                }
                nN nN2 = this.l(vg2.cco);
                this.a(vg2, nM2, nN2);
                this.d(vg2);
                this.a(player, vg2, vb.MAIN);
                break;
            }
            case "target_binding": {
                vg2.dqH = switch (vg2.dqH) {
                    default -> throw new MatchException(null, null);
                    case uR.NONE -> uR.BOT;
                    case uR.BOT -> uR.REQUIRED;
                    case uR.REQUIRED -> uR.NONE;
                };
                this.a(player, vg2, vb.MAIN);
                break;
            }
            case "death_mode": {
                vg2.dqI = vg2.dqI == uN.REMOVE ? uN.RESPAWN : uN.REMOVE;
                this.a(player, vg2, vb.MAIN);
                break;
            }
            case "kill_mode": {
                vg2.dqJ = switch (vg2.dqJ) {
                    default -> throw new MatchException(null, null);
                    case uP.DESPAWN -> uP.RESPAWN;
                    case uP.RESPAWN -> uP.NONE;
                    case uP.NONE -> uP.DESPAWN;
                };
                this.a(player, vg2, vb.MAIN);
                break;
            }
            case "respawn_delay": {
                if (inventoryClickEvent.isShiftClick()) {
                    this.a(player, vg2, ve.RESPAWN_DELAY, vb.MAIN);
                    break;
                }
                long l2 = inventoryClickEvent.isRightClick() ? -20L : 20L;
                vg2.respawnDelayTicks = Math.max(0L, Math.min(12000L, vg2.respawnDelayTicks + l2));
                this.a(player, vg2, vb.MAIN);
                break;
            }
            case "warmup": {
                if (inventoryClickEvent.isShiftClick()) {
                    this.a(player, vg2, ve.WARMUP, vb.MAIN);
                    break;
                }
                long l3 = inventoryClickEvent.isRightClick() ? -20L : 20L;
                vg2.warmupTicks = Math.max(0L, Math.min(1200L, vg2.warmupTicks + l3));
                nM nM3 = this.m(vg2);
                if (nM3 != null) {
                    nM3.ad(vg2.warmupTicks);
                }
                this.a(player, vg2, vb.MAIN);
                break;
            }
            case "combat_menu": {
                this.a(player, vg2, this.m(vg2.cco), true);
                break;
            }
            case "inventory_menu": {
                this.a(player, vg2, vb.INVENTORY, true);
                break;
            }
            case "finish": {
                this.a(player, vg2);
                break;
            }
            case "cancel": {
                this.a(vg2, true, true, nY.cK("template-editor.cancelled"));
                break;
            }
        }
    }

    private void b(Player player, vg vg2, InventoryClickEvent inventoryClickEvent) {
        if (!this.f(vg2)) {
            this.a(player, vg2, vb.MAIN, true);
            return;
        }
        nM nM2 = this.m(vg2);
        if (nM2 == null) {
            player.closeInventory();
            return;
        }
        String string = this.a(vb.BEHAVIOR, inventoryClickEvent.getRawSlot());
        if (string == null) {
            return;
        }
        switch (string) {
            case "look": {
                nM2.bb(!nM2.tN());
                if (!nM2.tN()) break;
                nM2.bd(false);
                nM2.be(false);
                break;
            }
            case "follow": {
                nM2.bd(!nM2.tX());
                if (!nM2.tX()) break;
                nM2.bb(false);
                nM2.be(false);
                nM2.bi(false);
                nM2.bc(false);
                break;
            }
            case "random": {
                nM2.be(!nM2.tY());
                if (!nM2.tY()) break;
                nM2.bb(false);
                nM2.bd(false);
                nM2.bi(false);
                nM2.bc(false);
                break;
            }
            case "hold_shield": {
                nM2.bf(!nM2.tZ());
                if (nM2.tZ()) break;
                nM2.bg(false);
                nM2.bk(false);
                break;
            }
            case "use_shield": {
                nM2.bg(!nM2.ua());
                if (!nM2.ua()) break;
                nM2.bf(true);
                break;
            }
            case "resistance": {
                nM2.bh(!nM2.ub());
                break;
            }
            case "frozen": {
                nM2.bi(!nM2.uc());
                if (!nM2.uc()) break;
                nM2.bd(false);
                nM2.be(false);
                break;
            }
            case "shield_hand": {
                if (!nM2.tZ() && !nM2.ua()) break;
                nM2.bk(!nM2.ue());
                break;
            }
            case "pvp_enabled": {
                nM2.bc(!nM2.tO());
                if (!nM2.tO()) break;
                nM2.bb(false);
                nM2.bd(false);
                nM2.be(false);
                break;
            }
            case "back": {
                this.a(player, vg2, vb.MAIN, true);
                return;
            }
            case "finish": {
                this.a(player, vg2);
                return;
            }
            case "cancel": {
                this.a(vg2, true, true, nY.cK("template-editor.cancelled"));
                return;
            }
            default: {
                return;
            }
        }
        this.a(vg2, nM2);
        this.d(vg2);
        this.a(player, vg2, vb.BEHAVIOR);
    }

    private void c(Player player, vg vg2, InventoryClickEvent inventoryClickEvent) {
        if (!this.g(vg2)) {
            this.a(player, vg2, vb.MAIN, true);
            return;
        }
        nM nM2 = this.m(vg2);
        if (nM2 == null) {
            player.closeInventory();
            return;
        }
        String string = this.a(vb.COMBAT, inventoryClickEvent.getRawSlot());
        if (string == null) {
            return;
        }
        switch (string) {
            case "strafe": {
                nM2.t0(!nM2.wu());
                break;
            }
            case "wtap": {
                nM2.t1(!nM2.wv());
                break;
            }
            case "stap": {
                nM2.u0(!nM2.ww());
                nM2.cdV = false;
                nM2.cdY = null;
                break;
            }
            case "crits": {
                nM2.u1(!nM2.wx());
                break;
            }
            case "shield_breaker": {
                nM2.v0(!nM2.wy());
                break;
            }
            case "retreat": {
                nM2.v1(!nM2.wz());
                break;
            }
            case "reach": {
                nM2.ce((nM2.wL() + 1) % 4);
                break;
            }
            case "aggression": {
                nM2.cf((nM2.wM() + 1) % 3);
                break;
            }
            case "crit_chance": {
                nM2.cg((nM2.wN() + 1) % 4);
                break;
            }
            case "crit_speed": {
                nM2.ch((nM2.wO() + 1) % 3);
                break;
            }
            case "gapple_enabled": {
                nM2.w0(!nM2.wA());
                break;
            }
            case "gapple_health": {
                nM2.t(inventoryClickEvent.isShiftClick() ? 4.5 : nM2.wC() + (inventoryClickEvent.isRightClick() ? -0.5 : 0.5));
                break;
            }
            case "potion_effects": {
                nM2.cd((nM2.wD() + 1) % 4);
                break;
            }
            case "back": {
                this.a(player, vg2, vb.MAIN, true);
                return;
            }
            case "finish": {
                this.a(player, vg2);
                return;
            }
            case "cancel": {
                this.a(vg2, true, true, nY.cK("template-editor.cancelled"));
                return;
            }
            default: {
                return;
            }
        }
        this.a(vg2, nM2);
        this.d(vg2);
        this.a(player, vg2, vb.COMBAT);
    }

    private void d(Player player, vg vg2, InventoryClickEvent inventoryClickEvent) {
        nM nM2 = this.m(vg2);
        if (nM2 == null) {
            player.closeInventory();
            return;
        }
        String string = this.a(vb.INVENTORY, inventoryClickEvent.getRawSlot());
        if (string == null) {
            return;
        }
        ItemStack itemStack = inventoryClickEvent.getCursor();
        ItemStack itemStack2 = null;
        tg tg2 = null;
        if (nM2.uu() && this.fp(string)) {
            this.bb(nM2);
            this.d(vg2);
            this.a(player, vg2, vb.INVENTORY);
            return;
        }
        switch (string) {
            case "helmet_pattern": {
                this.a(itemStack, inventoryClickEvent.isRightClick(), nM2::bZ);
                itemStack2 = this.b(itemStack, inventoryClickEvent.isRightClick());
                break;
            }
            case "helmet_material": {
                this.b(itemStack, inventoryClickEvent.isRightClick(), nM2::ca);
                itemStack2 = this.b(itemStack, inventoryClickEvent.isRightClick());
                break;
            }
            case "chest_pattern": {
                this.a(itemStack, inventoryClickEvent.isRightClick(), nM2::cb);
                itemStack2 = this.b(itemStack, inventoryClickEvent.isRightClick());
                break;
            }
            case "chest_material": {
                this.b(itemStack, inventoryClickEvent.isRightClick(), nM2::cc);
                itemStack2 = this.b(itemStack, inventoryClickEvent.isRightClick());
                break;
            }
            case "legs_pattern": {
                this.a(itemStack, inventoryClickEvent.isRightClick(), nM2::cd);
                itemStack2 = this.b(itemStack, inventoryClickEvent.isRightClick());
                break;
            }
            case "legs_material": {
                this.b(itemStack, inventoryClickEvent.isRightClick(), nM2::ce);
                itemStack2 = this.b(itemStack, inventoryClickEvent.isRightClick());
                break;
            }
            case "boots_pattern": {
                this.a(itemStack, inventoryClickEvent.isRightClick(), nM2::cf);
                itemStack2 = this.b(itemStack, inventoryClickEvent.isRightClick());
                break;
            }
            case "boots_material": {
                this.b(itemStack, inventoryClickEvent.isRightClick(), nM2::cg);
                itemStack2 = this.b(itemStack, inventoryClickEvent.isRightClick());
                break;
            }
            case "helmet_display": {
                if (nM2.uu()) {
                    nM2.bR(vm.fr(nM2.wb()));
                    tg2 = tg.ENCHANTMENT;
                    break;
                }
                if (nM2.us() || nM2.ut()) {
                    nM2.bR(ob.d(nM2.tp(), nM2.wb()));
                    tg2 = tg.ENCHANTMENT;
                    break;
                }
                nM2.bR(this.fo(nM2.wb()));
                tg2 = tg.ENCHANTMENT;
                break;
            }
            case "chest_display": {
                if (nM2.uu()) {
                    nM2.bS(vm.fr(nM2.wc()));
                    tg2 = tg.ENCHANTMENT;
                    break;
                }
                if (nM2.us() || nM2.ut()) {
                    nM2.bS(ob.d(nM2.tp(), nM2.wc()));
                    tg2 = tg.ENCHANTMENT;
                    break;
                }
                nM2.bS(this.fo(nM2.wc()));
                tg2 = tg.ENCHANTMENT;
                break;
            }
            case "legs_display": {
                if (nM2.uu()) {
                    nM2.bT(vm.fr(nM2.wd()));
                    tg2 = tg.ENCHANTMENT;
                    break;
                }
                if (nM2.us() || nM2.ut()) {
                    nM2.bT(ob.d(nM2.tp(), nM2.wd()));
                    tg2 = tg.ENCHANTMENT;
                    break;
                }
                nM2.bT(this.fo(nM2.wd()));
                tg2 = tg.ENCHANTMENT;
                break;
            }
            case "boots_display": {
                if (nM2.uu()) {
                    nM2.bU(vm.fr(nM2.we()));
                    tg2 = tg.ENCHANTMENT;
                    break;
                }
                if (nM2.us() || nM2.ut()) {
                    nM2.bU(ob.d(nM2.tp(), nM2.we()));
                    tg2 = tg.ENCHANTMENT;
                    break;
                }
                nM2.bU(this.fo(nM2.we()));
                tg2 = tg.ENCHANTMENT;
                break;
            }
            case "helmet_piece_material": {
                nM2.bP(nM2.uu() ? vm.fu(nM2.vZ()) : this.dAZ.BE().Cn().e(nM2.vZ(), inventoryClickEvent.isRightClick()));
                tg2 = tg.MATERIAL;
                break;
            }
            case "chest_piece_material": {
                nM2.bQ(nM2.uu() ? vm.fu(nM2.wa()) : this.dAZ.BE().Cn().e(nM2.wa(), inventoryClickEvent.isRightClick()));
                tg2 = tg.MATERIAL;
                break;
            }
            case "legs_piece_material": {
                nM2.bV(nM2.uu() ? vm.fu(nM2.wf()) : this.dAZ.BE().Cn().e(nM2.wf(), inventoryClickEvent.isRightClick()));
                tg2 = tg.MATERIAL;
                break;
            }
            case "boots_piece_material": {
                nM2.bW(nM2.uu() ? vm.fu(nM2.wg()) : this.dAZ.BE().Cn().e(nM2.wg(), inventoryClickEvent.isRightClick()));
                tg2 = tg.MATERIAL;
                break;
            }
            case "totem_count": {
                boolean bl2;
                boolean bl3 = bl2 = vg2.cco == nN.NORMAL;
                if (bl2 && inventoryClickEvent.isShiftClick() && inventoryClickEvent.isLeftClick()) {
                    if (this.e(nM2, true)) {
                        int n2 = Math.max(1, this.dAZ.a(nN.NORMAL, "offhand.amount", 99));
                        nM2.bY("totem");
                        nM2.cc(n2);
                        nM2.bf(false);
                        nM2.bg(false);
                        nM2.bk(false);
                        break;
                    }
                    nM2.bY("shield");
                    nM2.cc(0);
                    nM2.bk(false);
                    break;
                }
                if ("shield".equalsIgnoreCase(nM2.wi())) break;
                int n3 = this.b(nM2.wj(), inventoryClickEvent.isRightClick());
                nM2.cc(n3);
                nM2.bY(n3 > 0 ? "totem" : "none");
                break;
            }
            case "main_hand": {
                boolean bl4;
                ItemStack itemStack3;
                ItemStack itemStack4 = nM2.wl();
                if (inventoryClickEvent.isRightClick()) {
                    nM2.r(null);
                } else if (nM2.uu() || nM2.us()) {
                    itemStack3 = this.b(inventoryClickEvent, player);
                    if (itemStack3 != null) {
                        nM2.r(itemStack3);
                        if (itemStack != null && !itemStack.getType().isAir() && this.dAZ.BE().Cn().k(itemStack.getType())) {
                            itemStack2 = itemStack.clone();
                        }
                    }
                } else if (itemStack != null && !itemStack.getType().isAir()) {
                    nM2.r(itemStack.clone());
                    itemStack2 = itemStack.clone();
                }
                itemStack3 = nM2.wl();
                boolean bl5 = bl4 = this.am(itemStack4) || this.am(itemStack3);
                if (!bl4 || Objects.equals(itemStack4, itemStack3)) break;
                tg2 = tg.SWORD;
                break;
            }
            case "back": {
                this.a(player, vg2, vb.MAIN, true);
                return;
            }
            case "finish": {
                this.a(player, vg2);
                return;
            }
            case "cancel": {
                this.a(vg2, true, true, nY.cK("template-editor.cancelled"));
                return;
            }
            default: {
                return;
            }
        }
        this.a(vg2, nM2);
        this.d(vg2);
        this.b(player, vg2, vb.INVENTORY, tg2 == null);
        if (tg2 != null) {
            this.dAZ.BH().a(player, tg2);
        }
        this.b(player, itemStack2);
    }

    private void e(Player player, vg vg2, InventoryClickEvent inventoryClickEvent) {
        if (!this.h(vg2)) {
            this.a(player, vg2, vb.MAIN, true);
            return;
        }
        nM nM2 = this.m(vg2);
        if (nM2 == null) {
            player.closeInventory();
            return;
        }
        qQ qQ2 = nM2.wQ();
        String string = this.a(vb.CPVP, inventoryClickEvent.getRawSlot());
        if (string == null) {
            return;
        }
        switch (string) {
            case "skill": {
                qQ2.Hu();
                break;
            }
            case "aggression": {
                qQ2.ai(this.a(qQ2.Hv(), inventoryClickEvent, 0.5, 2.0, 1.0, 0.1));
                break;
            }
            case "pearls": {
                qQ2.G(!qQ2.Hx());
                break;
            }
            case "pearl_cooldown": {
                qQ2.bn(this.a(qQ2.HG(), inventoryClickEvent, 1000L, 3000L, 1800L, 250L));
                break;
            }
            case "mace": {
                qQ2.H(!qQ2.Hy());
                break;
            }
            case "gapples": {
                qQ2.I(!qQ2.Hz());
                break;
            }
            case "heal_threshold": {
                qQ2.aj(this.a(qQ2.HE(), inventoryClickEvent, 0.2, 0.8, 0.4, 0.1));
                break;
            }
            case "strafe": {
                qQ2.L(!qQ2.HC());
                break;
            }
            case "obsidian": {
                qQ2.J(!qQ2.HA());
                break;
            }
            case "shield_breaker": {
                nM2.v0(!nM2.wy());
                break;
            }
            case "anchoring": {
                qQ2.M(!qQ2.HD());
                break;
            }
            case "back": {
                this.a(player, vg2, vb.MAIN, true);
                return;
            }
            case "finish": {
                this.a(player, vg2);
                return;
            }
            case "cancel": {
                this.a(vg2, true, true, nY.cK("template-editor.cancelled"));
                return;
            }
            default: {
                return;
            }
        }
        this.a(vg2, nM2);
        this.d(vg2);
        this.a(player, vg2, vb.CPVP);
    }

    private void f(Player player, vg vg2, InventoryClickEvent inventoryClickEvent) {
        if (!this.i(vg2)) {
            this.a(player, vg2, vb.MAIN, true);
            return;
        }
        nM nM2 = this.m(vg2);
        if (nM2 == null) {
            player.closeInventory();
            return;
        }
        String string = this.a(vb.MACE, inventoryClickEvent.getRawSlot());
        if (string == null) {
            return;
        }
        switch (string) {
            case "skill": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.aQ(this.b(nM2.uz(), inventoryClickEvent));
                    break;
                }
                nM2.aO(this.c(nM2.ux(), inventoryClickEvent));
                break;
            }
            case "aggression": {
                nM2.aP(this.c(nM2.uy(), inventoryClickEvent));
                break;
            }
            case "ground_pop": {
                nM2.bs(!nM2.uE());
                break;
            }
            case "pearls": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.aT(this.b(nM2.uC(), inventoryClickEvent));
                    break;
                }
                nM2.bt(!nM2.uF());
                break;
            }
            case "elytra": {
                nM2.bu(!nM2.uG());
                break;
            }
            case "shield_defense": {
                nM2.bv(!nM2.uH());
                break;
            }
            case "wind_burst_chain": {
                nM2.c1(!nM2.uN());
                break;
            }
            case "breach_swap": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.aS(this.b(nM2.uB(), inventoryClickEvent));
                    break;
                }
                nM2.c0(!nM2.uM());
                break;
            }
            case "axe_disable": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.aR(this.b(nM2.uA(), inventoryClickEvent));
                    break;
                }
                nM2.bz(!nM2.uL());
                break;
            }
            case "gapples": {
                nM2.bx(!nM2.uJ());
                break;
            }
            case "potions": {
                nM2.by(!nM2.uK());
                break;
            }
            case "counter_slam": {
                nM2.bw(!nM2.uI());
                break;
            }
            case "landing_chance": {
                nM2.d0(inventoryClickEvent.isRightClick());
                break;
            }
            case "elytra_unbreaking": {
                nM2.br(!nM2.uw());
                break;
            }
            case "back": {
                this.a(player, vg2, vb.MAIN, true);
                return;
            }
            case "finish": {
                this.a(player, vg2);
                return;
            }
            case "cancel": {
                this.a(vg2, true, true, nY.cK("template-editor.cancelled"));
                return;
            }
            default: {
                return;
            }
        }
        this.a(vg2, nM2);
        this.d(vg2);
        this.a(player, vg2, vb.MACE);
    }

    private void g(Player player, vg vg2, InventoryClickEvent inventoryClickEvent) {
        if (!this.j(vg2)) {
            this.a(player, vg2, vb.MAIN, true);
            return;
        }
        nM nM2 = this.m(vg2);
        if (nM2 == null) {
            player.closeInventory();
            return;
        }
        String string = this.a(vb.CART, inventoryClickEvent.getRawSlot());
        if (string == null) {
            return;
        }
        switch (string) {
            case "skill": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.aX(this.b(nM2.uT(), inventoryClickEvent));
                    break;
                }
                nM2.aV(this.c(nM2.uR(), inventoryClickEvent));
                break;
            }
            case "aggression": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.aY(this.b(nM2.uU(), inventoryClickEvent));
                    break;
                }
                nM2.aW(this.c(nM2.uS(), inventoryClickEvent));
                break;
            }
            case "humanization": {
                nM2.bI(this.b(nM2.vw(), inventoryClickEvent));
                break;
            }
            case "stacking": 
            case "chain_cart": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bG(this.b(nM2.vr(), inventoryClickEvent));
                    break;
                }
                nM2.k1(!nM2.vj());
                break;
            }
            case "pre_cart": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.aZ(this.b(nM2.vk(), inventoryClickEvent));
                    break;
                }
                nM2.h0(!nM2.vc());
                break;
            }
            case "pre_rail": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bA(this.b(nM2.vl(), inventoryClickEvent));
                    break;
                }
                nM2.h1(!nM2.vd());
                break;
            }
            case "insta_cart": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bB(this.b(nM2.vm(), inventoryClickEvent));
                    break;
                }
                nM2.i0(!nM2.ve());
                break;
            }
            case "crossbow": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bC(this.b(nM2.vn(), inventoryClickEvent));
                    break;
                }
                nM2.i1(!nM2.vf());
                break;
            }
            case "pearl_cart": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bD(this.b(nM2.vo(), inventoryClickEvent));
                    break;
                }
                nM2.j0(!nM2.vg());
                break;
            }
            case "block_cart": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bE(this.b(nM2.vp(), inventoryClickEvent));
                    break;
                }
                nM2.j1(!nM2.vh());
                break;
            }
            case "ledge_cart": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bF(this.b(nM2.vq(), inventoryClickEvent));
                    break;
                }
                nM2.k0(!nM2.vi());
                break;
            }
            case "pearls": {
                nM2.e1(!nM2.uX());
                break;
            }
            case "gapples": {
                nM2.f0(!nM2.uY());
                break;
            }
            case "melee_pressure": {
                nM2.f1(!nM2.uZ());
                break;
            }
            case "obsidian_platform": {
                nM2.g0(!nM2.va());
                break;
            }
            case "avoid_carts": {
                nM2.g1(!nM2.vb());
                break;
            }
            case "defensive_awareness": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bH(this.b(nM2.vs(), inventoryClickEvent));
                    break;
                }
                nM2.g1(!nM2.vb());
                break;
            }
            case "infinite_inventory": {
                nM2.l0(!nM2.vt());
                break;
            }
            case "adaptive_mind_games": {
                nM2.l1(!nM2.vv());
                break;
            }
            case "back": {
                this.a(player, vg2, vb.MAIN, true);
                return;
            }
            case "finish": {
                this.a(player, vg2);
                return;
            }
            case "cancel": {
                this.a(vg2, true, true, nY.cK("template-editor.cancelled"));
                return;
            }
            default: {
                return;
            }
        }
        this.a(vg2, nM2);
        this.d(vg2);
        this.a(player, vg2, vb.CART);
    }

    private void h(Player player, vg vg2, InventoryClickEvent inventoryClickEvent) {
        if (!this.k(vg2)) {
            this.a(player, vg2, vb.MAIN, true);
            return;
        }
        nM nM2 = this.m(vg2);
        if (nM2 == null) {
            player.closeInventory();
            return;
        }
        String string = this.a(vb.UHC, inventoryClickEvent.getRawSlot());
        if (string == null) {
            return;
        }
        switch (string) {
            case "enabled": {
                nM2.m0(true);
                break;
            }
            case "skill": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bN(this.b(nM2.vB(), inventoryClickEvent));
                    break;
                }
                nM2.bL(this.c(nM2.vz(), inventoryClickEvent));
                break;
            }
            case "aggression": {
                nM2.bM(this.c(nM2.vA(), inventoryClickEvent));
                break;
            }
            case "bow": {
                if (inventoryClickEvent.isShiftClick()) {
                    nM2.bN(this.b(nM2.vB(), inventoryClickEvent));
                    break;
                }
                nM2.m1(!nM2.vD());
                break;
            }
            case "crossbow": {
                nM2.n0(!nM2.vE());
                break;
            }
            case "lava": {
                nM2.n1(!nM2.vF());
                break;
            }
            case "water": {
                nM2.o0(!nM2.vG());
                break;
            }
            case "webs": {
                nM2.o1(!nM2.vH());
                break;
            }
            case "gapples": {
                nM2.p0(!nM2.vI());
                break;
            }
            case "axe_disable": {
                nM2.p1(!nM2.vJ());
                break;
            }
            case "shield_stun": {
                nM2.q0(!nM2.vK());
                break;
            }
            case "web_trap_frequency": {
                nM2.bO(this.b(nM2.vL(), inventoryClickEvent));
                break;
            }
            case "web_lava_frequency": {
                nM2.bP(this.b(nM2.vM(), inventoryClickEvent));
                break;
            }
            case "fullbox_frequency": {
                nM2.bQ(0);
                return;
            }
            case "melee_accuracy": {
                nM2.bR(this.b(nM2.vO(), inventoryClickEvent));
                break;
            }
            case "ranged_frequency": {
                nM2.bS(this.b(nM2.vP(), inventoryClickEvent));
                break;
            }
            case "adaptive_mind_games": {
                nM2.q1(!nM2.vQ());
                break;
            }
            case "shield_defense": {
                nM2.r0(!nM2.vR());
                break;
            }
            case "infinite_inventory": {
                nM2.r1(!nM2.vS());
                break;
            }
            case "rage": {
                nM2.s0(!nM2.vT());
                break;
            }
            case "back": {
                this.a(player, vg2, vb.MAIN, true);
                return;
            }
            case "finish": {
                this.a(player, vg2);
                return;
            }
            case "cancel": {
                this.a(vg2, true, true, nY.cK("template-editor.cancelled"));
                return;
            }
            default: {
                return;
            }
        }
        this.a(vg2, nM2);
        this.d(vg2);
        this.a(player, vg2, vb.UHC);
    }

    private int c(int n2, InventoryClickEvent inventoryClickEvent) {
        return inventoryClickEvent.isRightClick() ? (n2 + 3) % 4 : (n2 + 1) % 4;
    }

    private int b(int n2, InventoryClickEvent inventoryClickEvent) {
        int n3 = inventoryClickEvent.isRightClick() ? -5 : 5;
        return Math.max(0, Math.min(100, n2 + n3));
    }

    private void a(Player player, vg vg2, ve ve2, vb vb2) {
        this.dBc.put(player.getUniqueId(), new uY(vg2.dBm, ve2, vb2));
        player.closeInventory();
        player.sendMessage(nY.d("template-editor.prompt", "{field}", ve2.displayName));
    }

    private void a(Player player, vg vg2, uY uY2, String string) {
        switch (uY2.dBi.ordinal()) {
            case 0: {
                String string2 = string.trim();
                String string3 = this.dAZ.BJ().eU(string2);
                if (string2.isEmpty() || !this.dAZ.BJ().eV(string3)) {
                    player.sendMessage(nY.d("template-editor.invalid-key", "{key}", string));
                    this.a(player, vg2, uY2.dBj, true);
                    return;
                }
                vg2.name = string2;
                vg2.key = string3;
                break;
            }
            case 1: {
                vg2.abW = string.trim();
                break;
            }
            case 2: {
                this.a(player, vg2, uY2.dBj, string);
                return;
            }
            case 3: {
                try {
                    double d2 = Double.parseDouble(string);
                    vg2.respawnDelayTicks = Math.max(0L, Math.round(d2 * 20.0));
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    player.sendMessage(nY.d("template-editor.invalid-number", "{value}", string));
                    this.a(player, vg2, uY2.dBj, true);
                    return;
                }
            }
            case 4: {
                try {
                    double d3 = Double.parseDouble(string);
                    vg2.warmupTicks = Math.max(0L, Math.round(d3 * 20.0));
                    nM nM2 = this.m(vg2);
                    if (nM2 == null) break;
                    nM2.ad(vg2.warmupTicks);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    player.sendMessage(nY.d("template-editor.invalid-number", "{value}", string));
                    this.a(player, vg2, uY2.dBj, true);
                    return;
                }
            }
        }
        this.d(vg2);
        this.a(player, vg2, uY2.dBj, true);
    }

    private void a(Player player, vg vg2, vb vb2, String string) {
        String string2;
        String string3 = string == null ? "" : string.trim();
        boolean bl2 = string3.isEmpty() || "auto".equalsIgnoreCase(string3);
        String string4 = bl2 ? "" : string3;
        String string5 = string2 = bl2 ? "SHELDERA" : string3;
        if (!uV.fl(string2)) {
            player.sendMessage(nY.d("template-editor.invalid-skin", "{skin}", string3));
            this.a(player, vg2, vb2, true);
            return;
        }
        long l2 = ++vg2.dBt;
        vg2.dBu = true;
        player.sendMessage(nY.d("template-editor.skin-resolving", "{skin}", string2));
        this.dAZ.BD().b(vg2.dBp, () -> {
            if (vg2.PY || this.dBa.get(vg2.dBm) != vg2 || vg2.dBt != l2 || !vg2.dBu) {
                return;
            }
            vg2.dBu = false;
            this.a(vg2, nY.d("template-editor.skin-failed", "{skin}", string2), vb2);
        }, 200L);
        uk.NU().fetchSkin(string2).whenComplete((un2, throwable) -> this.dAZ.BD().c(vg2.dBp, () -> {
            if (vg2.PY || this.dBa.get(vg2.dBm) != vg2 || vg2.dBt != l2 || !vg2.dBu) {
                return;
            }
            vg2.dBu = false;
            if (throwable != null || un2 == null || !un2.CI()) {
                this.dAZ.n(() -> "Could not resolve template preview skin '" + string2 + "': " + (throwable == null ? "profile not found" : throwable.getMessage()));
                this.a(vg2, nY.d("template-editor.skin-failed", "{skin}", string2), vb2);
                return;
            }
            this.a(vg2, string4, string2, (un)un2, vb2);
        }));
    }

    private void a(vg vg2, String string, String string2, un un2, vb vb2) {
        Object object;
        ud ud2 = this.l(vg2);
        if (ud2 == null || !ud2.nv() || !((object = ud2.jw()) instanceof Player)) {
            this.a(vg2, true, true, nY.cK("template-editor.preview-lost"));
            return;
        }
        Player player = (Player)object;
        try {
            vg2.dBv = true;
            vg2.dBw = player.getEntityId();
            vg2.dBx = System.nanoTime() + 5000000000L;
            object = ud2.ag(uo.class);
            object.setFetchDefaultSkin(false);
            object.setShouldUpdateSkins(false);
            object.setSkinPersistent(string2, un2.signature() == null ? "" : un2.signature(), un2.texture());
            vg2.skinName = string;
            vg2.dBq = string2;
            vg2.dBr = un2;
            vg2.dBA = true;
            this.a(vg2, nY.d("template-editor.skin-applied", "{skin}", string2), vb2);
        }
        catch (Throwable throwable) {
            vg2.dBv = false;
            vg2.dBw = null;
            this.dAZ.getLogger().warning("Failed to apply template preview skin '" + string2 + "': " + throwable.getMessage());
            this.a(vg2, nY.d("template-editor.skin-failed", "{skin}", string2), vb2);
        }
    }

    private void a(vg vg2, String string, vb vb2) {
        Player player = Bukkit.getPlayer((UUID)vg2.dBm);
        if (player == null) {
            return;
        }
        this.dAZ.BD().c((Entity)player, () -> {
            if (!player.isOnline() || vg2.PY || this.dBa.get(vg2.dBm) != vg2) {
                return;
            }
            if (string != null && !string.isBlank()) {
                player.sendMessage(string);
            }
            this.a(player, vg2, vb2, true);
        });
    }

    static boolean fl(String string) {
        if (string == null || string.length() < 3 || string.length() > 16) {
            return false;
        }
        for (int i2 = 0; i2 < string.length(); ++i2) {
            boolean bl2;
            char c2 = string.charAt(i2);
            boolean bl3 = c2 >= 'A' && c2 <= 'Z' || c2 >= 'a' && c2 <= 'z';
            boolean bl4 = bl2 = c2 >= '0' && c2 <= '9';
            if (c2 == '_' || bl3 || bl2) continue;
            return false;
        }
        return true;
    }

    private void a(Player player, vg vg2) {
        uH uH2 = this.c(vg2);
        String string = this.dAZ.BJ().normalizeTemplateKey(uH2.getKey());
        if (!this.dAZ.BJ().eV(string)) {
            player.sendMessage(nY.d("template-editor.invalid-key", "{key}", uH2.getKey()));
            this.a(player, vg2, vb.MAIN, true);
            return;
        }
        if (this.dAZ.BJ().eT(string) && (vg2.dBn == null || !vg2.dBn.equalsIgnoreCase(string))) {
            player.sendMessage(nY.d("template-editor.key-exists", "{key}", string));
            this.a(player, vg2, vb.MAIN, true);
            return;
        }
        if (this.a(vg2, string)) {
            player.sendMessage(nY.d("template-editor.key-reserved", "{key}", string));
            this.a(player, vg2, vb.MAIN, true);
            return;
        }
        if (!this.dAZ.BJ().a(uH2, vg2.dBn)) {
            player.sendMessage(nY.d("template-editor.save-failed", "{key}", string));
            this.a(player, vg2, vb.MAIN, true);
            return;
        }
        this.a(vg2, true, true, nY.d("template-editor.saved", "{key}", string));
    }

    private uH c(vg vg2) {
        nM nM2 = Objects.requireNonNull(this.m(vg2), "Missing preview trait for template session");
        this.a(vg2, nM2);
        uH uH2 = this.dAZ.BJ().eW(vg2.key);
        uJ uJ2 = uH2.ON();
        uL uL2 = uH2.OO();
        uM uM2 = uH2.OQ();
        uQ uQ2 = uH2.OR();
        uK uK2 = uH2.OS();
        uS uS2 = uH2.OT();
        vd vd2 = vg2.dBC;
        va va2 = vg2.dBD;
        uZ uZ2 = vg2.dBE;
        vc vc2 = vg2.dBF;
        uX uX2 = vg2.dBG;
        vh vh2 = vg2.dBH;
        boolean bl2 = vg2.cco == nN.NORMAL;
        boolean bl3 = vg2.cco == nN.CPVP;
        boolean bl4 = vg2.cco == nN.MACE;
        boolean bl5 = vg2.cco == nN.CART;
        boolean bl6 = vg2.cco == nN.UHC;
        boolean bl7 = vg2.cco == nN.DUMMY;
        return new uH(vg2.key, this.am(vg2.name, vg2.key), this.am(vg2.abW, vg2.key), vg2.skinName == null ? "" : vg2.skinName.trim(), vg2.cco, false, vg2.dqG, vg2.dqH, vg2.dqI, vg2.dqJ, vg2.respawnDelayTicks, vg2.warmupTicks, new uJ(bl2 ? vd2.lookAtTarget : (bl7 ? va2.lookAtTarget : uJ2.OX()), bl2 ? vd2.followTarget : (bl7 ? va2.followTarget : uJ2.OY()), bl2 ? vd2.caH : (bl7 ? va2.caH : uJ2.tY()), bl2 ? vd2.caI : (bl7 ? va2.caI : uJ2.tZ()), bl2 ? vd2.caJ : (bl7 ? va2.caJ : uJ2.ua()), bl2 ? vd2.caK : (bl7 ? va2.caK : uJ2.ub()), bl7 && va2.caL, bl2 ? vd2.caN : (bl7 ? va2.caN : uJ2.ue()), bl2 ? vd2.drd : (bl7 ? va2.drd : uJ2.OZ()), bl2 ? vd2.dre : (bl7 ? va2.dre : uJ2.Pa()), bl2 ? vd2.caQ : (bl7 ? va2.caQ : uJ2.uh()), bl2 ? vd2.caR : (bl7 ? va2.caR : uJ2.ui()), bl2 ? vd2.caS : (bl7 ? va2.caS : uJ2.uj()), bl2 && vd2.caF), new uL(bl2 ? vd2.strafe : uL2.PF(), bl2 ? vd2.wTap : uL2.PG(), bl2 ? vd2.sTap : uL2.PH(), bl2 ? vd2.crits : uL2.PI(), bl2 ? vd2.shieldBreaker : (bl3 ? uZ2.shieldBreaker : uL2.PJ()), bl2 ? vd2.retreat : uL2.PK(), bl2 ? vd2.reachMode : uL2.PL(), bl2 ? vd2.aggression : uL2.Pd(), bl2 ? vd2.critChance : uL2.PM(), bl2 ? vd2.critSpeed : uL2.PN(), bl2 ? vd2.gappleEnabled : uL2.PO(), bl2 ? vd2.gappleHealthHearts : uL2.PP(), bl2 ? vd2.potionMode : uL2.PQ()), new uO(bl6 ? vm.fv(nM2.vZ()) : nM2.vZ(), bl6 ? vm.fv(nM2.wa()) : nM2.wa(), bl6 ? vm.fv(nM2.wf()) : nM2.wf(), bl6 ? vm.fv(nM2.wg()) : nM2.wg(), bl6 ? vm.ft(nM2.wb()) : (bl4 || bl5 ? ob.e(vg2.cco, nM2.wb()) : nM2.wb()), bl6 ? vm.ft(nM2.wc()) : (bl4 || bl5 ? ob.e(vg2.cco, nM2.wc()) : nM2.wc()), bl6 ? vm.ft(nM2.wd()) : (bl4 || bl5 ? ob.e(vg2.cco, nM2.wd()) : nM2.wd()), bl6 ? vm.ft(nM2.we()) : (bl4 || bl5 ? ob.e(vg2.cco, nM2.we()) : nM2.we()), bl6 ? "shield" : ("shield".equalsIgnoreCase(nM2.wi()) ? "shield" : (nM2.wj() <= 0 ? "none" : "totem")), bl6 ? 0 : nM2.wj(), nM2.uk(), nM2.ul(), nM2.wl(), new uI(nM2.wm(), nM2.wn()), new uI(nM2.wo(), nM2.wp()), new uI(nM2.wq(), nM2.wr()), new uI(nM2.ws(), nM2.wt())), new uM(bl3, bl3 ? uZ2.skillLevel : uM2.PR(), bl3 ? uZ2.aggressionWeight : uM2.Hv(), bl3 ? uZ2.usePearls : uM2.Hx(), bl3 ? uZ2.useMace : uM2.Hy(), bl3 ? uZ2.useGoldenApples : uM2.Hz(), bl3 ? uZ2.placeObsidian : uM2.HA(), bl3 ? uZ2.breakBlocks : uM2.HB(), bl3 ? uZ2.strafingEnabled : uM2.HC(), bl3 ? uZ2.anchoringMode : uM2.HD(), bl3 ? uZ2.healThreshold : uM2.HE(), bl3 ? uZ2.lowHpCrystalLethalReserve : uM2.HF(), bl3 ? uZ2.pearlCooldownMs : uM2.HG(), bl3 ? uZ2.cLn : uM2.HH(), bl3 ? uZ2.cLq : uM2.HJ(), bl3 ? uZ2.cLr : uM2.HK(), bl3 ? uZ2.cLs : uM2.HM(), bl3 ? uZ2.cLt : uM2.HN(), bl3 ? uZ2.cLu : uM2.HW(), bl3 ? uZ2.cLv : uM2.HO(), bl3 ? uZ2.cLw : uM2.HP(), bl3 ? uZ2.cLx : uM2.HQ(), bl3 ? uZ2.cLy : uM2.HR(), bl3 ? uZ2.cLz : uM2.HS(), bl3 ? uZ2.cLA : uM2.HT(), bl3 ? uZ2.cLB : uM2.HU()), new uQ(bl4 && vc2.enabled, bl4 ? vc2.skillLevel : uQ2.Pc(), bl4 ? vc2.aggression : uQ2.Pd(), bl4 ? vc2.aimSuccessChancePercent : uQ2.PX(), bl4 ? vc2.stunSlamSuccessChancePercent : uQ2.PY(), bl4 ? vc2.breachSwapSuccessChancePercent : uQ2.PZ(), bl4 ? vc2.pearlWindSuccessChancePercent : uQ2.Qa(), bl4 ? vc2.useGroundPop : uQ2.Qb(), bl4 ? vc2.usePearls : uQ2.Hx(), bl4 ? vc2.useElytra : uQ2.Qc(), bl4 ? vc2.useShieldDefense : uQ2.Qd(), bl4 ? vc2.useCounterSlam : uQ2.Qe(), bl4 ? vc2.useGapples : uQ2.Ph(), bl4 ? vc2.usePotions : uQ2.Qf(), bl4 ? vc2.useAxeDisable : uQ2.Qg(), bl4 ? vc2.useBreachSwap : uQ2.Qh(), bl4 ? vc2.useWindBurstChain : uQ2.Qi(), bl4 ? vc2.aerialLandingChancePercent : uQ2.Qj(), bl4 ? vc2.elytraUnbreakingThree : uQ2.Qk()), new uK(true, bl5 ? uX2.skillLevel : uK2.Pc(), bl5 ? uX2.aggression : uK2.Pd(), bl5 ? uX2.placeSuccessChancePercent : uK2.Pe(), bl5 ? uX2.igniteTimingSuccessChancePercent : uK2.Pf(), bl5 ? uX2.dro : uK2.Pg(), bl5 ? uX2.usePearls : uK2.Hx(), bl5 ? uX2.useGapples : uK2.Ph(), bl5 ? uX2.useMeleePressure : uK2.Pi(), bl5 ? uX2.useObsidianPlatform : uK2.Pj(), bl5 ? uX2.drt : uK2.Pk(), bl5 ? uX2.usePreCart : uK2.Pl(), bl5 ? uX2.usePreRail : uK2.Pm(), bl5 ? uX2.useInstaCart : uK2.Pn(), bl5 ? uX2.useCrossbow : uK2.Po(), bl5 ? uX2.usePearlCart : uK2.Pp(), bl5 ? uX2.useBlockCart : uK2.Pq(), bl5 ? uX2.useLedgeCart : uK2.Pr(), bl5 ? uX2.preCartFrequencyPercent : uK2.Pt(), bl5 ? uX2.preRailFrequencyPercent : uK2.Pu(), bl5 ? uX2.instaCartFrequencyPercent : uK2.Pv(), bl5 ? uX2.crossbowFrequencyPercent : uK2.Pw(), bl5 ? uX2.pearlCartFrequencyPercent : uK2.Px(), bl5 ? uX2.blockCartFrequencyPercent : uK2.Py(), bl5 ? uX2.ledgeCartFrequencyPercent : uK2.Pz(), bl5 ? uX2.chainCartFrequencyPercent : uK2.PA(), bl5 ? uX2.defensiveAwarenessPercent : uK2.PB(), bl5 ? uX2.infiniteInventory : uK2.PC(), bl5 ? uX2.adaptiveMindGames : uK2.PD(), bl5 ? uX2.humanizationPercent : uK2.PE()), new uS(bl6, bl6 ? vh2.skillLevel : uS2.Pc(), bl6 ? vh2.aggression : uS2.Pd(), bl6 ? vh2.bowAccuracyPercent : uS2.Qm(), bl6 ? vh2.useBow : uS2.Qn(), bl6 ? vh2.useCrossbow : uS2.Po(), bl6 ? vh2.useLava : uS2.Qo(), bl6 ? vh2.useWater : uS2.Qp(), bl6 ? vh2.useWebs : uS2.Qq(), bl6 ? vh2.useGapples : uS2.Ph(), bl6 ? vh2.useAxeDisable : uS2.Qg(), bl6 ? vh2.useShieldStun : uS2.Qr(), bl6 ? vh2.webTrapFrequencyPercent : uS2.Qs(), bl6 ? vh2.webLavaComboFrequencyPercent : uS2.Qt(), 0, bl6 ? vh2.meleeAccuracyPercent : uS2.Qv(), bl6 ? vh2.rangedFrequencyPercent : uS2.Qw(), bl6 ? vh2.adaptiveMindGames : uS2.PD(), bl6 ? vh2.useShieldDefense : uS2.Qd(), bl6 ? vh2.infiniteInventory : uS2.PC(), bl6 ? vh2.rageEnabled : uS2.Qx()));
    }

    private void d(vg vg2) {
        Entity entity;
        ud ud2 = this.l(vg2);
        nM nM2 = this.m(vg2);
        if (ud2 == null || nM2 == null) {
            return;
        }
        this.b(vg2, nM2);
        nM2.ba(true);
        nM2.v(vg2.dBm);
        nM2.s1(false);
        this.dAZ.BE().a(ud2, this.am(vg2.abW, vg2.key));
        vg2.dBA = true;
        if (ud2.nv() && (entity = ud2.jw()) instanceof Player) {
            Player player = (Player)entity;
            boolean bl2 = vg2.dBA || vg2.dBy == null || !vg2.dBy.equals(player.getEntityId());
            this.a(vg2, ud2, player, bl2);
        }
    }

    private String e(vg vg2) {
        String string = vg2.dBq == null ? "" : vg2.dBq.trim();
        return string.isEmpty() ? "SHELDERA" : string;
    }

    private void a(Player player, vg vg2, String string) {
        CompletableFuture<un> completableFuture = uk.NU().fetchSkin(string);
        un un3 = null;
        try {
            un3 = completableFuture.getNow(null);
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
        if (un3 != null && un3.CI()) {
            vg2.dBr = un3;
            vg2.dBs = true;
            this.a(player, vg2, vb.MAIN, true);
            return;
        }
        completableFuture.whenComplete((un2, throwable) -> this.dAZ.BD().c(vg2.dBp, () -> this.a(vg2, string, (un)un2)));
        this.dAZ.BD().b(vg2.dBp, () -> this.a(vg2, string, (un)null), 200L);
    }

    private void a(vg vg2, String string, un un2) {
        Player player;
        if (vg2.dBs || vg2.PY || this.dBa.get(vg2.dBm) != vg2 || !string.equalsIgnoreCase(this.e(vg2))) {
            return;
        }
        vg2.dBs = true;
        if (un2 != null && un2.CI()) {
            vg2.dBr = un2;
        }
        if ((player = Bukkit.getPlayer((UUID)vg2.dBm)) != null && player.isOnline()) {
            this.dAZ.BD().c((Entity)player, () -> {
                if (!vg2.PY && this.dBa.get(vg2.dBm) == vg2) {
                    this.a(player, vg2, vb.MAIN, true);
                }
            });
        }
    }

    private void a(vg vg2, uH uH2) {
        uH uH3 = this.dAZ.BJ().eW(vg2.key);
        vg2.dBC = vd.g(uH2.tp() == nN.NORMAL ? uH2 : uH3);
        vg2.dBD = va.e(uH2.tp() == nN.DUMMY ? uH2 : uH3);
        vg2.dBE = uZ.d(uH2.tp() == nN.CPVP ? uH2 : uH3);
        vg2.dBF = vc.f(uH2.tp() == nN.MACE ? uH2 : uH3);
        vg2.dBG = uX.c(uH2.tp() == nN.CART ? uH2 : uH3);
        vg2.dBH = vh.h(uH2.tp() == nN.UHC ? uH2 : uH3);
    }

    private void a(vg vg2, nM nM2) {
        if (vg2 == null || nM2 == null) {
            return;
        }
        switch (vg2.cco) {
            case NORMAL: {
                vg2.dBC.bc(nM2);
                break;
            }
            case DUMMY: {
                vg2.dBD.bc(nM2);
                break;
            }
            case CPVP: {
                vg2.dBE.bc(nM2);
                break;
            }
            case MACE: {
                vg2.dBF.bc(nM2);
                break;
            }
            case CART: {
                vg2.dBG.bc(nM2);
                break;
            }
            case UHC: {
                vg2.dBH.bc(nM2);
            }
        }
    }

    private void b(vg vg2, nM nM2) {
        if (vg2 == null || nM2 == null) {
            return;
        }
        nM2.a(vg2.cco);
        nM2.ad(vg2.warmupTicks);
        switch (vg2.cco) {
            case NORMAL: {
                vd vd2 = vg2.dBC;
                nM2.bb(vd2.lookAtTarget);
                nM2.bd(vd2.followTarget);
                nM2.be(vd2.caH);
                nM2.bf(vd2.caI);
                nM2.bg(vd2.caJ);
                nM2.bh(vd2.caK);
                nM2.bi(false);
                nM2.bk(vd2.caN);
                nM2.bl(vd2.drd);
                nM2.aj(vd2.dre);
                nM2.ak(vd2.caQ);
                nM2.bm(vd2.caR);
                nM2.bn(vd2.caS);
                nM2.bc(vd2.caF);
                nM2.y1(false);
                nM2.t0(vd2.strafe);
                nM2.t1(vd2.wTap);
                nM2.u0(vd2.sTap);
                nM2.u1(vd2.crits);
                nM2.v0(vd2.shieldBreaker);
                nM2.v1(vd2.retreat);
                nM2.ce(vd2.reachMode);
                nM2.cf(vd2.aggression);
                nM2.cg(vd2.critChance);
                nM2.ch(vd2.critSpeed);
                nM2.w0(vd2.gappleEnabled);
                nM2.t(vd2.gappleHealthHearts);
                nM2.cd(vd2.potionMode);
                break;
            }
            case DUMMY: {
                va va2 = vg2.dBD;
                nM2.bb(va2.lookAtTarget);
                nM2.bd(va2.followTarget);
                nM2.be(va2.caH);
                nM2.bf(va2.caI);
                nM2.bg(va2.caJ);
                nM2.bh(va2.caK);
                nM2.bi(va2.caL);
                nM2.bk(va2.caN);
                nM2.bl(va2.drd);
                nM2.aj(va2.dre);
                nM2.ak(va2.caQ);
                nM2.bm(va2.caR);
                nM2.bn(va2.caS);
                nM2.y1(false);
                nM2.bc(false);
                if (!nM2.uc()) break;
                nM2.bd(false);
                nM2.be(false);
                break;
            }
            case CPVP: {
                nM2.bb(false);
                nM2.bd(false);
                nM2.be(false);
                nM2.bf(false);
                nM2.bg(false);
                nM2.bh(false);
                nM2.bi(false);
                nM2.bk(false);
                nM2.bc(false);
                nM2.y1(true);
                qQ qQ2 = nM2.wQ();
                uZ uZ2 = vg2.dBE;
                nM2.v0(uZ2.shieldBreaker);
                qQ2.dP(uZ2.skillLevel);
                qQ2.w(uZ2.cLq, uZ2.cLr);
                qQ2.x(uZ2.cLs, uZ2.cLt);
                qQ2.bq(uZ2.cLu);
                qQ2.cH(uZ2.cLv);
                qQ2.y(uZ2.cLw, uZ2.cLx);
                qQ2.cI(uZ2.cLy);
                qQ2.z(uZ2.cLz, uZ2.cLA);
                qQ2.cJ(uZ2.cLB);
                qQ2.ai(uZ2.aggressionWeight);
                qQ2.G(uZ2.usePearls);
                qQ2.H(uZ2.useMace);
                qQ2.I(uZ2.useGoldenApples);
                qQ2.J(uZ2.placeObsidian);
                qQ2.K(uZ2.breakBlocks);
                qQ2.L(uZ2.strafingEnabled);
                qQ2.M(uZ2.anchoringMode);
                qQ2.aj(uZ2.healThreshold);
                qQ2.ak(uZ2.lowHpCrystalLethalReserve);
                qQ2.bn(uZ2.pearlCooldownMs);
                break;
            }
            case MACE: {
                vc vc2 = vg2.dBF;
                nM2.bb(false);
                nM2.bd(false);
                nM2.be(false);
                nM2.bf(false);
                nM2.bg(false);
                nM2.bh(false);
                nM2.bi(false);
                nM2.bk(true);
                nM2.bm(true);
                nM2.bc(false);
                nM2.y1(false);
                nM2.bR(ob.e(nN.MACE, nM2.wb()));
                nM2.bS(ob.e(nN.MACE, nM2.wc()));
                nM2.bT(ob.e(nN.MACE, nM2.wd()));
                nM2.bU(ob.e(nN.MACE, nM2.we()));
                nM2.bq(vc2.enabled);
                nM2.aO(vc2.skillLevel);
                nM2.aP(vc2.aggression);
                nM2.aQ(vc2.aimSuccessChancePercent);
                nM2.aR(vc2.stunSlamSuccessChancePercent);
                nM2.aS(vc2.breachSwapSuccessChancePercent);
                nM2.aT(vc2.pearlWindSuccessChancePercent);
                nM2.bs(vc2.useGroundPop);
                nM2.bt(vc2.usePearls);
                nM2.bu(vc2.useElytra);
                nM2.bv(vc2.useShieldDefense);
                nM2.bw(vc2.useCounterSlam);
                nM2.bx(vc2.useGapples);
                nM2.by(vc2.usePotions);
                nM2.bz(vc2.useAxeDisable);
                nM2.c0(vc2.useBreachSwap);
                nM2.c1(vc2.useWindBurstChain);
                nM2.aU(vc2.aerialLandingChancePercent);
                nM2.br(vc2.elytraUnbreakingThree);
                break;
            }
            case CART: {
                uX uX2 = vg2.dBG;
                nM2.bb(false);
                nM2.bd(false);
                nM2.be(false);
                nM2.bf(false);
                nM2.bg(false);
                nM2.bh(false);
                nM2.bi(false);
                nM2.bc(false);
                nM2.y1(false);
                nM2.bR(ob.e(nN.CART, nM2.wb()));
                nM2.bS(ob.e(nN.CART, nM2.wc()));
                nM2.bT(ob.e(nN.CART, nM2.wd()));
                nM2.bU(ob.e(nN.CART, nM2.we()));
                nM2.t0(true);
                nM2.t1(true);
                nM2.u1(true);
                nM2.v0(false);
                nM2.v1(true);
                nM2.cf(2);
                nM2.d1(true);
                nM2.aV(uX2.skillLevel);
                nM2.aW(uX2.aggression);
                nM2.aX(uX2.placeSuccessChancePercent);
                nM2.aY(uX2.igniteTimingSuccessChancePercent);
                nM2.e0(uX2.dro);
                nM2.e1(uX2.usePearls);
                nM2.f0(uX2.useGapples);
                nM2.f1(uX2.useMeleePressure);
                nM2.g0(uX2.useObsidianPlatform);
                nM2.g1(uX2.drt);
                nM2.h0(uX2.usePreCart);
                nM2.h1(uX2.usePreRail);
                nM2.i0(uX2.useInstaCart);
                nM2.i1(uX2.useCrossbow);
                nM2.j0(uX2.usePearlCart);
                nM2.j1(uX2.useBlockCart);
                nM2.k0(uX2.useLedgeCart);
                nM2.aZ(uX2.preCartFrequencyPercent);
                nM2.bA(uX2.preRailFrequencyPercent);
                nM2.bB(uX2.instaCartFrequencyPercent);
                nM2.bC(uX2.crossbowFrequencyPercent);
                nM2.bD(uX2.pearlCartFrequencyPercent);
                nM2.bE(uX2.blockCartFrequencyPercent);
                nM2.bF(uX2.ledgeCartFrequencyPercent);
                nM2.bG(uX2.chainCartFrequencyPercent);
                nM2.bH(uX2.defensiveAwarenessPercent);
                nM2.l0(uX2.infiniteInventory);
                nM2.l1(uX2.adaptiveMindGames);
                nM2.bI(uX2.humanizationPercent);
                break;
            }
            case UHC: {
                vh vh2 = vg2.dBH;
                nM2.bb(false);
                nM2.bd(false);
                nM2.be(false);
                nM2.bf(false);
                nM2.bg(vh2.useShieldDefense);
                nM2.bk(false);
                nM2.bh(false);
                nM2.bi(false);
                nM2.bc(false);
                nM2.y1(false);
                nM2.bP(vm.fv(nM2.vZ()));
                nM2.bQ(vm.fv(nM2.wa()));
                nM2.bV(vm.fv(nM2.wf()));
                nM2.bW(vm.fv(nM2.wg()));
                nM2.bR(vm.ft(nM2.wb()));
                nM2.bS(vm.ft(nM2.wc()));
                nM2.bT(vm.ft(nM2.wd()));
                nM2.bU(vm.ft(nM2.we()));
                nM2.bY("shield");
                nM2.cc(0);
                nM2.t0(true);
                nM2.t1(true);
                nM2.u1(true);
                nM2.v0(false);
                nM2.v1(true);
                nM2.cf(2);
                nM2.m0(true);
                nM2.bL(vh2.skillLevel);
                nM2.bM(vh2.aggression);
                nM2.bN(vh2.bowAccuracyPercent);
                nM2.m1(vh2.useBow);
                nM2.n0(vh2.useCrossbow);
                nM2.n1(vh2.useLava);
                nM2.o0(vh2.useWater);
                nM2.o1(vh2.useWebs);
                nM2.p0(vh2.useGapples);
                nM2.p1(vh2.useAxeDisable);
                nM2.q0(vh2.useShieldStun);
                nM2.bO(vh2.webTrapFrequencyPercent);
                nM2.bP(vh2.webLavaComboFrequencyPercent);
                nM2.bQ(0);
                nM2.bR(vh2.meleeAccuracyPercent);
                nM2.bS(vh2.rangedFrequencyPercent);
                nM2.q1(vh2.adaptiveMindGames);
                nM2.r0(vh2.useShieldDefense);
                nM2.r1(vh2.infiniteInventory);
                nM2.s0(vh2.rageEnabled);
            }
        }
    }

    private void a(vg vg2, nM nM2, nN nN2) {
        Entity entity;
        this.a(vg2, nM2);
        ud ud2 = this.l(vg2);
        if (ud2 != null && ud2.nv() && (entity = ud2.jw()) instanceof Player) {
            Player player = (Player)entity;
            this.dAZ.BE().Cn().a(player, nM2);
        }
        vg2.cco = nN2;
        this.dAZ.BE().a(nM2, nN2);
        this.b(vg2, nM2);
    }

    private nN l(nN nN2) {
        return switch (nN2) {
            case nN.CPVP -> nN.MACE;
            case nN.MACE -> nN.CART;
            case nN.CART -> nN.UHC;
            case nN.UHC -> nN.DUMMY;
            case nN.DUMMY -> nN.NORMAL;
            default -> nN.CPVP;
        };
    }

    private vb m(nN nN2) {
        return switch (nN2) {
            case nN.CPVP -> vb.CPVP;
            case nN.MACE -> vb.MACE;
            case nN.CART -> vb.CART;
            case nN.UHC -> vb.UHC;
            case nN.DUMMY -> vb.BEHAVIOR;
            default -> vb.COMBAT;
        };
    }

    private vb a(vg vg2, vb vb2) {
        if (vb2 == vb.BEHAVIOR && !this.f(vg2)) {
            return vb.MAIN;
        }
        if (vb2 == vb.COMBAT && !this.g(vg2)) {
            return vb.MAIN;
        }
        if (vb2 == vb.CPVP && !this.h(vg2)) {
            return vb.MAIN;
        }
        if (vb2 == vb.MACE && !this.i(vg2)) {
            return vb.MAIN;
        }
        if (vb2 == vb.CART && !this.j(vg2)) {
            return vb.MAIN;
        }
        if (vb2 == vb.UHC && !this.k(vg2)) {
            return vb.MAIN;
        }
        return vb2;
    }

    private boolean f(vg vg2) {
        return vg2 != null && vg2.cco == nN.DUMMY;
    }

    private boolean g(vg vg2) {
        return vg2 != null && vg2.cco == nN.NORMAL;
    }

    private boolean h(vg vg2) {
        return vg2 != null && vg2.cco == nN.CPVP;
    }

    private boolean i(vg vg2) {
        return vg2 != null && vg2.cco == nN.MACE;
    }

    private boolean j(vg vg2) {
        return vg2 != null && vg2.cco == nN.CART;
    }

    private boolean k(vg vg2) {
        return vg2 != null && vg2.cco == nN.UHC;
    }

    private boolean c(InventoryClickEvent inventoryClickEvent) {
        if (inventoryClickEvent.isShiftClick()) {
            return true;
        }
        if (inventoryClickEvent.getClick() == ClickType.NUMBER_KEY || inventoryClickEvent.getClick() == ClickType.DOUBLE_CLICK) {
            return true;
        }
        return switch (inventoryClickEvent.getAction()) {
            case InventoryAction.MOVE_TO_OTHER_INVENTORY, InventoryAction.HOTBAR_SWAP, InventoryAction.COLLECT_TO_CURSOR -> true;
            default -> false;
        };
    }

    private void a(vg vg2, boolean bl2, boolean bl3, String string) {
        Object object;
        Runnable runnable;
        ud ud2;
        if (vg2 == null || vg2.PY) {
            return;
        }
        vg2.PY = true;
        if (vg2.dBB != null) {
            vg2.dBB.cancel();
            vg2.dBB = null;
        }
        this.dBa.remove(vg2.dBm);
        this.dBb.remove(vg2.dBo);
        this.dBc.entrySet().removeIf(entry -> ((uY)entry.getValue()).dBh.equals(vg2.dBm));
        if (bl3) {
            this.bk(vg2.dBm);
        }
        if ((ud2 = this.l(vg2)) != null) {
            runnable = () -> this.dAZ.BE().a(ud2, oi.MANUAL);
            Entity entity = ud2.jw();
            if (entity instanceof Player && !Bukkit.isOwnedByCurrentRegion((Entity)(object = (Player)entity))) {
                this.dAZ.BD().c((Entity)object, runnable);
            } else {
                runnable.run();
            }
        }
        if (bl2 && (runnable = Bukkit.getPlayer((UUID)vg2.dBm)) != null && string != null && !string.isBlank()) {
            object = () -> uV.t((Player)runnable, string);
            if (Bukkit.isOwnedByCurrentRegion((Entity)runnable)) {
                object.run();
            } else {
                this.dAZ.BD().c((Entity)runnable, (Runnable)object);
            }
        }
    }

    private void bk(UUID uUID) {
        for (Player player : Bukkit.getOnlinePlayers()) {
            Runnable runnable = () -> {
                InventoryHolder inventoryHolder = player.getOpenInventory().getTopInventory().getHolder();
                if (inventoryHolder instanceof vf) {
                    vf vf2 = (vf)inventoryHolder;
                    if (vf2.dBk.equals(uUID)) {
                        player.closeInventory();
                    }
                }
            };
            if (Bukkit.isOwnedByCurrentRegion((Entity)player)) {
                runnable.run();
                continue;
            }
            this.dAZ.BD().c((Entity)player, runnable);
        }
    }

    private void bd(ud ud2) {
        if (ud2 == null) {
            return;
        }
        UUID uUID = this.dBb.get(ud2.mY());
        if (uUID == null) {
            return;
        }
        vg vg2 = this.dBa.get(uUID);
        if (vg2 == null || vg2.PY) {
            this.dBb.remove(ud2.mY());
            return;
        }
        this.a(vg2, true, true, nY.cK("template-editor.preview-lost"));
    }

    private boolean b(Player player, vg vg2) {
        return player.getUniqueId().equals(vg2.dBm) || player.hasPermission("practicebot.admin") || player.hasPermission(this.dAZ.Bs().yJ());
    }

    private boolean a(vg vg2, String string) {
        for (vg vg3 : this.dBa.values()) {
            if (vg2 != null && vg3.dBm.equals(vg2.dBm) || !vg3.key.equalsIgnoreCase(string) && (vg3.dBn == null || !vg3.dBn.equalsIgnoreCase(string))) continue;
            return true;
        }
        return false;
    }

    private vg be(ud ud2) {
        if (ud2 == null) {
            return null;
        }
        UUID uUID = this.dBb.get(ud2.mY());
        return uUID != null ? this.dBa.get(uUID) : null;
    }

    private ud l(vg vg2) {
        if (vg2 == null) {
            return null;
        }
        return uk.Oa().getById(vg2.dBo);
    }

    private nM m(vg vg2) {
        ud ud2 = this.l(vg2);
        return ud2 != null ? ud2.ah(nM.class) : null;
    }

    private String a(vb vb2, int n2) {
        sV sV2 = this.dAZ.Bt().ej(vb2.guiId);
        if (sV2 == null) {
            return null;
        }
        tc tc2 = sV2.cZ(n2);
        return tc2 != null ? tc2.getKey() : null;
    }

    private ItemStack b(tc tc2, Map<String, String> map, Material material) {
        return this.d(tc2, map, material);
    }

    private ItemStack b(tc tc2, String string, Map<String, String> map) {
        return this.b(tc2 == null ? null : tc2.et(string), map);
    }

    private ItemStack c(tc tc2, Map<String, String> map, Material material) {
        if (tc2 == null) {
            return null;
        }
        tc tc3 = tc2.et("runtime");
        boolean bl2 = tc2.eu("runtime") != null && tc2.eu("runtime").Mq() != null;
        return this.d(tc3, map, bl2 ? tc3.Mq() : material);
    }

    private static String C(boolean bl2) {
        return bl2 ? "enabled" : "disabled";
    }

    private ItemStack b(tc tc2, Map<String, String> map) {
        return this.d(tc2, map, tc2 != null ? tc2.Mq() : null);
    }

    private ItemStack d(tc tc2, Map<String, String> map, Material material) {
        if (tc2 == null) {
            return null;
        }
        Material material2 = material != null ? material : tc2.Mq();
        ItemStack itemStack = new ItemStack(material2, tc2.Ms());
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta == null) {
            return itemStack;
        }
        String string2 = tc2.jx();
        ArrayList<String> arrayList = new ArrayList<String>(tc2.Mr());
        if (map != null) {
            for (Map.Entry<String, String> itemFlag : map.entrySet()) {
                string2 = string2.replace(itemFlag.getKey(), itemFlag.getValue());
                arrayList.replaceAll(string -> string.replace((CharSequence)itemFlag.getKey(), (CharSequence)itemFlag.getValue()));
            }
        }
        itemMeta.setDisplayName(string2);
        itemMeta.setLore(arrayList);
        this.d(itemMeta);
        for (ItemFlag itemFlag : tc2.MA()) {
            itemMeta.addItemFlags(new ItemFlag[]{itemFlag});
        }
        if (tc2.Mt()) {
            itemMeta.addEnchant(Enchantment.UNBREAKING, 1, true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS});
        }
        if (tc2.Mz() > 0) {
            itemMeta.setCustomModelData(Integer.valueOf(tc2.Mz()));
        }
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    private ItemStack a(tc tc2, Map<String, String> map, ItemStack itemStack) {
        boolean bl2;
        if (itemStack == null || itemStack.getType().isAir()) {
            return this.b(tc2 == null ? null : tc2.et("runtime"), map);
        }
        tc tc3 = tc2 == null ? null : tc2.et("runtime");
        ItemStack itemStack2 = this.d(tc3, map, (bl2 = tc2 != null && tc2.eu("runtime") != null && tc2.eu("runtime").Mq() != null) ? tc3.Mq() : itemStack.getType());
        if (itemStack2 == null) {
            return this.ak(itemStack);
        }
        if (bl2) {
            return this.ak(itemStack2);
        }
        ItemStack itemStack3 = itemStack.clone();
        itemStack3.setAmount(itemStack2.getAmount());
        ItemMeta itemMeta = itemStack3.getItemMeta();
        ItemMeta itemMeta2 = itemStack2.getItemMeta();
        if (itemMeta == null || itemMeta2 == null) {
            return itemStack2;
        }
        itemMeta.setDisplayName(itemMeta2.getDisplayName());
        itemMeta.setLore(itemMeta2.getLore());
        this.d(itemMeta);
        for (ItemFlag itemFlag : itemMeta2.getItemFlags()) {
            itemMeta.addItemFlags(new ItemFlag[]{itemFlag});
        }
        itemMeta2.getEnchants().forEach((enchantment, n2) -> itemMeta.addEnchant(enchantment, n2.intValue(), true));
        if (itemMeta2.hasCustomModelData()) {
            itemMeta.setCustomModelData(Integer.valueOf(itemMeta2.getCustomModelData()));
        }
        itemStack3.setItemMeta(itemMeta);
        return this.ak(itemStack3);
    }

    private String fm(String string) {
        if (string == null || string.isBlank()) {
            return this.z("none-plain", "None");
        }
        return this.dAZ.BH().eE(string);
    }

    private Map<String, String> b(String string, String string2, String string3, String string4) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("{material}", this.fn(string));
        hashMap.put("{enchant}", this.fq(string2));
        hashMap.put("{trim}", (String)(string3 == null || string3.isBlank() ? this.z("none-plain", "None") : this.fm(string3) + " + " + this.fm(string4)));
        hashMap.put("{armor_edit_hint}", "\u00a7eClick to cycle enchant");
        return hashMap;
    }

    private ItemStack a(Material material, String string, List<String> list, boolean bl2) {
        ItemStack itemStack = new ItemStack(material);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta == null) {
            return itemStack;
        }
        itemMeta.setDisplayName(string);
        itemMeta.setLore(list);
        this.d(itemMeta);
        if (bl2) {
            itemMeta.addEnchant(Enchantment.UNBREAKING, 1, true);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ENCHANTS});
        }
        itemStack.setItemMeta(itemMeta);
        return itemStack;
    }

    private void bU(Player player) {
        Sound sound = this.QF();
        player.playSound(player.getLocation(), sound, 0.45f, 1.15f);
        player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 0.18f, 1.75f);
    }

    private ItemStack ak(ItemStack itemStack) {
        if (itemStack == null) {
            return null;
        }
        ItemStack itemStack2 = itemStack.clone();
        ItemMeta itemMeta = itemStack2.getItemMeta();
        if (itemMeta != null) {
            this.d(itemMeta);
            itemStack2.setItemMeta(itemMeta);
        }
        return itemStack2;
    }

    private String fn(String string) {
        String string2;
        return switch (string2 = this.dAZ.BE().Cn().cT(string)) {
            case "chain" -> "CHAIN";
            case "gold" -> "GOLD";
            default -> string2.toUpperCase(Locale.ROOT);
        };
    }

    private ItemStack c(nM nM2, boolean bl2) {
        ItemStack itemStack = nM2.wl() != null ? nM2.wl().clone() : this.dAZ.BE().Cn().BV();
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00a7c\u00a7lMain Hand");
            itemMeta.setLore(bl2 ? List.of("\u00a77Current: \u00a7f" + this.dAZ.BE().Cn().l(itemStack.getType()), "\u00a77Select a sword from cursor, hotbar or hand", "\u00a77Right-click to restore the default sword") : List.of("\u00a77Current: \u00a7f" + this.dAZ.BE().Cn().l(itemStack.getType()), "\u00a77Place any tool, weapon, or item here", "\u00a77Right-click to clear the custom item"));
            this.d(itemMeta);
            itemStack.setItemMeta(itemMeta);
        }
        return this.ak(itemStack);
    }

    private ItemStack a(ItemStack itemStack, boolean bl2) {
        if (!bl2 || itemStack == null) {
            return itemStack;
        }
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setLore(List.of("\u00a77Current: \u00a7bDIAMOND", " ", "\u00a78Locked by the UHC equipment profile."));
            this.d(itemMeta);
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private ItemStack ay(nM nM2) {
        ItemStack itemStack = nM2.wl();
        ItemStack itemStack2 = itemStack != null && this.dAZ.BE().Cn().k(itemStack.getType()) ? itemStack.clone() : this.dAZ.BE().Cn().Ca();
        ItemMeta itemMeta = itemStack2.getItemMeta();
        if (itemMeta != null) {
            itemMeta.setDisplayName("\u00a7c\u00a7lMain Hand");
            itemMeta.setLore(List.of("\u00a77Current: \u00a7f" + this.dAZ.BE().Cn().l(itemStack2.getType()), " ", "\u00a7eClick with a sword to select it", "\u00a77Hotbar-number and held-sword selection are supported", "\u00a77Right-click to restore the default UHC sword"));
            this.d(itemMeta);
            itemStack2.setItemMeta(itemMeta);
        }
        return this.ak(itemStack2);
    }

    private ItemStack QE() {
        return this.a(Material.SHIELD, "\u00a76\u00a7lOff Hand - Shield", List.of("\u00a77Current: \u00a7fShield", " ", "\u00a78Locked by the UHC equipment profile."), false);
    }

    private ItemStack a(String string, String string2, ItemStack itemStack) {
        ItemStack itemStack2 = itemStack.clone();
        ItemMeta itemMeta = itemStack2.getItemMeta();
        if (itemMeta != null) {
            ArrayList<Object> arrayList = new ArrayList<Object>();
            arrayList.add("\u00a77Enchant: \u00a7f" + this.fq(string2));
            arrayList.add("\u00a77Left-click to cycle enchant");
            arrayList.add("\u00a77Use trim slots for pattern/material");
            itemMeta.setDisplayName("\u00a7b\u00a7l" + string);
            itemMeta.setLore(arrayList);
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ARMOR_TRIM});
            itemStack2.setItemMeta(itemMeta);
        }
        return itemStack2;
    }

    private ItemStack az(nM nM2) {
        ItemStack itemStack = this.dAZ.BH().v(nM2);
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (itemMeta != null) {
            ArrayList<String> arrayList = itemMeta.hasLore() ? new ArrayList<String>(itemMeta.getLore()) : new ArrayList();
            arrayList.add(" ");
            arrayList.add("\u00a7eRight-click to clear custom sword");
            itemMeta.setLore(arrayList);
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    private ItemStack ba(nM nM2) {
        Material material = switch (nM2.wi().toLowerCase(Locale.ROOT)) {
            case "shield" -> Material.SHIELD;
            case "totem" -> Material.TOTEM_OF_UNDYING;
            default -> Material.BARRIER;
        };
        return this.a(material, "\u00a76\u00a7lOffhand Type", List.of("\u00a77Current: \u00a7f" + nM2.wi().toUpperCase(Locale.ROOT), " ", "\u00a7eClick to toggle shield/totem"), false);
    }

    private ItemStack d(nM nM2, boolean bl2) {
        boolean bl3;
        boolean bl4 = this.e(nM2, bl2);
        boolean bl5 = bl3 = nM2.wj() <= 0;
        return this.a(bl4 ? Material.SHIELD : (bl3 ? Material.BARRIER : Material.TOTEM_OF_UNDYING), bl4 ? "\u00a76\u00a7lOff Hand - Shield" : "\u00a7e\u00a7lTotem Count", bl4 ? List.of("\u00a77Current: \u00a7fShield", "\u00a7aShield equipped", " ", "\u00a7eShift + Left-click to equip a totem") : (bl2 ? List.of("\u00a77Current: \u00a7f" + nM2.wj(), bl3 ? "\u00a7cNo totem in offhand" : "\u00a7aTotem enabled", " ", "\u00a7eLeft-click to increase", "\u00a7eRight-click to decrease", "\u00a7eShift + Left-click to equip a shield") : List.of("\u00a77Current: \u00a7f" + nM2.wj(), bl3 ? "\u00a7cNo totem in offhand" : "\u00a7aTotem enabled", " ", "\u00a7eLeft-click to increase", "\u00a7eRight-click to decrease")), false);
    }

    private boolean e(nM nM2, boolean bl2) {
        return bl2 && !nM2.ue() && ("shield".equalsIgnoreCase(nM2.wi()) || nM2.tZ() || nM2.ua());
    }

    private void a(ItemStack itemStack, boolean bl2, Consumer<String> consumer) {
        if (bl2) {
            consumer.accept("");
            return;
        }
        TrimPattern trimPattern = this.dAZ.BH().ab(itemStack);
        if (trimPattern != null) {
            String string = this.dAZ.BE().Cn().a(trimPattern);
            consumer.accept(string != null ? string : "");
        }
    }

    private void b(ItemStack itemStack, boolean bl2, Consumer<String> consumer) {
        if (bl2) {
            consumer.accept("");
            return;
        }
        TrimMaterial trimMaterial = this.dAZ.BH().ac(itemStack);
        if (trimMaterial != null) {
            String string = this.dAZ.BE().Cn().a(trimMaterial);
            consumer.accept(string != null ? string : "");
        }
    }

    private int b(int n2, boolean bl2) {
        int n3 = dAY.indexOf(n2);
        if (n3 == -1) {
            return bl2 ? dAY.get(dAY.size() - 1) : dAY.get(0);
        }
        int n4 = bl2 ? (n3 - 1 + dAY.size()) % dAY.size() : (n3 + 1) % dAY.size();
        return dAY.get(n4);
    }

    private String fo(String string) {
        String string2 = string == null ? "protection" : string.toLowerCase(Locale.ROOT);
        int n2 = dAX.indexOf(string2);
        if (n2 == -1) {
            return dAX.get(0);
        }
        return dAX.get((n2 + 1) % dAX.size());
    }

    private boolean fp(String string) {
        return switch (string) {
            case "totem_count" -> true;
            default -> false;
        };
    }

    private void bb(nM nM2) {
        nM2.bY("shield");
        nM2.cc(0);
    }

    private ItemStack b(InventoryClickEvent inventoryClickEvent, Player player) {
        ItemStack itemStack = this.al(inventoryClickEvent.getCursor());
        if (itemStack != null) {
            return itemStack;
        }
        int n2 = inventoryClickEvent.getHotbarButton();
        if (n2 >= 0 && n2 < 9 && (itemStack = this.al(player.getInventory().getItem(n2))) != null) {
            return itemStack;
        }
        return this.al(player.getInventory().getItemInMainHand());
    }

    private ItemStack al(ItemStack itemStack) {
        if (itemStack == null || itemStack.getType().isAir() || !this.dAZ.BE().Cn().k(itemStack.getType())) {
            return null;
        }
        ItemStack itemStack2 = itemStack.clone();
        itemStack2.setAmount(1);
        return itemStack2;
    }

    private boolean am(ItemStack itemStack) {
        return itemStack != null && !itemStack.getType().isAir() && this.dAZ.BE().Cn().k(itemStack.getType());
    }

    private String fq(String string) {
        return switch (string == null ? "" : string.toLowerCase(Locale.ROOT)) {
            case "protection:1" -> this.z("protection-i", "&aProtection I");
            case "protection:3" -> this.z("protection-iii", "&aProtection III");
            case "protection:2" -> this.z("protection-ii", "&aProtection II");
            case "blast_protection" -> this.z("blast-protection-iv", "&6Blast Protection IV");
            case "none" -> this.z("none-plain", "None");
            default -> this.z("protection-iv", "&aProtection IV");
        };
    }

    private void d(ItemMeta itemMeta) {
        itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ARMOR_TRIM});
        try {
            itemMeta.addItemFlags(new ItemFlag[]{ItemFlag.valueOf((String)"HIDE_ADDITIONAL_TOOLTIP")});
        }
        catch (IllegalArgumentException illegalArgumentException) {
            // empty catch block
        }
    }

    private Sound QF() {
        try {
            return Sound.valueOf((String)this.dAZ.Bs().yQ().trim().toUpperCase(Locale.ROOT));
        }
        catch (Exception exception) {
            return Sound.UI_BUTTON_CLICK;
        }
    }

    private void a(ItemStack itemStack, String string, un un2) {
        String string2;
        if (itemStack == null || itemStack.getType() != Material.PLAYER_HEAD) {
            return;
        }
        ItemMeta itemMeta = itemStack.getItemMeta();
        if (!(itemMeta instanceof SkullMeta)) {
            return;
        }
        SkullMeta skullMeta = (SkullMeta)itemMeta;
        String string3 = string2 = string == null || string.isBlank() ? "SHELDERA" : string.trim();
        if (un2 != null && un2.CI()) {
            try {
                UUID uUID = un2.hQ() != null ? un2.hQ() : UUID.nameUUIDFromBytes(("PracticeBotSkin:" + string2.toLowerCase(Locale.ROOT)).getBytes(StandardCharsets.UTF_8));
                PlayerProfile playerProfile = Bukkit.createProfileExact((UUID)uUID, (String)string2);
                playerProfile.setProperty(new ProfileProperty("textures", un2.texture(), un2.signature()));
                skullMeta.setPlayerProfile(playerProfile);
                this.d((ItemMeta)skullMeta);
                itemStack.setItemMeta((ItemMeta)skullMeta);
                return;
            }
            catch (LinkageError | RuntimeException throwable) {
                // empty catch block
            }
        }
        try {
            skullMeta.setOwner(string2);
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            Player player = Bukkit.getPlayerExact((String)string2);
            if (player != null) {
                skullMeta.setOwningPlayer((OfflinePlayer)player);
            } else {
                skullMeta.setOwningPlayer(Bukkit.getOfflinePlayer((String)string2));
            }
        }
        catch (Exception exception) {
            try {
                skullMeta.setOwningPlayer(Bukkit.getOfflinePlayer((String)string2));
            }
            catch (Exception exception2) {
                // empty catch block
            }
        }
        this.d((ItemMeta)skullMeta);
        itemStack.setItemMeta((ItemMeta)skullMeta);
    }

    private ItemStack b(ItemStack itemStack, boolean bl2) {
        if (bl2 || itemStack == null || itemStack.getType().isAir()) {
            return null;
        }
        return itemStack.clone();
    }

    private void b(Player player, ItemStack itemStack) {
        if (itemStack == null) {
            return;
        }
        this.dAZ.BD().c((Entity)player, () -> player.setItemOnCursor(itemStack.clone()));
    }

    private double a(double d2, ClickType clickType, double d3, double d4, double d5, double d6) {
        if (clickType.isShiftClick()) {
            return d5;
        }
        return clickType.isRightClick() ? Math.max(d3, d2 - d6) : Math.min(d4, d2 + d6);
    }

    private double a(double d2, InventoryClickEvent inventoryClickEvent, double d3, double d4, double d5, double d6) {
        return this.a(d2, inventoryClickEvent.getClick(), d3, d4, d5, d6);
    }

    private long a(long l2, InventoryClickEvent inventoryClickEvent, long l3, long l4, long l5, long l6) {
        if (inventoryClickEvent.isShiftClick()) {
            return l5;
        }
        return inventoryClickEvent.isRightClick() ? Math.max(l3, l2 - l6) : Math.min(l4, l2 + l6);
    }

    private String am(String string, String string2) {
        String string3 = string == null ? "" : string.trim();
        return string3.isEmpty() ? string2 : string3;
    }

    private String aC(boolean bl2) {
        return bl2 ? this.z("on", "&aON") : this.z("off", "&cOFF");
    }

    private String dv(int n2) {
        return wc.cO(switch (n2) {
            case 1 -> "&cSTR II";
            case 2 -> "&cSTR II &7+ &bSPD II";
            case 3 -> "&cSTR II &7+ &bSPD II &7+ &6FIRE";
            default -> "&cDisabled";
        });
    }

    private String N(boolean bl2) {
        return bl2 ? this.z("enabled", "&a&lENABLED") : this.z("disabled", "&c&lDISABLED");
    }

    private String dS(String string) {
        if (string == null) {
            return "";
        }
        return switch (string.toUpperCase(Locale.ROOT)) {
            case "EASY" -> this.z("skill.easy", "EASY");
            case "MEDIUM" -> this.z("skill.medium", "MEDIUM");
            case "HARD" -> this.z("skill.hard", "HARD");
            case "PRO" -> this.z("skill.pro", "PRO");
            default -> string;
        };
    }

    private String z(String string, String string2) {
        return nY.z(string, string2);
    }

    private String c0(long l2) {
        return String.format(Locale.US, "%.1fs", (double)l2 / 20.0);
    }

    private static /* synthetic */ void t(Player player, String string) {
        if (player.isOnline()) {
            player.sendMessage(string);
        }
    }
}

