/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.destroystokyo.paper.event.entity.EntityRemoveFromWorldEvent
 *  io.papermc.paper.event.entity.EntityLoadCrossbowEvent
 *  org.bukkit.Bukkit
 *  org.bukkit.FluidCollisionMode
 *  org.bukkit.GameMode
 *  org.bukkit.Keyed
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.SoundCategory
 *  org.bukkit.Tag
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.entity.AbstractArrow
 *  org.bukkit.entity.AbstractArrow$PickupStatus
 *  org.bukkit.entity.Arrow
 *  org.bukkit.entity.EnderPearl
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Projectile
 *  org.bukkit.entity.ThrownPotion
 *  org.bukkit.entity.minecart.ExplosiveMinecart
 *  org.bukkit.event.Event
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.HandlerList
 *  org.bukkit.event.Listener
 *  org.bukkit.event.entity.EntityDamageByEntityEvent
 *  org.bukkit.event.entity.EntityExplodeEvent
 *  org.bukkit.event.entity.EntityShootBowEvent
 *  org.bukkit.event.entity.ExplosionPrimeEvent
 *  org.bukkit.event.entity.PotionSplashEvent
 *  org.bukkit.event.entity.ProjectileHitEvent
 *  org.bukkit.event.player.PlayerItemConsumeEvent
 *  org.bukkit.event.vehicle.VehicleDestroyEvent
 *  org.bukkit.inventory.EquipmentSlot
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.CrossbowMeta
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.inventory.meta.PotionMeta
 *  org.bukkit.plugin.Plugin
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 *  org.bukkit.projectiles.ProjectileSource
 *  org.bukkit.util.BoundingBox
 *  org.bukkit.util.RayTraceResult
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.destroystokyo.paper.event.entity.EntityRemoveFromWorldEvent;
import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.oB;
import com.sheldera.practicebot.x.oD;
import com.sheldera.practicebot.x.oG;
import com.sheldera.practicebot.x.oH;
import com.sheldera.practicebot.x.oI;
import com.sheldera.practicebot.x.oJ;
import com.sheldera.practicebot.x.oK;
import com.sheldera.practicebot.x.oL;
import com.sheldera.practicebot.x.oM;
import com.sheldera.practicebot.x.oN;
import com.sheldera.practicebot.x.oO;
import com.sheldera.practicebot.x.oQ;
import com.sheldera.practicebot.x.oR;
import com.sheldera.practicebot.x.oS;
import com.sheldera.practicebot.x.oT;
import com.sheldera.practicebot.x.oU;
import com.sheldera.practicebot.x.oV;
import com.sheldera.practicebot.x.oY;
import com.sheldera.practicebot.x.pL;
import com.sheldera.practicebot.x.pM;
import com.sheldera.practicebot.x.pO;
import com.sheldera.practicebot.x.pP;
import com.sheldera.practicebot.x.pR;
import com.sheldera.practicebot.x.pT;
import com.sheldera.practicebot.x.pZ;
import com.sheldera.practicebot.x.pa;
import com.sheldera.practicebot.x.pb;
import com.sheldera.practicebot.x.pc;
import com.sheldera.practicebot.x.pd;
import com.sheldera.practicebot.x.pe;
import com.sheldera.practicebot.x.pf;
import com.sheldera.practicebot.x.pi;
import com.sheldera.practicebot.x.pj;
import com.sheldera.practicebot.x.pk;
import com.sheldera.practicebot.x.pn;
import com.sheldera.practicebot.x.po;
import com.sheldera.practicebot.x.pp;
import com.sheldera.practicebot.x.pq;
import com.sheldera.practicebot.x.pr;
import com.sheldera.practicebot.x.ps;
import com.sheldera.practicebot.x.pt;
import com.sheldera.practicebot.x.pu;
import com.sheldera.practicebot.x.pv;
import com.sheldera.practicebot.x.pw;
import com.sheldera.practicebot.x.px;
import com.sheldera.practicebot.x.qh;
import com.sheldera.practicebot.x.qi;
import com.sheldera.practicebot.x.qj;
import com.sheldera.practicebot.x.qk;
import com.sheldera.practicebot.x.qr;
import com.sheldera.practicebot.x.tS;
import com.sheldera.practicebot.x.tU;
import com.sheldera.practicebot.x.tV;
import com.sheldera.practicebot.x.tW;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.ud;
import io.papermc.paper.event.entity.EntityLoadCrossbowEvent;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.GameMode;
import org.bukkit.Keyed;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.Tag;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.ThrownPotion;
import org.bukkit.entity.minecart.ExplosiveMinecart;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.ExplosionPrimeEvent;
import org.bukkit.event.entity.PotionSplashEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.vehicle.VehicleDestroyEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.CrossbowMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.plugin.Plugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

final class oE
implements Listener {
    private static final long cxL = 50L;
    private static final long cxM = 1610L;
    private static final long cxN = 4200L;
    private static final long cxO = 240L;
    private static final long cxP = 180L;
    private static final long cxQ = 260L;
    private static final long cxR = 850L;
    private static final long cxS = 4000L;
    private static final long cxT = 450L;
    private static final long cxU = 900L;
    private static final long cxV = 2200L;
    private static final long cxW = 650L;
    private static final long cxX = 950L;
    private static final long cxY = 1000L;
    private static final long cxZ = 1100L;
    private static final long cya = 2750L;
    private static final long cyb = 200L;
    private static final double cyc = 3.85;
    private static final double cyd = 6.75;
    private static final double cye = 3.2;
    private static final List<BlockFace> cyf = List.of(BlockFace.EAST, BlockFace.WEST, BlockFace.SOUTH, BlockFace.NORTH);
    private final PracticeBotPlugin cyg;
    private final pR cyh;
    private final tS cyi = new tS();
    private final Map<Integer, oR> cyj = new ConcurrentHashMap<Integer, oR>();
    private final Map<UUID, Integer> cyk = new ConcurrentHashMap<UUID, Integer>();
    private final Map<UUID, Integer> cyl = new ConcurrentHashMap<UUID, Integer>();
    private final Map<UUID, UUID> cym = new ConcurrentHashMap<UUID, UUID>();
    private final Map<UUID, Integer> cyn = new ConcurrentHashMap<UUID, Integer>();
    private final Map<UUID, Integer> cyo = new ConcurrentHashMap<UUID, Integer>();
    private final Map<Long, oK> cyp = new ConcurrentHashMap<Long, oK>();
    private final Map<UUID, Long> cyq = new ConcurrentHashMap<UUID, Long>();
    private final Map<UUID, Long> cyr = new ConcurrentHashMap<UUID, Long>();
    private final AtomicLong cys = new AtomicLong(1L);

    oE(PracticeBotPlugin practiceBotPlugin, pR pR2) {
        this.cyg = Objects.requireNonNull(practiceBotPlugin, "plugin");
        this.cyh = Objects.requireNonNull(pR2, "worldActions");
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)practiceBotPlugin);
    }

    private void bf(Player player) {
        pZ.bw(player);
    }

    void b(ud ud2, Player player, Player player2, nM nM2, long l2) {
        boolean bl2;
        boolean bl3;
        boolean bl4;
        boolean bl5;
        boolean bl6;
        this.bh(player);
        this.a(player, nM2, l2);
        if (ud2 != null && player != null && this.cyg.BA() != null && this.cyg.BA().cy(ud2.mY())) {
            oR oR2 = this.cyj.get(ud2.mY());
            if (oR2 != null) {
                this.d(player, oR2, l2);
            }
            this.bn(player);
            ud2.NX().cancelNavigation();
            player.setSprinting(false);
            return;
        }
        if (!this.a(ud2, player, player2, nM2)) {
            if (ud2 != null && player != null) {
                this.g(ud2, player);
            }
            return;
        }
        this.ai(ud2);
        if (ud2.NX().isNavigating()) {
            ud2.NX().cancelNavigation();
        }
        oR oR3 = this.cyj.computeIfAbsent(ud2.mY(), n2 -> {
            this.bf(player);
            return new oR(ud2.mY(), player);
        });
        oR3.skillLevel = nM2.uR();
        oR3.aggression = nM2.uS();
        this.bi(player);
        oR3.cBB = nM2.cee ? Math.max(0L, l2 - nM2.cef) : Long.MAX_VALUE;
        this.cyk.put(player.getUniqueId(), ud2.mY());
        oR3.adaptiveMindGames = nM2.vv();
        if (!player2.getUniqueId().equals(oR3.cyL)) {
            this.j(oR3);
            oR3.c(player2.getUniqueId(), l2);
        }
        this.f(oR3, l2);
        Location location = player2.getLocation();
        Vector vector = player2.getVelocity();
        oR3.cAj.a(l2, location.getX(), location.getY(), location.getZ(), vector.getX(), vector.getY(), vector.getZ(), player2.isOnGround());
        oR3.cAm = l2;
        oR3.DV();
        this.b(oR3, l2);
        this.b(player, nM2, oR3, l2);
        boolean bl7 = qi.g1(player);
        nM2.cfc = qi.h0(player);
        if (bl7) {
            this.a(ud2, player, player2, nM2, oR3, l2);
            return;
        }
        if (oR3.eating) {
            this.d(ud2, player, player2, nM2, oR3, l2);
            return;
        }
        if (this.e(ud2, player, player2, nM2, oR3, l2)) {
            return;
        }
        oI oI2 = this.b(player, player2, oR3, l2);
        oU oU2 = this.a(oR3, player, player2);
        if (oU2 != null && nM2.vb()) {
            this.d(player, oR3, l2);
            if (oI2.Dr()) {
                this.a(ud2, player, player2, nM2, oR3, oI2, true, l2);
            } else {
                this.a(ud2, player, player2, nM2, oR3, oU2, l2);
            }
            return;
        }
        double d2 = switch (nM2.uR()) {
            case 0 -> 14.0;
            case 1 -> 15.0;
            case 2 -> 16.0;
            default -> 18.0;
        };
        double d3 = this.bs(player);
        double d4 = this.h(player, player2);
        boolean bl8 = oB.a(nM2.uR(), player.getHealth(), d3, d4);
        boolean bl9 = bl6 = nM2.uY() && player.getHealth() <= d2 && d3 <= d2 + 3.0 && l2 - oR3.cBb >= 4200L && this.a(player, Material.GOLDEN_APPLE, nM2.vu(), oR3);
        if (bl6) {
            double d5 = oE.h(player.getLocation(), player2.getLocation());
            boolean bl10 = oB.a(bl8, d5, this.g(player2, player), l2 - oR3.cAn <= 450L);
            if (bl10) {
                this.d(oR3);
                this.e(oR3);
                oR3.cBc = l2 + oR3.czN.bc(450L);
                oR3.cAp = Math.max(oR3.cAp, l2 + 900L);
                oR3.cAq = Math.max(oR3.cAq, l2 + 900L);
                oR3.cAt = Math.min(oR3.cAt, l2);
            } else {
                this.a(oR3, bl8, l2);
                this.d(player, oR3, l2);
                if (l2 < oR3.cBc || l2 < oR3.cBe) {
                    this.a(ud2, player, player2, oR3, 0.2);
                    this.g(ud2, player, player2, nM2, oR3, l2);
                    return;
                }
                boolean bl11 = this.a(player, Material.ENDER_PEARL, nM2.vu(), oR3);
                boolean bl12 = this.b(player, oR3, l2);
                if (oB.a(bl8, nM2.uX(), bl11, bl12, d5) && this.a(ud2, player, player2, nM2, oR3, oI2, l2)) {
                    return;
                }
                this.d(oR3);
                if (this.a(ud2, player, nM2, oR3, l2, bl8)) {
                    this.e(oR3);
                    this.d(ud2, player, player2, nM2, oR3, l2);
                    return;
                }
            }
        } else {
            this.d(oR3);
            this.e(oR3);
        }
        if (this.b(ud2, player, player2, nM2, oR3, oI2, l2)) {
            return;
        }
        this.f(oR3);
        boolean bl13 = bl5 = oR3.cBV > 0L && l2 - oR3.cBV <= 1200L && !qh.am((Entity)player) && Math.abs(player.getVelocity().getY()) >= 0.08;
        if (bl5) {
            this.d(player, oR3, l2);
            oR3.cAs = Math.max(oR3.cAs, l2 + 180L);
            this.g(ud2, player, player2, nM2, oR3, l2);
            return;
        }
        if (oR3.cAK) {
            this.c(ud2, player, player2, nM2, oR3, l2);
            return;
        }
        if (oR3.cAl != null) {
            this.b(ud2, player, player2, nM2, oR3, l2);
            return;
        }
        if (l2 < oR3.cAs) {
            this.h(ud2, player, player2, nM2, oR3, l2);
            this.g(ud2, player, player2, nM2, oR3, l2);
            return;
        }
        if (this.f(ud2, player, player2, nM2, oR3, l2)) {
            return;
        }
        if (this.i(ud2, player, player2, nM2, oR3, l2)) {
            return;
        }
        double d6 = oE.h(player.getLocation(), player2.getLocation());
        oN oN2 = this.a(player, player2, oR3, null);
        pb pb2 = this.a(player, player2, nM2, oR3, oN2, d6);
        pc pc2 = oY.b(pb2, oR3.czO.nextDouble());
        boolean bl14 = bl4 = d6 <= 4.25 + oR3.czN.Ej() && this.b(player, player2, oR3);
        if (this.j(ud2, player, player2, nM2, oR3, l2)) {
            return;
        }
        if (this.a(ud2, player, player2, nM2, oR3, pc2.EB() == pd.EXECUTE_TECHNIQUE, l2)) {
            return;
        }
        boolean bl15 = bl3 = pc2.EE() == pe.CONTINUE && l2 - oR3.cAo >= this.l(nM2) && (nM2.uZ() || pc2.EB() == pd.EXECUTE_TECHNIQUE);
        if (bl3) {
            this.a(oR3, l2);
        }
        boolean bl16 = bl2 = pc2.EE() == pe.CONTINUE && l2 >= oR3.cAt && (bl3 || bl4 || !oB.a(true, this.a(oR3), this.b(oR3), oR3.cAo, l2));
        if (bl2) {
            if (this.a(player, player2, nM2, oR3, pc2.EC(), l2)) {
                this.a(oR3, l2);
                this.b(ud2, player, player2, nM2, oR3, l2);
                return;
            }
            oR3.cAt = l2 + this.a(oR3, false);
            if (nM2.uZ()) {
                oR3.cAq = Math.max(oR3.cAq, l2 + 850L);
                if (!this.g(ud2, player, player2, nM2, oR3, l2)) {
                    this.b(ud2, player, player2, oR3, 0.25 + (double)nM2.uS() * 0.009);
                    oR3.czQ.a(player, this.a(player, player2, nM2, oR3, l2, false), nM2.uR(), nM2.vw(), l2, oD.COMBAT);
                }
                return;
            }
        }
        if (bl3) {
            oR3.cAp = l2 + 1100L;
            if (d6 <= 3.2 && this.b(player, player2, oR3)) {
                this.g(ud2, player, player2, nM2, oR3, l2);
            } else {
                this.b(ud2, player, player2, oR3, 0.25 + (double)nM2.uS() * 0.008);
                oR3.czQ.a(player, this.a(player, player2, nM2, oR3, l2, false), nM2.uR(), nM2.vw(), l2, oD.COMBAT);
            }
            return;
        }
        if (this.k(ud2, player, player2, nM2, oR3, l2)) {
            return;
        }
        if (this.l(ud2, player, player2, nM2, oR3, l2)) {
            return;
        }
        if (this.a(player, player2, nM2, oR3, d6, l2)) {
            this.a(player, nM2, oR3, l2);
            if (oR3.cAK) {
                this.c(ud2, player, player2, nM2, oR3, l2);
                return;
            }
        }
        if (this.a(ud2, player, player2, nM2, oR3, pc2, l2)) {
            return;
        }
        this.a(ud2, player, player2, nM2, oR3, pc2.EF(), l2);
    }

    private void a(ud ud2, Player player, Player player2, nM nM2, oR oR2, long l2) {
        qk qk2;
        this.d(player, oR2, l2);
        oR2.cAy = null;
        oR2.cAB = null;
        oR2.cAR = 0L;
        if (oR2.eating && player.getHealth() >= 10.0) {
            this.e(player, oR2, l2);
        }
        if (player.getHealth() >= 10.0) {
            this.e(oR2);
        }
        if (!oR2.eating && player.getHealth() < 10.0 && nM2.uY() && l2 >= oR2.cBc && l2 - oR2.cBb >= 4200L && this.a(player, Material.GOLDEN_APPLE, nM2.vu(), oR2)) {
            this.a(ud2, player, nM2, oR2, l2, true);
        }
        double d2 = oE.h(player.getLocation(), player2.getLocation());
        Location location = this.a(player, player2, nM2, oR2, l2, false);
        if (location != null) {
            oR2.czQ.a(player, location, nM2.uR(), nM2.vw(), l2, oD.COMBAT);
        }
        boolean bl2 = oR2.eating;
        if (oR2.eating) {
            this.d(ud2, player, player2, nM2, oR2, l2);
            qk2 = qk.RETREAT;
        } else {
            this.b(player, nM2.vu(), oR2);
            this.a(ud2, player, player2, nM2, oR2, l2, false);
            qk2 = d2 <= 3.2 ? qk.STRAFE : qk.APPROACH;
        }
        qi.a(ud2, player, player2.getLocation(), nM2, qi.a(qk2, d2), oR2.czI, oR2.czN.Ee(), bl2, l2);
    }

    private boolean a(oR oR2) {
        return oR2.cBr > 0L || oR2.cBg != null || oR2.cAy != null || oR2.cAB != null;
    }

    private long b(oR oR2) {
        if (oR2.cBr > 0L) {
            return oR2.cBr;
        }
        if (oR2.cBg != null) {
            return oR2.cBi;
        }
        if (oR2.cAy != null) {
            return oR2.cAx;
        }
        return oR2.cAB == null ? 0L : oR2.cAA;
    }

    private void a(oR oR2, long l2) {
        this.d(this.ac(oR2.czM), oR2);
        oR2.cBg = null;
        oR2.cBh = 0L;
        oR2.cBi = 0L;
        oR2.cBj = 0.0f;
        oR2.cBk = 0.0f;
        oR2.cBl = 0;
        oR2.czQ.reset();
        oR2.cAy = null;
        oR2.cAx = 0L;
        oR2.cAB = null;
        oR2.cAA = 0L;
        oR2.cAC = Math.max(oR2.cAC, l2 + 500L);
    }

    private boolean a(ud ud2, Player player, Player player2, nM nM2, oR oR2, pc pc2, long l2) {
        return switch (pc2.EB()) {
            case pd.HEAL -> {
                this.a(ud2, player, player2, oR2, 0.22);
                this.g(ud2, player, player2, nM2, oR2, l2);
                yield true;
            }
            case pd.ESCAPE -> {
                double var9_8 = oE.h(player.getLocation(), player2.getLocation());
                if (nM2.uX() && var9_8 < 6.0 && this.b(player, oR2, l2) && this.a(player, player2, nM2, oR2, l2)) {
                    oR2.cAs = l2 + 180L;
                } else {
                    this.a(ud2, player, player2, oR2, 0.28);
                    this.g(ud2, player, player2, nM2, oR2, l2);
                }
                yield true;
            }
            case pd.DEFEND -> {
                this.a(ud2, player, player2, oR2, 0.22);
                this.g(ud2, player, player2, nM2, oR2, l2);
                yield true;
            }
            default -> false;
        };
    }

    void c(int n2, Player player) {
        oR oR2 = this.cyj.remove(n2);
        if (oR2 != null) {
            this.i(oR2);
        }
        if (player != null) {
            this.bn(player);
            this.cyk.remove(player.getUniqueId());
            player.setSprinting(false);
            this.bh(player);
        }
        this.cyh.cw(n2);
    }

    void g(ud ud2, Player player) {
        if (ud2 == null) {
            return;
        }
        oR oR2 = this.cyj.remove(ud2.mY());
        if (oR2 != null) {
            this.i(oR2);
        }
        if (player != null) {
            this.cyk.remove(player.getUniqueId());
            this.bn(player);
            player.setSprinting(false);
            this.bh(player);
        }
        ud2.NX().cancelNavigation();
        this.cyh.cw(ud2.mY());
    }

    void cw(int n2) {
        oR oR2 = this.cyj.remove(n2);
        if (oR2 != null) {
            this.cyk.remove(oR2.czM);
            this.i(oR2);
        }
        this.cyh.cw(n2);
    }

    void b(ud ud2, Player player, UUID uUID, Location location, long l2) {
        if (ud2 == null || player == null || uUID == null || location == null) {
            return;
        }
        oR oR2 = this.cyj.get(ud2.mY());
        if (oR2 == null || oR2.cyL == null || !oR2.cyL.equals(uUID)) {
            return;
        }
        oR2.cAj = new pL();
        oR2.czQ.reset();
        oR2.czR.reset();
        oR2.cAB = null;
        oR2.cAA = 0L;
        oR2.cAy = null;
        oR2.cAx = 0L;
        oR2.czJ = false;
        oR2.cBE = 0L;
        oR2.cBF = null;
        oR2.cBJ = 0L;
        oR2.cBL = null;
        oR2.DW();
        oR2.DV();
        oR2.cAt = Math.min(oR2.cAt, l2 + 100L);
        oR2.cAr = Math.min(oR2.cAr, l2 + 100L);
        ud2.NX().cancelNavigation();
    }

    void Dh() {
        for (oR oR2 : new ArrayList<oR>(this.cyj.values())) {
            Player player = this.ac(oR2.czM);
            if (player != null) {
                this.bn(player);
                player.setSprinting(false);
                this.bh(player);
            }
            this.i(oR2);
        }
        this.cyj.clear();
        this.cyk.clear();
        this.cyl.clear();
        this.cym.clear();
        this.cyo.clear();
        this.cyp.clear();
        this.cyq.clear();
        this.cyr.clear();
        this.cyn.clear();
        this.cyh.Dh();
        HandlerList.unregisterAll((Listener)this);
    }

    private pb a(Player player, Player player2, nM nM2, oR oR2, oN oN2, double d2) {
        boolean bl2 = nM2.vu();
        pf pf2 = new pf(this.a(player, Material.RAIL, bl2), this.a(player, Material.TNT_MINECART, bl2), this.a(player, Material.OBSIDIAN, bl2), this.a(player, Material.ENDER_PEARL, bl2), this.a(player, Material.ARROW, bl2), this.a(player, bl2, oR2), this.a(player, Material.CROSSBOW, bl2, oR2), this.a(player, Material.FLINT_AND_STEEL, bl2, oR2));
        boolean bl3 = oN2 != null;
        int n2 = bl3 ? oN2.czh.getY() - player2.getLocation().getBlockY() : 0;
        pj pj2 = new pj(bl3, bl3 && oN2.czp, bl3 && oN2.czq, bl3 && oN2.czr, bl3 && oN2.czm != null, bl3 && oN2.czo, bl3 && oN2.czn != null, n2);
        boolean bl4 = this.g(player2, player);
        boolean bl5 = bl4 && d2 < 5.4 || System.currentTimeMillis() - oR2.cAn < 650L;
        boolean bl6 = player2.getVelocity().clone().setY(0.0).lengthSquared() < 0.012 || this.bq(player2);
        pa pa2 = new pa(player.getHealth(), player.getAbsorptionAmount(), this.h(player, player2), d2, this.b(player, player2, oR2), bl4, bl5, bl6, false, this.br(player), nM2.uY() && this.a(player, Material.GOLDEN_APPLE, bl2, oR2));
        return new pb(nM2.uR(), nM2.uS(), pf2, pj2, pa2);
    }

    private boolean a(Player player, Player player2, nM nM2, oR oR2, pO pO2, long l2) {
        return this.a(player, player2, nM2, oR2, pO2, l2, false);
    }

    private boolean a(Player player, Player player2, nM nM2, oR oR2, pO pO2, long l2, boolean bl2) {
        EnumMap<pO, Integer> enumMap = new EnumMap<pO, Integer>(pO.class);
        EnumMap<pO, oN> enumMap2 = new EnumMap<pO, oN>(pO.class);
        int n2 = 0;
        double d2 = oE.h(player.getLocation(), player2.getLocation());
        for (pO pO3 : pO.values()) {
            int n3;
            int n4;
            boolean bl3;
            int n5;
            if (!this.a(pO3, nM2) || (n5 = this.b(pO3, nM2)) <= 0) continue;
            oN oN2 = this.a(player, player2, oR2, pO3);
            double d3 = bl2 && oN2 != null ? Math.max(d2, Math.min(9.5, oE.a(player.getEyeLocation(), oN2.czh))) : d2;
            pb pb2 = oN2 == null ? null : this.a(player, player2, nM2, oR2, oN2, d3);
            boolean bl4 = bl3 = pb2 != null && (oY.a(pO3, pb2) || bl2 && pO3 == pO.CHAIN && oY.d(pb2));
            if (oN2 == null || pb2 == null || !bl3 || !this.a(player, nM2, oR2, pO3, oN2) || !nM2.va() && (oN2.czi != null || oN2.czk != null) || this.a(pO3, oN2).isEmpty()) continue;
            int n6 = oR2.czN.d(pO3);
            int n7 = pO3 == pO2 ? 32 : 0;
            int n8 = switch (pO3) {
                default -> throw new MatchException(null, null);
                case pO.INSTA, pO.BLOCK_CART, pO.CHAIN -> nM2.uS() * 8;
                case pO.PRE_RAIL, pO.LEDGE -> nM2.uS() * 4;
                case pO.PRE_CART, pO.XBOW, pO.PEARL_CART -> 0;
            };
            long l3 = oR2.czY.getOrDefault((Object)pO3, 0L);
            int n9 = oB.p(l3, l2);
            int n10 = n4 = pO3 == oR2.cAk ? 78 : 0;
            if (bl2) {
                switch (pO3) {
                    default: {
                        throw new MatchException(null, null);
                    }
                    case CHAIN: {
                        n3 = 58;
                        break;
                    }
                    case INSTA: 
                    case BLOCK_CART: {
                        n3 = 82;
                        break;
                    }
                    case LEDGE: 
                    case XBOW: {
                        n3 = 62;
                        break;
                    }
                    case PEARL_CART: {
                        n3 = 48;
                        break;
                    }
                    case PRE_RAIL: 
                    case PRE_CART: {
                        n3 = 34;
                        break;
                    }
                }
            } else {
                n3 = 0;
            }
            int n11 = n3;
            int n12 = Math.max(1, n5 + n6 + n7 + n8 + n9 + n11 - (bl2 ? n4 / 2 : n4));
            enumMap.put(pO3, n12);
            enumMap2.put(pO3, oN2);
            n2 += n12;
        }
        if (n2 <= 0) {
            return false;
        }
        int n13 = oR2.czO.nextInt(n2);
        for (Map.Entry entry : enumMap.entrySet()) {
            if ((n13 -= ((Integer)entry.getValue()).intValue()) >= 0) continue;
            boolean bl5 = this.a(player, player2, nM2, oR2, entry.getKey(), (oN)enumMap2.get((Object)entry.getKey()), l2);
            if (bl5) {
                this.a(oR2, entry.getKey(), l2);
            }
            return bl5;
        }
        Object object = enumMap.keySet().iterator().next();
        int n14 = this.a(player, player2, nM2, oR2, (pO)((Object)object), (oN)enumMap2.get(object), l2) ? 1 : 0;
        if (n14) {
            this.a(oR2, (pO)((Object)object), l2);
        }
        return n14 != 0;
    }

    private void a(oR oR2, pO pO2, long l2) {
        oR2.cAk = pO2;
        oR2.czY.put(pO2, l2);
        oR2.cAR = 0L;
        oR2.cAt = l2 + this.a(oR2, true);
    }

    private long a(oR oR2, boolean bl2) {
        long l2 = (bl2 ? 520L : 360L) - (long)oR2.skillLevel * 70L - (long)oR2.aggression * 55L;
        long l3 = Math.max(80L, 260L - (long)oR2.skillLevel * 35L - (long)oR2.aggression * 20L);
        return oR2.czN.bc(Math.max(120L, l2) + oR2.czO.nextLong(l3 + 1L));
    }

    private void b(oR oR2, long l2) {
        if (l2 < oR2.czP) {
            return;
        }
        if (oR2.cAl != null || oR2.cAK || oR2.eating || oR2.cBr > 0L || oR2.cBE > 0L || oR2.cBG > 0L || oR2.cBT > 0L) {
            return;
        }
        double d2 = oR2.czO.nextDouble();
        if (d2 < 0.48) {
            oR2.czI *= -1;
        } else if (d2 < 0.76) {
            oR2.czI = oR2.czN.Ef();
        }
        oR2.czP = l2 + oR2.czN.a(650L, 1450L, oR2.czO.nextDouble());
    }

    private boolean a(Player player, Player player2, nM nM2, oR oR2, pO pO2, oN oN2, long l2) {
        if (!(this.a(pO2, nM2) && this.b(pO2, nM2) > 0 && this.a(player, nM2, oR2, pO2, oN2) && (nM2.va() || oN2.czi == null && oN2.czk == null))) {
            return false;
        }
        boolean bl2 = oR2.czJ;
        List<oT> list = this.a(pO2, oN2);
        if (list.isEmpty()) {
            return false;
        }
        pn pn2 = pk.ai(nM2.uR(), nM2.uS());
        po po2 = pk.a(pn2, pO2, oR2.czN.x(oR2.czO.nextDouble()), oR2.czO.nextDouble(), oR2.czO.nextDouble());
        boolean bl3 = oR2.czO.nextInt(100) < nM2.uT();
        boolean bl4 = oR2.czO.nextInt(100) < nM2.uU();
        long l3 = switch (pO2) {
            case pO.PEARL_CART -> 8000L;
            case pO.CHAIN -> 10500L;
            case pO.XBOW -> 7000L;
            default -> 5800L;
        };
        oR2.cAl = new oS(pO2, oN2, list, po2, bl3, bl4, bl2, l2, l2 + l3);
        oR2.cAl.cCh = l2 + (long)po2.Fe() * 50L;
        oR2.czQ.reset();
        return true;
    }

    private boolean a(Player player, nM nM2, oR oR2, pO pO2, oN oN2) {
        int n2;
        boolean bl2 = nM2.vu();
        int n3 = n2 = pO2 == pO.CHAIN ? 2 : 1;
        int n4 = (oN2.czi != null ? 1 : 0) + (oN2.czk != null ? 1 : 0) + (pO2 == pO.BLOCK_CART && oN2.czm != null ? 1 : 0);
        if (!(bl2 || this.a(player, Material.TNT_MINECART, false) >= n2 && this.a(player, Material.RAIL, false) >= n3 && this.a(player, Material.OBSIDIAN, false) >= n4)) {
            return false;
        }
        if (pO2 == pO.PEARL_CART && !this.a(player, Material.ENDER_PEARL, bl2, oR2)) {
            return false;
        }
        if (pO2 == pO.XBOW) {
            return this.a(player, Material.CROSSBOW, bl2, oR2) && this.a(player, Material.FLINT_AND_STEEL, bl2, oR2) && (this.bj(player) >= 0 || this.a(player, Material.ARROW, bl2, oR2));
        }
        int n5 = pO2 == pO.CHAIN ? 2 : 1;
        return this.a(player, bl2, oR2) && this.a(player, Material.ARROW, bl2) >= n5;
    }

    private List<oT> a(pO pO2, oN oN2) {
        ArrayList<oT> arrayList = new ArrayList<oT>();
        switch (pO2) {
            case PRE_CART: {
                this.a(arrayList, oN2, false);
                arrayList.add(oT.RAIL);
                arrayList.add(oT.CART);
                arrayList.add(oT.DRAW_BOW);
                arrayList.add(oT.SHOOT_BOW);
                break;
            }
            case PRE_RAIL: {
                this.a(arrayList, oN2, false);
                arrayList.add(oT.RAIL);
                arrayList.add(oT.DRAW_BOW);
                arrayList.add(oT.SHOOT_BOW);
                arrayList.add(oT.CART);
                break;
            }
            case INSTA: {
                if (oN2.czi != null) {
                    return List.of();
                }
                arrayList.add(oT.DRAW_BOW);
                arrayList.add(oT.SHOOT_BOW);
                arrayList.add(oT.RAIL);
                arrayList.add(oT.CART);
                break;
            }
            case XBOW: {
                arrayList.add(oT.LOAD_XBOW);
                this.a(arrayList, oN2, false);
                arrayList.add(oT.RAIL);
                arrayList.add(oT.CART);
                arrayList.add(oT.FIRE);
                arrayList.add(oT.SHOOT_XBOW);
                break;
            }
            case PEARL_CART: {
                if (oN2.czi != null || oN2.czn == null) {
                    return List.of();
                }
                arrayList.add(oT.THROW_PEARL);
                arrayList.add(oT.WAIT_PEARL);
                arrayList.add(oT.DRAW_BOW);
                arrayList.add(oT.SHOOT_BOW);
                arrayList.add(oT.RAIL);
                arrayList.add(oT.CART);
                break;
            }
            case BLOCK_CART: {
                this.a(arrayList, oN2, false);
                arrayList.add(oT.DRAW_BOW);
                arrayList.add(oT.SHOOT_BOW);
                arrayList.add(oT.RAIL);
                arrayList.add(oT.CART);
                if (oN2.czm == null) break;
                arrayList.add(oT.COVER);
                break;
            }
            case LEDGE: {
                this.a(arrayList, oN2, false);
                arrayList.add(oT.RAIL);
                arrayList.add(oT.CART);
                arrayList.add(oT.DRAW_BOW);
                arrayList.add(oT.SHOOT_BOW);
                break;
            }
            case CHAIN: {
                this.a(arrayList, oN2, false);
                arrayList.add(oT.RAIL);
                arrayList.add(oT.CART);
                arrayList.add(oT.DRAW_BOW);
                arrayList.add(oT.SHOOT_BOW);
                arrayList.add(oT.WAIT_CHAIN_IMPACT);
                arrayList.add(oT.SECONDARY_SUPPORT);
                arrayList.add(oT.SECONDARY_RAIL);
                arrayList.add(oT.SECONDARY_CART);
                arrayList.add(oT.DRAW_BOW);
                arrayList.add(oT.SHOOT_BOW);
            }
        }
        arrayList.add(oT.EVADE);
        return arrayList;
    }

    private void a(List<oT> list, oN oN2, boolean bl2) {
        if (bl2 ? oN2.czk != null : oN2.czi != null) {
            list.add(bl2 ? oT.SECONDARY_SUPPORT : oT.SUPPORT);
        }
    }

    private void b(ud ud2, Player player, Player player2, nM nM2, oR oR2, long l2) {
        boolean bl2;
        boolean bl3;
        oS oS2 = oR2.cAl;
        if (oS2 == null) {
            return;
        }
        double d2 = oE.h(player.getLocation(), player2.getLocation());
        boolean bl4 = bl3 = nM2.uZ() && !oS2.cCt && d2 <= 3.2 && this.b(player, player2, oR2) && (this.g(player2, player) || l2 - oR2.cAn <= 550L);
        if (bl3) {
            this.bn(player);
            this.b(oR2, oS2, l2);
            oR2.cAl = null;
            oR2.cAK = false;
            this.c(oR2);
            oR2.cAq = l2 + 1000L + (long)nM2.uS() * 250L;
            this.g(ud2, player, player2, nM2, oR2, l2);
            return;
        }
        if (l2 > oS2.cCf || !this.a(player, player2, nM2, oR2, oS2)) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return;
        }
        if (l2 < oS2.cCh) {
            this.a(ud2, player, player2, oS2, oR2, l2);
            return;
        }
        if (oS2.index >= oS2.cBZ.size()) {
            this.c(oR2, l2);
            return;
        }
        oT oT2 = oS2.cBZ.get(oS2.index);
        pp pp2 = this.a(oT2);
        if (!oS2.cCa.b(pp2)) {
            if (oT2 == oT.CART || oT2 == oT.SECONDARY_CART) {
                player.swingMainHand();
            }
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return;
        }
        switch (oT2.ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 0: {
                boolean bl5 = this.a(ud2, player, player2, nM2, oR2, oS2, oS2.cBY.czi, oM.SUPPORT, l2);
                break;
            }
            case 1: {
                boolean bl5;
                if (oS2.cBY.czk == null || this.a(ud2, player, player2, nM2, oR2, oS2, oS2.cBY.czk, oM.SUPPORT, l2)) {
                    bl5 = true;
                    break;
                }
                bl5 = false;
                break;
            }
            case 2: {
                boolean bl5 = this.a(ud2, player, player2, nM2, oR2, oS2, oS2.cBY.czh, oM.RAIL, l2);
                break;
            }
            case 3: {
                boolean bl5 = this.a(ud2, player, player2, nM2, oR2, oS2, oS2.cBY.czj, oM.RAIL, l2);
                break;
            }
            case 4: {
                boolean bl5 = this.a(ud2, player, player2, nM2, oR2, oS2, oS2.cBY.czh, oM.CART, l2);
                break;
            }
            case 5: {
                boolean bl5 = this.a(ud2, player, player2, nM2, oR2, oS2, oS2.cBY.czj, oM.CART, l2);
                break;
            }
            case 6: {
                boolean bl5 = this.a(ud2, player, player2, nM2, oR2, oS2, this.b(player, oS2), oM.FIRE, l2);
                break;
            }
            case 7: {
                boolean bl5 = this.a(ud2, player, player2, nM2, oR2, oS2, oS2.cBY.czm, oM.SUPPORT, l2);
                break;
            }
            case 8: {
                boolean bl5 = this.b(ud2, player, player2, nM2, oR2, oS2, l2);
                break;
            }
            case 9: {
                boolean bl5 = this.a(ud2, player, player2, nM2, oR2, oS2, l2);
                break;
            }
            case 10: {
                boolean bl5 = this.a(ud2, player, player2, nM2, oR2, oS2, false, l2);
                break;
            }
            case 11: {
                boolean bl5 = this.a(ud2, player, player2, nM2, oR2, oS2, true, l2);
                break;
            }
            case 12: {
                boolean bl5 = this.c(ud2, player, player2, nM2, oR2, oS2, l2);
                break;
            }
            case 13: {
                boolean bl5 = this.d(ud2, player, player2, nM2, oR2, oS2, l2);
                break;
            }
            case 14: {
                boolean bl5 = this.e(ud2, player, player2, nM2, oR2, oS2, l2);
                break;
            }
            case 15: {
                boolean bl5 = bl2 = this.a(ud2, player, player2, oR2, oS2, l2);
            }
        }
        if (oR2.cAl != oS2) {
            return;
        }
        if (bl2) {
            ++oS2.index;
            oS2.cCi = 0L;
            oS2.cCL = null;
            oS2.cCh = l2 + this.a(oS2, oT2);
            if (oS2.index >= oS2.cBZ.size()) {
                this.c(oR2, l2);
            } else if (oS2.cCh <= l2) {
                this.b(ud2, player, player2, nM2, oR2, l2);
            }
        }
    }

    private boolean a(ud ud2, Player player, Player player2, nM nM2, oR oR2, oS oS2, Block block, oM oM2, long l2) {
        boolean bl2;
        pT pT2;
        int n2;
        if (block == null || !this.k(block)) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        if (oS2.cCi == 0L) {
            oS2.cCi = l2;
        }
        Material material = switch (oM2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> Material.OBSIDIAN;
            case 1 -> Material.RAIL;
            case 2 -> Material.TNT_MINECART;
            case 3 -> Material.FLINT_AND_STEEL;
        };
        switch (oM2.ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 0: {
                int n3 = 5;
                break;
            }
            case 1: {
                int n3 = 4;
                break;
            }
            case 2: {
                int n3;
                if (oS2.cBZ.get(oS2.index) == oT.SECONDARY_CART) {
                    n3 = 8;
                    break;
                }
                n3 = 3;
                break;
            }
            case 3: {
                int n3 = n2 = 6;
            }
        }
        if (!this.a(player, material, n2, nM2.vu(), oR2)) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        if (oE.a(player.getEyeLocation(), block) > 4.35) {
            if (oS2.cCd) {
                this.a(ud2, player, player2, oR2, l2, oS2.cCr);
                return false;
            }
            this.a(ud2, player, block.getLocation().add(0.5, 0.0, 0.5), oR2);
            if (l2 - oS2.cCi > 1650L) {
                this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            }
            return false;
        }
        ud2.NX().cancelNavigation();
        switch (oM2.ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 0: {
                pT pT3 = this.cyh.a(oR2.czL, player, block, Material.OBSIDIAN);
                break;
            }
            case 1: {
                pT pT3 = this.cyh.a(oR2.czL, player, block);
                break;
            }
            case 2: {
                pT pT3 = this.cyh.c(oR2.czL, player, block);
                break;
            }
            case 3: {
                pT pT3 = pT2 = this.cyh.b(oR2.czL, player, block);
            }
        }
        if (pT2 == null) {
            long l3;
            if (this.a(block, oM2, oR2)) {
                return true;
            }
            oR2.czQ.a(player, this.a(player, player2, nM2, oR2, l2, false), nM2.uR(), nM2.vw(), l2, oD.COMBAT);
            long l4 = l3 = oS2.cCd ? 300L : 900L;
            if (l2 - oS2.cCi > l3) {
                this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            } else if (!oS2.cCd) {
                this.a(player, block.getLocation().add(0.5, 0.4, 0.5), oR2);
            } else {
                player.setSprinting(false);
            }
            return false;
        }
        oS2.cCL = pT2;
        double d2 = oR2.czQ.a(player, pT2.Ge(), nM2.uR(), nM2.vw(), l2, oD.PLACEMENT);
        if (d2 <= 2.35) {
            oR2.czQ.a(player, pT2.Ge(), 2.5);
        }
        if (!this.cyh.a(player, pT2)) {
            if (l2 - oS2.cCi > 1200L) {
                this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            }
            return false;
        }
        if (!oS2.cCb && !oS2.cCq) {
            oS2.cCq = true;
            player.swingMainHand();
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        boolean bl3 = nM2.vu();
        switch (oM2.ordinal()) {
            case 0: {
                bl2 = this.cyh.a(oR2.czL, player, pT2, bl3, 240L);
                break;
            }
            case 1: {
                bl2 = this.cyh.b(oR2.czL, player, pT2, bl3, 180L);
                break;
            }
            case 3: {
                bl2 = this.cyh.c(oR2.czL, player, pT2, bl3, 90L);
                break;
            }
            case 2: {
                ExplosiveMinecart explosiveMinecart = this.cyh.d(oR2.czL, player, pT2, bl3, 260L);
                boolean bl4 = bl2 = explosiveMinecart != null;
                if (explosiveMinecart == null) break;
                oS2.cCr = true;
                oS2.cCg.add(explosiveMinecart.getUniqueId());
                oR2.czU.add(explosiveMinecart.getUniqueId());
                this.cyo.put(explosiveMinecart.getUniqueId(), oR2.czL);
                this.a(oR2, oS2, player2, explosiveMinecart, block, l2);
                if (oS2.cBX != pO.CHAIN || oS2.DX() != oT.CART || oS2.cCA != null) break;
                oS2.cCA = explosiveMinecart.getUniqueId();
                break;
            }
            default: {
                bl2 = false;
            }
        }
        if (!bl2) {
            if (l2 - oS2.cCi > 1350L) {
                this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            }
            return false;
        }
        if (bl3) {
            this.a(player, material, n2, oR2);
        }
        if (oS2.cBX == pO.CHAIN && (oS2.DX() == oT.SECONDARY_SUPPORT || oS2.DX() == oT.SECONDARY_RAIL || oS2.DX() == oT.SECONDARY_CART)) {
            oS2.cCF = true;
        }
        oS2.cCt = true;
        oR2.cAo = l2;
        return true;
    }

    private boolean a(ud ud2, Player player, Player player2, nM nM2, oR oR2, oS oS2, long l2) {
        float f2;
        Location location;
        if (!this.a(player, Material.BOW, 1, nM2.vu(), oR2)) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        Location location2 = this.c(oS2, player);
        if (location2 == null) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        if (oS2.cCj == 0L) {
            oS2.cCj = l2;
            oS2.cCk = px.a(oS2.cBX, player.getEyeLocation().distance(location2), nM2.uR(), oR2.czN.Ee());
            oS2.cCm = oS2.cCl = l2 + 50L;
            oS2.cCn = 0L;
            oS2.cCp = false;
            oS2.cCo = 0;
        }
        if ((location = this.a(player, location2, f2 = px.bg(oS2.cCk))) == null) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        if (!oS2.cCd) {
            this.a(ud2, player, player2, oR2, 0.055);
        } else {
            player.setSprinting(false);
        }
        oR2.czQ.a(player, location, nM2.uR(), nM2.vw(), l2, oD.PROJECTILE);
        if (!this.a(player, oS2, Material.BOW, l2)) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        if (!this.f(player, Material.BOW)) {
            return false;
        }
        int n2 = Math.max(2, (int)Math.ceil((double)oS2.cCk / 50.0));
        return this.bm(player) >= n2 && oR2.czQ.a(player, location, 3.15);
    }

    private boolean a(ud ud2, Player player, Player player2, nM nM2, oR oR2, oS oS2, boolean bl2, long l2) {
        Location location;
        int n2;
        Material material = bl2 ? Material.CROSSBOW : Material.BOW;
        int n3 = n2 = bl2 ? 2 : 1;
        if (!this.a(player, material, n2, nM2.vu(), oR2)) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        if (bl2 && this.bj(player) < 0) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        Location location2 = this.c(oS2, player);
        if (location2 == null) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        if (this.a(player, player2, location2)) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        Location location3 = location = bl2 ? location2 : this.a(player, location2, this.a(oS2, l2));
        if (location == null) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        double d2 = oR2.czQ.a(player, location, nM2.uR(), nM2.vw(), l2, oD.PROJECTILE);
        if (d2 > 3.1 || !oR2.czQ.a(player, location, 3.4)) {
            if (oS2.cCi == 0L) {
                oS2.cCi = l2;
            } else if (l2 - oS2.cCi > (bl2 ? 850L : 200L)) {
                this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            }
            return false;
        }
        this.bn(player);
        boolean bl3 = this.a(player, nM2, oR2, oS2, bl2, oS2.cCc, location2, l2);
        if (!bl3) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        if (!bl2) {
            this.a(oS2);
        }
        oS2.cCs = true;
        oS2.cCt = true;
        if (!oS2.cCc) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        return true;
    }

    private boolean b(ud ud2, Player player, Player player2, nM nM2, oR oR2, oS oS2, long l2) {
        if (this.bj(player) >= 0) {
            oR2.cAK = false;
            this.c(oR2);
            return true;
        }
        if (!oR2.cAK) {
            this.a(player, nM2, oR2, l2);
        }
        this.c(ud2, player, player2, nM2, oR2, l2);
        if (oR2.cAl != oS2) {
            return false;
        }
        return !oR2.cAK && this.bj(player) >= 0;
    }

    private void a(Player player, nM nM2, oR oR2, long l2) {
        if (this.bj(player) >= 0 || l2 < oR2.cAP || !this.a(player, Material.CROSSBOW, 2, nM2.vu(), oR2) || !this.a(player, Material.ARROW, nM2.vu(), oR2)) {
            return;
        }
        oR2.cAK = true;
        oR2.cAR = 0L;
        oR2.cAL = l2;
        oR2.cAN = oR2.cAM = l2 + 50L;
        oR2.cAO = 0L;
        oR2.cAS = 0;
        oR2.cAT = false;
    }

    private void c(ud ud2, Player player, Player player2, nM nM2, oR oR2, long l2) {
        if (!oR2.cAK) {
            return;
        }
        if (!this.a(player, Material.CROSSBOW, 2, nM2.vu(), oR2)) {
            this.a(player, oR2, l2);
            return;
        }
        Location location = this.a(player, player2, nM2, oR2, l2, false);
        oR2.czQ.a(player, location, nM2.uR(), nM2.vw(), l2, oD.COMBAT);
        if (oR2.cAl == null || !oR2.cAl.cCd) {
            this.a(ud2, player, player2, oR2, 0.055);
        } else {
            player.setSprinting(false);
        }
        double d2 = oE.h(player.getLocation(), player2.getLocation());
        if (d2 < 2.65 && this.g(player2, player)) {
            this.a(player, oR2, l2);
            this.g(ud2, player, player2, nM2, oR2, l2);
            return;
        }
        long l3 = l2 - oR2.cAL;
        if (!this.h(player, oR2, l2) || l3 > 3200L) {
            this.a(player, oR2, l2);
            return;
        }
        int n2 = this.u(player.getInventory().getItemInMainHand());
        if (!this.f(player, Material.CROSSBOW) || this.bm(player) < n2) {
            return;
        }
        if (!this.a(player, nM2, oR2)) {
            this.a(player, oR2, l2);
            return;
        }
        oR2.cAK = false;
        oR2.cAL = 0L;
        this.c(oR2);
        oR2.cAP = l2 + oR2.czN.bc(350L);
    }

    private boolean a(Player player, nM nM2, oR oR2) {
        ItemMeta itemMeta;
        int n2 = this.c(player, Material.CROSSBOW);
        if (n2 < 0) {
            return false;
        }
        ItemStack itemStack = player.getInventory().getItem(n2);
        if (itemStack == null || !(itemStack.getItemMeta() instanceof CrossbowMeta)) {
            return false;
        }
        EntityLoadCrossbowEvent entityLoadCrossbowEvent = new EntityLoadCrossbowEvent((LivingEntity)player, itemStack, EquipmentSlot.HAND);
        Bukkit.getPluginManager().callEvent((Event)entityLoadCrossbowEvent);
        if (entityLoadCrossbowEvent.isCancelled()) {
            return false;
        }
        this.bn(player);
        if (!nM2.vu() && entityLoadCrossbowEvent.shouldConsumeItem() && !this.a(player, Material.ARROW)) {
            return false;
        }
        ItemStack itemStack2 = player.getInventory().getItem(n2);
        if (itemStack2 == null || !((itemMeta = itemStack2.getItemMeta()) instanceof CrossbowMeta)) {
            return false;
        }
        CrossbowMeta crossbowMeta = (CrossbowMeta)itemMeta;
        crossbowMeta.setChargedProjectiles(List.of(new ItemStack(Material.ARROW)));
        itemStack2.setItemMeta((ItemMeta)crossbowMeta);
        player.getInventory().setItem(n2, itemStack2);
        player.getWorld().playSound(player.getLocation(), Sound.ITEM_CROSSBOW_LOADING_END, 0.7f, 1.0f);
        if (nM2.vu()) {
            this.a(player, Material.ARROW, oR2);
        }
        return true;
    }

    private void a(Player player, oR oR2, long l2) {
        this.bn(player);
        oR2.cAK = false;
        oR2.cAL = 0L;
        this.c(oR2);
        oR2.cAP = l2 + oR2.czN.bc(650L);
        oR2.cAR = 0L;
        if (oR2.cAl != null && oR2.cAl.DX() == oT.LOAD_XBOW) {
            this.b(oR2, oR2.cAl, l2);
            oR2.cAl = null;
            oR2.cAs = l2 + 250L;
        }
    }

    private void c(oR oR2) {
        oR2.cAM = 0L;
        oR2.cAN = 0L;
        oR2.cAO = 0L;
        oR2.cAS = 0;
        oR2.cAT = false;
    }

    private boolean c(ud ud2, Player player, Player player2, nM nM2, oR oR2, oS oS2, long l2) {
        Location location = oS2.cBY.czn;
        if (!this.b(player, oR2, l2)) {
            return false;
        }
        if (location == null || !this.ae(location) || !this.a(player, Material.ENDER_PEARL, 7, nM2.vu(), oR2)) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        Location location2 = location.clone().add(0.0, 0.55, 0.0);
        Vector vector = this.f(player.getEyeLocation(), location2);
        if (vector == null || !this.a(player.getEyeLocation(), vector, location2)) {
            return false;
        }
        Location location3 = player.getEyeLocation().add(vector.clone().multiply(4.0));
        oR2.czQ.a(player, location3, nM2.uR(), nM2.vw(), l2, oD.PROJECTILE);
        if (!oR2.czQ.a(player, location3, 3.25)) {
            return false;
        }
        EnderPearl enderPearl = (EnderPearl)player.launchProjectile(EnderPearl.class, vector);
        if (enderPearl == null || !enderPearl.isValid()) {
            return false;
        }
        if (!nM2.vu() && !this.a(player, Material.ENDER_PEARL)) {
            enderPearl.remove();
            return false;
        }
        player.swingMainHand();
        oS2.cCt = true;
        oS2.cCx = enderPearl.getUniqueId();
        oS2.cCy = l2;
        oS2.cCz = player.getLocation().clone();
        this.cyl.put(enderPearl.getUniqueId(), oR2.czL);
        oR2.czT.add(enderPearl.getUniqueId());
        this.c(player, oR2, l2);
        if (!this.a(player, Material.BOW, 1, nM2.vu(), oR2)) {
            return true;
        }
        oS2.cCj = l2;
        oS2.cCp = this.bl(player);
        return true;
    }

    private boolean a(ud ud2, Player player, Player player2, nM nM2, oR oR2, oI oI2, long l2) {
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        if (oR2.cBG == 0L) {
            oR2.cBG = l2;
            oR2.cBH = l2;
            oR2.czQ.reset();
        }
        if (oR2.cBI == null && l2 >= oR2.cBH) {
            oR2.cBI = oI2.Dr() ? this.d(player, player2) : this.a(player, player2, oR2);
            oR2.cBH = l2 + 180L;
        }
        if (oR2.cBI != null && this.a(player, oR2.cBI, nM2, oR2, l2)) {
            this.d(oR2);
            oR2.cAs = l2 + 250L;
            return true;
        }
        if (l2 - oR2.cBG <= 1100L) {
            if (oI2.Dr()) {
                this.a(ud2, player, oR2);
            } else {
                this.a(ud2, player, player2, oR2, 0.13);
            }
            return true;
        }
        this.d(oR2);
        return false;
    }

    private void d(oR oR2) {
        if (oR2.cBG == 0L && oR2.cBI == null) {
            return;
        }
        oR2.cBG = 0L;
        oR2.cBH = 0L;
        oR2.cBI = null;
        oR2.czQ.reset();
    }

    private boolean a(Player player, Player player2, nM nM2, oR oR2, long l2) {
        Location location = this.a(player, player2, oR2);
        return this.a(player, location, nM2, oR2, l2);
    }

    private boolean a(Player player, Location location, nM nM2, oR oR2, long l2) {
        if (!(this.b(player, oR2, l2) && location != null && this.ae(location) && this.a(player, Material.ENDER_PEARL, 7, nM2.vu(), oR2))) {
            return false;
        }
        Location location2 = location.clone().add(0.0, 0.55, 0.0);
        Vector vector = this.f(player.getEyeLocation(), location2);
        if (vector == null || !this.a(player.getEyeLocation(), vector, location2)) {
            return false;
        }
        Location location3 = player.getEyeLocation().add(vector.clone().multiply(4.0));
        oR2.czQ.a(player, location3, nM2.uR(), nM2.vw(), l2, oD.PROJECTILE);
        if (!oR2.czQ.a(player, location3, 3.35)) {
            return false;
        }
        EnderPearl enderPearl = (EnderPearl)player.launchProjectile(EnderPearl.class, vector);
        if (enderPearl == null || !enderPearl.isValid()) {
            if (enderPearl != null) {
                enderPearl.remove();
            }
            return false;
        }
        if (!nM2.vu() && !this.a(player, Material.ENDER_PEARL)) {
            enderPearl.remove();
            return false;
        }
        player.swingMainHand();
        this.cyl.put(enderPearl.getUniqueId(), oR2.czL);
        oR2.czT.add(enderPearl.getUniqueId());
        this.c(player, oR2, l2);
        if (nM2.vu()) {
            this.a(player, Material.ENDER_PEARL, oR2);
        }
        return true;
    }

    private boolean b(Player player, oR oR2, long l2) {
        return l2 - oR2.cAI >= 1000L && player.getCooldown(Material.ENDER_PEARL) <= 0;
    }

    private void c(Player player, oR oR2, long l2) {
        oR2.cAI = l2;
        player.setCooldown(Material.ENDER_PEARL, 20);
    }

    private Vector f(Location location, Location location2) {
        Vector vector = location2.toVector().subtract(location.toVector());
        double d2 = Math.hypot(vector.getX(), vector.getZ());
        if (d2 < 0.05) {
            return null;
        }
        double d3 = 1.5;
        double d4 = d3 * d3;
        double d5 = 0.03;
        double d6 = d4 * d4 - d5 * (d5 * d2 * d2 + 2.0 * vector.getY() * d4);
        if (d6 < 0.0) {
            return null;
        }
        double d7 = (d4 - Math.sqrt(d6)) / (d5 * d2);
        double d8 = d3 / Math.sqrt(1.0 + d7 * d7);
        double d9 = d8 / d2;
        return new Vector(vector.getX() * d9, d7 * d8, vector.getZ() * d9);
    }

    private boolean a(Location location, Vector vector, Location location2) {
        double d2 = oE.h(location, location2);
        double d3 = 0.0;
        for (double d4 = 0.25; d4 <= 30.0; d4 += 0.25) {
            Location location3 = location.clone().add(vector.getX() * d4, vector.getY() * d4 - 0.015 * d4 * d4, vector.getZ() * d4);
            d3 = oE.h(location, location3);
            if (d3 >= d2 - 0.35) {
                return true;
            }
            Block block = location3.getBlock();
            if (block.isPassable() && this.k(block)) continue;
            return false;
        }
        return d3 >= d2 - 0.35;
    }

    private boolean d(ud ud2, Player player, Player player2, nM nM2, oR oR2, oS oS2, long l2) {
        boolean bl2;
        Location location = this.c(oS2, player);
        if (location != null) {
            oR2.czQ.a(player, location, nM2.uR(), nM2.vw(), l2, oD.PROJECTILE);
        }
        Entity entity = oS2.cCx == null ? null : player.getWorld().getEntity(oS2.cCx);
        boolean bl3 = entity == null || !entity.isValid() || entity.isDead();
        boolean bl4 = player.getLocation().distanceSquared(oS2.cBY.czn) < 4.0 || oS2.cCz != null && player.getLocation().distanceSquared(oS2.cCz) > 9.0;
        boolean bl5 = bl2 = bl3 && bl4;
        if (bl3 && !bl4) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        if (!bl2) {
            return false;
        }
        if (oS2.cCj == 0L) {
            if (!this.a(player, Material.BOW, 1, nM2.vu(), oR2)) {
                this.a(ud2, player, player2, oR2, l2, false);
                return false;
            }
            oS2.cCj = l2;
            oS2.cCp = this.bl(player);
        }
        return l2 - oS2.cCj >= 720L;
    }

    private boolean e(ud ud2, Player player, Player player2, nM nM2, oR oR2, oS oS2, long l2) {
        oN oN2;
        Location location;
        if (oS2.cCi == 0L) {
            oS2.cCi = l2;
        }
        Location location2 = location = oS2.cCH != null ? oS2.cCH : oS2.cBY.czh.getLocation().add(0.5, 0.2, 0.5);
        if (oS2.cCd) {
            player.setSprinting(false);
        } else {
            this.a(ud2, player, location, oR2, 0.31);
        }
        oR2.czQ.a(player, this.a(player, player2, nM2, oR2, l2, false), nM2.uR(), nM2.vw(), l2, oD.COMBAT);
        this.a(oR2, oS2, l2);
        if (!oS2.cCC) {
            if (l2 - oS2.cCi > 1800L) {
                this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            }
            return false;
        }
        if (!oS2.cCD || l2 - oS2.cCG < 50L) {
            if (l2 - oS2.cCG > 900L) {
                this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            }
            return false;
        }
        if (!this.b(player, nM2, oR2)) {
            this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            return false;
        }
        oH oH2 = this.a(player2, oS2);
        if (oH2 == null && oS2.cCd && this.bq(player2)) {
            oH2 = this.a(player, player2, oS2, oR2);
        }
        boolean bl2 = nM2.va() && (nM2.vu() || this.a(player, Material.OBSIDIAN, false) > 0);
        oN oN3 = oN2 = oH2 == null ? null : this.a(player, player2, oR2, oS2, oH2, bl2);
        if (oN2 == null) {
            if (l2 - oS2.cCG > 900L) {
                this.a(ud2, player, player2, oR2, l2, oS2.cCr);
            }
            return false;
        }
        oS2.cBY = oN2;
        oS2.cCE = true;
        oS2.cCF = false;
        oS2.cCs = false;
        oS2.cCw = null;
        oS2.cCj = 0L;
        oS2.cCl = 0L;
        oS2.cCm = 0L;
        oS2.cCn = 0L;
        oS2.cCo = 0;
        oS2.cCp = false;
        oS2.cCL = null;
        oR2.czQ.reset();
        return true;
    }

    private oH a(Player player, Player player2, oS oS2, oR oR2) {
        if (oS2.cCH == null) {
            return null;
        }
        Vector vector = player2.getLocation().toVector().subtract(oS2.cCH.toVector());
        Vector vector2 = player2.getLocation().toVector().subtract(player.getLocation().toVector());
        return oE.a(vector, vector2, oR2.czI);
    }

    private void a(oR oR2, oS oS2, long l2) {
        if (!oS2.cCB || oS2.cCC || oS2.cCA == null) {
            return;
        }
        Entity entity = Bukkit.getEntity((UUID)oS2.cCA);
        if (entity != null && !Bukkit.isOwnedByCurrentRegion((Entity)entity)) {
            return;
        }
        if (entity != null && entity.isValid() && !entity.isDead()) {
            return;
        }
        oS2.cCC = true;
        oS2.cCG = l2;
        this.cyo.remove(oS2.cCA);
        oR2.czU.remove(oS2.cCA);
        oS2.cCg.remove(oS2.cCA);
        oS2.cCr = !oS2.cCg.isEmpty();
        this.cyh.ag(oS2.cCA);
    }

    private boolean b(Player player, nM nM2, oR oR2) {
        boolean bl2 = nM2.vu();
        return this.a(player, Material.RAIL, bl2) >= 1 && this.a(player, Material.TNT_MINECART, bl2) >= 1 && this.a(player, Material.ARROW, bl2) >= 1 && this.a(player, bl2, oR2);
    }

    private oH a(Player player, oS oS2) {
        if (oS2.cCI == null || oS2.cCH == null) {
            return null;
        }
        Vector vector = oS2.cCI.toVector().subtract(oS2.cCH.toVector());
        Vector vector2 = player.getLocation().toVector().subtract(oS2.cCI.toVector());
        Vector vector3 = player.getVelocity().clone();
        if (oS2.cCJ != null && oS2.cCJ.lengthSquared() > vector3.lengthSquared()) {
            vector3 = vector3.multiply(0.65).add(oS2.cCJ.clone().multiply(0.35));
        }
        return oE.a(vector, vector2, vector3);
    }

    static oH a(Vector vector, Vector vector2, Vector vector3) {
        if (!(oE.l(vector) && oE.l(vector2) && oE.l(vector3))) {
            return null;
        }
        Vector vector4 = vector.clone().setY(0.0);
        Vector vector5 = vector2.clone().setY(0.0);
        Vector vector6 = vector3.clone().setY(0.0);
        if (vector4.lengthSquared() < 0.01) {
            return null;
        }
        double d2 = vector5.length();
        double d3 = vector6.length();
        if (d2 < 0.15) {
            return null;
        }
        Vector vector7 = new Vector();
        if (d2 >= 0.15) {
            vector7.add(vector5.multiply(0.72));
        }
        if (d3 >= 0.08) {
            vector7.add(vector6.multiply(1.65));
        }
        if (vector7.lengthSquared() < 0.01) {
            return null;
        }
        vector4.normalize();
        Vector vector8 = vector7.normalize();
        if (vector8.dot(vector4) < 0.3) {
            return null;
        }
        double d4 = oE.d(0.75 + d2 * 0.7 + d3 * 2.4, 0.8, 2.25);
        return new oH(vector8, d4);
    }

    static oH a(Vector vector, Vector vector2, int n2) {
        if (!oE.l(vector) || !oE.l(vector2)) {
            return null;
        }
        Vector vector3 = vector.clone().setY(0.0);
        if (vector3.lengthSquared() < 0.01) {
            vector3 = vector2.clone().setY(0.0);
        }
        if (vector3.lengthSquared() < 0.01) {
            return null;
        }
        vector3.normalize();
        int n3 = n2 < 0 ? -1 : 1;
        Vector vector4 = new Vector(-vector3.getZ(), 0.0, vector3.getX()).multiply((double)n3 * 0.34);
        vector3.add(vector4).normalize();
        return new oH(vector3, 0.85);
    }

    private static boolean l(Vector vector) {
        return vector != null && Double.isFinite(vector.getX()) && Double.isFinite(vector.getZ());
    }

    static boolean a(UUID uUID, UUID uUID2, boolean bl2) {
        return !bl2 && uUID != null && uUID.equals(uUID2);
    }

    private oN a(Player player, Player player2, oR oR2, oS oS2, oH oH2, boolean bl2) {
        Vector vector = oH2.Dp();
        Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX()).multiply(oR2.czI);
        Location location = player2.getLocation().clone().add(vector.clone().multiply(oH2.Dq()));
        pM pM2 = new pM(location.getX(), location.getY(), location.getZ(), 0.96, 0.08, oR2.czI);
        List<Vector> list = List.of(vector2.clone().multiply(0.85), vector.clone().multiply(0.55).add(vector2.clone().multiply(0.6)), vector2.clone().multiply(-0.85), vector.clone().multiply(-0.45).add(vector2.clone().multiply(0.55)), new Vector(0.0, 0.0, 0.0));
        oO oO2 = new oO(player.getLocation(), player.getEyeLocation(), player.getBoundingBox(), player2.getLocation(), player2.getBoundingBox(), pM2);
        HashSet<Block> hashSet = new HashSet<Block>();
        oG oG2 = null;
        int n2 = (int)Math.floor(location.getY());
        for (Vector vector3 : list) {
            int n3 = (int)Math.floor(location.getX() + vector3.getX());
            int n4 = (int)Math.floor(location.getZ() + vector3.getZ());
            for (int i2 = n2 - 3; i2 <= n2 + 3; ++i2) {
                oG oG3;
                Block block = player.getWorld().getBlockAt(n3, i2, n4);
                if (!hashSet.add(block) || block.equals((Object)oS2.cBY.czh) || oE.a(oO2.czt, block) > 4.35 || (oG3 = this.a(player, block, oO2, pO.CHAIN, oR2)) == null || oG3.cyx != null && !bl2 || oG2 != null && !(oG3.cyy > oG2.cyy)) continue;
                oG2 = oG3;
            }
        }
        if (oG2 == null) {
            return null;
        }
        return new oN(oS2.cBY.czh, oS2.cBY.czi, oG2.cyw, oG2.cyx, null, oS2.cBY.czm, oS2.cBY.czn, oG2.cyA, true, oG2.cyB, oG2.cyC);
    }

    private boolean a(ud ud2, Player player, Player player2, oR oR2, oS oS2, long l2) {
        if (oS2.cCd) {
            player.setSprinting(false);
            if (oS2.cCi == 0L) {
                oS2.cCi = l2;
            }
            return l2 - oS2.cCi >= 250L;
        }
        Location location = this.a(oS2, player);
        this.a(ud2, player, location, oR2, 0.31);
        if (oS2.cCi == 0L) {
            oS2.cCi = l2;
        }
        return l2 - oS2.cCi >= 350L;
    }

    private void a(ud ud2, Player player, Player player2, oS oS2, oR oR2, long l2) {
        Block block;
        oT oT2 = oS2.DX();
        if (oS2.cCd) {
            player.setSprinting(false);
            return;
        }
        if (oT2 == oT.EVADE) {
            this.a(ud2, player, this.a(oS2, player), oR2, 0.29);
            return;
        }
        if (oT2 == oT.WAIT_CHAIN_IMPACT) {
            Location location = oS2.cCH != null ? oS2.cCH : oS2.cBY.czh.getLocation().add(0.5, 0.2, 0.5);
            this.a(ud2, player, location, oR2, 0.31);
            return;
        }
        if (oT2 == oT.DRAW_BOW || oT2 == oT.WAIT_PEARL || oT2 == oT.LOAD_XBOW) {
            if (!oS2.cCd) {
                this.a(ud2, player, player2, oR2, 0.055);
            } else {
                player.setSprinting(false);
            }
            return;
        }
        switch (oT2.ordinal()) {
            case 1: {
                Block block2 = oS2.cBY.czk;
                break;
            }
            case 3: 
            case 5: {
                Block block2 = oS2.cBY.czj;
                break;
            }
            case 0: {
                Block block2 = oS2.cBY.czi;
                break;
            }
            case 6: {
                Block block2 = oS2.cBY.czl;
                break;
            }
            case 7: {
                Block block2 = oS2.cBY.czm;
                break;
            }
            default: {
                Block block2 = block = oS2.cBY.czh;
            }
        }
        if (block != null && oE.a(player.getEyeLocation(), block) > 4.25) {
            this.a(ud2, player, block.getLocation().add(0.5, 0.0, 0.5), oR2);
        }
    }

    private Location a(oS oS2, Player player) {
        for (int i2 = oS2.cCg.size() - 1; i2 >= 0; --i2) {
            Entity entity = player.getWorld().getEntity(oS2.cCg.get(i2));
            if (!(entity instanceof ExplosiveMinecart) || !entity.isValid() || entity.isDead()) continue;
            return entity.getLocation();
        }
        Block block = oS2.cBX == pO.CHAIN && oS2.cCE && oS2.cBY.czj != null ? oS2.cBY.czj : oS2.cBY.czh;
        return block.getLocation().add(0.5, 0.2, 0.5);
    }

    private void c(oR oR2, long l2) {
        this.bn(this.ac(oR2.czM));
        this.b(oR2, oR2.cAl, l2);
        oR2.cAl = null;
        oR2.cAo = l2;
        oR2.cAs = l2 + 250L + oR2.czO.nextLong(250L);
        oR2.cAt = l2 + this.a(oR2, true);
    }

    private void a(ud ud2, Player player, Player player2, oR oR2, long l2, boolean bl2) {
        this.bn(player);
        oR2.cAK = false;
        this.c(oR2);
        this.b(oR2, oR2.cAl, l2);
        oR2.cAl = null;
        oR2.cAs = bl2 ? l2 + 600L : l2;
        oR2.cAt = l2 + this.a(oR2, false);
        if (bl2) {
            this.a(ud2, player, player2, oR2, 0.28);
        } else {
            this.g(ud2, player, player2, ud2.ah(nM.class), oR2, l2);
        }
    }

    private void d(Player player, oR oR2, long l2) {
        if (oR2.cBr > 0L) {
            this.d(player, oR2);
            oR2.cAC = Math.max(oR2.cAC, l2 + 1250L);
        }
        if (oR2.cAl != null || oR2.cAK) {
            this.bn(player);
            boolean bl2 = oR2.cAl != null && oR2.cAl.cCr;
            this.b(oR2, oR2.cAl, l2);
            oR2.cAl = null;
            oR2.cAK = false;
            this.c(oR2);
            oR2.cAs = Math.max(oR2.cAs, l2 + (bl2 ? 650L : 200L));
        }
    }

    private boolean a(ud ud2, Player player, nM nM2, oR oR2, long l2, boolean bl2) {
        if (!this.a(player, Material.GOLDEN_APPLE, 4, nM2.vu(), oR2)) {
            return false;
        }
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        oR2.eating = true;
        oR2.cAR = 0L;
        oR2.cAW = l2;
        oR2.cAX = l2 + 1610L;
        oR2.cAZ = this.a(player, Material.GOLDEN_APPLE, false);
        oR2.cBa = player.getAbsorptionAmount();
        oR2.cAV = bl2;
        oR2.cAU = this.bl(player);
        return true;
    }

    private void a(oR oR2, boolean bl2, long l2) {
        if (oR2.cBd > 0L && oR2.cBf == bl2) {
            return;
        }
        oR2.cBd = l2;
        oR2.cBf = bl2;
        oR2.cBe = l2 + oR2.czN.a(bl2 ? 0L : 55L, bl2 ? 55L : 190L, oR2.czO.nextDouble());
    }

    private void e(oR oR2) {
        oR2.cBd = 0L;
        oR2.cBe = 0L;
        oR2.cBf = false;
    }

    private void d(ud ud2, Player player, Player player2, nM nM2, oR oR2, long l2) {
        boolean bl2;
        double d2 = oE.h(player.getLocation(), player2.getLocation());
        boolean bl3 = this.g(player2, player);
        boolean bl4 = bl2 = l2 - oR2.cAn <= 450L;
        if (oB.a(oR2.cAV, d2, bl3, bl2)) {
            this.e(player, oR2, l2);
            if (!this.g(ud2, player, player2, nM2, oR2, l2)) {
                this.b(ud2, player, player2, oR2, 0.25 + (double)nM2.uS() * 0.009);
                oR2.czQ.a(player, this.a(player, player2, nM2, oR2, l2, false), nM2.uR(), nM2.vw(), l2, oD.COMBAT);
            }
            return;
        }
        this.a(ud2, player, player2, oR2, 0.055);
        oR2.czQ.a(player, this.a(player, player2, nM2, oR2, l2, false), nM2.uR(), nM2.vw(), l2, oD.COMBAT);
        if (l2 < oR2.cAX) {
            if (!this.f(player, Material.GOLDEN_APPLE) && l2 - oR2.cAW > 120L && l2 - oR2.cAY > 160L) {
                oR2.cAY = l2;
                oR2.cAU |= this.bl(player);
            }
            if (!oR2.cAU && (l2 - oR2.cAW) / 240L != (l2 - oR2.cAW - 50L) / 240L) {
                player.getWorld().playSound(player.getLocation(), Sound.ENTITY_GENERIC_EAT, 0.48f, 0.94f + oR2.czO.nextFloat() * 0.12f);
            }
            return;
        }
        boolean bl5 = false;
        boolean bl6 = false;
        if (oR2.cAU && this.f(player, Material.GOLDEN_APPLE)) {
            bl6 = true;
            try {
                player.completeUsingActiveItem();
                bl5 = this.a(player, Material.GOLDEN_APPLE, false) < oR2.cAZ || player.getAbsorptionAmount() > oR2.cBa + 0.25;
            }
            catch (RuntimeException runtimeException) {
                oR2.cAU = false;
            }
        } else if (oR2.cAU) {
            oR2.cAU = false;
        }
        if (!(bl5 || oR2.cAU || bl6)) {
            bl5 = this.b(player, nM2.vu());
        }
        this.bn(player);
        oR2.eating = false;
        oR2.cAU = false;
        oR2.cAV = false;
        this.e(oR2);
        oR2.cBb = bl5 ? l2 : oR2.cBb;
        oR2.cAs = l2 + (bl5 ? 650L : 250L);
        if (nM2.vu()) {
            this.a(player, Material.GOLDEN_APPLE, oR2);
        }
    }

    private void e(Player player, oR oR2, long l2) {
        this.bn(player);
        oR2.eating = false;
        oR2.cAU = false;
        oR2.cAV = false;
        oR2.cAZ = 0;
        oR2.cBa = 0.0;
        oR2.cAs = Math.min(oR2.cAs, l2);
        this.e(oR2);
        oR2.cBc = l2 + oR2.czN.bc(650L);
        oR2.cAp = Math.max(oR2.cAp, l2 + 1100L);
        oR2.cAq = Math.max(oR2.cAq, l2 + 1100L);
        oR2.cAr = l2;
        oR2.cAt = Math.min(oR2.cAt, l2);
        oR2.czQ.reset();
    }

    private boolean b(Player player, boolean bl2) {
        PlayerItemConsumeEvent playerItemConsumeEvent = new PlayerItemConsumeEvent(player, new ItemStack(Material.GOLDEN_APPLE), EquipmentSlot.HAND);
        Bukkit.getPluginManager().callEvent((Event)playerItemConsumeEvent);
        if (playerItemConsumeEvent.isCancelled() || !bl2 && !this.a(player, Material.GOLDEN_APPLE)) {
            return false;
        }
        player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1, false, true, true));
        player.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 2400, 0, false, true, true));
        pZ.bv(player);
        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_PLAYER_BURP, 0.55f, 1.0f);
        return true;
    }

    private boolean a(Player player, nM nM2, oR oR2, oS oS2, boolean bl2, boolean bl3, Location location, long l2) {
        ItemStack itemStack;
        Arrow arrow;
        Vector vector;
        Vector vector2;
        Vector vector3;
        float f2;
        boolean bl4;
        Material material;
        ItemStack itemStack2 = player.getInventory().getItemInMainHand();
        Material material2 = material = bl2 ? Material.CROSSBOW : Material.BOW;
        if (itemStack2 == null || itemStack2.getType() != material) {
            return false;
        }
        boolean bl5 = bl4 = !nM2.vu() && !bl2;
        if (bl4 && !this.a(player, Material.ARROW, false, oR2)) {
            return false;
        }
        Vector vector4 = location.toVector().subtract(player.getEyeLocation().toVector());
        if (vector4.lengthSquared() < 0.01) {
            return false;
        }
        float f3 = f2 = bl2 ? 1.0f : this.a(oS2, l2);
        if (!bl2 && f2 < 0.1f) {
            return false;
        }
        Vector vector5 = vector3 = bl2 ? vector4.normalize().multiply(3.15) : px.b(vector4, f2);
        if (vector3 == null || vector3.lengthSquared() < 0.01) {
            return false;
        }
        if (!bl3) {
            double d2 = vector3.length();
            vector2 = vector3.clone().normalize();
            vector = new Vector(-vector2.getZ(), 0.0, vector2.getX());
            if (vector.lengthSquared() > 0.01) {
                vector3 = vector2.add(vector.normalize().multiply(0.24 * (double)oR2.czI)).normalize().multiply(d2);
            }
        }
        if ((arrow = (Arrow)player.launchProjectile(Arrow.class, vector3, arg_0 -> oE.a(player, bl2, f2, itemStack = itemStack2.clone(), arg_0))) == null || !arrow.isValid()) {
            if (arrow != null) {
                arrow.remove();
            }
            return false;
        }
        vector2 = new EntityShootBowEvent((LivingEntity)player, itemStack, new ItemStack(Material.ARROW), (Entity)arrow, EquipmentSlot.HAND, f2, bl4);
        Bukkit.getPluginManager().callEvent((Event)vector2);
        if (vector2.isCancelled()) {
            arrow.remove();
            if (vector2.getProjectile() != arrow) {
                vector2.getProjectile().remove();
            }
            return false;
        }
        vector = vector2.getProjectile();
        if (vector != arrow) {
            arrow.remove();
        }
        if (bl4 && vector2.shouldConsumeItem() && !this.a(player, Material.ARROW)) {
            vector.remove();
            return false;
        }
        if (vector instanceof AbstractArrow) {
            AbstractArrow abstractArrow = (AbstractArrow)vector;
            if (nM2.vu()) {
                abstractArrow.setPickupStatus(AbstractArrow.PickupStatus.CREATIVE_ONLY);
            }
        }
        if (vector instanceof Projectile) {
            this.cyl.put(vector.getUniqueId(), oR2.czL);
            oR2.czT.add(vector.getUniqueId());
            oS2.cCw = vector.getUniqueId();
            if (oS2.cCv != null) {
                this.cym.put(vector.getUniqueId(), oS2.cCv);
            }
            if (oS2.cCv == null) {
                this.a(oR2, oS2, (Entity)vector, this.a(oS2, location), l2);
            }
        }
        if (bl2) {
            this.bk(player);
            oR2.cAP = System.currentTimeMillis() + 500L;
        }
        if (!nM2.vu()) {
            this.e(player, material);
        }
        player.swingMainHand();
        player.getWorld().playSound(player.getLocation(), bl2 ? Sound.ITEM_CROSSBOW_SHOOT : Sound.ENTITY_ARROW_SHOOT, 0.86f, 0.96f + oR2.czO.nextFloat() * 0.1f);
        oR2.cAo = l2;
        if (nM2.vu()) {
            this.a(player, Material.ARROW, oR2);
        }
        return true;
    }

    private float a(oS oS2, long l2) {
        long l3 = oS2.cCj <= 0L ? 0L : Math.max(0L, l2 - oS2.cCj);
        long l4 = px.s(oS2.cCk, l3);
        return px.bg(l4);
    }

    private Location a(Player player, Location location, float f2) {
        Location location2 = player.getEyeLocation();
        Vector vector = location.toVector().subtract(location2.toVector());
        Vector vector2 = px.b(vector, f2);
        if (vector2 == null) {
            return null;
        }
        double d2 = Math.max(2.0, vector.length());
        return location2.clone().add(vector2.normalize().multiply(d2));
    }

    private void a(oS oS2) {
        oS2.cCj = 0L;
        oS2.cCk = 0L;
        oS2.cCl = 0L;
        oS2.cCm = 0L;
        oS2.cCn = 0L;
        oS2.cCo = 0;
        oS2.cCp = false;
    }

    private oN a(Player player, Player player2, oR oR2, pO pO2) {
        oR2.a(player, player2, this.cyh.i(player.getLocation(), player2.getLocation()));
        pO pO3 = oE.b(pO2);
        if (oR2.cAb.contains((Object)pO3)) {
            return oR2.cAa.get((Object)pO3);
        }
        oN oN2 = this.b(player, player2, oR2, pO2);
        oR2.cAb.add(pO3);
        if (oN2 != null) {
            oR2.cAa.put(pO3, oN2);
        }
        return oN2;
    }

    private oN b(Player player, Player player2, oR oR2, pO pO2) {
        Location location;
        oG oG2;
        oQ oQ2 = oE.c(pO2);
        List<oG> list = oR2.czZ.get((Object)oQ2);
        if (list == null) {
            list = this.a(player, player2, oR2, oE.a(pO2));
            oR2.czZ.put(oQ2, list);
        }
        oG oG3 = null;
        Iterator<oG> iterator = list.iterator();
        while (iterator.hasNext()) {
            oG2 = iterator.next();
            if (!oE.a(pO2, oG2.cyx != null, oG2.cyz, oG2.cyA) || oG3 != null && !(oG2.cyy > oG3.cyy)) continue;
            oG3 = oG2;
        }
        if (oG3 == null) {
            return null;
        }
        Object object = iterator = pO2 == pO.XBOW ? this.a(player, oG3.cyw) : null;
        if (pO2 == pO.XBOW && iterator == null) {
            return null;
        }
        Object object2 = oG2 = pO2 == pO.BLOCK_CART ? this.b(player, oG3.cyw) : this.c(player, oG3.cyw);
        if (pO2 == pO.BLOCK_CART && oG2 == null) {
            return null;
        }
        Location location2 = location = pO2 == pO.PEARL_CART ? this.a(player, player2, oG3.cyw, oR2) : this.a(player, player2, oR2);
        if (pO2 == pO.PEARL_CART && location == null) {
            return null;
        }
        return new oN(oG3.cyw, oG3.cyx, null, null, (Block)iterator, (Block)oG2, location, oG3.cyA, true, oG3.cyB, oG3.cyC);
    }

    private List<oG> a(Player player, Player player2, oR oR2, long l2) {
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        pM pM2 = oR2.adaptiveMindGames ? oR2.cAj.a(l2, location.getX(), location.getZ()) : new pM(location2.getX(), location2.getY(), location2.getZ(), 0.72, 0.0, 0.0);
        World world = player.getWorld();
        Vector vector = player2.getVelocity().clone().setY(0.0);
        if (vector.lengthSquared() < 0.002) {
            vector = location2.getDirection().clone().setY(0.0);
        }
        if (vector.lengthSquared() < 0.002) {
            vector = location2.toVector().subtract(location.toVector()).setY(0.0);
        }
        vector.normalize();
        Vector vector2 = new Vector(pM2.x() - location.getX(), 0.0, pM2.z() - location.getZ());
        if (vector2.lengthSquared() < 0.002) {
            vector2 = vector.clone();
        }
        vector2.normalize();
        Vector vector3 = vector2.clone().multiply(-1.0);
        Vector vector4 = new Vector(-vector2.getZ(), 0.0, vector2.getX());
        double d2 = oR2.czI;
        List<Vector> list = List.of(vector4.clone().multiply(0.95 * d2), vector4.clone().multiply(-0.95 * d2), vector3.clone().multiply(0.9), vector3.clone().multiply(0.7).add(vector4.clone().multiply(0.72 * d2)), vector3.clone().multiply(0.7).add(vector4.clone().multiply(-0.72 * d2)), vector.clone().multiply(0.42).add(vector4.clone().multiply(1.05 * d2)));
        oO oO2 = new oO(location, player.getEyeLocation(), player.getBoundingBox(), location2, player2.getBoundingBox(), pM2);
        ArrayList<oG> arrayList = new ArrayList<oG>();
        HashSet<Block> hashSet = new HashSet<Block>();
        int n2 = (int)Math.floor(pM2.y());
        for (Vector vector5 : list) {
            int n3 = (int)Math.floor(pM2.x() + vector5.getX());
            int n4 = (int)Math.floor(pM2.z() + vector5.getZ());
            int n5 = n2 - 3;
            int n6 = n2 + 3;
            for (int i2 = n5; i2 <= n6; ++i2) {
                oG oG2;
                Block block = world.getBlockAt(n3, i2, n4);
                if (!hashSet.add(block) || (oG2 = this.a(player, block, oO2, null, oR2)) == null) continue;
                arrayList.add(oG2);
            }
        }
        return List.copyOf(arrayList);
    }

    private oG a(Player player, Player player2, Block block, pM pM2, pO pO2, oR oR2) {
        oO oO2 = new oO(player.getLocation(), player.getEyeLocation(), player.getBoundingBox(), player2.getLocation(), player2.getBoundingBox(), pM2);
        return this.a(player, block, oO2, pO2, oR2);
    }

    private oG a(Player player, Block block, oO oO2, pO pO2, oR oR2) {
        int n2;
        boolean bl2;
        boolean bl3;
        Block block2;
        if (block == null || !block.isReplaceable() || !this.a(block, oR2)) {
            return null;
        }
        BoundingBox boundingBox = new BoundingBox((double)block.getX(), (double)block.getY(), (double)block.getZ(), (double)block.getX() + 1.0, (double)block.getY() + 1.0, (double)block.getZ() + 1.0);
        if (!oE.a(oO2.czu.overlaps(boundingBox), oO2.czw.overlaps(boundingBox))) {
            return null;
        }
        Block block3 = block.getRelative(0, -1, 0);
        Block block4 = null;
        if (!block3.getType().isSolid()) {
            block2 = block3.getRelative(0, -1, 0);
            if (!(block3.isReplaceable() && block2.getType().isSolid() && this.a(block3, oR2))) {
                return null;
            }
            block4 = block3;
        }
        block2 = block.getLocation().add(0.5, 0.25, 0.5);
        Location location = block.getLocation().add(0.5, 0.35, 0.5);
        if (!pw.b(oO2.czt.getX(), oO2.czt.getZ(), oO2.czx.x(), oO2.czx.z(), block2.getX(), block2.getZ()) || this.a(oO2, location) || this.b(oO2, location)) {
            return null;
        }
        double d2 = oO2.czt.distance((Location)block2);
        if (d2 > 10.5 || d2 < 2.25) {
            return null;
        }
        if (oR2.czJ && d2 > 4.25) {
            return null;
        }
        if (!oE.a(pO2, block4 != null, d2, true)) {
            return null;
        }
        double d3 = oE.h((Location)block2, oO2.czv);
        if (d3 > 2.65) {
            return null;
        }
        boolean bl4 = this.g(oO2.czt, (Location)block2);
        if (!bl4) {
            return null;
        }
        boolean bl5 = this.a(player, oO2.czs, (Location)block2);
        boolean bl6 = bl3 = oR2.czJ && this.b(player, oO2.czs, (Location)block2);
        if (!bl5 && !bl3) {
            return null;
        }
        bl5 |= bl3;
        if (!oE.a(pO2, block4 != null, d2, bl2 = Math.abs(n2 = block.getY() - oO2.czv.getBlockY()) >= 1 || block.getRelative(1, 0, 0).getType().isSolid() || block.getRelative(-1, 0, 0).getType().isSolid() || block.getRelative(0, 0, 1).getType().isSolid() || block.getRelative(0, 0, -1).getType().isSolid())) {
            return null;
        }
        double d4 = Math.hypot(block2.getX() - oO2.czx.x(), block2.getZ() - oO2.czx.z());
        double d5 = oR2.czN.Ed();
        double d6 = 100.0 - d4 * 16.0 - Math.abs(d2 - d5) * 4.0 + oO2.czx.FT() * 9.0 - oO2.czx.FU() * 4.0 + (block4 == null ? 7.0 : 0.0);
        return new oG(block, block4, d6, d2, bl2, bl4, bl5);
    }

    static long a(pO pO2) {
        return switch (pO2 == null ? pO.PRE_CART : pO2) {
            default -> throw new MatchException(null, null);
            case pO.INSTA, pO.BLOCK_CART -> 180L;
            case pO.CHAIN, pO.PRE_RAIL, pO.XBOW -> 300L;
            case pO.PEARL_CART -> 550L;
            case pO.LEDGE, pO.PRE_CART -> 240L;
        };
    }

    static pO b(pO pO2) {
        if (pO2 == null || pO2 == pO.PRE_CART) {
            return pO.PRE_CART;
        }
        return pO2 == pO.CHAIN ? pO.PRE_RAIL : pO2;
    }

    static boolean a(pO pO2, boolean bl2, double d2, boolean bl3) {
        if ((pO2 == pO.INSTA || pO2 == pO.PEARL_CART) && bl2) {
            return false;
        }
        if ((pO2 == pO.INSTA || pO2 == pO.BLOCK_CART) && d2 > 4.3) {
            return false;
        }
        return pO2 != pO.LEDGE || bl3;
    }

    private static oQ c(pO pO2) {
        return switch (pO2 == null ? pO.PRE_CART : pO2) {
            default -> throw new MatchException(null, null);
            case pO.INSTA, pO.BLOCK_CART -> oQ.CLOSE;
            case pO.CHAIN, pO.PRE_RAIL, pO.XBOW -> oQ.RANGED;
            case pO.PEARL_CART -> oQ.PEARL;
            case pO.LEDGE, pO.PRE_CART -> oQ.STANDARD;
        };
    }

    private Block a(Player player, Block block) {
        return this.a(player, block.getLocation().add(0.5, 0.35, 0.5), block);
    }

    private Block a(Player player, Location location, Block block) {
        Location location2 = player.getEyeLocation();
        if (location == null || location.getWorld() == null || !location.getWorld().equals((Object)location2.getWorld())) {
            return null;
        }
        Vector vector = location.toVector().subtract(location2.toVector());
        double d2 = vector.length();
        if (d2 < 2.0) {
            return null;
        }
        vector.normalize();
        HashSet<Block> hashSet = new HashSet<Block>();
        for (double d3 = 0.75; d3 <= d2 - 0.75; d3 += 0.18) {
            Block block2 = location2.clone().add(vector.clone().multiply(d3)).getBlock();
            if (!hashSet.add(block2) || block2.equals((Object)block) || !block2.isReplaceable() || !this.k(block2) || !block2.getRelative(0, -1, 0).getType().isSolid() || !(oE.a(player.getEyeLocation(), block2) <= 4.45)) continue;
            return block2;
        }
        return null;
    }

    private Block b(Player player, oS oS2) {
        Block block = oS2.cCK;
        Location location = this.c(oS2, player);
        if (block != null && location != null && (block.getType() == Material.FIRE || block.isReplaceable()) && this.k(block) && block.getRelative(0, -1, 0).getType().isSolid() && this.a(player.getEyeLocation(), location, block)) {
            return block;
        }
        oS2.cCK = block = this.a(player, location, oS2.cBY.czh);
        return block;
    }

    private boolean a(Location location, Location location2, Block block) {
        if (location == null || location2 == null || block == null || location.getWorld() == null || !location.getWorld().equals((Object)location2.getWorld()) || !location.getWorld().equals((Object)block.getWorld())) {
            return false;
        }
        Vector vector = location2.toVector().subtract(location.toVector());
        double d2 = vector.length();
        if (d2 < 0.01) {
            return false;
        }
        Vector vector2 = vector.multiply(1.0 / d2);
        for (double d3 = 0.0; d3 <= d2; d3 += 0.08) {
            Location location3 = location.clone().add(vector2.clone().multiply(d3));
            if (location3.getBlockX() != block.getX() || location3.getBlockY() != block.getY() || location3.getBlockZ() != block.getZ()) continue;
            return true;
        }
        return false;
    }

    private Block b(Player player, Block block) {
        Vector vector = player.getLocation().toVector().subtract(block.getLocation().add(0.5, 0.0, 0.5).toVector()).setY(0.0);
        if (vector.lengthSquared() < 0.01) {
            return null;
        }
        vector.normalize();
        Location location = player.getLocation().add(vector.multiply(-1.15));
        Block block2 = location.getBlock();
        if (block2.isReplaceable() && this.k(block2) && block2.getRelative(0, -1, 0).getType().isSolid() && !block2.getBoundingBox().overlaps(player.getBoundingBox())) {
            return block2;
        }
        return null;
    }

    private Block c(Player player, Block block) {
        Block block2 = this.b(player, block);
        return block2 != null && oE.a(player.getEyeLocation(), block2) <= 4.4 ? block2 : null;
    }

    private Location a(Player player, Player player2, Block block, oR oR2) {
        Vector vector = block.getLocation().toVector().subtract(player2.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 0.01) {
            vector = player.getLocation().toVector().subtract(player2.getLocation().toVector()).setY(0.0);
        }
        vector.normalize();
        Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX()).multiply((double)oR2.czI * 1.4);
        Location location = block.getLocation().add(0.5, 0.0, 0.5).add(vector.multiply(3.2)).add(vector2);
        return this.d(location, 2);
    }

    private Location a(Player player, Player player2, oR oR2) {
        Vector vector = player.getLocation().toVector().subtract(player2.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 0.01) {
            return null;
        }
        vector.normalize();
        Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX());
        double d2 = oR2.czI;
        List<Vector> list = List.of(vector.clone().add(vector2.clone().multiply(0.42 * d2)).normalize(), vector.clone().subtract(vector2.clone().multiply(0.42 * d2)).normalize(), vector.clone(), vector2.clone().multiply(d2), vector2.clone().multiply(-d2));
        double d3 = oE.h(player.getLocation(), player2.getLocation());
        double d4 = Math.max(4.5, d3 + 1.75);
        Location location = null;
        double d5 = -1.7976931348623157E308;
        for (Vector vector3 : list) {
            for (double d6 : new double[]{5.5, 7.0, 8.5}) {
                double d7;
                Location location2 = player.getLocation().add(vector3.clone().multiply(d6));
                Location location3 = this.d(location2, 1);
                if (location3 == null || (d7 = oE.h(location3, player2.getLocation())) < d4) continue;
                Location location4 = location3.clone().add(0.0, 0.55, 0.0);
                Vector vector4 = this.f(player.getEyeLocation(), location4);
                if (vector4 == null || !this.a(player.getEyeLocation(), vector4, location4)) continue;
                double d8 = Math.abs(location3.getY() - player.getLocation().getY()) * 0.85;
                double d9 = vector3.dot(vector2) * d2 * 0.35;
                double d10 = d7 * 2.0 + d6 * 0.12 + d9 - d8;
                if (!(d10 > d5)) continue;
                d5 = d10;
                location = location3;
            }
        }
        return location;
    }

    private Location d(Location location, int n2) {
        World world = location.getWorld();
        if (world == null) {
            return null;
        }
        for (int i2 = 0; i2 <= n2; ++i2) {
            for (int i3 = -i2; i3 <= i2; ++i3) {
                for (int i4 = -i2; i4 <= i2; ++i4) {
                    Location location2 = new Location(world, Math.floor(location.getX()) + (double)i3 + 0.5, Math.floor(location.getY()), Math.floor(location.getZ()) + (double)i4 + 0.5);
                    for (int i5 = 2; i5 >= -3; --i5) {
                        Location location3 = location2.clone().add(0.0, (double)i5, 0.0);
                        if (!this.ae(location3)) continue;
                        return location3;
                    }
                }
            }
        }
        return null;
    }

    private boolean ae(Location location) {
        if (location == null || location.getWorld() == null) {
            return false;
        }
        Block block = location.getBlock();
        Block block2 = block.getRelative(0, 1, 0);
        Block block3 = block.getRelative(0, -1, 0);
        return block.isPassable() && block2.isPassable() && block3.getType().isSolid() && this.k(block) && this.k(block2) && this.k(block3);
    }

    private boolean e(ud ud2, Player player, Player player2, nM nM2, oR oR2, long l2) {
        boolean bl2;
        Block block = this.bg(player);
        if (block == null) {
            this.b(player, oR2);
            return false;
        }
        this.d(player, oR2, l2);
        oR2.cAy = null;
        oR2.cAx = 0L;
        oR2.cAB = null;
        oR2.cAA = 0L;
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        player.setSprinting(false);
        boolean bl3 = player.getWorld().equals((Object)player2.getWorld()) && player.getLocation().distanceSquared(player2.getLocation()) <= 16.0;
        boolean bl4 = bl2 = bl3 && nM2.uX() && this.b(player, oR2, l2) && this.a(player, Material.ENDER_PEARL, nM2.vu(), oR2);
        if (oR2.cBU > l2) {
            this.a(ud2, player, oR2);
            return true;
        }
        if (bl2) {
            this.a(player, oR2);
            if (oR2.cBT == 0L) {
                oR2.cBT = l2;
                oR2.cBS = this.a(player, player2, oR2);
                if (oR2.cBS == null) {
                    oR2.cBS = this.d(player, player2);
                }
                oR2.czQ.reset();
            }
            if (oR2.cBS != null && this.a(player, oR2.cBS, nM2, oR2, l2)) {
                oR2.cBU = l2 + 1200L;
                oR2.cBT = 0L;
                oR2.cBS = null;
                oR2.cAs = Math.max(oR2.cAs, l2 + 350L);
                return true;
            }
            if (oR2.cBS != null && l2 - oR2.cBT <= 1100L) {
                this.a(ud2, player, oR2);
                return true;
            }
            oR2.cBT = 0L;
            oR2.cBS = null;
            oR2.czQ.reset();
        } else {
            oR2.cBT = 0L;
            oR2.cBS = null;
        }
        return this.a(ud2, player, nM2, oR2, block, l2);
    }

    private boolean a(ud ud2, Player player, nM nM2, oR oR2, Block block, long l2) {
        if (oR2.cBM == null || !oR2.cBM.equals((Object)block) || oR2.cBM.getType() != Material.COBWEB) {
            this.a(player, oR2);
            oR2.cBM = block;
            long l3 = switch (nM2.uR()) {
                case 0 -> 160L + oR2.czO.nextLong(121L);
                case 1 -> 90L + oR2.czO.nextLong(111L);
                case 2 -> 40L + oR2.czO.nextLong(91L);
                default -> oR2.czO.nextLong(71L);
            };
            long l4 = switch (nM2.uR()) {
                case 0 -> 130L + oR2.czO.nextLong(131L);
                case 1 -> 80L + oR2.czO.nextLong(101L);
                case 2 -> 35L + oR2.czO.nextLong(86L);
                default -> oR2.czO.nextLong(81L);
            };
            oR2.cBN = l2 + l3;
            oR2.cBO = oR2.cBN + 400L + l4;
            oR2.cBP = oR2.cBO + 650L;
            oR2.cBQ = oR2.cBN;
        }
        this.a(ud2, player, oR2);
        this.bn(player);
        if (!this.b(player, nM2.vu(), oR2)) {
            this.b(player, oR2);
            return false;
        }
        Location location = this.cyh.d(player, block);
        if (location == null && player.getBoundingBox().overlaps(this.j(block))) {
            location = block.getLocation().add(0.5, 0.5, 0.5);
        }
        if (location == null) {
            if (l2 >= oR2.cBP) {
                this.a(player, oR2);
            }
            return true;
        }
        double d2 = oR2.czQ.a(player, location, nM2.uR(), nM2.vw(), l2, oD.PLACEMENT);
        if (l2 < oR2.cBN) {
            return true;
        }
        double d3 = 5.5 - (double)nM2.uR() * 0.75;
        if (d2 > d3) {
            if (l2 < oR2.cBP) {
                oR2.cBN += 50L;
                oR2.cBO += 50L;
            } else {
                this.a(player, oR2);
            }
            return true;
        }
        float f2 = (float)Math.min(0.99, (double)(l2 - oR2.cBN) / (double)Math.max(1L, oR2.cBO - oR2.cBN));
        this.cyh.a(block, f2, (Entity)player);
        if (l2 >= oR2.cBQ) {
            player.swingMainHand();
            oR2.cBQ = l2 + 175L + oR2.czO.nextLong(101L);
        }
        if (l2 >= oR2.cBO) {
            player.swingMainHand();
            if (this.cyh.c(oR2.czL, player, block, Material.COBWEB)) {
                this.cyh.a(block, 0.0f, (Entity)player);
                this.b(player, oR2);
                oR2.cAs = Math.max(oR2.cAs, l2 + 150L);
            } else {
                ++oR2.cBR;
                if (oR2.cBR >= 2 || l2 >= oR2.cBP) {
                    this.a(player, oR2);
                } else {
                    oR2.cBN = l2 + 100L + oR2.czO.nextLong(101L);
                    oR2.cBO = oR2.cBN + 400L;
                }
            }
        }
        return true;
    }

    private Block bg(Player player) {
        BoundingBox boundingBox = player.getBoundingBox();
        double d2 = 1.0E-7;
        int n2 = (int)Math.floor(boundingBox.getMinX() + d2);
        int n3 = (int)Math.floor(boundingBox.getMaxX() - d2);
        int n4 = (int)Math.floor(boundingBox.getMinY() + d2);
        int n5 = (int)Math.floor(boundingBox.getMaxY() - d2);
        int n6 = (int)Math.floor(boundingBox.getMinZ() + d2);
        int n7 = (int)Math.floor(boundingBox.getMaxZ() - d2);
        Block block = null;
        double d3 = -1.0;
        for (int i2 = n2; i2 <= n3; ++i2) {
            for (int i3 = n4; i3 <= n5; ++i3) {
                for (int i4 = n6; i4 <= n7; ++i4) {
                    boolean bl2;
                    double d4;
                    double d5;
                    Block block2 = player.getWorld().getBlockAt(i2, i3, i4);
                    if (block2.getType() != Material.COBWEB) continue;
                    BoundingBox boundingBox2 = this.j(block2);
                    double d6 = Math.max(0.0, Math.min(boundingBox.getMaxX(), boundingBox2.getMaxX()) - Math.max(boundingBox.getMinX(), boundingBox2.getMinX()));
                    double d7 = d6 * (d5 = Math.max(0.0, Math.min(boundingBox.getMaxY(), boundingBox2.getMaxY()) - Math.max(boundingBox.getMinY(), boundingBox2.getMinY()))) * (d4 = Math.max(0.0, Math.min(boundingBox.getMaxZ(), boundingBox2.getMaxZ()) - Math.max(boundingBox.getMinZ(), boundingBox2.getMinZ())));
                    if (d7 <= 1.0E-9) continue;
                    boolean bl3 = this.cyh.d(player, block2) != null;
                    boolean bl4 = bl2 = block != null && this.cyh.d(player, block) != null;
                    if (block != null && (!bl3 || bl2) && (bl3 != bl2 || block2.getY() >= block.getY() && (block2.getY() != block.getY() || !(d7 > d3)))) continue;
                    block = block2;
                    d3 = d7;
                }
            }
        }
        return block;
    }

    private BoundingBox j(Block block) {
        return new BoundingBox((double)block.getX(), (double)block.getY(), (double)block.getZ(), (double)block.getX() + 1.0, (double)block.getY() + 1.0, (double)block.getZ() + 1.0);
    }

    private void a(Player player, oR oR2) {
        if (oR2.cBM != null && player != null && player.isValid()) {
            this.cyh.a(oR2.cBM, 0.0f, (Entity)player);
        }
        oR2.cBM = null;
        oR2.cBN = 0L;
        oR2.cBO = 0L;
        oR2.cBP = 0L;
        oR2.cBQ = 0L;
        oR2.cBR = 0;
    }

    private void b(Player player, oR oR2) {
        this.a(player, oR2);
        oR2.cBS = null;
        oR2.cBT = 0L;
        oR2.cBU = 0L;
    }

    private void f(Player player, oR oR2, long l2) {
        if (l2 >= oR2.cAF) {
            oR2.cAF = l2 + 200L;
            Location location = player.getLocation();
            BoundingBox boundingBox = player.getBoundingBox().expand(18.0, 18.0, 18.0);
            for (Entity entity2 : player.getWorld().getNearbyEntities(boundingBox, entity -> entity instanceof ExplosiveMinecart && Bukkit.isOwnedByCurrentRegion((Entity)entity))) {
                boolean bl2;
                ExplosiveMinecart explosiveMinecart = (ExplosiveMinecart)entity2;
                UUID uUID = explosiveMinecart.getUniqueId();
                if (!explosiveMinecart.isValid() || explosiveMinecart.isDead()) {
                    oR2.czW.remove(uUID);
                    continue;
                }
                if (explosiveMinecart.getLocation().distanceSquared(location) > 324.0) continue;
                boolean bl3 = bl2 = this.cyh.b(oR2.czL, uUID) || oR2.czU.contains(uUID);
                if (!bl2 && !player.hasLineOfSight((Entity)explosiveMinecart)) continue;
                oR2.czW.put(uUID, l2);
            }
        }
        oR2.czW.entrySet().removeIf(entry -> {
            ExplosiveMinecart explosiveMinecart;
            if (l2 - (Long)entry.getValue() > 2750L) {
                return true;
            }
            Entity entity = Bukkit.getEntity((UUID)((UUID)entry.getKey()));
            if (entity != null && !Bukkit.isOwnedByCurrentRegion((Entity)entity)) {
                return false;
            }
            return !(entity instanceof ExplosiveMinecart) || !(explosiveMinecart = (ExplosiveMinecart)entity).isValid() || explosiveMinecart.isDead();
        });
    }

    private boolean f(ud ud2, Player player, Player player2, nM nM2, oR oR2, long l2) {
        Location location;
        Object object;
        Object object2;
        UUID uUID2;
        this.f(player, oR2, l2);
        HashSet<UUID> hashSet = new HashSet<UUID>(oR2.czV);
        hashSet.addAll(oR2.czW.keySet());
        if (hashSet.isEmpty()) {
            return false;
        }
        ExplosiveMinecart explosiveMinecart = null;
        ExplosiveMinecart explosiveMinecart2 = null;
        double d2 = Double.MAX_VALUE;
        double d3 = Double.MAX_VALUE;
        for (UUID uUID2 : hashSet) {
            double d4;
            object2 = player.getWorld().getEntity(uUID2);
            if (!(object2 instanceof ExplosiveMinecart) || !(object = (ExplosiveMinecart)object2).isValid() || object.isDead()) {
                oR2.czV.remove(uUID2);
                oR2.czW.remove(uUID2);
                continue;
            }
            if (object.isIgnited()) continue;
            double d5 = player.getLocation().distance(object.getLocation());
            if (d5 <= 2.9 && d5 < d2) {
                explosiveMinecart = object;
                d2 = d5;
            }
            if (!((d4 = player2.getLocation().distance(object.getLocation())) <= 3.65) || !(d5 >= 2.9) || !(d5 <= 14.0) || !(d4 < d3)) continue;
            explosiveMinecart2 = object;
            d3 = d4;
        }
        if (explosiveMinecart != null) {
            this.a(ud2, player, oR2);
            this.bn(player);
            if (!this.b(player, nM2.vu(), oR2)) {
                return false;
            }
            if (!explosiveMinecart.getUniqueId().equals(oR2.cAG)) {
                oR2.cAG = explosiveMinecart.getUniqueId();
                oR2.cAH = l2 + 75L + oR2.czO.nextLong(51L);
                oR2.czQ.reset();
            }
            location = explosiveMinecart.getLocation().add(0.0, 0.35, 0.0);
            double d6 = oR2.czQ.a(player, location, nM2.uR(), nM2.vw(), l2, oD.COMBAT);
            if (l2 >= oR2.cAH && l2 >= oR2.cAE && d6 <= 3.6 && oR2.czQ.a(player, location, 3.9)) {
                player.swingMainHand();
                player.attack((Entity)explosiveMinecart);
                oR2.cAE = l2 + 300L + oR2.czO.nextLong(251L);
                oR2.cAo = l2;
            }
            return true;
        }
        oR2.cAG = null;
        oR2.cAH = 0L;
        if (explosiveMinecart2 == null || l2 < oR2.cAE || !this.a(player, nM2.vu(), oR2) || !this.a(player, Material.ARROW, nM2.vu(), oR2)) {
            return false;
        }
        location = explosiveMinecart2.getLocation().add(0.0, 0.35, 0.0);
        if (!this.g(player.getEyeLocation(), location)) {
            return false;
        }
        if (this.a(player, player2, location)) {
            this.a(ud2, player, player2, oR2, oE.h(player.getLocation(), player2.getLocation()), 0.22);
            oR2.czQ.a(player, location, nM2.uR(), nM2.vw(), l2, oD.PROJECTILE);
            return true;
        }
        uUID2 = explosiveMinecart2.getLocation().getBlock();
        object2 = new oN((Block)uUID2, null, null, null, null, null, null, false, this.k((Block)uUID2), true, true);
        object = pk.ai(nM2.uR(), nM2.uS());
        po po2 = pk.a((pn)object, pO.PRE_CART, oR2.czN.x(oR2.czO.nextDouble()), 0.0, oR2.czO.nextDouble());
        oS oS2 = new oS(pO.PRE_CART, (oN)object2, List.of(oT.DRAW_BOW, oT.SHOOT_BOW, oT.EVADE), po2, true, true, false, l2, l2 + 4500L);
        oS2.cCg.add(explosiveMinecart2.getUniqueId());
        oS2.cCv = explosiveMinecart2.getUniqueId();
        oS2.cCr = true;
        oS2.cCt = true;
        oS2.cCh = l2 + (long)po2.Fe() * 50L;
        oR2.cAl = oS2;
        oR2.cAE = l2 + 550L + oR2.czO.nextLong(351L);
        oR2.cAo = l2;
        oR2.czQ.reset();
        this.b(ud2, player, player2, nM2, oR2, l2);
        return true;
    }

    private oU a(oR oR2, Player player, Player player2) {
        oU oU2 = null;
        Location location = player.getLocation();
        boolean bl2 = player2.isHandRaised();
        Material material = bl2 ? this.bo(player2) : Material.AIR;
        oS oS2 = oR2.cAl;
        if (!Bukkit.isOwnedByCurrentRegion((Location)location, (int)1)) {
            return null;
        }
        BoundingBox boundingBox = player.getBoundingBox().expand(8.0, 5.0, 8.0);
        oV oV2 = this.bp(player);
        for (ExplosiveMinecart explosiveMinecart : oV2.Ea()) {
            boolean bl3;
            Location location2;
            double d2;
            if (!explosiveMinecart.getBoundingBox().overlaps(boundingBox) || (d2 = location.distance(location2 = explosiveMinecart.getLocation())) > 6.75) continue;
            boolean bl4 = this.cyh.b(oR2.czL, explosiveMinecart.getUniqueId());
            boolean bl5 = oS2 != null && oS2.cCg.contains(explosiveMinecart.getUniqueId());
            boolean bl6 = bl3 = oS2 != null && (oS2.DX() == oT.WAIT_CHAIN_IMPACT || oS2.DX() == oT.EVADE);
            if (oE.a(bl4, bl5, explosiveMinecart.isIgnited(), bl3)) continue;
            boolean bl7 = bl4 && bl5 && !oS2.cCs && !explosiveMinecart.isIgnited();
            boolean bl8 = !bl7 && bl2 && (material == Material.BOW || material == Material.CROSSBOW);
            boolean bl9 = explosiveMinecart.isIgnited() || bl8 || !bl4 && !bl7 && d2 < 3.25;
            boolean bl10 = bl9 || this.a(oR2, explosiveMinecart, oV2.Eb());
            if (!bl10) continue;
            double d3 = d2 - (explosiveMinecart.isIgnited() ? 2.0 : 0.0) + (bl4 ? 0.35 : 0.0);
            if (oU2 != null && !(d3 < oU2.cCN)) continue;
            oU2 = new oU(location2, d3, bl4);
        }
        return oU2;
    }

    static boolean a(boolean bl2, boolean bl3) {
        return !bl2;
    }

    static boolean a(boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        return bl2 && bl3 && (!bl4 || bl5);
    }

    private void a(ud ud2, Player player, Player player2, nM nM2, oR oR2, oU oU2, long l2) {
        this.a(ud2, player, oU2.cCM, oR2, 0.34);
        oR2.czQ.a(player, this.a(player, player2, nM2, oR2, l2, false), nM2.uR(), nM2.vw(), l2, oD.COMBAT);
        int n2 = nM2.vs();
        if (n2 <= 0 || l2 < oR2.cAu) {
            return;
        }
        oR2.cAu = l2 + 350L;
        if (oR2.czO.nextInt(100) >= n2 || !this.a(player, Material.OBSIDIAN, 5, nM2.vu(), oR2)) {
            return;
        }
        Block block = this.b(player, oU2.cCM.getBlock());
        if (block == null || oE.a(player.getEyeLocation(), block) > 4.4) {
            return;
        }
        pT pT2 = this.cyh.a(oR2.czL, player, block, Material.OBSIDIAN);
        if (pT2 == null) {
            return;
        }
        double d2 = oR2.czQ.a(player, pT2.Ge(), nM2.uR(), nM2.vw(), l2, oD.PLACEMENT);
        if (d2 <= 2.1 && oR2.czQ.a(player, pT2.Ge(), 2.3) && this.cyh.a(player, pT2)) {
            this.cyh.a(oR2.czL, player, pT2, nM2.vu(), 100L);
        }
    }

    private oI b(Player player, Player player2, oR oR2, long l2) {
        boolean bl2;
        Block block;
        Vector vector;
        BlockFace blockFace3;
        boolean bl3;
        double d2;
        Vector vector2;
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        Vector vector3 = location.toVector();
        Vector vector4 = location2.toVector();
        Block block2 = location.getBlock();
        Vector vector5 = vector3.clone().subtract(vector4).setY(0.0);
        if (vector5.lengthSquared() > 1.0E-6) {
            vector5.normalize();
        }
        if ((vector2 = vector4.clone().subtract(vector3).setY(0.0)).lengthSquared() > 1.0E-6) {
            vector2.normalize();
        }
        Vector vector6 = Math.abs(d2 = location2.getY() - location.getY()) >= 0.85 && vector2.lengthSquared() > 1.0E-6 ? vector2 : vector5;
        Vector vector7 = new Vector();
        Location location3 = oR2.cBW;
        boolean bl4 = bl3 = oR2.cBV > 0L && l2 - oR2.cBV <= 2600L && location3 != null;
        if (bl3 && (vector7 = vector3.clone().subtract(location3.toVector()).setY(0.0)).lengthSquared() > 1.0E-6) {
            vector7.normalize();
        }
        int n2 = 0;
        BlockFace blockFace2 = null;
        boolean bl5 = false;
        double d3 = -1.7976931348623157E308;
        for (BlockFace blockFace3 : cyf) {
            boolean bl6;
            Vector vector8 = new Vector((double)blockFace3.getModX(), 0.0, (double)blockFace3.getModZ());
            Block block3 = block2.getRelative(blockFace3);
            Block block4 = block3.getRelative(0, 1, 0);
            if (!block3.isPassable()) {
                ++n2;
            }
            boolean bl7 = block3.isPassable() && block4.isPassable() && block3.getRelative(0, -1, 0).getType().isSolid() && this.k(block3) && this.k(block4);
            vector = block3.getRelative(0, 1, 0);
            Block block5 = block3.getRelative(0, 2, 0);
            boolean bl8 = bl6 = !block3.isPassable() && block3.getType().isSolid() && block2.getRelative(0, 2, 0).isPassable() && vector.isPassable() && block5.isPassable() && this.k((Block)vector) && this.k(block5);
            if (!bl7 && !bl6) continue;
            double d4 = (bl7 ? 7.0 : 5.0) + vector8.dot(vector6) * 3.0 + vector8.dot(vector7) * 4.0;
            block = block2.getRelative(blockFace3, 2).getRelative(0, bl6 ? 1 : 0, 0);
            if (block.isPassable() && block.getRelative(0, 1, 0).isPassable() && block.getRelative(0, -1, 0).getType().isSolid()) {
                d4 += 2.5;
            }
            if (!(d4 > d3)) continue;
            d3 = d4;
            blockFace2 = vector8;
            bl5 = bl6;
        }
        int n3 = n2;
        blockFace3 = null;
        double d5 = -1.7976931348623157E308;
        for (BlockFace blockFace4 : cyf) {
            double d6;
            if (!block2.getRelative(blockFace4).isPassable()) continue;
            vector = new Vector((double)blockFace4.getModX(), 0.0, (double)blockFace4.getModZ());
            boolean bl9 = false;
            for (int i2 = 1; i2 <= 3; ++i2) {
                double d7;
                boolean bl10;
                Block block6 = block2.getRelative(blockFace4, i2);
                Block block7 = block6.getRelative(0, 1, 0);
                block = block6.getRelative(0, -1, 0);
                if (block6.isPassable() && block7.isPassable() && block.getType().isSolid()) continue;
                ++n3;
                bl9 = true;
                boolean bl11 = bl10 = !block6.isPassable() && block6.getType().isSolid() && block2.getRelative(blockFace4, Math.max(0, i2 - 1)).getRelative(BlockFace.UP, 2).isPassable() && block6.getRelative(0, 1, 0).isPassable() && block6.getRelative(0, 2, 0).isPassable();
                if (!bl10 || !((d7 = 5.0 - (double)i2 * 0.55 + vector.dot(vector6) * 3.0 + vector.dot(vector7) * 4.0) > d5)) break;
                d5 = d7;
                blockFace3 = vector;
                break;
            }
            if (bl9 || !((d6 = 7.0 + vector.dot(vector6) * 3.0 + vector.dot(vector7) * 4.0) > d5)) continue;
            d5 = d6;
            blockFace3 = vector;
        }
        boolean bl12 = bl3 && location.getY() + 0.45 < location3.getY();
        boolean bl13 = qh.am((Entity)player2) && location2.getY() - location.getY() >= 0.9;
        boolean bl14 = n2 >= 2 && blockFace3 != null && this.a(player, vector2, qh.am((Entity)player)) == oJ.BLOCKED;
        boolean bl15 = bl2 = n2 >= 3 || n2 >= 2 && bl12 || bl14 || n3 >= 3 && (bl12 || bl13);
        if (bl2 && n2 < 3 && blockFace3 != null) {
            blockFace2 = blockFace3;
            bl5 = false;
        }
        return new oI(bl2, (Vector)blockFace2, bl5, n2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private boolean b(ud ud2, Player player, Player player2, nM nM2, oR oR2, oI oI2, long l2) {
        if (!oI2.Dr()) {
            oR2.czJ = false;
            return false;
        }
        if (oR2.cBD == 0L) {
            oR2.cBD = l2;
            oR2.cBF = null;
            oR2.cBE = 0L;
            oR2.cAt = Math.min(oR2.cAt, l2);
        }
        oR2.czJ = true;
        try {
            if (oR2.cAl != null) {
                oR2.cAl.cCd = true;
                this.b(ud2, player, player2, nM2, oR2, l2);
                boolean bl2 = true;
                return bl2;
            }
            if (oR2.cAK) {
                this.c(ud2, player, player2, nM2, oR2, l2);
                if (oR2.cAK) {
                    boolean bl3 = true;
                    return bl3;
                }
            }
            if (l2 >= oR2.cAt && l2 >= oR2.cAs) {
                double d2 = oE.h(player.getLocation(), player2.getLocation());
                oN oN2 = this.a(player, player2, oR2, null);
                double d3 = oN2 == null ? d2 : Math.max(d2, Math.min(9.5, oE.a(player.getEyeLocation(), oN2.czh)));
                pO pO2 = null;
                boolean bl4 = true;
                if (oN2 != null) {
                    pb pb2 = this.a(player, player2, nM2, oR2, oN2, d3);
                    pc pc2 = oY.b(pb2, oR2.czO.nextDouble());
                    boolean bl5 = bl4 = pc2.EE() == pe.CONTINUE;
                    if (bl4) {
                        pO2 = pc2.EC();
                    }
                }
                if (bl4 && this.a(player, player2, nM2, oR2, pO2, l2, true)) {
                    this.a(oR2, l2);
                    this.b(ud2, player, player2, nM2, oR2, l2);
                    boolean bl6 = true;
                    return bl6;
                }
                oR2.cAt = l2 + this.a(oR2, false);
            }
        }
        finally {
            oR2.czJ = false;
        }
        this.a(ud2, player, player2, nM2, oR2, oI2, false, l2);
        return true;
    }

    private void a(ud ud2, Player player, Player player2, nM nM2, oR oR2, oI oI2, boolean bl2, long l2) {
        boolean bl3;
        tU tU2;
        if (oR2.cBD == 0L) {
            oR2.cBD = l2;
            oR2.cBF = null;
            oR2.cBE = 0L;
        }
        this.d(player, oR2, l2);
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        oR2.cAs = Math.max(oR2.cAs, l2 + 250L);
        double d2 = oE.h(player.getLocation(), player2.getLocation());
        boolean bl4 = player.getLocation().distance(player2.getLocation()) <= 3.2 && this.b(player, player2, oR2);
        boolean bl5 = bl2 || l2 - oR2.cAn <= 650L || d2 < 4.1 && this.g(player2, player);
        double d3 = player2.getLocation().getY() - player.getLocation().getY();
        if (Math.abs(d3) >= 0.85 && (tU2 = this.cyi.a(player, player2.getLocation(), oR2.czR, tV.CART, l2)).NJ()) {
            oR2.cBF = null;
            oR2.cBE = 0L;
            if (bl4) {
                this.a(ud2, player, player2, nM2, oR2, l2, false);
            }
            this.a(ud2, player, tU2, bl5 ? 0.25 : 0.22, oR2, l2);
            oR2.czQ.a(player, this.a(player, player2, nM2, oR2, l2, false), nM2.uR(), nM2.vw(), l2, oD.COMBAT);
            return;
        }
        if (oI2.Ds() != null) {
            oR2.cBF = null;
            oR2.cBE = 0L;
            if (bl4) {
                this.a(ud2, player, player2, nM2, oR2, l2, false);
            }
            if (oI2.Dt()) {
                this.a(ud2, player, oI2.Ds(), oR2, l2);
            } else {
                this.a(ud2, player, oI2.Ds(), bl5 ? 0.27 : 0.24, oR2);
            }
            return;
        }
        tU2 = player.getLocation().toVector().subtract(player2.getLocation().toVector()).setY(0.0);
        if (tU2.lengthSquared() < 1.0E-6) {
            tU2 = player.getLocation().getDirection().setY(0.0).multiply(-1.0);
        }
        if (tU2.lengthSquared() > 1.0E-6) {
            tU2.normalize();
            Location location = player.getLocation().add(tU2.clone().multiply(6.0));
            tU tU3 = this.cyi.a(player, location, oR2.czR, tV.CART, l2);
            if (tU3.NJ()) {
                oR2.cBF = null;
                oR2.cBE = 0L;
                if (bl4) {
                    this.a(ud2, player, player2, nM2, oR2, l2, false);
                }
                this.a(player, tU3, bl5 ? 0.27 : 0.24, oR2, l2);
                return;
            }
        }
        player.setSprinting(false);
        long l3 = Math.max(0L, l2 - oR2.cBD);
        boolean bl6 = bl3 = nM2.uX() && this.b(player, oR2, l2) && this.a(player, Material.ENDER_PEARL, nM2.vu(), oR2);
        if (bl3 && (bl2 || l3 >= 650L)) {
            if (oR2.cBE == 0L) {
                oR2.cBE = l2;
                oR2.cBF = this.d(player, player2);
                oR2.czQ.reset();
            }
            if (oR2.cBF != null && this.a(player, oR2.cBF, nM2, oR2, l2)) {
                oR2.cAs = l2 + 500L;
                oR2.cBE = 0L;
                oR2.cBF = null;
            } else if (l2 - oR2.cBE > 1100L) {
                oR2.cBE = 0L;
                oR2.cBF = null;
            }
            return;
        }
        if (bl4) {
            this.g(ud2, player, player2, nM2, oR2, l2);
        } else {
            this.b(player, nM2.vu(), oR2);
            oR2.czQ.a(player, this.a(player, player2, nM2, oR2, l2, false), nM2.uR(), nM2.vw(), l2, oD.COMBAT);
        }
    }

    private void a(Player player, tU tU2, double d2, oR oR2, long l2) {
        if (tU2.NL() && qh.am((Entity)player) && l2 >= oR2.cBC) {
            Vector vector = player.getVelocity();
            vector.setY(Math.max(0.42, vector.getY()));
            player.setVelocity(vector);
            oR2.cBC = l2 + 300L;
        }
        this.a(player, tU2.NK().multiply(d2), d2 >= 0.23, oR2);
    }

    private void a(ud ud2, Player player, Vector vector, oR oR2, long l2) {
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        Vector vector2 = vector.clone().setY(0.0).normalize();
        if (qh.am((Entity)player) && l2 >= oR2.cBC) {
            Vector vector3 = player.getVelocity();
            vector3.setY(Math.max(0.42, vector3.getY()));
            player.setVelocity(vector3);
            oR2.cBC = l2 + 300L;
        }
        this.a(player, vector2.multiply(0.27), true, oR2);
    }

    private Location d(Player player, Player player2) {
        Vector vector = player.getLocation().toVector().subtract(player2.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 1.0E-6) {
            vector = player.getLocation().getDirection().multiply(-1.0).setY(0.0);
        }
        vector.normalize();
        Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX());
        List<Vector> list = List.of(vector, vector.clone().add(vector2.clone().multiply(0.65)).normalize(), vector.clone().subtract(vector2.clone().multiply(0.65)).normalize(), vector2, vector2.clone().multiply(-1.0), vector.clone().multiply(-1.0));
        Location location = null;
        double d2 = -1.7976931348623157E308;
        int n2 = player.getLocation().getBlockY();
        for (Vector vector3 : list) {
            for (double d3 : new double[]{4.0, 5.5, 7.0}) {
                Location location2 = player.getLocation().add(vector3.clone().multiply(d3));
                for (int i2 = n2 + 6; i2 >= n2 + 1; --i2) {
                    double d4;
                    Location location3 = new Location(player.getWorld(), Math.floor(location2.getX()) + 0.5, (double)i2, Math.floor(location2.getZ()) + 0.5);
                    if (!this.ae(location3) || oE.h(location3, player2.getLocation()) < 3.0) continue;
                    Location location4 = location3.clone().add(0.0, 0.55, 0.0);
                    Vector vector4 = this.f(player.getEyeLocation(), location4);
                    if (vector4 == null || !this.a(player.getEyeLocation(), vector4, location4) || !((d4 = oE.h(location3, player2.getLocation()) * 1.8 + (location3.getY() - (double)n2) * 1.4 - d3 * 0.18) > d2)) continue;
                    d2 = d4;
                    location = location3;
                }
            }
        }
        return location;
    }

    private void f(oR oR2) {
        oR2.cBD = 0L;
        oR2.cBE = 0L;
        oR2.cBF = null;
    }

    private void a(ud ud2, Player player, Player player2, nM nM2, oR oR2, pi pi2, long l2) {
        boolean bl2;
        double d2 = oE.h(player.getLocation(), player2.getLocation());
        if (nM2.uZ() && d2 <= 3.2 && this.b(player, player2, oR2)) {
            this.g(ud2, player, player2, nM2, oR2, l2);
            return;
        }
        boolean bl3 = bl2 = l2 - oR2.cAo >= this.l(nM2);
        if (d2 > 3.3800000000000003 && (bl2 || l2 < oR2.cAp)) {
            if (bl2 && l2 >= oR2.cAp) {
                oR2.cAp = l2 + 700L;
            }
            this.b(ud2, player, player2, oR2, 0.25 + (double)nM2.uS() * 0.008);
            oR2.czQ.a(player, this.a(player, player2, nM2, oR2, l2, false), nM2.uR(), nM2.vw(), l2, oD.COMBAT);
            return;
        }
        switch (pi2) {
            case CREATE_SPACE: 
            case EVADE_CART: {
                this.a(ud2, player, player2, oR2, 0.24);
                break;
            }
            case CLOSE_DISTANCE: {
                this.b(ud2, player, player2, oR2, 0.25);
                break;
            }
            case HOLD: {
                this.a(ud2, player, player2, oR2, d2, 0.22);
            }
        }
        oR2.czQ.a(player, this.a(player, player2, nM2, oR2, l2, false), nM2.uR(), nM2.vw(), l2, oD.COMBAT);
    }

    private long l(nM nM2) {
        return Math.max(450L, 1150L - (long)nM2.uS() * 170L - (long)nM2.uR() * 100L);
    }

    private boolean a(ud ud2, Player player, Player player2, nM nM2, oR oR2, boolean bl2, long l2) {
        boolean bl3;
        if (!nM2.uZ()) {
            oR2.cAq = 0L;
            return false;
        }
        double d2 = oE.h(player.getLocation(), player2.getLocation());
        boolean bl4 = this.b(player, player2, oR2);
        boolean bl5 = bl4 && (this.g(player2, player) || l2 - oR2.cAn <= 650L);
        boolean bl6 = l2 - oR2.cAo >= this.l(nM2);
        boolean bl7 = this.bs(player) <= 9.0;
        boolean bl8 = l2 < oR2.cAq;
        boolean bl9 = l2 < oR2.cAp;
        boolean bl10 = bl3 = bl2 && l2 >= oR2.cAt;
        if (bl8 && bl2 && !bl7 && bl3) {
            oR2.cAq = 0L;
            return false;
        }
        boolean bl11 = oB.a(true, bl4, bl7, bl2 && !bl9, bl3, Math.max(0.0, d2 - oR2.czN.Ej()));
        if (!bl8 && (bl11 || oB.a(true, bl4, bl7, bl5, bl2 && !bl9, bl6, d2, oR2.cAr, l2))) {
            long l3 = oR2.czN.bc(1150L + (long)nM2.uS() * 350L + oR2.czO.nextLong(451L));
            oR2.cAq = l2 + l3;
            oR2.cAr = oR2.cAq + oR2.czN.bc(Math.max(450L, 1450L - (long)nM2.uS() * 250L) + oR2.czO.nextLong(501L));
            bl8 = true;
            oR2.czQ.reset();
        }
        if (!bl8) {
            return false;
        }
        if (bl7 || d2 > 7.25) {
            oR2.cAq = 0L;
            return false;
        }
        if (d2 <= 3.2 && bl4) {
            this.g(ud2, player, player2, nM2, oR2, l2);
        } else {
            this.b(ud2, player, player2, oR2, 0.25 + (double)nM2.uS() * 0.009);
            oR2.czQ.a(player, this.a(player, player2, nM2, oR2, l2, false), nM2.uR(), nM2.vw(), l2, oD.COMBAT);
        }
        return true;
    }

    private Location a(Player player, Player player2, nM nM2, oR oR2, long l2, boolean bl2) {
        return oR2.czQ.a(player, player2, nM2.uR(), nM2.vw(), l2, bl2);
    }

    private boolean g(ud ud2, Player player, Player player2, nM nM2, oR oR2, long l2) {
        return this.a(ud2, player, player2, nM2, oR2, l2, true);
    }

    private boolean a(ud ud2, Player player, Player player2, nM nM2, oR oR2, long l2, boolean bl2) {
        boolean bl3;
        if (nM2 == null || !nM2.uZ() || player.getLocation().distance(player2.getLocation()) > 3.2 || !this.b(player, player2, oR2)) {
            return false;
        }
        this.bn(player);
        this.b(player, nM2.vu(), oR2);
        try {
            bl3 = player.getCooledAttackStrength(0.0f) >= 0.91f;
        }
        catch (Throwable throwable) {
            bl3 = player.getAttackCooldown() >= 0.91f;
        }
        Location location = this.a(player, player2, nM2, oR2, l2, bl3);
        if (location == null) {
            return false;
        }
        double d2 = oR2.czQ.a(player, location, nM2.uR(), nM2.vw(), l2, oD.COMBAT);
        double d3 = oE.h(player.getLocation(), player2.getLocation());
        if (!bl3) {
            if (bl2) {
                this.a(ud2, player, player2, oR2, d3, 0.2);
            }
            return false;
        }
        if (d2 > 4.25 || !oR2.czQ.a(player, location, 4.5)) {
            if (bl2) {
                this.a(ud2, player, player2, oR2, d3, 0.2);
            }
            return false;
        }
        if (this.cyg.BF().Db().g(ud2, player, player2, nM2, l2)) {
            oR2.cAo = l2;
            return true;
        }
        return false;
    }

    private void h(ud ud2, Player player, Player player2, nM nM2, oR oR2, long l2) {
        boolean bl2;
        double d2 = oE.h(player.getLocation(), player2.getLocation());
        boolean bl3 = bl2 = l2 - oR2.cAn <= 500L || d2 < 2.35 && this.g(player2, player);
        if (bl2 || this.bs(player) <= 9.0) {
            this.a(ud2, player, player2, oR2, 0.22);
        } else if (nM2.uS() >= 2 || l2 < oR2.cAp) {
            if (d2 > 3.45) {
                this.b(ud2, player, player2, oR2, 0.23);
            } else {
                this.a(ud2, player, player2, oR2, d2, 0.19);
            }
        } else {
            this.a(ud2, player, player2, oR2, d2, 0.19);
        }
        oR2.czQ.a(player, this.a(player, player2, nM2, oR2, l2, false), nM2.uR(), nM2.vw(), l2, oD.COMBAT);
    }

    private boolean i(ud ud2, Player player, Player player2, nM nM2, oR oR2, long l2) {
        boolean bl2;
        double d2;
        double d3;
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        int n2 = location2.getBlockY() - location.getBlockY();
        if (!pu.a(n2, d3 = location2.getY() - location.getY(), d2 = oE.h(location, location2), bl2 = this.bq(player), player2.isOnGround())) {
            oR2.cBJ = 0L;
            oR2.cBK = location.getY();
            oR2.cBL = null;
            return false;
        }
        this.a(oR2, location.getY(), d3, l2);
        tU tU2 = this.cyi.a(player, location2, oR2.czR, tV.CART, l2);
        if (tU2.NJ()) {
            oR2.cBL = null;
            if (d3 > 0.85 && tU2.NN() && l2 - oR2.cBJ >= 1400L && this.b(player, location2, nM2, oR2, l2)) {
                return true;
            }
            double d4 = tU2.NM() ? 0.19 : (bl2 ? 0.21 : 0.24);
            this.a(ud2, player, tU2, d4, oR2, l2);
            oR2.czQ.a(player, this.a(player, player2, nM2, oR2, l2, false), nM2.uR(), nM2.vw(), l2, oD.COMBAT);
            return true;
        }
        this.c(player, oR2);
        oR2.czQ.a(player, this.a(player, player2, nM2, oR2, l2, false), nM2.uR(), nM2.vw(), l2, oD.COMBAT);
        if (d3 > 0.85 && l2 - oR2.cBJ >= 950L) {
            this.b(player, location2, nM2, oR2, l2);
        }
        return true;
    }

    private void a(oR oR2, double d2, double d3, long l2) {
        boolean bl2;
        if (oR2.cBJ == 0L) {
            oR2.cBJ = l2;
            oR2.cBK = d2;
            return;
        }
        boolean bl3 = d3 > 0.0 ? d2 >= oR2.cBK + 0.45 : (bl2 = d2 <= oR2.cBK - 0.45);
        if (bl2) {
            oR2.cBJ = l2;
            oR2.cBK = d2;
        }
    }

    private boolean b(Player player, Location location, nM nM2, oR oR2, long l2) {
        if (!(nM2.uX() && this.b(player, oR2, l2) && this.a(player, Material.ENDER_PEARL, nM2.vu(), oR2))) {
            return false;
        }
        if (oR2.cBL == null) {
            oR2.cBL = this.d(location.clone().add(0.0, 0.1, 0.0), 2);
        }
        if (oR2.cBL == null || !this.a(player, oR2.cBL, nM2, oR2, l2)) {
            return false;
        }
        oR2.cAs = l2 + 450L;
        oR2.cBJ = 0L;
        oR2.cBK = player.getLocation().getY();
        oR2.cBL = null;
        return true;
    }

    private void a(ud ud2, Player player, tU tU2, double d2, oR oR2, long l2) {
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        boolean bl2 = qh.am((Entity)player);
        if (bl2 && tU2.NL() && l2 >= oR2.cBC) {
            Vector vector = player.getVelocity();
            vector.setY(Math.max(0.42, vector.getY()));
            player.setVelocity(vector);
            oR2.cBC = l2 + 300L;
        }
        boolean bl3 = pu.a(d2, this.bq(player), tU2.NN(), tU2.NM());
        this.a(player, tU2.NK().multiply(d2), bl3, oR2);
        if (tU2.NM()) {
            player.setSprinting(false);
        }
    }

    private void a(ud ud2, Player player, Location location, oR oR2) {
        Vector vector = location.toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 0.02) {
            return;
        }
        this.a(ud2, player, vector.normalize(), 0.22 * oR2.czN.Ee(), oR2);
    }

    private void a(Player player, Location location, oR oR2) {
        Vector vector = location.toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 0.01) {
            return;
        }
        Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX()).normalize().multiply((double)oR2.czI * 0.12);
        this.a(player, vector2, false, oR2);
    }

    private void a(ud ud2, Player player, Player player2, oR oR2, double d2) {
        Vector vector;
        Vector vector2 = player.getLocation().toVector().subtract(player2.getLocation().toVector()).setY(0.0);
        if (vector2.lengthSquared() < 0.01) {
            vector2 = player.getLocation().getDirection().multiply(-1.0).setY(0.0);
        }
        if ((vector = new Vector(-vector2.getZ(), 0.0, vector2.getX())).lengthSquared() > 0.01) {
            vector.normalize().multiply(0.28 * (double)oR2.czI);
            vector2.normalize().add(vector).normalize();
        }
        this.a(ud2, player, vector2, d2 * oR2.czN.Ee(), oR2);
    }

    private void b(ud ud2, Player player, Player player2, oR oR2, double d2) {
        Vector vector = player2.getLocation().toVector().subtract(player.getLocation().toVector()).setY(0.0);
        this.a(ud2, player, vector, d2 * oR2.czN.Ee(), oR2);
    }

    private void a(ud ud2, Player player, Player player2, oR oR2, double d2, double d3) {
        Vector vector = player2.getLocation().toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 0.01) {
            return;
        }
        vector.normalize();
        Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX()).multiply(oR2.czI);
        double d4 = d2 - oR2.czN.Ed();
        Vector vector3 = vector2.multiply(0.8).add(vector.multiply(oE.d(d4 * 0.24, -0.65, 0.65))).normalize();
        this.a(ud2, player, vector3, d3 * oR2.czN.Ee(), oR2);
    }

    private void a(ud ud2, Player player, Location location, oR oR2, double d2) {
        Vector vector;
        Vector vector2 = player.getLocation().toVector().subtract(location.toVector()).setY(0.0);
        if (vector2.lengthSquared() < 0.01) {
            vector2 = new Vector((double)oR2.czI, 0.0, 1.0);
        }
        if ((vector = new Vector(-vector2.getZ(), 0.0, vector2.getX())).lengthSquared() > 0.01) {
            vector2.normalize().multiply(0.78).add(vector.normalize().multiply(0.34 * (double)oR2.czI));
        }
        this.a(ud2, player, vector2, d2 * oR2.czN.Ee(), oR2);
    }

    private void a(ud ud2, Player player, Vector vector, double d2, oR oR2) {
        boolean bl2;
        boolean bl3 = qh.am((Entity)player);
        if (pu.b(oR2.cBB, bl3) == pv.PRESERVE_RAW) {
            return;
        }
        if (qi.g1(player)) {
            nM nM2 = ud2.ah(nM.class);
            if (nM2 == null || vector.lengthSquared() < 1.0E-6) {
                return;
            }
            Vector vector2 = vector.clone().setY(0.0).normalize();
            Vector vector3 = player.getEyeLocation().getDirection().setY(0.0);
            if (vector3.lengthSquared() < 1.0E-6) {
                vector3 = vector2.clone();
            } else {
                vector3.normalize();
            }
            Vector vector4 = new Vector(-vector3.getZ(), 0.0, vector3.getX());
            qi.a(ud2, player, player.getLocation().add(vector2), nM2, new qj(vector2.dot(vector3), vector2.dot(vector4), d2 >= 0.23), 1, oR2.czN.Ee(), oR2.eating || oR2.cAK || oR2.cBr > 0L, System.currentTimeMillis());
            return;
        }
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        if (vector.lengthSquared() < 1.0E-6) {
            return;
        }
        vector = vector.clone().setY(0.0).normalize();
        long l2 = System.currentTimeMillis();
        Location location = player.getLocation().add(vector.clone().multiply(6.0));
        tU tU2 = this.cyi.a(player, location, oR2.czR, tV.CART, l2);
        if (tU2.NJ()) {
            vector = tU2.NK();
            if (tU2.NN()) {
                d2 *= 0.92;
            }
        } else if (tU2.NO() == tW.BLOCKED) {
            this.c(player, oR2);
            return;
        }
        oJ oJ2 = this.a(player, vector, bl3);
        if (bl3 && tU2.NL()) {
            oJ2 = oJ.JUMP;
        }
        if (bl3 && oJ2 == oJ.JUMP && l2 >= oR2.cBC) {
            Vector vector5 = player.getVelocity();
            vector5.setY(Math.max(0.42, vector5.getY()));
            player.setVelocity(vector5);
            oR2.cBC = l2 + 300L;
        } else if (bl3 && oJ2 != oJ.SAFE) {
            this.cyi.a(oR2.czR);
            this.c(player, oR2);
            return;
        }
        boolean bl4 = bl2 = this.bq(player) || tU2.NN();
        if (bl2) {
            d2 = Math.min(d2, 0.205);
        }
        Vector vector6 = vector.clone().multiply(d2);
        boolean bl5 = !bl2 && d2 >= 0.23;
        this.a(player, vector6, bl5, oR2);
    }

    private oJ a(Player player, Vector vector, boolean bl2) {
        if (vector == null || vector.lengthSquared() < 1.0E-6) {
            return oJ.BLOCKED;
        }
        Vector vector2 = vector.clone().setY(0.0).normalize();
        Block block = player.getLocation().add(vector2.multiply(0.72)).getBlock();
        Block block2 = block.getRelative(0, 1, 0);
        if (block.isPassable() && block2.isPassable()) {
            if (!bl2) {
                return oJ.SAFE;
            }
            Block block3 = block.getRelative(0, -1, 0);
            if (block3.getType().isSolid() && this.k(block) && this.k(block2)) {
                return oJ.SAFE;
            }
            Block block4 = block3.getRelative(0, -1, 0);
            boolean bl3 = block3.isPassable() && block4.getType().isSolid() && this.k(block) && this.k(block2) && this.k(block3) && this.k(block4);
            return bl3 ? oJ.SAFE : oJ.DROP;
        }
        Block block5 = block.getRelative(0, 1, 0);
        Block block6 = block.getRelative(0, 2, 0);
        if (!block.isPassable() && block.getType().isSolid() && player.getLocation().getBlock().getRelative(0, 2, 0).isPassable() && block5.isPassable() && block6.isPassable() && this.k(block5) && this.k(block6)) {
            return oJ.JUMP;
        }
        return oJ.BLOCKED;
    }

    private void a(Player player, Vector vector, boolean bl2, oR oR2) {
        double d2;
        double d3;
        boolean bl3 = qh.am((Entity)player);
        pv pv2 = pu.b(oR2.cBB, bl3);
        if (pv2 == pv.PRESERVE_RAW) {
            return;
        }
        if (vector == null || vector.lengthSquared() < 1.0E-8) {
            this.c(player, oR2);
            return;
        }
        Vector vector2 = player.getVelocity();
        if (pv2 == pv.BLEND) {
            d3 = pu.be(oR2.cBB);
            vector2.setX(vector2.getX() * (1.0 - d3) + vector.getX() * d3);
            vector2.setZ(vector2.getZ() * (1.0 - d3) + vector.getZ() * d3);
            d2 = pu.bf(oR2.cBB);
        } else {
            vector2.setX(vector2.getX() * 0.18 + vector.getX());
            vector2.setZ(vector2.getZ() * 0.18 + vector.getZ());
            d2 = bl2 ? 0.286 : 0.216;
        }
        d3 = Math.hypot(vector2.getX(), vector2.getZ());
        if (d3 > d2) {
            double d4 = d2 / d3;
            vector2.setX(vector2.getX() * d4);
            vector2.setZ(vector2.getZ() * d4);
        }
        player.setVelocity(vector2);
        player.setSprinting(pv2 == pv.NORMAL && bl2);
    }

    private void c(Player player, oR oR2) {
        if (player == null) {
            return;
        }
        boolean bl2 = qh.am((Entity)player);
        if (pu.b(oR2.cBB, bl2) == pv.PRESERVE_RAW) {
            return;
        }
        Vector vector = player.getVelocity();
        vector.setX(vector.getX() * 0.12);
        vector.setZ(vector.getZ() * 0.12);
        player.setVelocity(vector);
        player.setSprinting(false);
    }

    private void b(Player player, nM nM2, oR oR2, long l2) {
        if (nM2.tU()) {
            oR2.cAJ = 0L;
            return;
        }
        ItemStack itemStack = player.getInventory().getItemInOffHand();
        if (nM2.wj() <= 0 || !"totem".equalsIgnoreCase(nM2.wi())) {
            oR2.cAJ = 0L;
            if (itemStack.getType() == Material.TOTEM_OF_UNDYING) {
                player.getInventory().setItemInOffHand(null);
            }
            return;
        }
        if (itemStack.getType() == Material.TOTEM_OF_UNDYING) {
            oR2.v(itemStack);
            oR2.cAJ = 0L;
            return;
        }
        if (nM2.ai(l2) || itemStack.getType() != Material.AIR) {
            return;
        }
        if (oR2.cAJ == 0L) {
            oR2.cAJ = l2 + 100L + oR2.czO.nextLong(151L);
            return;
        }
        if (l2 < oR2.cAJ) {
            return;
        }
        oR2.cAJ = 0L;
        if (nM2.vu()) {
            player.getInventory().setItemInOffHand(this.a(player, oR2, Material.TOTEM_OF_UNDYING));
            return;
        }
        for (int i2 = 0; i2 < player.getInventory().getStorageContents().length; ++i2) {
            ItemStack itemStack2 = player.getInventory().getItem(i2);
            if (itemStack2 == null || itemStack2.getType() != Material.TOTEM_OF_UNDYING) continue;
            ItemStack itemStack3 = itemStack2.clone();
            itemStack3.setAmount(1);
            player.getInventory().setItemInOffHand(itemStack3);
            if (itemStack2.getAmount() <= 1) {
                player.getInventory().setItem(i2, null);
            } else {
                itemStack2.setAmount(itemStack2.getAmount() - 1);
                player.getInventory().setItem(i2, itemStack2);
            }
            return;
        }
    }

    private boolean j(ud ud2, Player player, Player player2, nM nM2, oR oR2, long l2) {
        boolean bl2;
        if (oR2.cBr > 0L) {
            double d2 = oE.h(player.getLocation(), player2.getLocation());
            if (d2 <= 4.25 || d2 <= 5.0 && this.g(player2, player) || l2 - oR2.cAn <= 450L) {
                this.d(player, oR2);
                oR2.cAC = l2 + 1250L;
                oR2.cAp = Math.max(oR2.cAp, l2 + 1100L);
                oR2.cAq = Math.max(oR2.cAq, l2 + 1100L);
                oR2.cAt = Math.min(oR2.cAt, l2);
                return false;
            }
            return this.a(ud2, player, oR2, l2);
        }
        double d3 = oE.h(player.getLocation(), player2.getLocation());
        boolean bl3 = qh.am((Entity)player) && !nM2.cee;
        boolean bl4 = bl2 = bl3 && d3 >= 5.0 && l2 - oR2.cAn >= 450L && pP.u(l2, oR2.cAC);
        if (!bl2 || !this.c(player, nM2, oR2, l2)) {
            return false;
        }
        return this.a(ud2, player, oR2, l2);
    }

    private boolean c(Player player, nM nM2, oR oR2, long l2) {
        PotionEffectType potionEffectType2;
        ArrayList<PotionEffectType> arrayList = new ArrayList<PotionEffectType>(3);
        if (!this.a(player, PotionEffectType.FIRE_RESISTANCE)) {
            arrayList.add(PotionEffectType.FIRE_RESISTANCE);
        }
        if (!this.a(player, PotionEffectType.SPEED)) {
            arrayList.add(PotionEffectType.SPEED);
        }
        if (!this.a(player, PotionEffectType.STRENGTH)) {
            arrayList.add(PotionEffectType.STRENGTH);
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        for (PotionEffectType potionEffectType2 : arrayList) {
            boolean bl2 = false;
            for (ItemStack itemStack : player.getInventory().getContents()) {
                if (!this.a(itemStack, potionEffectType2)) continue;
                bl2 = true;
                break;
            }
            if (bl2) continue;
            return false;
        }
        this.bn(player);
        this.b(player, nM2.vu(), oR2);
        int n2 = player.getInventory().getHeldItemSlot();
        potionEffectType2 = player.getInventory().getItemInMainHand();
        ArrayList<ItemStack> arrayList2 = new ArrayList<ItemStack>(arrayList.size());
        for (PotionEffectType potionEffectType3 : arrayList) {
            ItemStack itemStack = this.a(player, potionEffectType3, nM2.vu());
            if (itemStack == null) {
                return false;
            }
            arrayList2.add(itemStack);
        }
        oR2.cBs = List.copyOf(arrayList);
        oR2.cBt = List.copyOf(arrayList2);
        oR2.cBu.clear();
        oR2.cBv = 0;
        oR2.cBr = l2;
        oR2.cBw = l2;
        oR2.cBx = 0L;
        oR2.cBy = nM2.vu();
        oR2.cBz = n2;
        oR2.cBA = potionEffectType2 == null ? null : potionEffectType2.clone();
        return true;
    }

    private boolean a(ud ud2, Player player, oR oR2, long l2) {
        this.a(ud2, player, oR2);
        player.setRotation(player.getLocation().getYaw(), 90.0f);
        if (oR2.cBv < oR2.cBt.size() && l2 >= oR2.cBw) {
            PotionEffectType potionEffectType;
            ItemStack itemStack = oR2.cBt.get(oR2.cBv);
            PotionEffect potionEffect = this.b(itemStack, potionEffectType = oR2.cBs.get(oR2.cBv));
            if (potionEffect == null || !this.a(player, itemStack, oR2)) {
                this.d(player, oR2);
                oR2.cAC = l2 + 4000L;
                return false;
            }
            oR2.cBu.add(potionEffect);
            ++oR2.cBv;
            oR2.cBw = l2 + 100L;
            if (oR2.cBv >= oR2.cBt.size()) {
                oR2.cBx = l2 + 350L;
            }
        }
        if (oR2.cBx > 0L && l2 >= oR2.cBx) {
            for (PotionEffect potionEffect : oR2.cBu) {
                player.addPotionEffect(new PotionEffect(potionEffect.getType(), potionEffect.getDuration(), potionEffect.getAmplifier(), potionEffect.isAmbient(), potionEffect.hasParticles(), potionEffect.hasIcon()), true);
            }
            this.d(player, oR2);
            oR2.cAC = l2 + 500L;
        }
        return true;
    }

    private ItemStack a(Player player, PotionEffectType potionEffectType, boolean bl2) {
        for (int i2 = 0; i2 < player.getInventory().getStorageContents().length; ++i2) {
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (!this.a(itemStack, potionEffectType)) continue;
            ItemStack itemStack2 = itemStack.clone();
            itemStack2.setAmount(1);
            if (!bl2) {
                if (itemStack.getAmount() <= 1) {
                    player.getInventory().setItem(i2, null);
                } else {
                    itemStack.setAmount(itemStack.getAmount() - 1);
                    player.getInventory().setItem(i2, itemStack);
                }
            }
            return itemStack2;
        }
        return null;
    }

    private boolean a(Player player, ItemStack itemStack, oR oR2) {
        player.getInventory().setItemInMainHand(itemStack.clone());
        try {
            ThrownPotion thrownPotion = (ThrownPotion)player.launchProjectile(ThrownPotion.class, new Vector(0.0, -0.55, 0.0));
            if (thrownPotion == null || !thrownPotion.isValid()) {
                if (thrownPotion != null) {
                    thrownPotion.remove();
                }
                return false;
            }
            thrownPotion.setItem(itemStack.clone());
            thrownPotion.setSilent(true);
        }
        catch (RuntimeException runtimeException) {
            return false;
        }
        float f2 = 0.4f / (oR2.czO.nextFloat() * 0.4f + 0.8f);
        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_SPLASH_POTION_THROW, SoundCategory.PLAYERS, 0.5f, f2);
        return true;
    }

    private void d(Player player, oR oR2) {
        if (player != null && player.isValid() && !oR2.cBy) {
            for (int i2 = oR2.cBv; i2 < oR2.cBt.size(); ++i2) {
                player.getInventory().addItem(new ItemStack[]{oR2.cBt.get(i2).clone()});
            }
        }
        if (player != null && player.isValid() && oR2.cBz >= 0 && oR2.cBz < 9) {
            player.getInventory().setItem(oR2.cBz, oR2.cBA == null ? null : oR2.cBA.clone());
            player.getInventory().setHeldItemSlot(oR2.cBz);
        }
        oR2.cBs = List.of();
        oR2.cBt = List.of();
        oR2.cBu.clear();
        oR2.cBv = 0;
        oR2.cBr = 0L;
        oR2.cBw = 0L;
        oR2.cBx = 0L;
        oR2.cBy = false;
        oR2.cBz = -1;
        oR2.cBA = null;
    }

    private boolean d(oR oR2, long l2) {
        return oR2.cBh > 0L && l2 - oR2.cBh > 850L;
    }

    private void e(oR oR2, long l2) {
        oR2.cBg = null;
        oR2.cBr = 0L;
        this.h(oR2);
        oR2.cAC = l2 + 4000L;
    }

    private float g(oR oR2) {
        return 87.0f + oR2.czO.nextFloat() * 1.8f;
    }

    private boolean a(ud ud2, Player player, nM nM2, oR oR2) {
        float f2;
        this.a(ud2, player, oR2);
        float f3 = oR2.cBl <= 0 ? player.getLocation().getPitch() : oR2.cBk;
        oR2.cBk = f2 = pP.c(f3, oR2.cBj, 42.0f + (float)nM2.uR() * 3.0f);
        ++oR2.cBl;
        player.setRotation(player.getLocation().getYaw(), f2);
        return pP.d(f2, oR2.cBj, 1.25f);
    }

    private void a(ud ud2, Player player, oR oR2) {
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        player.setSprinting(false);
        if (pu.b(oR2.cBB, qh.am((Entity)player)) == pv.PRESERVE_RAW) {
            return;
        }
        Vector vector = player.getVelocity();
        vector.setX(0.0);
        vector.setZ(0.0);
        player.setVelocity(vector);
    }

    private void h(oR oR2) {
        oR2.cBh = 0L;
        oR2.cBi = 0L;
        oR2.cBj = 0.0f;
        oR2.cBk = 0.0f;
        oR2.cBl = 0;
        oR2.czQ.reset();
    }

    private void bh(Player player) {
        if (player == null) {
            return;
        }
        player.setGravity(true);
        if (player.isFlying()) {
            player.setFlying(false);
        }
        player.removePotionEffect(PotionEffectType.LEVITATION);
        player.removePotionEffect(PotionEffectType.SLOW_FALLING);
    }

    private void bi(Player player) {
        if (player.getLevel() == 0 && player.getTotalExperience() == 0 && player.getExp() == 0.0f) {
            return;
        }
        player.setLevel(0);
        player.setExp(0.0f);
        player.setTotalExperience(0);
    }

    private void a(Player player, nM nM2, long l2) {
        if (player == null || nM2 == null || !nM2.cee) {
            return;
        }
        long l3 = Math.max(0L, l2 - nM2.cef);
        Vector vector = player.getVelocity();
        boolean bl2 = qh.am((Entity)player);
        if (!pu.a(l3, bl2, vector.getX(), vector.getY(), vector.getZ())) {
            return;
        }
        nM2.wX();
        nM2.cew = false;
        nM2.cev = 0L;
    }

    private boolean a(Player player, nM nM2, oR oR2, PotionEffectType potionEffectType, long l2) {
        ThrownPotion thrownPotion;
        ItemStack itemStack = player.getInventory().getItemInMainHand();
        if (itemStack == null || itemStack.getType() != Material.SPLASH_POTION) {
            return false;
        }
        ItemStack itemStack2 = itemStack.clone();
        itemStack2.setAmount(1);
        PotionEffect potionEffect = this.b(itemStack2, potionEffectType);
        if (potionEffect == null) {
            return false;
        }
        Location location = player.getLocation().add(0.0, 0.05, 0.0);
        Vector vector = location.toVector().subtract(player.getEyeLocation().toVector());
        if (vector.lengthSquared() < 0.01) {
            return false;
        }
        try {
            thrownPotion = (ThrownPotion)player.launchProjectile(ThrownPotion.class, vector.normalize().multiply(0.72));
            if (thrownPotion == null) {
                return false;
            }
            thrownPotion.setItem(itemStack2.clone());
        }
        catch (RuntimeException runtimeException) {
            return false;
        }
        if (!nM2.vu() && !this.b(player, Material.SPLASH_POTION)) {
            thrownPotion.remove();
            return false;
        }
        player.swingMainHand();
        player.getWorld().playSound(player.getLocation(), Sound.ENTITY_SPLASH_POTION_THROW, 0.65f, 0.96f + oR2.czO.nextFloat() * 0.08f);
        UUID uUID = thrownPotion.getUniqueId();
        this.cyn.put(uUID, oR2.czL);
        oR2.cBm = uUID;
        oR2.cBn = potionEffect;
        oR2.cBo = l2;
        oR2.cBp = 0L;
        oR2.cBq = 0.0;
        return true;
    }

    private boolean a(Player player, PotionEffectType potionEffectType, int n2) {
        ItemStack itemStack;
        int n3;
        int n4 = -1;
        for (n3 = 0; n3 < player.getInventory().getStorageContents().length; ++n3) {
            itemStack = player.getInventory().getItem(n3);
            if (!this.a(itemStack, potionEffectType)) continue;
            n4 = n3;
            break;
        }
        if (n4 < 0) {
            return false;
        }
        if (n4 < 9) {
            player.getInventory().setHeldItemSlot(n4);
            return true;
        }
        n3 = oE.ad(n2, 0, 8);
        itemStack = player.getInventory().getItem(n3);
        player.getInventory().setItem(n3, player.getInventory().getItem(n4));
        player.getInventory().setItem(n4, itemStack);
        player.getInventory().setHeldItemSlot(n3);
        return true;
    }

    private boolean a(ItemStack itemStack, PotionEffectType potionEffectType) {
        ItemMeta itemMeta;
        if (itemStack == null || itemStack.getType() != Material.SPLASH_POTION || !((itemMeta = itemStack.getItemMeta()) instanceof PotionMeta)) {
            return false;
        }
        PotionMeta potionMeta = (PotionMeta)itemMeta;
        return potionMeta.getCustomEffects().stream().anyMatch(potionEffect -> potionEffect.getType().equals(potionEffectType));
    }

    private PotionEffect b(ItemStack itemStack, PotionEffectType potionEffectType) {
        ItemMeta itemMeta;
        if (itemStack == null || itemStack.getType() != Material.SPLASH_POTION || potionEffectType == null || !((itemMeta = itemStack.getItemMeta()) instanceof PotionMeta)) {
            return null;
        }
        PotionMeta potionMeta = (PotionMeta)itemMeta;
        return potionMeta.getCustomEffects().stream().filter(potionEffect -> potionEffect.getType().equals(potionEffectType)).findFirst().orElse(null);
    }

    private void g(Player player, oR oR2, long l2) {
        PotionEffect potionEffect = oR2.cBn;
        if (potionEffect == null) {
            return;
        }
        if (this.a(player, potionEffect.getType())) {
            this.a(oR2, l2, true);
            return;
        }
        if (oR2.cBp > 0L && l2 - oR2.cBp >= 50L) {
            int n2 = pP.a(potionEffect.getDuration(), oR2.cBq);
            if (n2 > 0) {
                player.addPotionEffect(new PotionEffect(potionEffect.getType(), n2, potionEffect.getAmplifier(), potionEffect.isAmbient(), potionEffect.hasParticles(), potionEffect.hasIcon()), true);
                this.a(oR2, l2, true);
            } else {
                this.a(oR2, l2, false);
            }
            return;
        }
        if (pP.b(l2, oR2.cBo, 900L)) {
            this.a(oR2, l2, false);
        }
    }

    private void a(oR oR2, long l2, boolean bl2) {
        if (oR2.cBm != null) {
            this.cyn.remove(oR2.cBm);
        }
        oR2.cBm = null;
        oR2.cBn = null;
        oR2.cBo = 0L;
        oR2.cBp = 0L;
        oR2.cBq = 0.0;
        if (!bl2) {
            oR2.cBr = 0L;
        }
        oR2.cAC = bl2 ? l2 : Math.max(oR2.cAC, l2 + 2000L);
    }

    private double a(Location location, Player player) {
        if (location == null || location.getWorld() == null || player == null || !location.getWorld().equals((Object)player.getWorld())) {
            return 0.0;
        }
        Location location2 = player.getLocation().add(0.0, 0.9, 0.0);
        double d2 = location.distance(location2);
        return Math.max(0.0, 1.0 - d2 / 4.0);
    }

    private boolean a(Player player, PotionEffectType potionEffectType) {
        PotionEffect potionEffect = player.getPotionEffect(potionEffectType);
        return potionEffect != null && potionEffect.getDuration() > 200;
    }

    private boolean k(ud ud2, Player player, Player player2, nM nM2, oR oR2, long l2) {
        boolean bl2;
        boolean bl3;
        Material material = this.bo(player2);
        boolean bl4 = bl3 = player2.isHandRaised() && (material == Material.BOW || material == Material.CROSSBOW) && oE.h(player.getLocation(), player2.getLocation()) <= 10.5 && this.b(player2, player, oR2);
        if (bl3) {
            oR2.cAw = l2;
        }
        boolean bl5 = bl2 = l2 - oR2.cAw <= 500L;
        if (!bl3 && !bl2) {
            oR2.cAy = null;
            oR2.cAx = 0L;
            return false;
        }
        if (oR2.cAy == null) {
            if (l2 < oR2.cAv) {
                return false;
            }
            oR2.cAv = l2 + 900L + oR2.czO.nextLong(701L);
            int n2 = nM2.vs();
            if (n2 <= 0 || oR2.czO.nextInt(100) >= n2 || !this.a(player, Material.OBSIDIAN, nM2.vu(), oR2)) {
                return false;
            }
            oR2.cAy = this.b(player, player2.getLocation().getBlock());
            oR2.cAx = l2;
            if (oR2.cAy == null) {
                return false;
            }
        }
        if (l2 - oR2.cAx > 650L) {
            oR2.cAy = null;
            oR2.cAx = 0L;
            return false;
        }
        if (!this.a(player, Material.OBSIDIAN, 5, nM2.vu(), oR2)) {
            oR2.cAy = null;
            return false;
        }
        pT pT2 = this.cyh.a(oR2.czL, player, oR2.cAy, Material.OBSIDIAN);
        if (pT2 == null) {
            oR2.cAy = this.b(player, player2.getLocation().getBlock());
            return oR2.cAy != null;
        }
        this.a(ud2, player, player2, oR2, 0.18);
        double d2 = oR2.czQ.a(player, pT2.Ge(), nM2.uR(), nM2.vw(), l2, oD.PLACEMENT);
        if (d2 > 2.3 || !oR2.czQ.a(player, pT2.Ge(), 2.5) || !this.cyh.a(player, pT2)) {
            return true;
        }
        boolean bl6 = this.cyh.a(oR2.czL, player, pT2, nM2.vu(), 120L);
        if (bl6) {
            oR2.cAy = null;
            oR2.cAx = 0L;
        }
        return true;
    }

    private boolean l(ud ud2, Player player, Player player2, nM nM2, oR oR2, long l2) {
        boolean bl2;
        double d2 = oE.h(player.getLocation(), player2.getLocation());
        boolean bl3 = bl2 = d2 <= 4.25 && this.b(player, player2, oR2) && (this.g(player2, player) || l2 - oR2.cAn < 550L);
        if (!bl2) {
            oR2.cAB = null;
            oR2.cAA = 0L;
            return false;
        }
        if (oR2.cAB == null) {
            if (l2 < oR2.cAz || !this.a(player, Material.COBWEB, nM2.vu(), oR2)) {
                return false;
            }
            oR2.cAz = l2 + 1250L + oR2.czO.nextLong(1051L);
            int n2 = nM2.vs();
            if (n2 <= 0 || oR2.czO.nextInt(100) >= n2) {
                return false;
            }
            oR2.cAB = this.e(player, player2);
            oR2.cAA = l2;
            if (oR2.cAB == null) {
                return false;
            }
        }
        if (l2 - oR2.cAA > 650L) {
            oR2.cAB = null;
            oR2.cAA = 0L;
            return false;
        }
        Block block = this.e(player, player2);
        if (block != null && oE.h(block.getLocation().add(0.5, 0.0, 0.5), oR2.cAB.getLocation().add(0.5, 0.0, 0.5)) > 1.25) {
            oR2.cAB = block;
            oR2.cAA = l2;
        }
        if (!this.a(player, Material.COBWEB, 5, nM2.vu(), oR2)) {
            oR2.cAB = null;
            return false;
        }
        pT pT2 = this.cyh.b(oR2.czL, player, oR2.cAB, Material.COBWEB);
        if (pT2 == null) {
            oR2.cAB = block;
            return block != null;
        }
        this.a(ud2, player, player2, oR2, 0.2);
        double d3 = oR2.czQ.a(player, pT2.Ge(), nM2.uR(), nM2.vw(), l2, oD.PLACEMENT);
        if (d3 > 2.35 || !oR2.czQ.a(player, pT2.Ge(), 2.55) || !this.cyh.a(player, pT2)) {
            return true;
        }
        boolean bl4 = this.cyh.a(oR2.czL, player, pT2, nM2.vu(), 200L);
        if (bl4) {
            oR2.cAB = null;
            oR2.cAA = 0L;
            oR2.cAt = Math.max(oR2.cAt, l2 + 90L);
        }
        return true;
    }

    private Block e(Player player, Player player2) {
        Vector vector = player2.getVelocity().clone().setY(0.0);
        Location location = player2.getLocation().clone().add(vector.multiply(2.0));
        Vector vector2 = player.getLocation().toVector().subtract(player2.getLocation().toVector()).setY(0.0);
        if (vector2.lengthSquared() > 1.0E-4) {
            vector2.normalize();
        }
        List<Location> list = List.of(location, player2.getLocation(), player2.getLocation().add(vector2.multiply(0.65)));
        Block block = null;
        double d2 = Double.MAX_VALUE;
        for (Location location2 : list) {
            double d3;
            Block block2 = location2.getBlock();
            if (!block2.isReplaceable() || !this.k(block2) || !block2.getRelative(0, -1, 0).getType().isSolid() || oE.a(player.getEyeLocation(), block2) > 4.35 || block2.getBoundingBox().overlaps(player.getBoundingBox()) || !((d3 = oE.h(block2.getLocation().add(0.5, 0.0, 0.5), location) + oE.a(player.getEyeLocation(), block2) * 0.08) < d2)) continue;
            block = block2;
            d2 = d3;
        }
        return block;
    }

    private boolean a(Player player, Player player2, nM nM2, oR oR2, double d2, long l2) {
        boolean bl2;
        boolean bl3 = bl2 = nM2.vf() && nM2.vn() > 0 && this.bj(player) < 0 && l2 >= oR2.cAP && l2 >= oR2.cAt && d2 >= 6.4 && (!this.g(player2, player) || d2 >= 8.0) && this.b(player, player2, oR2);
        if (!bl2) {
            oR2.cAR = 0L;
            return false;
        }
        if (oR2.cAR > 0L) {
            if (l2 < oR2.cAR) {
                return false;
            }
            oR2.cAR = 0L;
            return true;
        }
        if (l2 < oR2.cAQ) {
            return false;
        }
        oR2.cAQ = l2 + oR2.czN.bc(750L + oR2.czO.nextLong(751L));
        int n2 = 0;
        for (pO pO2 : pO.values()) {
            if (!this.a(pO2, nM2)) continue;
            n2 += Math.max(0, this.b(pO2, nM2));
        }
        int n3 = n2 <= 0 ? 100 : (int)Math.round((double)nM2.vn() * 100.0 / (double)n2);
        double d3 = Math.max(0.01, Math.min(1.0, (double)n3 / 100.0));
        if (oR2.czO.nextDouble() >= oR2.czN.y(d3)) {
            return false;
        }
        oR2.cAR = l2 + oR2.czN.a(50L, 220L, oR2.czO.nextDouble());
        return oR2.cAR <= l2;
    }

    private boolean b(oS oS2, Player player) {
        if (oS2.cBX != pO.XBOW) {
            return true;
        }
        Block block = oS2.cCK;
        Location location = this.c(oS2, player);
        return block != null && block.getType() == Material.FIRE && location != null && this.a(player.getEyeLocation(), location, block) && this.g(player.getEyeLocation(), location);
    }

    private boolean a(Player player, Player player2, nM nM2, oR oR2, oS oS2) {
        ExplosiveMinecart explosiveMinecart;
        Object object;
        if (!player.getWorld().equals((Object)player2.getWorld()) || player2.isDead() || player2.getGameMode() == GameMode.SPECTATOR) {
            return false;
        }
        if (oS2.cCv != null && (!((object = player.getWorld().getEntity(oS2.cCv)) instanceof ExplosiveMinecart) || !(explosiveMinecart = (ExplosiveMinecart)object).isValid() || explosiveMinecart.isDead() || explosiveMinecart.isIgnited())) {
            return false;
        }
        if (!oS2.cBY.czp || !this.k(oS2.cBY.czh)) {
            return false;
        }
        if (!oS2.cCt) {
            object = oR2.adaptiveMindGames ? oR2.cAj.a(150L, player.getLocation().getX(), player.getLocation().getZ()) : new pM(player2.getLocation().getX(), player2.getLocation().getY(), player2.getLocation().getZ(), 1.0, 0.0, 0.0);
            explosiveMinecart = oS2.cBY.czh.getLocation().add(0.5, 0.0, 0.5);
            if (Math.hypot(explosiveMinecart.getX() - ((pM)object).x(), explosiveMinecart.getZ() - ((pM)object).z()) > 3.15) {
                oN oN2 = this.a(player, player2, oR2, oS2.cBX);
                if (oN2 == null || !this.a(oS2, oN2)) {
                    return false;
                }
                oS2.cBY = oN2;
                oS2.cCK = oN2.czl;
                oS2.cCL = null;
            }
        }
        if (oS2.cBX == pO.CHAIN && oS2.cCE) {
            if (oS2.cBY.czj == null || !this.k(oS2.cBY.czj)) {
                return false;
            }
            if (!oS2.cCF) {
                boolean bl2;
                object = oR2.adaptiveMindGames ? oR2.cAj.a(150L, player.getLocation().getX(), player.getLocation().getZ()) : new pM(player2.getLocation().getX(), player2.getLocation().getY(), player2.getLocation().getZ(), 1.0, 0.0, 0.0);
                explosiveMinecart = oS2.cBY.czj.getLocation().add(0.5, 0.0, 0.5);
                boolean bl3 = bl2 = Math.hypot(explosiveMinecart.getX() - ((pM)object).x(), explosiveMinecart.getZ() - ((pM)object).z()) > 3.15 || oE.a(player.getEyeLocation(), oS2.cBY.czj) > 4.45;
                if (bl2) {
                    oN oN3;
                    oH oH2 = this.a(player2, oS2);
                    boolean bl4 = nM2.va() && (nM2.vu() || this.a(player, Material.OBSIDIAN, false) > 0);
                    oN oN4 = oN3 = oH2 == null ? null : this.a(player, player2, oR2, oS2, oH2, bl4);
                    if (oN3 == null) {
                        return false;
                    }
                    oS2.cBY = oN3;
                    oS2.cCL = null;
                }
            }
        }
        if (oS2.DX() == oT.SHOOT_XBOW && !this.b(oS2, player)) {
            return false;
        }
        return oE.h(player.getLocation(), player2.getLocation()) <= 20.0;
    }

    private boolean a(oS oS2, oN oN2) {
        return !(oS2.cBZ.contains((Object)oT.SUPPORT) != (oN2.czi != null) || oS2.cBX != pO.CHAIN && oS2.cBZ.contains((Object)oT.SECONDARY_SUPPORT) != (oN2.czk != null) || oS2.cBX == pO.BLOCK_CART && oS2.cBZ.contains((Object)oT.COVER) != (oN2.czm != null) || oS2.cBX == pO.PEARL_CART && oN2.czn == null);
    }

    private Location c(oS oS2, Player player) {
        Entity entity;
        UUID uUID = oS2.cCg.isEmpty() ? null : oS2.cCg.get(oS2.cCg.size() - 1);
        Entity entity2 = entity = uUID == null ? null : player.getWorld().getEntity(uUID);
        if (entity != null && entity.isValid() && !entity.isDead()) {
            return entity.getLocation().add(0.0, 0.35, 0.0);
        }
        return oS2.cBY.czh.getLocation().add(0.5, 0.4, 0.5);
    }

    private boolean a(Block block, oM oM2, oR oR2) {
        return switch (oM2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> {
                if (block.getType() == Material.OBSIDIAN && this.cyh.a(oR2.czL, block)) {
                    yield true;
                }
                yield false;
            }
            case 1 -> {
                if (Tag.RAILS.isTagged((Keyed)block.getType()) && this.cyh.a(oR2.czL, block)) {
                    yield true;
                }
                yield false;
            }
            case 3 -> {
                if (block.getType() == Material.FIRE && this.cyh.a(oR2.czL, block)) {
                    yield true;
                }
                yield false;
            }
            case 2 -> false;
        };
    }

    private long a(oS oS2, oT oT2) {
        if (oT2 == oT.DRAW_BOW) {
            return (long)oS2.cCa.a(pp.FIRE_OR_RELEASE) * 50L;
        }
        if (!(oS2.cBX != pO.INSTA && oS2.cBX != pO.PEARL_CART && oS2.cBX != pO.BLOCK_CART || oT2 != oT.SHOOT_BOW && oT2 != oT.RAIL)) {
            return 0L;
        }
        if (oS2.cBX == pO.BLOCK_CART && oT2 == oT.CART) {
            return 0L;
        }
        if (oS2.cBX == pO.XBOW && oT2 == oT.FIRE) {
            return 0L;
        }
        if (oS2.cBX == pO.CHAIN && oT2 == oT.WAIT_CHAIN_IMPACT) {
            return (long)oS2.cCa.a(pp.REACTION) * 50L;
        }
        if (oS2.cBX == pO.CHAIN && oT2 == oT.SECONDARY_SUPPORT && oS2.cBY.czk == null) {
            return 0L;
        }
        if (oS2.cBX == pO.PRE_RAIL && oT2 == oT.SHOOT_BOW) {
            return 0L;
        }
        if (oT2 == oT.SHOOT_BOW || oT2 == oT.SHOOT_XBOW) {
            return 0L;
        }
        return (long)oS2.cCa.a(this.a(oT2)) * 50L;
    }

    private pp a(oT oT2) {
        return switch (oT2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0, 1, 7 -> pp.BLOCK;
            case 2, 3 -> pp.RAIL;
            case 4, 5 -> pp.CART;
            case 6, 10, 11 -> pp.FIRE_OR_RELEASE;
            case 12, 13 -> pp.PEARL;
            case 14 -> pp.REACTION;
            case 8, 9 -> pp.AIM;
            case 15 -> pp.RECOVERY;
        };
    }

    private boolean a(pO pO2, nM nM2) {
        return switch (pO2) {
            default -> throw new MatchException(null, null);
            case pO.PRE_CART -> nM2.vc();
            case pO.PRE_RAIL -> nM2.vd();
            case pO.INSTA -> nM2.ve();
            case pO.XBOW -> nM2.vf();
            case pO.PEARL_CART -> {
                if (nM2.uX() && nM2.vg()) {
                    yield true;
                }
                yield false;
            }
            case pO.BLOCK_CART -> nM2.vh();
            case pO.LEDGE -> nM2.vi();
            case pO.CHAIN -> nM2.vj();
        };
    }

    private int b(pO pO2, nM nM2) {
        return switch (pO2) {
            default -> throw new MatchException(null, null);
            case pO.PRE_CART -> nM2.vk();
            case pO.PRE_RAIL -> nM2.vl();
            case pO.INSTA -> nM2.vm();
            case pO.XBOW -> nM2.vn();
            case pO.PEARL_CART -> nM2.vo();
            case pO.BLOCK_CART -> nM2.vp();
            case pO.LEDGE -> nM2.vq();
            case pO.CHAIN -> nM2.vr();
        };
    }

    private boolean a(Player player, Material material, int n2, boolean bl2, oR oR2) {
        int n3 = this.c(player, material);
        if (n3 >= 0) {
            oR2.v(player.getInventory().getItem(n3));
            player.getInventory().setHeldItemSlot(n3);
            return true;
        }
        int n4 = this.d(player, material);
        int n5 = oE.ad(n2, 0, 8);
        if (n4 >= 0) {
            ItemStack itemStack = player.getInventory().getItem(n4);
            oR2.v(itemStack);
            ItemStack itemStack2 = player.getInventory().getItem(n5);
            player.getInventory().setItem(n5, itemStack);
            player.getInventory().setItem(n4, itemStack2);
            player.getInventory().setHeldItemSlot(n5);
            return true;
        }
        if (!bl2) {
            return false;
        }
        player.getInventory().setItem(n5, this.a(player, oR2, material));
        player.getInventory().setHeldItemSlot(n5);
        return true;
    }

    private void a(Player player, Material material, int n2, oR oR2) {
        ItemStack itemStack = player.getInventory().getItem(n2);
        if (itemStack != null && itemStack.getType() == material) {
            oR2.v(itemStack);
        }
        if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) {
            player.getInventory().setItem(n2, this.a(player, oR2, material));
        }
    }

    private void a(Player player, Material material, oR oR2) {
        ItemStack[] itemStackArray;
        ItemStack[] itemStackArray2 = itemStackArray = player.getInventory().getStorageContents();
        int n2 = itemStackArray2.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            ItemStack itemStack = itemStackArray2[i2];
            if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) continue;
            oR2.v(itemStack);
            return;
        }
        int n3 = -1;
        for (n2 = 0; n2 < itemStackArray.length; ++n2) {
            ItemStack itemStack = itemStackArray[n2];
            if (itemStack != null && !itemStack.getType().isAir()) continue;
            n3 = n2;
            break;
        }
        if (n3 < 0) {
            n3 = material == Material.ARROW ? 18 : 19;
        }
        player.getInventory().setItem(n3, this.a(player, oR2, material));
    }

    private ItemStack a(Player player, oR oR2, Material material) {
        ItemStack itemStack = oR2.g(player, material);
        if (itemStack != null) {
            ItemStack itemStack2 = itemStack.clone();
            itemStack2.setAmount(material == Material.TNT_MINECART ? 1 : Math.min(material.getMaxStackSize(), Math.max(1, itemStack2.getAmount())));
            return itemStack2;
        }
        int n2 = material == Material.TNT_MINECART || material.getMaxStackSize() == 1 ? 1 : Math.min(64, material.getMaxStackSize());
        return new ItemStack(material, n2);
    }

    private boolean a(Player player, Material material, boolean bl2, oR oR2) {
        return bl2 || this.a(player, material, false) > 0;
    }

    private boolean a(Player player, boolean bl2, oR oR2) {
        for (ItemStack itemStack : player.getInventory().getContents()) {
            if (itemStack == null || itemStack.getType() != Material.BOW || !itemStack.containsEnchantment(Enchantment.FLAME)) continue;
            oR2.v(itemStack);
            return true;
        }
        if (!bl2) {
            return false;
        }
        ItemStack itemStack = oR2.czS.get(Material.BOW);
        return itemStack != null && itemStack.containsEnchantment(Enchantment.FLAME);
    }

    private int a(Player player, Material material, boolean bl2) {
        if (bl2) {
            return material == Material.TNT_MINECART ? 16 : 64;
        }
        int n2 = 0;
        for (ItemStack itemStack : player.getInventory().getContents()) {
            if (itemStack == null || itemStack.getType() != material) continue;
            n2 += itemStack.getAmount();
        }
        return n2;
    }

    private boolean a(Player player, Material material) {
        for (int i2 = 0; i2 < player.getInventory().getStorageContents().length; ++i2) {
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) continue;
            if (itemStack.getAmount() <= 1) {
                player.getInventory().setItem(i2, null);
            } else {
                itemStack.setAmount(itemStack.getAmount() - 1);
                player.getInventory().setItem(i2, itemStack);
            }
            return true;
        }
        return false;
    }

    private boolean b(Player player, Material material) {
        int n2 = player.getInventory().getHeldItemSlot();
        ItemStack itemStack = player.getInventory().getItem(n2);
        if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) {
            return false;
        }
        if (itemStack.getAmount() <= 1) {
            player.getInventory().setItem(n2, null);
        } else {
            itemStack.setAmount(itemStack.getAmount() - 1);
            player.getInventory().setItem(n2, itemStack);
        }
        return true;
    }

    private int c(Player player, Material material) {
        for (int i2 = 0; i2 < 9; ++i2) {
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType() != material) continue;
            return i2;
        }
        return -1;
    }

    private int d(Player player, Material material) {
        for (int i2 = 9; i2 < player.getInventory().getStorageContents().length; ++i2) {
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType() != material) continue;
            return i2;
        }
        return -1;
    }

    private int bj(Player player) {
        for (int i2 = 0; i2 < 9; ++i2) {
            CrossbowMeta crossbowMeta;
            ItemMeta itemMeta;
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType() != Material.CROSSBOW || !((itemMeta = itemStack.getItemMeta()) instanceof CrossbowMeta) || !(crossbowMeta = (CrossbowMeta)itemMeta).hasChargedProjectiles()) continue;
            return i2;
        }
        return -1;
    }

    private void bk(Player player) {
        ItemMeta itemMeta;
        int n2 = player.getInventory().getHeldItemSlot();
        ItemStack itemStack = player.getInventory().getItem(n2);
        if (itemStack != null && itemStack.getType() == Material.CROSSBOW && (itemMeta = itemStack.getItemMeta()) instanceof CrossbowMeta) {
            CrossbowMeta crossbowMeta = (CrossbowMeta)itemMeta;
            crossbowMeta.setChargedProjectiles(List.of());
            itemStack.setItemMeta((ItemMeta)crossbowMeta);
            player.getInventory().setItem(n2, itemStack);
        }
    }

    private void e(Player player, Material material) {
        int n2 = player.getInventory().getHeldItemSlot();
        ItemStack itemStack = player.getInventory().getItem(n2);
        if (itemStack == null || itemStack.getType() != material) {
            return;
        }
        ItemStack itemStack2 = itemStack.damage(1, (LivingEntity)player);
        player.getInventory().setItem(n2, itemStack2.isEmpty() ? null : itemStack2);
    }

    private boolean b(Player player, boolean bl2, oR oR2) {
        int n2;
        for (n2 = 0; n2 < 9; ++n2) {
            ItemStack object2 = player.getInventory().getItem(n2);
            if (object2 == null || !object2.getType().name().endsWith("_SWORD")) continue;
            oR2.v(object2);
            player.getInventory().setHeldItemSlot(n2);
            return true;
        }
        for (n2 = 9; n2 < player.getInventory().getStorageContents().length; ++n2) {
            ItemStack itemStack = player.getInventory().getItem(n2);
            if (itemStack == null || !itemStack.getType().name().endsWith("_SWORD")) continue;
            oR2.v(itemStack);
            ItemStack itemStack2 = player.getInventory().getItem(0);
            player.getInventory().setItem(0, itemStack);
            player.getInventory().setItem(n2, itemStack2);
            player.getInventory().setHeldItemSlot(0);
            return true;
        }
        if (bl2) {
            for (Map.Entry<Material, ItemStack> entry : oR2.czS.entrySet()) {
                if (!entry.getKey().name().endsWith("_SWORD")) continue;
                player.getInventory().setItem(0, entry.getValue().clone());
                player.getInventory().setHeldItemSlot(0);
                return true;
            }
        }
        return false;
    }

    private int u(ItemStack itemStack) {
        int n2 = 0;
        if (itemStack != null) {
            for (Map.Entry entry : itemStack.getEnchantments().entrySet()) {
                if (!((Enchantment)entry.getKey()).getKey().getKey().equals("quick_charge")) continue;
                n2 = (Integer)entry.getValue();
                break;
            }
        }
        return Math.max(5, 25 - n2 * 5);
    }

    private boolean bl(Player player) {
        Method method = this.cyg.BT();
        if (method == null) {
            return false;
        }
        try {
            method.invoke((Object)player, EquipmentSlot.HAND);
            return player.getInventory().getItemInMainHand().getType() != Material.AIR;
        }
        catch (ReflectiveOperationException | RuntimeException exception) {
            return false;
        }
    }

    private boolean a(Player player, oS oS2, Material material, long l2) {
        if (this.f(player, material)) {
            oS2.cCp = true;
            oS2.cCn = 0L;
            return true;
        }
        if (oS2.cCp) {
            if (oS2.cCn == 0L) {
                oS2.cCn = l2;
            }
            if (l2 - oS2.cCn <= 150L) {
                return true;
            }
            oS2.cCp = false;
            oS2.cCn = 0L;
            oS2.cCm = l2;
        }
        if (l2 < oS2.cCl || l2 < oS2.cCm) {
            return true;
        }
        if (oS2.cCo >= 4 || player.getInventory().getItemInMainHand().getType() != material) {
            return false;
        }
        boolean bl2 = this.bl(player);
        ++oS2.cCo;
        oS2.cCm = l2 + 125L;
        if (bl2 && this.f(player, material)) {
            oS2.cCp = true;
            oS2.cCn = 0L;
        }
        return true;
    }

    private boolean h(Player player, oR oR2, long l2) {
        if (this.f(player, Material.CROSSBOW)) {
            oR2.cAT = true;
            oR2.cAO = 0L;
            return true;
        }
        if (oR2.cAT) {
            if (oR2.cAO == 0L) {
                oR2.cAO = l2;
            }
            if (l2 - oR2.cAO <= 150L) {
                return true;
            }
            oR2.cAT = false;
            oR2.cAO = 0L;
            oR2.cAN = l2;
        }
        if (l2 < oR2.cAM || l2 < oR2.cAN) {
            return true;
        }
        if (oR2.cAS >= 4 || player.getInventory().getItemInMainHand().getType() != Material.CROSSBOW) {
            return false;
        }
        boolean bl2 = this.bl(player);
        ++oR2.cAS;
        oR2.cAN = l2 + 125L;
        if (oR2.cAS == 1) {
            player.getWorld().playSound(player.getLocation(), Sound.ITEM_CROSSBOW_LOADING_START, 0.62f, 0.98f);
        }
        if (bl2 && this.f(player, Material.CROSSBOW)) {
            oR2.cAT = true;
            oR2.cAO = 0L;
        }
        return true;
    }

    private int bm(Player player) {
        try {
            return Math.max(0, player.getActiveItemUsedTime());
        }
        catch (RuntimeException runtimeException) {
            return Math.max(0, Math.round(player.getHandRaisedTime()));
        }
    }

    private boolean f(Player player, Material material) {
        try {
            return player.isHandRaised() && player.getActiveItem() != null && player.getActiveItem().getType() == material;
        }
        catch (RuntimeException runtimeException) {
            return false;
        }
    }

    private void bn(Player player) {
        if (player == null) {
            return;
        }
        try {
            player.clearActiveItem();
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
    }

    private Material bo(Player player) {
        try {
            if (player.isHandRaised() && player.getActiveItem() != null) {
                return player.getActiveItem().getType();
            }
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
        ItemStack itemStack = player.getInventory().getItemInMainHand();
        return itemStack == null ? Material.AIR : itemStack.getType();
    }

    private boolean k(Block block) {
        return this.a(block, null);
    }

    private boolean a(Block block, oR oR2) {
        if (block == null || this.b(block, oR2)) {
            return false;
        }
        Block block2 = block.getRelative(0, -1, 0);
        if (this.b(block2, oR2)) {
            return false;
        }
        for (int i2 = -1; i2 <= 1; ++i2) {
            for (int i3 = -1; i3 <= 1; ++i3) {
                Block block3;
                if (i2 == 0 && i3 == 0 || !this.b(block3 = block.getRelative(i2, 0, i3), oR2)) continue;
                return false;
            }
        }
        return true;
    }

    private boolean b(Block block, oR oR2) {
        if (oR2 == null) {
            return qr.c(block);
        }
        Boolean bl2 = oR2.cAc.get(block);
        if (bl2 != null) {
            return bl2;
        }
        boolean bl3 = qr.c(block);
        oR2.cAc.put(block, bl3);
        return bl3;
    }

    private boolean g(Location location, Location location2) {
        Vector vector = location2.toVector().subtract(location.toVector());
        double d2 = vector.length();
        if (d2 < 0.15) {
            return true;
        }
        RayTraceResult rayTraceResult = location.getWorld().rayTraceBlocks(location, vector.normalize(), Math.max(0.0, d2 - 0.35), FluidCollisionMode.ALWAYS, true);
        return rayTraceResult == null || rayTraceResult.getHitBlock() == null;
    }

    private boolean a(Player player, Player player2, pM pM2, Location location) {
        BoundingBox boundingBox = player2.getBoundingBox();
        Location location2 = player2.getLocation();
        double d2 = pM2.x() - location2.getX();
        double d3 = pM2.y() - location2.getY();
        double d4 = pM2.z() - location2.getZ();
        return this.a(player.getEyeLocation(), location, boundingBox.getMinX() + d2, boundingBox.getMinY() + d3, boundingBox.getMinZ() + d4, boundingBox.getMaxX() + d2, boundingBox.getMaxY() + d3, boundingBox.getMaxZ() + d4);
    }

    private boolean a(oO oO2, Location location) {
        BoundingBox boundingBox = oO2.czw;
        double d2 = oO2.czx.x() - oO2.czv.getX();
        double d3 = oO2.czx.y() - oO2.czv.getY();
        double d4 = oO2.czx.z() - oO2.czv.getZ();
        return this.a(oO2.czt, location, boundingBox.getMinX() + d2, boundingBox.getMinY() + d3, boundingBox.getMinZ() + d4, boundingBox.getMaxX() + d2, boundingBox.getMaxY() + d3, boundingBox.getMaxZ() + d4);
    }

    private boolean a(Player player, Player player2, Location location) {
        BoundingBox boundingBox = player2.getBoundingBox();
        return this.a(player.getEyeLocation(), location, boundingBox.getMinX(), boundingBox.getMinY(), boundingBox.getMinZ(), boundingBox.getMaxX(), boundingBox.getMaxY(), boundingBox.getMaxZ());
    }

    private boolean b(oO oO2, Location location) {
        BoundingBox boundingBox = oO2.czw;
        return this.a(oO2.czt, location, boundingBox.getMinX(), boundingBox.getMinY(), boundingBox.getMinZ(), boundingBox.getMaxX(), boundingBox.getMaxY(), boundingBox.getMaxZ());
    }

    private boolean a(Location location, Location location2, double d2, double d3, double d4, double d5, double d6, double d7) {
        return pw.a(location.getX(), location.getY(), location.getZ(), location2.getX(), location2.getY(), location2.getZ(), d2, d3, d4, d5, d6, d7, 0.1);
    }

    private boolean b(Player player, Player player2, oR oR2) {
        if (oR2 != null && player2 != null && player != null) {
            UUID uUID = player.getUniqueId();
            UUID uUID2 = player2.getUniqueId();
            if (uUID.equals(oR2.czM) && uUID2.equals(oR2.cyL)) {
                if (!oR2.cAf) {
                    oR2.cAg = oE.f(player, player2);
                    oR2.cAf = true;
                }
                return oR2.cAg;
            }
            if (uUID.equals(oR2.cyL) && uUID2.equals(oR2.czM)) {
                if (!oR2.cAh) {
                    oR2.cAi = oE.f(player, player2);
                    oR2.cAh = true;
                }
                return oR2.cAi;
            }
        }
        return oE.f(player, player2);
    }

    static boolean f(Player player, Player player2) {
        return pq.i(player, player2);
    }

    private boolean a(Player player, Location location) {
        return this.a(player, player.getLocation(), location);
    }

    private boolean a(Player player, Location location, Location location2) {
        Vector vector = location.toVector().subtract(location2.toVector()).setY(0.0);
        if (vector.lengthSquared() < 0.01) {
            return false;
        }
        vector.normalize();
        Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX());
        for (Vector vector3 : List.of(vector, vector2, vector2.clone().multiply(-1.0))) {
            oJ oJ2 = this.a(player, vector3, true);
            if (oJ2 != oJ.SAFE && oJ2 != oJ.JUMP) continue;
            return true;
        }
        return false;
    }

    private boolean b(Player player, Location location, Location location2) {
        if (!qh.am((Entity)player) || location == null || location2 == null || !location.getWorld().equals((Object)location2.getWorld())) {
            return false;
        }
        double d2 = player.getEyeLocation().distance(location2);
        if (d2 < 3.0 || d2 > 4.45) {
            return false;
        }
        Block block = location.getBlock();
        int n2 = 0;
        for (BlockFace blockFace : cyf) {
            if (block.getRelative(blockFace).isPassable()) continue;
            ++n2;
        }
        if (n2 < 2) {
            return false;
        }
        Location location3 = location.clone().add(0.0, 0.62, 0.0);
        boolean bl2 = !this.g(location3, location2);
        boolean bl3 = n2 >= 3 && location2.getY() >= location.getY() + 0.7;
        return bl2 || bl3;
    }

    private oV bp(Player player) {
        ArrayList<ExplosiveMinecart> arrayList = new ArrayList<ExplosiveMinecart>();
        ArrayList<AbstractArrow> arrayList2 = new ArrayList<AbstractArrow>();
        BoundingBox boundingBox = player.getBoundingBox().expand(12.0, 10.0, 12.0);
        for (Entity entity2 : player.getWorld().getNearbyEntities(boundingBox, entity -> Bukkit.isOwnedByCurrentRegion((Entity)entity) && (entity instanceof ExplosiveMinecart || entity instanceof AbstractArrow))) {
            AbstractArrow abstractArrow;
            ExplosiveMinecart explosiveMinecart;
            if (entity2 instanceof ExplosiveMinecart && (explosiveMinecart = (ExplosiveMinecart)entity2).isValid() && !explosiveMinecart.isDead()) {
                arrayList.add(explosiveMinecart);
                continue;
            }
            if (!(entity2 instanceof AbstractArrow) || (abstractArrow = (AbstractArrow)entity2).isDead()) continue;
            arrayList2.add(abstractArrow);
        }
        return new oV(arrayList, arrayList2);
    }

    private boolean a(oR oR2, ExplosiveMinecart explosiveMinecart, List<AbstractArrow> list) {
        Location location = explosiveMinecart.getLocation();
        if (!Bukkit.isOwnedByCurrentRegion((Location)location, (int)1)) {
            return false;
        }
        Vector vector = location.toVector();
        BoundingBox boundingBox = explosiveMinecart.getBoundingBox().expand(4.0, 4.0, 4.0);
        for (AbstractArrow abstractArrow : list) {
            Player player;
            ProjectileSource projectileSource;
            Integer n2;
            if (!abstractArrow.getBoundingBox().overlaps(boundingBox) || (n2 = this.cyl.get(abstractArrow.getUniqueId())) != null && n2 == oR2.czL || (projectileSource = abstractArrow.getShooter()) instanceof Player && (player = (Player)projectileSource).getUniqueId().equals(oR2.czM)) continue;
            player = abstractArrow.getLocation();
            projectileSource = vector.clone().subtract(player.toVector());
            Vector vector2 = abstractArrow.getVelocity();
            if (!(vector2.lengthSquared() > 0.04) || !(projectileSource.lengthSquared() > 0.01) || !(vector2.normalize().dot(projectileSource.normalize()) > 0.72)) continue;
            return true;
        }
        return false;
    }

    private boolean g(Player player, Player player2) {
        Vector vector = player2.getLocation().toVector().subtract(player.getLocation().toVector()).setY(0.0);
        Vector vector2 = player.getVelocity().clone().setY(0.0);
        return vector.lengthSquared() > 0.01 && vector2.lengthSquared() > 0.006 && vector.normalize().dot(vector2.normalize()) > 0.38;
    }

    private boolean bq(Player player) {
        Block block = player.getLocation().getBlock();
        int n2 = 0;
        for (BlockFace blockFace : cyf) {
            if (block.getRelative(blockFace).isPassable()) continue;
            ++n2;
        }
        return n2 >= 2;
    }

    private boolean br(Player player) {
        Block block = player.getLocation().getBlock();
        for (BlockFace blockFace : cyf) {
            if (!block.getRelative(blockFace).getType().isSolid()) continue;
            return true;
        }
        return false;
    }

    private double h(Player player, Player player2) {
        double d2 = oE.h(player.getLocation(), player2.getLocation());
        if (d2 <= 3.4 && this.g(player2, player)) {
            return 6.0;
        }
        Material material = this.bo(player2);
        if (material == Material.BOW || material == Material.CROSSBOW) {
            return 5.0;
        }
        return 2.0;
    }

    private double bs(Player player) {
        return player.getHealth() + player.getAbsorptionAmount();
    }

    private boolean a(ud ud2, Player player, Player player2, nM nM2) {
        return ud2 != null && player != null && player2 != null && nM2 != null && ud2.nv() && player.isValid() && !player.isDead() && nM2.uQ() && nM.al(player2) && player2.getGameMode() != GameMode.SPECTATOR && player.getWorld().equals((Object)player2.getWorld()) && !player.getUniqueId().equals(player2.getUniqueId());
    }

    private void ai(ud ud2) {
        ub ub2 = ud2.ah(ub.class);
        if (ub2 != null && ub2.getFollowing() != null) {
            ub2.follow(null);
        }
    }

    private void i(oR oR2) {
        if (oR2.cBm != null) {
            Iterator<UUID> iterator = oR2.cBm;
            this.cyn.remove(iterator);
            Entity object = Bukkit.getEntity((UUID)((Object)iterator));
            this.af(object);
            oR2.cBm = null;
            oR2.cBn = null;
        }
        for (UUID uUID : oR2.czT) {
            this.cyl.remove(uUID);
            this.cym.remove(uUID);
            Entity entity = Bukkit.getEntity((UUID)uUID);
            if (!(entity instanceof Projectile)) continue;
            this.af(entity);
        }
        for (UUID uUID : oR2.czU) {
            this.cyo.remove(uUID);
        }
        this.j(oR2);
    }

    private void af(Entity entity) {
        if (entity == null) {
            return;
        }
        Runnable runnable = () -> {
            if (entity.isValid() && !entity.isDead()) {
                entity.remove();
            }
        };
        if (Bukkit.isOwnedByCurrentRegion((Entity)entity)) {
            runnable.run();
        } else {
            this.cyg.BD().c(entity, runnable);
        }
    }

    private static double h(Location location, Location location2) {
        double d2 = location.getX() - location2.getX();
        double d3 = location.getZ() - location2.getZ();
        return Math.hypot(d2, d3);
    }

    private static double a(Location location, Block block) {
        double d2 = oE.d(location.getX(), block.getX(), (double)block.getX() + 1.0);
        double d3 = oE.d(location.getY(), block.getY(), (double)block.getY() + 1.0);
        double d4 = oE.d(location.getZ(), block.getZ(), (double)block.getZ() + 1.0);
        return Math.sqrt(oE.u(location.getX() - d2) + oE.u(location.getY() - d3) + oE.u(location.getZ() - d4));
    }

    private static double u(double d2) {
        return d2 * d2;
    }

    static double d(double d2, double d3, double d4) {
        return Math.max(d3, Math.min(d4, d2));
    }

    private static int ad(int n2, int n3, int n4) {
        return Math.max(n3, Math.min(n4, n2));
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onPotionSplash(PotionSplashEvent potionSplashEvent) {
        oR oR2;
        UUID uUID = potionSplashEvent.getEntity().getUniqueId();
        Integer n2 = this.cyn.get(uUID);
        oR oR3 = oR2 = n2 == null ? null : this.cyj.get(n2);
        if (oR2 == null || !uUID.equals(oR2.cBm)) {
            this.cyn.remove(uUID);
            return;
        }
        Player player = this.ac(oR2.czM);
        if (player == null || !player.isValid() || player.isDead()) {
            this.a(oR2, System.currentTimeMillis(), false);
            return;
        }
        double d2 = potionSplashEvent.getAffectedEntities().contains(player) ? potionSplashEvent.getIntensity((LivingEntity)player) : 0.0;
        oR2.cBp = System.currentTimeMillis();
        oR2.cBq = Math.max(d2, this.a(potionSplashEvent.getEntity().getLocation(), player));
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onProjectileHit(ProjectileHitEvent projectileHitEvent) {
        Object object;
        UUID uUID = projectileHitEvent.getEntity().getUniqueId();
        Long l2 = this.cyq.get(uUID);
        UUID uUID2 = this.cym.remove(uUID);
        Integer n2 = this.cyl.get(uUID);
        oR oR2 = n2 == null ? null : this.cyj.get(n2);
        Object object2 = projectileHitEvent.getHitEntity();
        boolean bl2 = object2 instanceof ExplosiveMinecart && (this.cyo.containsKey((object = (ExplosiveMinecart)object2).getUniqueId()) || this.cyr.containsKey(object.getUniqueId()) || object.getUniqueId().equals(uUID2) || oR2 != null && oR2.cAl != null && object.getUniqueId().equals(oR2.cAl.cCv));
        this.z(uUID);
        if (!bl2 && l2 != null) {
            this.q(l2, System.currentTimeMillis());
        }
        if ((object = this.cyl.remove(uUID)) == null) {
            return;
        }
        object2 = this.cyj.get(object);
        if (object2 == null) {
            return;
        }
        object2.czT.remove(uUID);
        if (bl2) {
            object2.cAD = System.currentTimeMillis();
            return;
        }
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onEntityRemoved(EntityRemoveFromWorldEvent entityRemoveFromWorldEvent) {
        Long l2;
        oR oR2;
        Entity entity = entityRemoveFromWorldEvent.getEntity();
        UUID uUID = entity.getUniqueId();
        Integer n2 = this.cyn.get(uUID);
        oR oR3 = oR2 = n2 == null ? null : this.cyj.get(n2);
        if (oR2 != null && uUID.equals(oR2.cBm) && oR2.cBp == 0L) {
            l2 = this.ac(oR2.czM);
            oR2.cBp = System.currentTimeMillis();
            oR2.cBq = this.a(entity.getLocation(), (Player)l2);
        }
        if (entity instanceof Projectile) {
            oR oR4;
            this.cym.remove(uUID);
            l2 = this.cyq.get(uUID);
            this.z(uUID);
            Integer n3 = this.cyl.remove(uUID);
            oR oR5 = oR4 = n3 == null ? null : this.cyj.get(n3);
            if (oR4 != null) {
                oR4.czT.remove(uUID);
            }
            if (l2 != null) {
                this.q(l2, System.currentTimeMillis());
            }
        }
        if (entity instanceof ExplosiveMinecart) {
            this.a(uUID, System.currentTimeMillis());
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onVehicleDestroyed(VehicleDestroyEvent vehicleDestroyEvent) {
        if (vehicleDestroyEvent.getVehicle() instanceof ExplosiveMinecart) {
            UUID uUID = vehicleDestroyEvent.getVehicle().getUniqueId();
            Location location = vehicleDestroyEvent.getVehicle().getLocation().clone();
            this.cyg.BD().b(location, () -> this.a(uUID, System.currentTimeMillis()), 1L);
        }
    }

    private void a(UUID uUID, long l2) {
        oR oR2;
        Integer n2 = this.cyo.remove(uUID);
        oR oR3 = oR2 = n2 == null ? null : this.cyj.get(n2);
        if (oR2 != null) {
            oS oS2;
            oR2.czU.remove(uUID);
            oR2.czV.remove(uUID);
            if (uUID.equals(oR2.cAG)) {
                oR2.cAG = null;
                oR2.cAH = 0L;
            }
            if ((oS2 = oR2.cAl) != null) {
                oS2.cCg.remove(uUID);
                oS2.cCr = !oS2.cCg.isEmpty();
            }
        }
        this.cyh.ag(uUID);
        this.b(uUID, l2);
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onExplosionPrime(ExplosionPrimeEvent explosionPrimeEvent) {
        Object object = explosionPrimeEvent.getEntity();
        if (!(object instanceof ExplosiveMinecart)) {
            return;
        }
        ExplosiveMinecart explosiveMinecart = (ExplosiveMinecart)object;
        object = this.cyo.get(explosiveMinecart.getUniqueId());
        if (object == null) {
            return;
        }
        UUID uUID = explosiveMinecart.getUniqueId();
        this.cyg.BD().b(explosiveMinecart.getLocation().clone(), () -> this.aa(uUID), 2L);
        oR oR2 = this.cyj.get(object);
        if (oR2 == null || oR2.cAl == null) {
            return;
        }
        oS oS2 = oR2.cAl;
        if (oS2.cBX != pO.CHAIN || !oE.a(oS2.cCA, explosiveMinecart.getUniqueId(), oS2.cCC)) {
            return;
        }
        oS2.cCB = true;
        oS2.cCH = explosiveMinecart.getLocation().clone();
        Player player = this.ac(oR2.cyL);
        if (player != null && player.getWorld().equals((Object)explosiveMinecart.getWorld())) {
            oS2.cCI = player.getLocation().clone();
            oS2.cCJ = player.getVelocity().clone();
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onExplosion(EntityExplodeEvent entityExplodeEvent) {
        Integer n2;
        Object object;
        Object object22;
        Entity entity2 = entityExplodeEvent.getEntity();
        if (!(entity2 instanceof ExplosiveMinecart)) {
            return;
        }
        ExplosiveMinecart explosiveMinecart = (ExplosiveMinecart)entity2;
        long l2 = System.currentTimeMillis();
        Location location = entityExplodeEvent.getLocation();
        BoundingBox boundingBox = BoundingBox.of((Location)location, (double)10.0, (double)10.0, (double)10.0);
        for (Object object22 : location.getWorld().getNearbyEntities(boundingBox, entity -> entity instanceof Player && Bukkit.isOwnedByCurrentRegion((Entity)entity) && this.cyk.containsKey(entity.getUniqueId()))) {
            if (object22.getLocation().distanceSquared(location) > 100.0 || (object = (n2 = this.cyk.get(object22.getUniqueId())) == null ? null : this.cyj.get(n2)) == null) continue;
            ((oR)object).cBV = l2;
            ((oR)object).cBW = location.clone();
        }
        Integer n3 = this.cyo.remove(explosiveMinecart.getUniqueId());
        if (n3 == null) {
            return;
        }
        object22 = this.cyj.get(n3);
        this.cyh.ag(explosiveMinecart.getUniqueId());
        this.b(explosiveMinecart.getUniqueId(), l2);
        if (object22 == null) {
            return;
        }
        object22.czU.remove(explosiveMinecart.getUniqueId());
        object22.czV.remove(explosiveMinecart.getUniqueId());
        n2 = this.ac(object22.cyL);
        object = object22.cAl;
        if (object != null && ((oS)object).cBX == pO.CHAIN && oE.a(((oS)object).cCA, explosiveMinecart.getUniqueId(), ((oS)object).cCC)) {
            ((oS)object).cCC = true;
            ((oS)object).cCG = l2;
            ((oS)object).cCH = entityExplodeEvent.getLocation().clone();
            if (n2 != null && n2.getWorld().equals((Object)entityExplodeEvent.getLocation().getWorld())) {
                ((oS)object).cCI = n2.getLocation().clone();
                ((oS)object).cCJ = n2.getVelocity().clone();
            }
        }
        if (object != null) {
            ((oS)object).cCg.remove(explosiveMinecart.getUniqueId());
            ((oS)object).cCr = !((oS)object).cCg.isEmpty();
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onDamage(EntityDamageByEntityEvent entityDamageByEntityEvent) {
        Object object;
        Object object2;
        UUID uUID = this.a(entityDamageByEntityEvent);
        if (uUID != null && entityDamageByEntityEvent.getFinalDamage() > 1.0E-6) {
            Entity entity;
            object2 = this.ab(uUID);
            if (object2 != null && entityDamageByEntityEvent.getEntity().getUniqueId().equals(((oR)object2).cyL) && (object = ((oR)object2).cAl) != null && ((oS)object).cBX == pO.CHAIN && uUID.equals(((oS)object).cCA)) {
                ((oS)object).cCD = true;
            }
            if ((entity = entityDamageByEntityEvent.getEntity()) instanceof Player) {
                object = (Player)entity;
                this.a(uUID, (Player)object, entityDamageByEntityEvent.getFinalDamage());
            }
        }
        if ((object2 = this.cyk.get(entityDamageByEntityEvent.getEntity().getUniqueId())) != null && (object = this.cyj.get(object2)) != null) {
            ((oR)object).cAn = System.currentTimeMillis();
        }
    }

    private Location a(oS oS2, Location location) {
        Block block;
        Block block2 = block = oS2.cBX == pO.CHAIN && oS2.cCF && oS2.cBY.czj != null ? oS2.cBY.czj : oS2.cBY.czh;
        return block != null ? block.getLocation().add(0.5, 0.15, 0.5) : (location == null ? null : location.clone());
    }

    private void a(oR oR2, oS oS2, Player player, ExplosiveMinecart explosiveMinecart, Block block, long l2) {
        Location location = block == null ? explosiveMinecart.getLocation() : block.getLocation().add(0.5, 0.15, 0.5);
        oK oK2 = this.a(oR2, oS2, player, location, l2);
        if (oK2 == null) {
            return;
        }
        this.a(oK2, player, location);
        oK2.cyQ.add(explosiveMinecart.getUniqueId());
        if (oK2.czb) {
            oR2.czV.add(explosiveMinecart.getUniqueId());
        }
        oL oL2 = new oL(location, player.getLocation(), player.getVelocity());
        if (oK2.cyZ > 0) {
            oL2.czg = true;
            --oK2.cyZ;
        }
        oK2.cyT.put(explosiveMinecart.getUniqueId(), oL2);
        this.cyr.put(explosiveMinecart.getUniqueId(), oK2.cyJ);
    }

    private void a(oR oR2, oS oS2, Entity entity, Location location, long l2) {
        Player player = this.ac(oR2.cyL);
        oK oK2 = this.a(oR2, oS2, player, location, l2);
        if (oK2 == null) {
            return;
        }
        this.a(oK2, player, location);
        oK2.cyS.add(entity.getUniqueId());
        oL oL2 = null;
        for (oL oL3 : oK2.cyT.values()) {
            if (oL3.czg) continue;
            oL2 = oL3;
        }
        if (oL2 != null) {
            oL2.czg = true;
        } else {
            ++oK2.cyZ;
        }
        this.cyq.put(entity.getUniqueId(), oK2.cyJ);
    }

    private oK a(oR oR2, oS oS2, Player player, Location location, long l3) {
        if (oR2 == null || oS2 == null || player == null || location == null || !player.getUniqueId().equals(oR2.cyL)) {
            return null;
        }
        if (oS2.cCu != 0L) {
            return this.cyp.get(oS2.cCu);
        }
        long l4 = this.cys.getAndUpdate(l2 -> l2 == Long.MAX_VALUE ? 1L : l2 + 1L);
        oK oK2 = new oK(l4, oR2.czL, oR2.cyL, oR2.cyM, oS2.cBX, location, player.getLocation(), player.getVelocity(), l3, l3 + 12000L);
        this.cyp.put(l4, oK2);
        oR2.czX.add(l4);
        oS2.cCu = l4;
        return oK2;
    }

    private void a(oK oK2, Player player, Location location) {
        if (location != null) {
            oK2.cyU = location.clone();
        }
        if (player == null) {
            return;
        }
        oK2.cyV = player.getLocation().clone();
        Vector vector = player.getVelocity().clone().setY(0.0);
        if (vector.lengthSquared() >= 1.0E-4) {
            oK2.cyW = vector;
        }
    }

    private void b(oR oR2, oS oS2, long l2) {
        if (oR2 == null || oS2 == null || oS2.cCu == 0L) {
            return;
        }
        oK oK2 = this.cyp.get(oS2.cCu);
        if (oK2 == null) {
            return;
        }
        Player player = this.ac(oK2.cyL);
        if (player != null && player.isValid() && !player.isDead()) {
            oK2.cyV = player.getLocation().clone();
            for (oL oL2 : oK2.cyT.values()) {
                if (!(oL2.cze <= 1.0E-6)) continue;
                oL2.cyV = player.getLocation().clone();
            }
        }
        oK2.cza = true;
        this.ay(oK2.cyJ);
        this.r(oK2.cyJ, l2);
    }

    private void z(UUID uUID) {
        oK oK2;
        Long l2 = this.cyq.remove(uUID);
        oK oK3 = oK2 = l2 == null ? null : this.cyp.get(l2);
        if (oK2 != null) {
            oK2.cyS.remove(uUID);
        }
    }

    private void q(long l2, long l3) {
        oK oK2 = this.cyp.get(l2);
        if (oK2 == null) {
            return;
        }
        oK2.czb = true;
        oR oR2 = this.cyj.get(oK2.cyK);
        if (oR2 != null && oR2.cyM == oK2.cyM && Objects.equals(oR2.cyL, oK2.cyL)) {
            oR2.czV.addAll(oK2.cyQ);
        }
        oK2.cyY = Math.max(oK2.cyY, l3 + 100L);
        Player player = this.ac(oK2.cyL);
        if (player != null && player.isValid() && !player.isDead()) {
            oK2.cyV = player.getLocation().clone();
            for (oL oL2 : oK2.cyT.values()) {
                if (!(oL2.cze <= 1.0E-6)) continue;
                oL2.cyV = player.getLocation().clone();
            }
        }
        this.ay(l2);
    }

    private void b(UUID uUID, long l2) {
        oK oK2;
        Long l3 = this.cyr.get(uUID);
        oK oK3 = oK2 = l3 == null ? null : this.cyp.get(l3);
        if (oK2 == null || !oK2.cyQ.contains(uUID)) {
            return;
        }
        oK2.cyR.add(uUID);
        oL oL2 = oK2.cyT.get(uUID);
        if (oL2 != null) {
            oL2.czf = true;
        }
        oK2.cyY = Math.max(oK2.cyY, l2 + 100L);
        this.ay(oK2.cyJ);
    }

    private void aa(UUID uUID) {
        Entity entity = Bukkit.getEntity((UUID)uUID);
        if (entity == null || Bukkit.isOwnedByCurrentRegion((Entity)entity) && (!entity.isValid() || entity.isDead())) {
            this.b(uUID, System.currentTimeMillis());
        }
    }

    private void a(UUID uUID, Player player, double d2) {
        oK oK2;
        Long l2 = this.cyr.get(uUID);
        oK oK3 = oK2 = l2 == null ? null : this.cyp.get(l2);
        if (oK2 == null || player == null || d2 <= 1.0E-6 || !player.getUniqueId().equals(oK2.cyL)) {
            return;
        }
        oK2.cyX += d2;
        oK2.cyV = player.getLocation().clone();
        oL oL2 = oK2.cyT.get(uUID);
        if (oL2 != null) {
            oL2.cze += d2;
            oL2.cyV = player.getLocation().clone();
        }
    }

    private UUID a(EntityDamageByEntityEvent entityDamageByEntityEvent) {
        UUID uUID = this.ag(entityDamageByEntityEvent.getDamager());
        if (uUID != null) {
            return uUID;
        }
        uUID = this.ag(entityDamageByEntityEvent.getDamageSource().getDirectEntity());
        return uUID != null ? uUID : this.ag(entityDamageByEntityEvent.getDamageSource().getCausingEntity());
    }

    private UUID ag(Entity entity) {
        if (!(entity instanceof ExplosiveMinecart)) {
            return null;
        }
        UUID uUID = entity.getUniqueId();
        return this.cyo.containsKey(uUID) || this.cyr.containsKey(uUID) || this.ab(uUID) != null ? uUID : null;
    }

    private void ay(long l2) {
        oK oK2 = this.cyp.get(l2);
        if (oK2 == null || oK2.cyU == null) {
            return;
        }
        this.cyg.BD().b(oK2.cyU.clone(), () -> this.r(l2, System.currentTimeMillis()), 2L);
    }

    private void f(oR oR2, long l2) {
        for (Long l3 : new ArrayList<Long>(oR2.czX)) {
            this.r(l3, l2);
        }
    }

    private void r(long l2, long l3) {
        boolean bl2;
        boolean bl3;
        oK oK2 = this.cyp.get(l2);
        if (oK2 == null) {
            return;
        }
        boolean bl4 = bl3 = l3 >= oK2.cyP;
        if (!bl3 && l3 < oK2.cyY) {
            return;
        }
        pt pt2 = new pt(oK2.cza, oK2.cyQ.size(), oK2.cyR.size(), oK2.cyX, oK2.cyP);
        boolean bl5 = bl2 = oK2.czb && oK2.cza;
        if (!bl2 && pr.a(pt2, l3) == ps.WAIT) {
            return;
        }
        oR oR2 = this.cyj.get(oK2.cyK);
        if (oR2 != null && oR2.cyM == oK2.cyM && oK2.cyL.equals(oR2.cyL) && oR2.adaptiveMindGames) {
            boolean bl6 = false;
            for (oL oL2 : oK2.cyT.values()) {
                if (!oL2.czg && oL2.cze <= 1.0E-6) continue;
                double d2 = this.a(oL2.czc, oL2.cyV, oL2.czd);
                oR2.cAj.a(pr.aa(oL2.cze), d2);
                bl6 = true;
            }
            if (!bl6 && (oK2.czb || oK2.cyZ > 0)) {
                oR2.cAj.a(false, this.a(oK2.cyU, oK2.cyV, oK2.cyW));
            }
        }
        this.az(l2);
    }

    private double a(Location location, Location location2, Vector vector) {
        return location2 == null || location == null || vector == null ? 0.0 : pr.a(location.getX(), location.getZ(), location2.getX(), location2.getZ(), vector.getX(), vector.getZ());
    }

    private void j(oR oR2) {
        if (oR2 == null) {
            return;
        }
        for (Long l2 : new ArrayList<Long>(oR2.czX)) {
            this.az(l2);
        }
    }

    private void az(long l2) {
        oK oK2 = this.cyp.remove(l2);
        if (oK2 == null) {
            return;
        }
        for (UUID uUID : oK2.cyS) {
            this.cyq.remove(uUID, l2);
        }
        for (UUID uUID : oK2.cyQ) {
            this.cyr.remove(uUID, l2);
        }
        oR oR2 = this.cyj.get(oK2.cyK);
        if (oR2 != null) {
            oR2.czX.remove(l2);
        }
    }

    private oR ab(UUID uUID) {
        oR oR2;
        Integer n2 = this.cyo.get(uUID);
        oR oR3 = oR2 = n2 == null ? null : this.cyj.get(n2);
        if (oR2 != null) {
            return oR2;
        }
        for (oR oR4 : this.cyj.values()) {
            oS oS2 = oR4.cAl;
            if (oS2 == null || oS2.cBX != pO.CHAIN || !uUID.equals(oS2.cCA)) continue;
            return oR4;
        }
        return null;
    }

    private Player ac(UUID uUID) {
        Player player;
        if (uUID == null) {
            return null;
        }
        Player player2 = Bukkit.getPlayer((UUID)uUID);
        if (player2 != null && Bukkit.isOwnedByCurrentRegion((Entity)player2)) {
            return player2;
        }
        Entity entity = Bukkit.getEntity((UUID)uUID);
        return entity instanceof Player && Bukkit.isOwnedByCurrentRegion((Entity)(player = (Player)entity)) ? player : null;
    }

    private static /* synthetic */ void a(Player player, boolean bl2, float f2, ItemStack itemStack, Arrow arrow) {
        arrow.setShooter((ProjectileSource)player);
        arrow.setCritical(!bl2 && f2 >= 0.999f);
        arrow.setPickupStatus(AbstractArrow.PickupStatus.ALLOWED);
        if (!bl2 && itemStack.containsEnchantment(Enchantment.FLAME)) {
            arrow.setFireTicks(200);
        }
        try {
            arrow.setWeapon(itemStack.clone());
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

