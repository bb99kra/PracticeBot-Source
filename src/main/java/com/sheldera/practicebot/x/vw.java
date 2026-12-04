/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.papermc.paper.event.entity.EntityLoadCrossbowEvent
 *  org.bukkit.Bukkit
 *  org.bukkit.FluidCollisionMode
 *  org.bukkit.GameMode
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.NamespacedKey
 *  org.bukkit.Registry
 *  org.bukkit.Sound
 *  org.bukkit.SoundCategory
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.block.data.BlockData
 *  org.bukkit.block.data.Levelled
 *  org.bukkit.enchantments.Enchantment
 *  org.bukkit.entity.AbstractArrow
 *  org.bukkit.entity.AbstractArrow$PickupStatus
 *  org.bukkit.entity.Arrow
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.event.entity.EntityShootBowEvent
 *  org.bukkit.event.player.PlayerItemConsumeEvent
 *  org.bukkit.inventory.EquipmentSlot
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.CrossbowMeta
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 *  org.bukkit.projectiles.ProjectileSource
 *  org.bukkit.util.BoundingBox
 *  org.bukkit.util.RayTraceResult
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.qh;
import com.sheldera.practicebot.x.qi;
import com.sheldera.practicebot.x.qj;
import com.sheldera.practicebot.x.tS;
import com.sheldera.practicebot.x.tU;
import com.sheldera.practicebot.x.tV;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import com.sheldera.practicebot.x.vA;
import com.sheldera.practicebot.x.vB;
import com.sheldera.practicebot.x.vC;
import com.sheldera.practicebot.x.vD;
import com.sheldera.practicebot.x.vE;
import com.sheldera.practicebot.x.vF;
import com.sheldera.practicebot.x.vG;
import com.sheldera.practicebot.x.vH;
import com.sheldera.practicebot.x.vI;
import com.sheldera.practicebot.x.vJ;
import com.sheldera.practicebot.x.vK;
import com.sheldera.practicebot.x.vL;
import com.sheldera.practicebot.x.vM;
import com.sheldera.practicebot.x.vN;
import com.sheldera.practicebot.x.vO;
import com.sheldera.practicebot.x.vP;
import com.sheldera.practicebot.x.vQ;
import com.sheldera.practicebot.x.vR;
import com.sheldera.practicebot.x.vS;
import com.sheldera.practicebot.x.vU;
import com.sheldera.practicebot.x.vW;
import com.sheldera.practicebot.x.vX;
import com.sheldera.practicebot.x.vi;
import com.sheldera.practicebot.x.vj;
import com.sheldera.practicebot.x.vl;
import com.sheldera.practicebot.x.vo;
import com.sheldera.practicebot.x.vq;
import com.sheldera.practicebot.x.vr;
import com.sheldera.practicebot.x.vs;
import com.sheldera.practicebot.x.vt;
import com.sheldera.practicebot.x.vy;
import com.sheldera.practicebot.x.vz;
import io.papermc.paper.event.entity.EntityLoadCrossbowEvent;
import java.lang.invoke.CallSite;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Levelled;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.CrossbowMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public final class vw {
    private static final double dCy = 3.05;
    private static final double dCz = 4.15;
    private static final double dCA = 5.55;
    private static final double dCB = 11.5;
    private static final double dCC = 7.0;
    private static final double dCD = 18.0;
    private static final double dCE = 13.5;
    private static final double dCF = 5.2;
    private static final int dCG = 2;
    private static final double dCH = 4.5;
    private static final double dCI = 14.0;
    private static final double dCJ = 8.0;
    private static final long dCK = 1610L;
    private static final long dCL = 1200L;
    private static final long dCM = 900L;
    private static final boolean dCN = false;
    private static final long dCO = 1200L;
    private static final long dCP = 440L;
    private static final long dCQ = 360L;
    private static final long dCR = 60L;
    private static final long dCS = 220L;
    private static final long dCT = 180L;
    private static final long dCU = 1000L;
    private static final double dCV = 600000.0;
    private static final double dCW = 0.08;
    private static final double dCX = 0.04;
    private static final long dCY = 300L;
    private static final BlockFace[] dCZ = new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.WEST, BlockFace.EAST};
    private final PracticeBotPlugin dDa;
    private final vW dDb;
    private final tS dDc = new tS();
    private final Map<Integer, vP> dDd = new ConcurrentHashMap<Integer, vP>();
    private final Map<vI, vJ> dDe = new ConcurrentHashMap<vI, vJ>();

    public vw(PracticeBotPlugin practiceBotPlugin) {
        this.dDa = practiceBotPlugin;
        this.dDb = new vW(practiceBotPlugin);
    }

    public void ar(Player player, nM nM2) {
        this.dDa.BE().Cn().e(player, nM2);
    }

    public void as(Player player, nM nM2) {
        if (player == null) {
            return;
        }
        ud ud2 = uk.Oa().at((Entity)player);
        if (ud2 != null) {
            vP vP2 = this.dDd.remove(ud2.mY());
            this.a(ud2.mY(), vP2, System.currentTimeMillis(), true);
            this.dDb.cw(ud2.mY());
        }
        this.bn(player);
        this.at(player, nM2);
        this.ca(player);
        player.setSneaking(false);
        player.setGravity(true);
    }

    public void a(ud ud2, Player player, UUID uUID, nM nM2, Location location, long l2) {
        if (ud2 == null || player == null || uUID == null || nM2 == null || location == null || location.getWorld() == null) {
            return;
        }
        vP vP2 = this.dDd.get(ud2.mY());
        if (vP2 == null || vP2.cyL == null || !vP2.cyL.equals(uUID)) {
            return;
        }
        vP2.dDX.clear();
        vP2.dEk = null;
        vP2.dEl = null;
        vP2.dEm.zero();
        vP2.dEn = null;
        vP2.dEo = 0L;
        vP2.dEp = 0L;
        vP2.dEq.zero();
        vP2.dEr.zero();
        vP2.dEs.zero();
        vP2.dEt = false;
        vP2.dEj = null;
        vP2.dEi = 0L;
        vP2.dEy = false;
        vP2.dEz = l2;
        vP2.dEA = vl.ah(l2, this.c(nM2.vz(), true));
        vP2.dEB = l2;
        if (vP2.dGQ != vR.NONE) {
            this.b(vP2, l2, false);
        }
        this.a(vP2, l2, false);
        if (!vP2.dFv) {
            this.o(vP2);
        }
        this.e(vP2);
        this.g(player, vP2, l2);
        this.a(player, vP2, false, l2);
        vP2.dGv = 0L;
        vP2.dGw = 0L;
        this.at(player, nM2);
        this.a(ud2, vP2, l2);
        vP2.dFd = vH.STILL;
        vP2.dFe = l2;
        vP2.dEF = l2;
        vP2.dFg = l2;
        vP2.dHb = l2;
        vP2.dEE = l2;
    }

    public void a(ud ud2, Player player, Player player2, long l2) {
        if (ud2 == null || player == null || player2 == null || l2 <= 0L) {
            return;
        }
        vP vP2 = this.dDd.get(ud2.mY());
        if (vP2 == null || vP2.cyL == null || !vP2.cyL.equals(player2.getUniqueId()) || vP2.aoc == null || !vP2.aoc.equals(player.getWorld().getUID())) {
            return;
        }
        vP2.dFV = l2;
        ++vP2.dFW;
        ++vP2.dGp;
        vP2.dGj = Math.max(vP2.dGj, l2 + ThreadLocalRandom.current().nextLong(550L, 901L));
    }

    public void b(ud ud2, Player player, Player player2, long l2) {
        this.a(ud2, player, player2, l2, 0);
    }

    public void a(ud ud2, Player player, Player player2, long l2, int n2) {
        if (ud2 == null || player == null || player2 == null || l2 <= 0L) {
            return;
        }
        vP vP2 = this.dDd.get(ud2.mY());
        if (vP2 == null || vP2.cyL == null || !vP2.cyL.equals(player2.getUniqueId()) || vP2.aoc == null || !vP2.aoc.equals(player.getWorld().getUID())) {
            return;
        }
        vP2.dFX = l2;
        vP2.dFY = l2;
        long l3 = Math.max(350L, (long)Math.max(0, n2) * 50L);
        vP2.dGo = Math.max(vP2.dGo, l2 + l3);
        nM nM2 = ud2.ah(nM.class);
        if (nM2 != null && nM2.vJ() && nM2.vK()) {
            this.e(vP2, l2);
        }
    }

    public void n(ud ud2, Player player, Player player2, nM nM2, long l2) {
        long l3;
        long l4;
        if (ud2 == null || player == null || player2 == null || nM2 == null || l2 <= 0L) {
            return;
        }
        vP vP2 = this.dDd.get(ud2.mY());
        if (vP2 == null || vP2.cyL == null || !vP2.cyL.equals(player2.getUniqueId()) || vP2.aoc == null || !vP2.aoc.equals(player.getWorld().getUID())) {
            return;
        }
        if (nM2.cdG && nM2.cdI > 0L && l2 - nM2.cdI >= 0L && l2 - nM2.cdI < Math.max(250L, this.dDa.Bs().yG())) {
            this.dDa.BF().Dc().a(player, nM2, player2.getLocation(), l2);
        }
        vP2.dGa = l4 = vP2.dFZ;
        vP2.dFZ = l2;
        if (l4 > 0L && (l3 = l2 - l4) >= 320L && l3 <= 1100L) {
            vP2.dGb = vP2.dGb * 0.62 + (double)l3 * 0.38;
        }
        vP2.dGg = Math.max(vP2.dGg, l2 + ThreadLocalRandom.current().nextLong(600L, 851L));
        vP2.dGh = true;
        vP2.dGi = Math.max(vP2.dGi, l2 + 1800L);
        vP2.dGj = Math.max(vP2.dGj, l2 + ThreadLocalRandom.current().nextLong(700L, 1001L));
        vP2.dGs = Math.max(vP2.dGs, l2 + this.c(nM2.vz(), true) + 420L);
        this.e(vP2);
        vP2.dFM = 0L;
        if (vP2.dFd == vH.BAIT) {
            vP2.dFe = l2;
        }
        if (vP2.dFG) {
            this.g(player, vP2, l2);
        }
        if (vP2.dEG == vQ.DRAW_BOW || vP2.dEG == vQ.AIM_CROSSBOW) {
            this.a(player, nM2, vP2);
            this.ca(player);
        }
    }

    public void o(ud ud2, Player player, Player player2, nM nM2, long l2) {
        long l3;
        long l4;
        if (ud2 == null || player == null || player2 == null || nM2 == null || l2 <= 0L) {
            return;
        }
        vP vP2 = this.dDd.get(ud2.mY());
        if (vP2 == null || vP2.cyL == null || !vP2.cyL.equals(player2.getUniqueId()) || vP2.aoc == null || !vP2.aoc.equals(player.getWorld().getUID())) {
            return;
        }
        vP2.dGa = l4 = vP2.dFZ;
        vP2.dFZ = l2;
        if (l4 > 0L && (l3 = l2 - l4) >= 320L && l3 <= 1100L) {
            vP2.dGb = vP2.dGb * 0.62 + (double)l3 * 0.38;
        }
        vP2.dGr = Math.max(vP2.dGr, nM2.cdE);
        vP2.dGt = 0L;
        vP2.dGu = Math.max(vP2.dGu, nM2.cdM);
        vP2.dGs = Math.min(vP2.dGs, l2);
        vP2.dGg = Math.min(vP2.dGg, l2);
        vP2.dGh = false;
        vP2.dGi = 0L;
        vP2.dGj = Math.min(vP2.dGj, l2);
        vP2.dFM = 0L;
        this.e(vP2);
        if (vP2.dFG) {
            this.g(player, vP2, l2);
        }
    }

    public void c(ud ud2, Player player, Player player2, long l2) {
        if (ud2 == null || player == null || player2 == null || l2 <= 0L) {
            return;
        }
        vP vP2 = this.dDd.get(ud2.mY());
        if (vP2 == null || vP2.cyL == null || !vP2.cyL.equals(player2.getUniqueId()) || vP2.aoc == null || !vP2.aoc.equals(player.getWorld().getUID()) || l2 - vP2.dID > 5000L) {
            return;
        }
        vP2.dIE = l2;
    }

    public void s(ud ud2, Player player, nM nM2) {
        if (ud2 == null || player == null) {
            return;
        }
        vP vP2 = this.dDd.remove(ud2.mY());
        this.a(ud2.mY(), vP2, System.currentTimeMillis(), true);
        this.dDb.cw(ud2.mY());
        this.bn(player);
        this.at(player, nM2);
        player.setSneaking(false);
        this.ca(player);
        this.l(ud2, player);
    }

    public void cw(int n2) {
        this.dDd.remove(n2);
        this.dDe.keySet().removeIf(vI2 -> vI2.Gj() == n2);
        this.dDb.cw(n2);
    }

    public void Dh() {
        this.dDd.clear();
        this.dDe.clear();
        this.dDb.Dh();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void p(ud ud2, Player player, Player player2, nM nM2, long l2) {
        try {
            this.q(ud2, player, player2, nM2, l2);
        }
        finally {
            this.s(ud2, player, player2, nM2, l2);
            this.j(ud2, player, nM2, l2);
        }
    }

    private void q(ud ud2, Player player, Player player2, nM nM2, long l2) {
        if (ud2 == null || player == null || nM2 == null) {
            return;
        }
        if (this.dDa.BC() != null && this.dDa.BC().cy(ud2.mY())) {
            this.t(ud2, player, nM2);
            return;
        }
        if (!nM2.vy()) {
            this.t(ud2, player, nM2);
            return;
        }
        if (!this.ap(player, player2)) {
            this.s(ud2, player, nM2);
            return;
        }
        this.ai(ud2);
        if (ud2.NX().isNavigating()) {
            ud2.NX().cancelNavigation();
        }
        vP vP2 = this.r(ud2, player, player2, nM2, l2);
        vP2.dEd = l2;
        vP2.dEa.g(player2.getPing(), l2);
        this.a(nM2, vP2, l2);
        if (vP2.dEe <= 0L) {
            vP2.dEe = vP2.dDY.d0(this.dJ(nM2.vz()));
        }
        vP2.dEf = vP2.dEa.aj(vP2.dEe, l2);
        this.b(player, nM2, vP2);
        this.a(player, vP2);
        player.setGravity(true);
        this.al(player, nM2, l2);
        if (l2 < vP2.dGm) {
            player.setSneaking(true);
        } else if (vP2.dFN > 0L && l2 <= vP2.dFO) {
            player.setSneaking(true);
        } else {
            vP2.dGm = 0L;
            this.f(player, vP2);
        }
        if (this.z0(player) && vP2.dFN > 0L) {
            this.f(player, vP2);
        }
        this.a(vP2, player, player2, nM2, l2);
        this.a(vP2, player, l2);
        this.a(vP2, l2);
        this.b(vP2, player, player2, nM2, l2);
        this.a(ud2.mY(), vP2, player, player2, nM2, l2);
        this.a(player, nM2, vP2, l2);
        this.e(player, nM2, vP2, l2);
        if (this.bY(player) != null && this.ab(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.b(ud2, player, nM2, vP2, l2)) {
            return;
        }
        if (this.ab(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (vP2.dIk == vC.NONE && this.a(player, player2, nM2, vP2, l2)) {
            if (vP2.dEG == vQ.DRAW_BOW || vP2.dEG == vQ.LOAD_CROSSBOW || vP2.dEG == vQ.AIM_CROSSBOW) {
                if (vP2.dEG == vQ.LOAD_CROSSBOW) {
                    this.b(player, vP2, l2, true);
                } else {
                    this.a(player, nM2, vP2);
                }
            }
            if (vP2.dEG == vQ.NONE) {
                this.h(player, nM2, vP2, l2);
            }
        }
        if (vP2.dEG != vQ.NONE) {
            if (vP2.dEG == vQ.EAT_GAPPLE && vP2.dHo != null) {
                vP2.dHv = Math.max(vP2.dHv, l2 + 700L);
            }
            this.c(ud2, player, player2, nM2, vP2, l2);
            return;
        }
        if (vP2.dIk != vC.NONE) {
            this.a(vP2, player, player2, l2);
            if (this.j(ud2, player, player2, nM2, vP2, l2)) {
                return;
            }
        }
        if (this.f(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (vP2.dGW && this.z(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (vP2.dHQ && this.p(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.a(player, player2, vP2, l2) && this.m(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.ad(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.n(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.m(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (!vP2.dFa && this.b(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.ac(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        this.a(vP2, player, player2, l2);
        this.b(player, nM2, vP2, l2);
        if (this.a(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        this.e(ud2, player, player2, nM2, vP2, l2);
        if (this.g(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.h(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.f(player, player2, nM2, vP2, l2) && this.af(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.v(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.c(vP2, player, player2, l2) && vP2.dGQ == vR.NONE && vP2.dHi == vS.NONE && !vP2.dHI && this.u(ud2, player, player2, nM2, vP2, l2)) {
            this.at(player, nM2);
            if (this.z(ud2, player, player2, nM2, vP2, l2)) {
                return;
            }
        }
        if (this.i(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        double d2 = this.b(vP2, player, player2);
        if (!this.a(player, vP2, l2) && d2 >= 5.2 && vP2.dGQ == vR.NONE && vP2.dHi == vS.NONE && !vP2.dHI && vP2.dHo == null && this.f(vP2, player2) == null && this.e(ud2, player, player2, nM2, vP2, l2, d2)) {
            return;
        }
        if (vP2.dHI && l2 > vP2.dHO) {
            this.a(vP2, l2, true);
        }
        if (vP2.dHi != vS.AIM_LAVA && this.a(player, player2, nM2, vP2)) {
            this.at(player, nM2);
            if (vP2.dFG) {
                this.g(player, vP2, l2);
            }
            this.b(ud2, player, player2, nM2, vP2, l2, false);
            return;
        }
        if (this.t(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.h(vP2, l2) && this.z(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.o(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        this.r(ud2, player, player2, nM2, vP2, l2);
        if (this.p(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.c(player, player2, vP2, l2)) {
            this.b(vP2, l2, false);
            this.ca(player);
            this.b(ud2, player, player2, nM2, vP2, l2, true);
            return;
        }
        if (this.z(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.s(ud2, player, player2, nM2, vP2, l2) && this.z(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.u(ud2, player, player2, nM2, vP2, l2) && this.z(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.c(vP2, player, player2, l2) && (this.f(vP2, player2) == null || !this.f(player, player2, vP2)) && this.b(vP2, player, player2) <= 3.23) {
            this.b(ud2, player, player2, nM2, vP2, l2, true);
            return;
        }
        if (l2 < vP2.dIx) {
            boolean bl2;
            boolean bl3 = bl2 = this.f(vP2, player2) != null && this.f(player, player2, vP2);
            if (!bl2) {
                this.b(ud2, player, player2, nM2, vP2, l2, false);
                return;
            }
            vP2.dIx = 0L;
            if (this.aa(ud2, player, player2, nM2, vP2, l2)) {
                return;
            }
        }
        if (this.d(player, player2, nM2, vP2, l2)) {
            this.p(ud2, player, player2, nM2, vP2, l2);
            return;
        }
        if (this.aa(ud2, player, player2, nM2, vP2, l2)) {
            return;
        }
        if (this.f(vP2, player2) != null && vP2.dEk != null && vP2.dEk.Rg() && this.a(player, player2, vP2, 0) != null && !this.f(player, player2, vP2)) {
            this.b(ud2, player, player2, nM2, vP2, l2, false);
            return;
        }
        if (this.b(vP2, player, player2, l2) && this.b(ud2, player, player2, nM2, vP2, l2, true)) {
            return;
        }
        this.b(ud2, player, player2, nM2, vP2, l2, false);
    }

    private vP r(ud ud2, Player player, Player player2, nM nM2, long l2) {
        boolean bl2;
        vP vP2 = this.dDd.computeIfAbsent(ud2.mY(), n2 -> new vP(vj.bl(ud2.iE())));
        boolean bl3 = vP2.aoc != null && player.getWorld().getUID().equals(vP2.aoc);
        boolean bl4 = bl2 = vP2.cyL != null && !player2.getUniqueId().equals(vP2.cyL);
        if (bl3 && bl2 && vP2.dEG == vQ.EAT_GAPPLE && !vP2.dEO && vP2.dIk == vC.EATING) {
            this.a(ud2.mY(), vP2, l2, true);
            vP2.cyL = player2.getUniqueId();
            this.a(ud2, vP2, l2);
            vP2.dDX.clear();
            vP2.dEk = null;
            vP2.dEl = null;
            vP2.dEm.zero();
            vP2.dEq.zero();
            vP2.dEs.zero();
            vP2.dEr.zero();
            vP2.dEt = false;
            vP2.dEn = null;
            vP2.dEo = 0L;
            vP2.dEp = 0L;
            vP2.dEj = null;
            vP2.dEi = 0L;
            vP2.dEa.reset();
            vP2.dEf = vP2.dEe = vP2.dDY.d0(this.dJ(nM2.vz()));
            vP2.dEg = nM2.vz();
            vP2.dEh = nM2.vA();
            vP2.dFx = false;
            vP2.dFy = 0L;
            vP2.dFz = l2;
            vP2.dFA = 0;
            vP2.dFB = 0L;
            vP2.dFC = 0L;
            vP2.dFD = 0L;
            vP2.dFE = -1;
            vP2.dFF = false;
            vP2.dFc = 0;
            vP2.dIF = -1;
            vP2.dES = 0;
            vP2.dET = 0L;
            vP2.dEU = false;
            this.a(player, vP2, false, l2);
            vP2.dGo = 0L;
            vP2.dGy = 0L;
            vP2.dGz = 0L;
            vP2.dGA = false;
            vP2.dGB = false;
            vP2.dGC = false;
            vP2.dGD = 0L;
            vP2.dGE = 0L;
            vP2.dIB = 0L;
            vP2.dIC = false;
            vP2.dGK = 0L;
            vP2.dGL = false;
            vP2.dGM = false;
            vP2.dGF = vL.NONE;
            vP2.dGG = 0L;
            vP2.dDx = 0.0;
            vP2.dDy = 0.0;
            vP2.dDz = 0.0;
            vP2.dDA = 0.0;
            vP2.dDB = 0.0;
            vP2.dGP = 0;
            vP2.dGO = 0L;
            vP2.dGN = nM2.vQ();
            if (vP2.dGN) {
                this.a(ud2.mY(), vP2, l2);
            }
            vP2.dDW.reset();
            return vP2;
        }
        if (!player2.getUniqueId().equals(vP2.cyL) || !player.getWorld().getUID().equals(vP2.aoc)) {
            this.a(ud2.mY(), vP2, l2, true);
            this.dDb.cw(ud2.mY());
            this.a(player, nM2, vP2);
            vP2 = new vP(vj.bl(ud2.iE()));
            vP2.cyL = player2.getUniqueId();
            vP2.aoc = player.getWorld().getUID();
            vP2.dEc = l2;
            vP2.dED = l2;
            vP2.dFb = l2 + vP2.dDY.a(40L, 220L, vP2.dDZ.nextDouble());
            vP2.dEF = l2 + vP2.dDY.a(120L, 360L, vP2.dDZ.nextDouble());
            vP2.dFg = l2 + vP2.dDY.a(140L, 420L, vP2.dDZ.nextDouble());
            vP2.dHb = l2 + vP2.dDY.a(90L, 260L, vP2.dDZ.nextDouble());
            vP2.dIR = player.getHealth() + player.getAbsorptionAmount();
            vP2.dHE = Math.max(1, this.y(player, Material.WATER_BUCKET));
            vP2.dHF = Math.max(1, this.y(player, Material.LAVA_BUCKET));
            this.a(ud2, vP2, l2);
            vP2.dEf = vP2.dEe = vP2.dDY.d0(this.dJ(nM2.vz()));
            vP2.dEg = nM2.vz();
            vP2.dEh = nM2.vA();
            vP2.dEY = vP2.dER = this.bj(player) >= 0;
            vP2.dGN = nM2.vQ();
            if (vP2.dGN) {
                this.a(ud2.mY(), vP2, l2);
            }
            this.dDd.put(ud2.mY(), vP2);
        }
        return vP2;
    }

    private void a(nM nM2, vP vP2, long l2) {
        int n2 = Math.max(0, Math.min(3, nM2.vz()));
        int n3 = Math.max(0, Math.min(3, nM2.vA()));
        boolean bl2 = vP2.dEg >= 0 && vP2.dEg != n2;
        boolean bl3 = vP2.dEh >= 0 && vP2.dEh != n3;
        vP2.dEg = n2;
        vP2.dEh = n3;
        if (!bl2 && !bl3) {
            return;
        }
        vP2.dEF = l2;
        vP2.dFg = l2;
        vP2.dHb = l2;
        vP2.dEE = l2;
        vP2.dFe = l2;
        vP2.dFh = 0L;
        vP2.dEj = null;
        vP2.dEi = 0L;
        if (bl2) {
            vP2.dEe = vP2.dDY.d0(this.dJ(n2));
            vP2.dEf = vP2.dEa.aj(vP2.dEe, l2);
            vP2.dDW.reset();
            this.e(vP2);
        }
        if (bl3) {
            vP2.dFB = 0L;
            vP2.dFC = 0L;
            vP2.dFE = -1;
            vP2.dGj = Math.min(vP2.dGj, l2);
        }
    }

    private void t(ud ud2, Player player, nM nM2) {
        vP vP2 = this.dDd.get(ud2.mY());
        if (vP2 != null) {
            this.a(player, nM2, vP2);
            vP2.dGQ = vR.NONE;
            vP2.dGR = null;
            this.a(vP2, 0L, false);
            this.g(player, vP2, System.currentTimeMillis());
            vP2.dFM = 0L;
            vP2.dFN = 0L;
            vP2.dFO = 0L;
            vP2.dGv = 0L;
            vP2.dGw = 0L;
            this.e(vP2);
            vP2.dFd = vH.STILL;
        }
        this.bn(player);
        this.at(player, nM2);
        this.l(ud2, player);
    }

    private void a(Player player, vP vP2) {
        boolean bl2;
        boolean bl3 = bl2 = this.bj(player) >= 0;
        if (bl2) {
            vP2.dER = true;
        } else if (vP2.dEG != vQ.LOAD_CROSSBOW) {
            vP2.dER = false;
        }
    }

    private void l(ud ud2, Player player) {
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        player.setSprinting(false);
        player.setSneaking(false);
    }

    private void a(vP vP2, Player player, Player player2, nM nM2, long l2) {
        vM vM2;
        boolean bl2;
        Object object;
        boolean bl3;
        Location location = player2.getLocation().clone();
        Location location2 = player2.getEyeLocation().clone();
        if (!vP2.dDX.isEmpty() && !vP2.dDX.getLast().Rd().getWorld().equals((Object)location.getWorld())) {
            vP2.dDX.clear();
            vP2.dEk = null;
            vP2.dEn = null;
            vP2.dEo = 0L;
            vP2.dEp = 0L;
            vP2.dEj = null;
            vP2.dEi = 0L;
            vP2.dEl = null;
            vP2.dEm.zero();
            vP2.dEq.zero();
            vP2.dEr.zero();
            vP2.dEs.zero();
            vP2.dEt = false;
            vP2.dDW.reset();
        }
        boolean bl4 = l2 - nM2.cdE <= 550L;
        vP2.dEy = bl3 = !(!this.i(player, player2) && !this.c(player, player2.getBoundingBox()) || !bl4 && !this.i(player, player2, 82.0));
        if (bl3) {
            vP2.dEz = 0L;
            vP2.dEA = 0L;
        } else if (vP2.dEz == 0L) {
            vP2.dEz = l2;
            vP2.dEA = vl.ah(l2, this.c(nM2.vz(), true) + 75L);
        }
        if (bl3) {
            var12_10 = player2.getInventory().getItemInMainHand();
            ItemStack itemStack = player2.getInventory().getItemInOffHand();
            object = this.an((ItemStack)var12_10);
            boolean bl5 = vl.k(this.ao((ItemStack)var12_10), this.ao(itemStack));
            bl2 = object == Material.CROSSBOW && this.ap((ItemStack)var12_10) || this.an(itemStack) == Material.CROSSBOW && this.ap(itemStack);
            vP2.dEl = vM2 = new vM(l2, location, location2, player2.isSprinting(), this.cd(player2), qh.am((Entity)player2), true, player2.getFireTicks() > 0, this.bo(player2), (Material)object, bl5, bl2, this.aw(location));
            if (this.a(player2.getWorld(), player2.getBoundingBox(), false) != null) {
                vP2.dEm.zero();
                vP2.dEq.multiply(0.25);
            } else {
                vP2.dEm = vP2.dEq.clone();
            }
        } else if (vP2.dEl != null) {
            Vector vector;
            var12_10 = vP2.dEl;
            double d2 = Math.min(12.0, Math.max(0.0, (double)(l2 - ((vM)var12_10).Rc()) / 50.0));
            if (this.av(((vM)var12_10).Rd())) {
                d2 = 0.0;
                vP2.dEm.zero();
            }
            if ((vector = vP2.dEm.clone().multiply(d2)).length() > 4.0) {
                vector.normalize().multiply(4.0);
            }
            Location location3 = ((vM)var12_10).Rd().clone().add(vector);
            Location location4 = ((vM)var12_10).Re().clone().add(vector);
            boolean bl6 = l2 - ((vM)var12_10).Rc() <= 450L;
            vM2 = new vM(l2, location3, location4, bl6 && ((vM)var12_10).Rf(), false, ((vM)var12_10).Ga(), false, false, Material.AIR, ((vM)var12_10).Rj(), ((vM)var12_10).EM(), ((vM)var12_10).Rk(), ((vM)var12_10).Rl().clone());
        } else {
            vP2.dEl = vM2 = new vM(l2, location, location2, false, false, true, false, false, Material.AIR, Material.AIR, false, false, new Vector());
        }
        vP2.dDX.addLast(vM2);
        while (!vP2.dDX.isEmpty() && l2 - vP2.dDX.getFirst().Rc() > 1200L) {
            vP2.dDX.removeFirst();
        }
        long l3 = l2 - vP2.dEf;
        object = vP2.dDX.getFirst();
        for (vM vM3 : vP2.dDX) {
            if (vM3.Rc() > l3) break;
            object = vM3;
        }
        vP2.dEk = object;
        if (((vM)object).Rg() && ((vM)object).Rc() > vP2.dEo) {
            if (vP2.dEn == null) {
                vP2.dEn = ((vM)object).Rd().clone();
                vP2.dEo = ((vM)object).Rc();
                vP2.dEp = ((vM)object).Rc();
            } else {
                Vector vector = ((vM)object).Rd().toVector().subtract(vP2.dEn.toVector());
                boolean bl7 = bl2 = vector.lengthSquared() > 2.5E-5;
                if (bl2) {
                    double d3;
                    double d4 = Math.max(1.0, (double)(((vM)object).Rc() - vP2.dEo) / 50.0);
                    Vector vector2 = vector.multiply(1.0 / d4);
                    vector2.setY(Math.max(-0.7, Math.min(0.7, vector2.getY())));
                    double d5 = vector2.clone().setY(0.0).length();
                    if (d5 > 0.72) {
                        d3 = 0.72 / d5;
                        vector2.setX(vector2.getX() * d3);
                        vector2.setZ(vector2.getZ() * d3);
                    }
                    if (vP2.dEt) {
                        Vector vector3 = vector2.clone().subtract(vP2.dEr).setY(0.0);
                        double d6 = vector3.length();
                        if (d6 > 0.18) {
                            vector3.multiply(0.18 / d6);
                        }
                        vP2.dEs.multiply(0.72).add(vector3.multiply(0.28));
                    }
                    d3 = vP2.dEa.a(0.32, l2);
                    boolean bl8 = vP2.dEt && vP2.dEr.clone().setY(0.0).lengthSquared() >= 0.0016 && vector2.clone().setY(0.0).lengthSquared() >= 0.0016;
                    vP2.dEa.c(((vM)object).Rc() - vP2.dEo, bl8);
                    vP2.dEr = vector2.clone();
                    vP2.dEt = true;
                    vP2.dEq.multiply(1.0 - d3).add(vector2.multiply(d3));
                    vP2.dEn = ((vM)object).Rd().clone();
                    vP2.dEo = ((vM)object).Rc();
                    vP2.dEp = ((vM)object).Rc();
                } else if (((vM)object).Rc() - vP2.dEo >= vP2.dEa.g1(l2) && ((vM)object).Rc() - vP2.dEp >= 50L) {
                    vP2.dEq.multiply(0.72);
                    vP2.dEr.multiply(0.58);
                    vP2.dEs.multiply(0.6);
                    if (vP2.dEq.lengthSquared() < 1.0E-5) {
                        vP2.dEq.zero();
                        vP2.dEr.zero();
                    }
                    vP2.dEn = ((vM)object).Rd().clone();
                    vP2.dEo = ((vM)object).Rc();
                    vP2.dEp = ((vM)object).Rc();
                }
            }
        }
        if (ThreadLocalRandom.current().nextInt(100) < 3) {
            long l4 = vP2.dDY.d0(this.dJ(nM2.vz()));
            vP2.dEe = Math.max(55L, l4 + ThreadLocalRandom.current().nextLong(-25L, 36L));
            vP2.dEf = vP2.dEa.aj(vP2.dEe, l2);
        }
    }

    private void a(vP vP2, Player player, long l2) {
        double d2 = player.getHealth() + player.getAbsorptionAmount();
        if (vP2.dIR > 0.0 && d2 + 0.05 < vP2.dIR) {
            vP2.cAn = l2;
            long l3 = vP2.dGa > 0L ? vP2.dFZ - vP2.dGa : Long.MAX_VALUE;
            vP2.dGc = l2 - vP2.dFZ <= 300L && l3 >= 280L && l3 <= 1050L ? Math.min(6, vP2.dGc + 1) : 1;
            if (vP2.dGc >= 2) {
                vP2.dGd = Math.max(vP2.dGd, l2 + 950L);
                if (l2 >= vP2.dGf) {
                    long l4 = Math.round(Math.max(390.0, Math.min(850.0, vP2.dGb)));
                    vP2.dGe = l2 + Math.max(90L, l4 - 105L);
                    vP2.dGf = l2 + 700L;
                }
                vP2.dFe = l2;
                vP2.dFi *= -1;
                if (vP2.dIk == vC.NONE) {
                    this.a(vP2, l2, false);
                    if (vP2.dGQ != vR.NONE && !this.h(vP2, l2)) {
                        this.b(vP2, l2, false);
                    }
                }
            }
        }
        if (l2 - vP2.cAn > 1250L) {
            vP2.dGc = 0;
        }
        vP2.dIR = d2;
    }

    private void al(Player player, nM nM2, long l2) {
        boolean bl2;
        if (!nM2.cee) {
            return;
        }
        long l3 = l2 - nM2.cef;
        Vector vector = player.getVelocity();
        double d2 = vector.getX() * vector.getX() + vector.getZ() * vector.getZ();
        boolean bl3 = l3 <= 260L && qh.am((Entity)player) && d2 < 0.0025 && Math.abs(vector.getY()) <= 0.05;
        boolean bl4 = bl2 = l3 >= 520L && qh.am((Entity)player) && vector.getY() <= 0.05;
        if (bl3 || bl2 || l3 >= 1600L) {
            nM2.cee = false;
            nM2.cdZ = false;
            nM2.cew = false;
            nM2.cev = 0L;
        }
    }

    private void a(vP vP2, long l2) {
        boolean bl2;
        boolean bl3 = bl2 = vP2.dEk != null && vP2.dEk.Rg() && vP2.dEk.Ri() == Material.GOLDEN_APPLE;
        if (bl2 && !vP2.dIC) {
            vP2.dIB = l2;
        } else if (!bl2) {
            vP2.dIB = 0L;
        }
        vP2.dIC = bl2;
    }

    private void a(int n2, vP vP2, Player player, Player player2, nM nM2, long l2) {
        if (!nM2.vQ()) {
            if (vP2.dGN) {
                this.a(n2, vP2, l2, true);
            }
            vP2.dGN = false;
            this.a(vP2);
            return;
        }
        if (!vP2.dGN) {
            vP2.dGN = true;
            this.a(n2, vP2, l2);
        }
        if (vP2.dEk == null || !vP2.dEk.Rg() || vP2.dEk.Rc() <= vP2.dGK) {
            return;
        }
        vP2.dGK = vP2.dEk.Rc();
        ++vP2.dGP;
        double d2 = this.b(vP2, player, player2);
        boolean bl2 = d2 <= 5.2 && this.a(vP2, player.getLocation());
        vP2.dDx = this.be(vP2.dDx * 0.94 + (bl2 && vP2.dEk.Rf() ? 0.12 : -0.018));
        vP2.dDz = this.be(vP2.dDz * 0.997);
        vP2.dDy = vP2.dEk.GN() && !vP2.dGL && d2 >= 2.4 && d2 <= 4.8 ? this.be(vP2.dDy * 0.9 + 0.2) : this.be(vP2.dDy * 0.994);
        vP2.dDA = vP2.dIC && !vP2.dGM && d2 <= 6.5 ? this.be(vP2.dDA * 0.88 + 0.22) : this.be(vP2.dDA * 0.996);
        Vector vector = vP2.dEk.Rd().toVector().subtract(player.getLocation().toVector()).setY(0.0);
        Vector vector2 = vP2.dEq.clone().setY(0.0);
        if (vector.lengthSquared() > 1.0E-5 && vector2.lengthSquared() > 0.0025) {
            vector.normalize();
            vector2.normalize();
            double d3 = Math.signum(vector.getX() * vector2.getZ() - vector.getZ() * vector2.getX());
            vP2.dDB = Math.max(-1.0, Math.min(1.0, vP2.dDB * 0.86 + d3 * 0.14));
        }
        vP2.dGL = vP2.dEk.GN();
        vP2.dGM = vP2.dIC;
        if (Math.abs(vP2.dDB) >= 0.55 && l2 >= vP2.dFe) {
            int n3 = vP2.dFi = vP2.dDB >= 0.0 ? 1 : -1;
        }
        if (l2 >= vP2.dGG && l2 >= vP2.dGH) {
            vP2.dGF = vP2.dDz >= 0.42 ? vL.WATER_LOCK : (vP2.dDx >= 0.52 ? vL.CHASE_PUNISH : (vP2.dDy >= 0.36 ? vL.SHIELD_FEINT : (vP2.dDA >= 0.28 || d2 <= 4.5 && !bl2 ? vL.DIRECT_PRESSURE : vL.NONE)));
            vP2.dGG = l2 + ThreadLocalRandom.current().nextLong(650L, 1201L) + vP2.dEa.h1(l2);
            vP2.dGH = l2 + ThreadLocalRandom.current().nextLong(450L, 851L);
        }
        this.a(n2, vP2, l2, false);
    }

    private double be(double d2) {
        return Math.max(0.0, Math.min(1.0, d2));
    }

    private void a(vP vP2) {
        vP2.dGF = vL.NONE;
        vP2.dGG = 0L;
        vP2.dGH = 0L;
        vP2.dDx = 0.0;
        vP2.dDy = 0.0;
        vP2.dDz = 0.0;
        vP2.dDA = 0.0;
        vP2.dDB = 0.0;
        vP2.dGL = false;
        vP2.dGM = false;
        vP2.dGP = 0;
    }

    private void a(int n2, vP vP2, long l2) {
        if (vP2 == null || vP2.cyL == null) {
            return;
        }
        vI vI2 = new vI(n2, vP2.cyL);
        vJ vJ2 = this.dDe.get(vI2);
        if (vJ2 == null || vJ2.dDD <= 0 || vJ2.dDC <= 0L) {
            return;
        }
        long l3 = Math.max(0L, l2 - vJ2.dDC);
        double d2 = vl.a(1.0, l3, 600000.0, vJ2.dDD);
        if (d2 < 0.02) {
            this.dDe.remove(vI2);
            return;
        }
        vP2.dDx = this.be(vl.a(vJ2.dDx, l3, 600000.0, vJ2.dDD));
        vP2.dDy = this.be(vl.a(vJ2.dDy, l3, 600000.0, vJ2.dDD));
        vP2.dDz = this.be(vl.a(vJ2.dDz, l3, 600000.0, vJ2.dDD));
        vP2.dDA = this.be(vl.a(vJ2.dDA, l3, 600000.0, vJ2.dDD));
        vP2.dDB = Math.max(-1.0, Math.min(1.0, vl.a(vJ2.dDB, l3, 600000.0, vJ2.dDD)));
        vP2.dGO = l2;
        vP2.dGP = 0;
    }

    private void a(int n2, vP vP2, long l2, boolean bl2) {
        if (vP2 == null || vP2.cyL == null || vP2.dGP <= 0) {
            return;
        }
        if (!bl2 && l2 - vP2.dGO < 1000L) {
            return;
        }
        vJ vJ2 = this.dDe.computeIfAbsent(new vI(n2, vP2.cyL), vI2 -> new vJ());
        vJ2.dDx = this.be(vP2.dDx);
        vJ2.dDy = this.be(vP2.dDy);
        vJ2.dDz = this.be(vP2.dDz);
        vJ2.dDA = this.be(vP2.dDA);
        vJ2.dDB = Math.max(-1.0, Math.min(1.0, vP2.dDB));
        vJ2.dDD = Math.min(10000, vJ2.dDD + vP2.dGP);
        vJ2.dDC = l2;
        vP2.dGP = 0;
        vP2.dGO = l2;
    }

    private void a(Player player, nM nM2, vP vP2, long l2) {
        boolean bl2;
        if (vP2.dHI) {
            this.a(vP2, l2, false);
        }
        if (vP2.dHV > 0L) {
            this.i(vP2);
        }
        if (vP2.dHZ == vy.FULLBOX) {
            vP2.dHZ = vy.NONE;
            vP2.dIa = null;
            vP2.dIb = 0L;
        }
        if (!nM2.vI() && vP2.dIk != vC.NONE) {
            vP2.dIk = vC.NONE;
            if (vP2.dEC == vE.DISENGAGE || vP2.dEC == vE.HEAL) {
                this.a(vP2, vP2.dFa ? vE.NEUTRAL : vE.PREPARE, l2, 120L);
            }
        }
        vQ vQ2 = vP2.dEG;
        switch (vQ2.ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: 
            case 2: {
                boolean bl3;
                if (!nM2.vE()) {
                    bl3 = true;
                    break;
                }
                bl3 = false;
                break;
            }
            case 3: {
                boolean bl3;
                if (!nM2.vD()) {
                    bl3 = true;
                    break;
                }
                bl3 = false;
                break;
            }
            case 5: {
                boolean bl3;
                if (!nM2.vI()) {
                    bl3 = true;
                    break;
                }
                bl3 = false;
                break;
            }
            case 0: 
            case 4: {
                boolean bl3 = bl2 = false;
            }
        }
        if (bl2) {
            if (vQ2 == vQ.LOAD_CROSSBOW) {
                vP2.dEY = true;
            } else if (vQ2 == vQ.EAT_GAPPLE && vP2.dEO) {
                vP2.dEZ = true;
            }
            this.a(player, nM2, vP2);
            if (vQ2 == vQ.EAT_GAPPLE || !nM2.vI()) {
                vP2.dIk = vC.NONE;
            }
            this.a(vP2, vP2.dFa ? vE.NEUTRAL : vE.PREPARE, l2, 180L);
            this.ca(player);
        }
        if (vP2.dGQ != vR.NONE && !this.a(vP2.dGQ, nM2)) {
            this.b(vP2, l2, false);
            this.ca(player);
        }
        if (!(vP2.dHi == vS.NONE || nM2.vH() && nM2.vF())) {
            this.h(vP2);
        }
        if (vP2.dHI) {
            boolean bl4 = vP2.dHG.stream().anyMatch(vO2 -> vO2.Rm() == vN.BLOCK);
            boolean bl5 = vP2.dHG.stream().anyMatch(vO2 -> vO2.Rm() == vN.WEB);
            boolean bl6 = vP2.dHG.stream().anyMatch(vO2 -> vO2.Rm() == vN.LAVA);
            if (!nM2.vH() || bl4 && !this.w(player, Material.OAK_PLANKS) || bl5 && !this.w(player, Material.COBWEB) || bl6 && (!nM2.vF() || !this.w(player, Material.LAVA_BUCKET))) {
                this.a(vP2, l2, true);
                this.ca(player);
            }
        }
        if (!(nM2.vJ() && nM2.vK() || vP2.dFN <= 0L)) {
            this.f(player, vP2);
        }
        if (!nM2.vJ() || !nM2.vK()) {
            this.a(player, vP2, false, l2);
        }
    }

    private boolean a(vR vR2, nM nM2) {
        return switch (vR2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 1, 4, 5, 10, 11 -> nM2.vH();
            case 6 -> nM2.vG();
            case 2, 3, 7, 8 -> nM2.vF();
            case 9 -> nM2.vG();
            case 0 -> true;
        };
    }

    private void a(vP vP2, Player player, Player player2, long l2) {
        double d2 = this.b(vP2, player, player2);
        if (!vP2.dFx && d2 <= 4.15) {
            vP2.dFx = true;
            vP2.dFy = l2;
            ++vP2.dFA;
            vP2.dFF = false;
            vP2.dFc = 0;
            if (vP2.dIk == vC.NONE) {
                this.a(vP2, vE.ENTRY, l2, 420L);
            }
        } else if (vP2.dFx && d2 >= 5.55 && l2 - vP2.dFQ > 300L) {
            vP2.dFx = false;
            vP2.dFz = l2;
            vP2.dFF = false;
            this.g(player, vP2, l2);
            if (vP2.dIk == vC.NONE) {
                this.a(vP2, vE.NEUTRAL, l2, 380L);
            }
        }
    }

    private void b(Player player, nM nM2, vP vP2, long l2) {
        boolean bl2;
        if (!nM2.vT()) {
            vP2.dFB = 0L;
            vP2.dFC = 0L;
            return;
        }
        if (vP2.dFC > 0L && l2 >= vP2.dFC) {
            vP2.dFC = 0L;
        }
        if (vP2.dFC > l2) {
            if (this.a(player, vP2, l2)) {
                this.a(vP2, vE.PRESSURE, l2, 260L);
                vP2.dEF = Math.min(vP2.dEF, l2 + 70L);
                vP2.dFg = Math.min(vP2.dFg, l2 + 80L);
                vP2.dHb = Math.min(vP2.dHb, l2 + 95L);
                if (vP2.dFd == vH.BAIT || vP2.dFd == vH.RETREAT) {
                    vP2.dFe = l2;
                }
            }
            return;
        }
        if (vP2.dFB > 0L) {
            if (!vP2.dFx || vP2.dFE != vP2.dFA) {
                vP2.dFB = 0L;
                return;
            }
            if (l2 < vP2.dFB) {
                return;
            }
            vP2.dFB = 0L;
            if (!this.a(player, vP2, l2) || vP2.dEk == null || !vP2.dEk.Rg() || player.getHealth() + player.getAbsorptionAmount() <= 8.0) {
                return;
            }
            int n2 = vl.dB(nM2.vA());
            if (!vl.an(n2, ThreadLocalRandom.current().nextInt(100))) {
                return;
            }
            vP2.dFC = vl.f0(l2);
            long l3 = ThreadLocalRandom.current().nextLong(45000L, 70001L);
            vP2.dFD = vP2.dFC > Long.MAX_VALUE - l3 ? Long.MAX_VALUE : vP2.dFC + l3;
            vP2.dFh = 0L;
            vP2.dGI = 0L;
            vP2.dFe = l2;
            vP2.dEF = l2;
            vP2.dFg = l2;
            vP2.dHb = l2;
            this.e(vP2);
            this.g(player, vP2, l2);
            this.a(vP2, vE.PRESSURE, l2, 260L);
            return;
        }
        boolean bl3 = this.b(player, vP2, l2);
        boolean bl4 = vP2.dIk != vC.NONE || vP2.dEG == vQ.EAT_GAPPLE;
        boolean bl5 = bl2 = vP2.dEk != null && vP2.dEk.Rg();
        if (vl.a(true, vP2.dFx, bl2, bl4, bl3, player.getHealth() + player.getAbsorptionAmount(), l2, vP2.dFD, vP2.dFA, vP2.dFE)) {
            vP2.dFE = vP2.dFA;
            vP2.dFB = l2 + ThreadLocalRandom.current().nextLong(850L, 2501L);
        }
    }

    private boolean a(Player player, vP vP2, long l2) {
        boolean bl2 = vP2.dEG != vQ.NONE;
        boolean bl3 = vP2.dEG == vQ.LOAD_CROSSBOW || vP2.dEG == vQ.AIM_CROSSBOW || vP2.dEG == vQ.DRAW_BOW || vP2.dEG == vQ.RANGED_RELEASE || l2 < vP2.dGy;
        boolean bl4 = vP2.dGk > 0L || vP2.dFN > 0L;
        boolean bl5 = vP2.dGQ != vR.NONE || vP2.dHi != vS.NONE || vP2.dHI || vP2.dHo != null || this.h(vP2, l2);
        boolean bl6 = vP2.dEk != null && vP2.dEk.Rg();
        return vl.a(vP2.dFC > l2 && bl6, vP2.dIk != vC.NONE, this.b(player, vP2, l2), bl2, bl4, bl3, bl5);
    }

    private boolean b(Player player, vP vP2, long l2) {
        if (player == null) {
            return true;
        }
        boolean bl2 = player.getFallDistance() >= 2.0f || !qh.am((Entity)player) && player.getVelocity().getY() < -0.52;
        boolean bl3 = vP2.dHo != null && (vP2.dHr == vA.EXTINGUISH || vP2.dHr == vA.WEB_ESCAPE || vP2.dHr == vA.CLUTCH || vP2.dHr == vA.SEPARATION);
        return player.getFireTicks() > 0 || this.ce(player) || this.bY(player) != null || bl2 || bl3 || vP2.dIM || vP2.dIP != null || vP2.dIs > 0L || l2 < vP2.dHx;
    }

    private boolean a(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        if (vP2.dEk != null && vP2.dEk.Rg()) {
            return false;
        }
        if (vP2.dEG != vQ.NONE || vP2.dIk != vC.NONE) {
            return false;
        }
        if (vP2.dEz == 0L) {
            vP2.dEz = l2;
            vP2.dEA = vl.ah(l2, this.c(nM2.vz(), true) + 75L);
        }
        Location location = this.a(vP2, 0);
        Location location2 = this.b(vP2, 0);
        boolean bl2 = vl.a(vP2.dEy, l2, vP2.dEA);
        if (vP2.dEy) {
            Location location3 = this.a(player, player2, vP2, nM2.vz(), l2);
            if (location3 != null) {
                vP2.dDW.a(player, location3, nM2.vz(), l2, vo.MELEE);
            }
            double d2 = this.h(player.getLocation(), player2.getLocation());
            this.a(vP2, vE.ENTRY, l2, 220L);
            this.a(ud2, player, player2, nM2, vP2, d2 < 1.75 ? vH.FLANK : vH.APPROACH, l2, 0.82);
            return true;
        }
        if (!bl2) {
            return true;
        }
        if (location2 != null) {
            vP2.dDW.a(player, location2, nM2.vz(), l2, vo.MELEE);
        }
        if (location == null || location.getWorld() == null || !location.getWorld().equals((Object)player.getWorld())) {
            this.a(vP2, vE.ENTRY, l2, 180L);
            this.a(ud2, player, player2, nM2, vP2, vH.FLANK, l2, 0.58);
            return true;
        }
        double d3 = this.h(player.getLocation(), location);
        if (d3 > 1.05) {
            this.a(ud2, player, player2, nM2, vP2, location, false, l2, 0.92);
            return true;
        }
        if (l2 >= vP2.dEB) {
            vP2.dFi *= -1;
            vP2.dEB = l2 + ThreadLocalRandom.current().nextLong(320L, 621L);
        }
        if (location2 != null) {
            Vector vector = location2.toVector().subtract(player.getEyeLocation().toVector()).setY(0.0);
            if (vector.lengthSquared() < 1.0E-5) {
                vector = player.getEyeLocation().getDirection().setY(0.0);
            }
            if (vector.lengthSquared() > 1.0E-5) {
                vector.normalize();
                Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX()).multiply((double)vP2.dFi * 1.35);
                Location location4 = player.getEyeLocation().add(vector.multiply(4.0).add(vector2));
                vP2.dDW.a(player, location4, nM2.vz(), l2, vo.MELEE);
            }
        }
        this.a(vP2, vE.ENTRY, l2, 180L);
        this.a(ud2, player, player2, nM2, vP2, vH.FLANK, l2, 0.68);
        return true;
    }

    private void a(vP vP2, vE vE2, long l2, long l3) {
        if (vP2.dEC == vE2 && l2 < vP2.dEE) {
            return;
        }
        vP2.dEC = vE2;
        vP2.dED = l2;
        vP2.dEE = l2 + l3;
    }

    private Location a(vP vP2, int n2) {
        if (vP2.dEk == null) {
            return null;
        }
        Location location = vP2.dEk.Rd().clone();
        int n3 = this.av(vP2.dEk.Rd()) ? 0 : Math.max(0, n2);
        Vector vector = vP2.dEq.clone().multiply(n3);
        if (vector.length() > 4.0) {
            vector.normalize().multiply(4.0);
        }
        return location.add(vector);
    }

    private Location b(vP vP2, int n2) {
        Location location = this.a(vP2, n2);
        return location == null ? null : location.add(0.0, 1.55, 0.0);
    }

    private long b(vP vP2, long l2) {
        if (vP2 == null || vP2.dEk == null) {
            return 0L;
        }
        return Math.max(0L, Math.min(600L, l2 - vP2.dEk.Rc()));
    }

    private double b(vP vP2) {
        if (vP2 == null || !vP2.dEt) {
            return 0.2;
        }
        Vector vector = vP2.dEr.clone().subtract(vP2.dEq).setY(0.0);
        double d2 = Math.min(0.48, vector.length() / 0.45);
        double d3 = Math.min(0.22, vP2.dEs.clone().setY(0.0).length() / 0.32);
        return this.be(0.94 - d2 - d3);
    }

    private Vector c(vP vP2) {
        Vector vector = vP2.dEq.clone();
        if (vP2.dEt) {
            vector.multiply(0.7).add(vP2.dEr.clone().multiply(0.3));
        }
        vector.setY(Math.max(-0.7, Math.min(0.7, vector.getY())));
        double d2 = vector.clone().setY(0.0).length();
        if (d2 > 0.72) {
            double d3 = 0.72 / d2;
            vector.setX(vector.getX() * d3);
            vector.setZ(vector.getZ() * d3);
        }
        return vector;
    }

    private Vector a(vP vP2, double d2, double d3) {
        if (vP2 == null || vP2.dEk == null || d2 <= 0.0 || this.av(vP2.dEk.Rd())) {
            return new Vector();
        }
        Vector vector = this.c(vP2);
        Vector vector2 = vP2.dEs.clone().setY(0.0);
        Vector vector3 = new Vector();
        double d4 = Math.min(24.0, d2);
        int n2 = 0;
        double d5 = vector.clone().setY(0.0).length();
        double d6 = Math.max(0.34, Math.min(0.78, d5 + 0.16));
        while (d4 > 1.0E-6) {
            double d7 = Math.min(1.0, d4);
            vector3.add(vector.clone().multiply(d7));
            double d8 = Math.pow(0.58, n2) * d7;
            vector.add(vector2.clone().multiply(d8));
            double d9 = vector.clone().setY(0.0).length();
            if (d9 > d6) {
                double d10 = d6 / d9;
                vector.setX(vector.getX() * d10);
                vector.setZ(vector.getZ() * d10);
            }
            d4 -= d7;
            ++n2;
        }
        if (vector3.length() > d3) {
            vector3.normalize().multiply(d3);
        }
        return vector3;
    }

    private Location a(vP vP2, Player player, vU vU2, long l2, boolean bl2) {
        Location location;
        if (vP2 == null || vP2.dEk == null) {
            return player == null ? null : player.getLocation();
        }
        if (vU2 == vU.MELEE && l2 == 0L && !bl2 && vP2.dEj != null && vP2.dEi == vP2.dEd) {
            return vP2.dEj.clone();
        }
        Location location2 = vP2.dEk.Rd().clone();
        long l3 = vP2.dEd > 0L ? vP2.dEd : vP2.dEk.Rc();
        boolean bl3 = bl2 || this.av(location2);
        long l4 = vP2.dEa.a(vU2, this.b(vP2, l3), l2, this.b(vP2), bl3, l3);
        double d2 = switch (vU2) {
            default -> throw new MatchException(null, null);
            case vU.MELEE -> 1.65;
            case vU.PROJECTILE -> 7.0;
            case vU.COBWEB, vU.LAVA, vU.WATER -> 4.5;
        };
        Vector vector = this.a(vP2, (double)l4 / 50.0, d2);
        if (vector.lengthSquared() < 1.0E-8 || player == null || location2.getWorld() == null) {
            Location location3 = location2.add(vector);
            this.a(vP2, vU2, l2, bl2, location3);
            return location3;
        }
        int n2 = Math.max(1, (int)Math.ceil(vector.length() / 0.18));
        Location location4 = location2.clone();
        for (int i2 = 1; i2 <= n2 && this.as(location = location2.clone().add(vector.clone().multiply((double)i2 / (double)n2))); ++i2) {
            location4 = location;
        }
        this.a(vP2, vU2, l2, bl2, location4);
        return location4;
    }

    private void a(vP vP2, vU vU2, long l2, boolean bl2, Location location) {
        if (vU2 == vU.MELEE && l2 == 0L && !bl2 && location != null) {
            vP2.dEi = vP2.dEd;
            vP2.dEj = location.clone();
        }
    }

    private boolean as(Location location) {
        if (location == null || location.getWorld() == null) {
            return false;
        }
        double[] dArray = new double[]{-0.27, 0.27};
        double[] dArray2 = new double[]{0.08, 1.02, 1.72};
        for (double d2 : dArray) {
            for (double d3 : dArray) {
                for (double d4 : dArray2) {
                    Block block = location.clone().add(d2, d4, d3).getBlock();
                    Material material = block.getType();
                    if (block.isPassable() || material == Material.COBWEB || material == Material.WATER || material == Material.LAVA) continue;
                    return false;
                }
            }
        }
        return true;
    }

    private BoundingBox b(Player player, vP vP2) {
        Location location = this.a(vP2, player, vU.MELEE, 0L, false);
        if (player == null || location == null) {
            return player == null ? new BoundingBox() : player.getBoundingBox().clone();
        }
        Vector vector = location.toVector().subtract(player.getLocation().toVector());
        return player.getBoundingBox().clone().shift(vector);
    }

    private Location a(Player player, Player player2, vP vP2, int n2) {
        Vector vector;
        if (player == null || player2 == null || vP2.dEk == null || !vP2.dEk.Rg()) {
            return null;
        }
        BoundingBox boundingBox = this.b(player2, vP2);
        if (n2 > 0) {
            vector = vP2.dEq.clone().multiply(n2);
            if (vector.length() > 1.25) {
                vector.normalize().multiply(1.25);
            }
            boundingBox.shift(vector);
        }
        vector = vP2.dDW.a(player, boundingBox, Math.max(0, vP2.dEg), vP2.dEd > 0L ? vP2.dEd : System.currentTimeMillis(), false);
        Location location = player.getEyeLocation();
        if (vector != null && this.ai(location, (Location)vector)) {
            return vector;
        }
        double d2 = (boundingBox.getMinX() + boundingBox.getMaxX()) * 0.5;
        double d3 = (boundingBox.getMinZ() + boundingBox.getMaxZ()) * 0.5;
        double d4 = Math.min(0.17, (boundingBox.getMaxX() - boundingBox.getMinX()) * 0.26);
        double d5 = Math.min(0.17, (boundingBox.getMaxZ() - boundingBox.getMinZ()) * 0.26);
        double[] dArray = new double[]{Math.min(boundingBox.getMaxY() - 0.08, boundingBox.getMinY() + 1.48), Math.min(boundingBox.getMaxY() - 0.08, boundingBox.getMinY() + 1.12), Math.min(boundingBox.getMaxY() - 0.08, boundingBox.getMinY() + 0.82), Math.min(boundingBox.getMaxY() - 0.08, boundingBox.getMinY() + 0.5), boundingBox.getMinY() + 0.24};
        double[][] dArrayArray = new double[][]{{0.0, 0.0}, {d4, 0.0}, {-d4, 0.0}, {0.0, d5}, {0.0, -d5}};
        for (double d6 : dArray) {
            for (double[] dArray2 : dArrayArray) {
                Location location2 = new Location(player.getWorld(), d2 + dArray2[0], d6, d3 + dArray2[1]);
                if (!this.ai(location, location2)) continue;
                return location2;
            }
        }
        return null;
    }

    private Location b(Player player, Player player2, vP vP2, int n2) {
        Location location = this.a(player, player2, vP2, n2);
        return location != null ? location : this.b(vP2, n2);
    }

    private Location a(Player player, Player player2, vP vP2, int n2, long l2) {
        return player == null || player2 == null ? null : vP2.dDW.a(player, player2.getBoundingBox(), n2, l2, false);
    }

    private boolean b(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        double d2 = this.b(vP2, player, player2);
        if (d2 < 3.6 || l2 - vP2.dEc > 5200L) {
            vP2.dFa = true;
            this.a(vP2, vE.NEUTRAL, l2, 250L);
            return false;
        }
        this.a(vP2, vE.PREPARE, l2, 350L);
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        this.a(ud2, player, player2, nM2, vP2, vH.BAIT, l2, 0.65);
        if (l2 < vP2.dFb) {
            return true;
        }
        if (!vP2.dEY && d2 >= 5.0) {
            if (nM2.vE() && nM2.vP() > 0 && this.k(player, Material.CROSSBOW) && this.k(player, Material.ARROW)) {
                this.c(player, nM2, vP2, l2);
                return true;
            }
            vP2.dEY = true;
            this.a(vP2, l2, 35L, 120L);
            return true;
        }
        if (!vP2.dEY && d2 < 5.0) {
            vP2.dEY = true;
            this.a(vP2, l2, 35L, 120L);
            return true;
        }
        if (!vP2.dEZ) {
            if (nM2.vI() && player.getAbsorptionAmount() < 1.0 && this.k(player, Material.GOLDEN_APPLE)) {
                this.a(ud2, player, nM2, vP2, l2, true);
                return true;
            }
            vP2.dEZ = true;
        }
        vP2.dFa = true;
        this.a(vP2, vE.NEUTRAL, l2, 300L);
        this.cb(player);
        return false;
    }

    private void a(vP vP2, long l2, long l3, long l4) {
        vP2.dFb = l2 + vP2.dDY.a(l3, l4, vP2.dDZ.nextDouble());
    }

    private void c(Player player, nM nM2, vP vP2, long l2) {
        if (l2 < vP2.dET || vP2.dEU || vP2.dES >= 2) {
            vP2.dEY = true;
            if (!vP2.dFa) {
                this.a(vP2, l2, 45L, 140L);
            }
            return;
        }
        if (!this.v(player, Material.CROSSBOW)) {
            vP2.dEY = true;
            if (!vP2.dFa) {
                this.a(vP2, l2, 45L, 140L);
            }
            return;
        }
        this.at(player, nM2);
        vP2.dEG = vQ.LOAD_CROSSBOW;
        vP2.dEH = l2;
        vP2.dEK = vP2.dEJ = l2 + 50L;
        vP2.dEL = 0L;
        vP2.dEN = 0;
        vP2.dEM = 0L;
        vP2.dFd = vH.RANGED_STRAFE;
        vP2.dFe = l2 + 3200L;
        vP2.dEI = l2 + 3200L;
        vP2.cCp = false;
    }

    private void d(Player player, nM nM2, vP vP2, long l2) {
        if (!this.v(player, Material.BOW)) {
            return;
        }
        this.at(player, nM2);
        vP2.dEG = vQ.DRAW_BOW;
        vP2.dEH = l2;
        vP2.dEK = vP2.dEJ = l2 + 50L;
        vP2.dEL = 0L;
        vP2.dEN = 0;
        vP2.dEM = 0L;
        long l3 = switch (nM2.vz()) {
            case 0 -> 1120L;
            case 1 -> 1030L;
            case 2 -> 960L;
            default -> 900L;
        };
        vP2.dEI = vP2.dEJ + l3 + vP2.dDY.a(150L, 389L, vP2.dDZ.nextDouble());
        this.a(vP2, nM2, l2);
        vP2.cCp = false;
    }

    private void a(ud ud2, Player player, nM nM2, vP vP2, long l2, boolean bl2) {
        if (!this.w(player, Material.GOLDEN_APPLE)) {
            this.a(player, Material.GOLDEN_APPLE, 4);
        }
        if (!this.v(player, Material.GOLDEN_APPLE)) {
            if (bl2) {
                vP2.dEZ = true;
            } else {
                vP2.dIk = vC.CREATE_SPACE;
                vP2.cBc = l2 + vP2.dDY.d1(350L);
            }
            return;
        }
        this.at(player, nM2);
        this.a(player, vP2, false, l2);
        this.e(vP2);
        this.ai(ud2);
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        vP2.dEG = vQ.EAT_GAPPLE;
        vP2.dEH = l2;
        vP2.dEI = l2 + 1610L;
        vP2.dEJ = l2;
        vP2.dEK = 0L;
        vP2.dEN = 0;
        vP2.dEM = 0L;
        vP2.dEO = bl2;
        vP2.dEP = this.y(player, Material.GOLDEN_APPLE);
        vP2.dEQ = player.getAbsorptionAmount();
        if (!bl2) {
            vP2.dIk = vC.EATING;
            vP2.dIl = l2;
        }
        this.a(vP2, bl2 ? vE.PREPARE : vE.HEAL, l2, 1610L);
        vP2.cCp = this.bl(player);
    }

    private void c(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        double d2 = this.b(vP2, player, player2);
        switch (vP2.dEG.ordinal()) {
            case 1: {
                this.a(ud2, player, player2, nM2, vP2, l2, d2);
                break;
            }
            case 2: {
                this.c(ud2, player, player2, nM2, vP2, l2, d2);
                break;
            }
            case 3: {
                this.b(ud2, player, player2, nM2, vP2, l2, d2);
                break;
            }
            case 4: {
                this.d(ud2, player, player2, nM2, vP2, l2);
                break;
            }
            case 5: {
                this.d(ud2, player, player2, nM2, vP2, l2, d2);
                break;
            }
        }
    }

    private void e(Player player, nM nM2, vP vP2, long l2) {
        Material material;
        boolean bl2 = qi.g1(player);
        nM2.cfc = qi.h0(player);
        if (!bl2) {
            return;
        }
        if (vP2.dEG == vQ.LOAD_CROSSBOW) {
            this.b(player, vP2, l2, true);
        } else if (vP2.dEG == vQ.DRAW_BOW || vP2.dEG == vQ.AIM_CROSSBOW || vP2.dEG == vQ.RANGED_RELEASE) {
            this.a(player, nM2, vP2, l2, false);
        } else if (vP2.dEG == vQ.EAT_GAPPLE && player.getHealth() >= 10.0) {
            this.a(player, nM2, vP2);
            this.ca(player);
        }
        if (player.getHealth() >= 10.0 && vP2.dIk != vC.NONE) {
            vP2.dIk = vC.NONE;
            vP2.dIl = 0L;
            vP2.dIm = 0L;
            vP2.cBc = Math.max(vP2.cBc, l2 + 450L);
        }
        vP2.dEY = true;
        if (player.getHealth() >= 10.0) {
            vP2.dEZ = true;
        }
        if ((material = player.getInventory().getItemInMainHand().getType()) == Material.BOW || material == Material.CROSSBOW) {
            this.ca(player);
        }
    }

    private void a(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2, double d2) {
        boolean bl2;
        if (this.bj(player) >= 0) {
            this.a(player, vP2, l2, true);
            return;
        }
        Location location = this.b(player, player2, vP2, 1);
        if (location != null) {
            vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
        }
        boolean bl3 = vP2.dEk != null && vP2.dEk.Rg() && this.a(vP2, player.getLocation()) && vP2.dEq.clone().setY(0.0).lengthSquared() >= 0.01;
        vH vH2 = bl3 || d2 < 9.0 ? vH.RANGED_STRAFE : vH.STILL;
        this.a(ud2, player, player2, nM2, vP2, vH2, l2, 0.54);
        int n2 = this.u(player.getInventory().getItemInMainHand());
        int n3 = this.bm(player);
        boolean bl4 = n3 >= Math.max(1, n2 - 3);
        boolean bl5 = d2 < 3.15;
        boolean bl6 = bl2 = d2 < 4.55 && (bl3 || this.c(vP2, player, player2, l2));
        if (bl5 || bl2 && !bl4) {
            this.b(player, vP2, l2, true);
            vP2.dFa = true;
            return;
        }
        if (!this.a(player, vP2, Material.CROSSBOW, l2, (long)n2 * 50L)) {
            this.a(player, vP2, l2, false);
            return;
        }
        if (!this.f(player, Material.CROSSBOW)) {
            return;
        }
        if (this.bm(player) >= n2) {
            this.c(player, vP2, l2);
        } else if (l2 >= vP2.dEI) {
            this.a(player, vP2, l2, false);
        }
    }

    private void c(Player player, vP vP2, long l2) {
        ItemMeta itemMeta;
        int n2 = player.getInventory().getHeldItemSlot();
        ItemStack itemStack = player.getInventory().getItem(n2);
        if (itemStack == null || itemStack.getType() != Material.CROSSBOW || !(itemStack.getItemMeta() instanceof CrossbowMeta) || !this.k(player, Material.ARROW)) {
            this.a(player, vP2, l2, false);
            return;
        }
        EntityLoadCrossbowEvent entityLoadCrossbowEvent = new EntityLoadCrossbowEvent((LivingEntity)player, itemStack, EquipmentSlot.HAND);
        Bukkit.getPluginManager().callEvent((Event)entityLoadCrossbowEvent);
        if (entityLoadCrossbowEvent.isCancelled()) {
            this.a(player, vP2, l2, false);
            return;
        }
        int n3 = player.getInventory().getHeldItemSlot();
        ItemStack itemStack2 = player.getInventory().getItem(n3);
        if (n3 != n2 || itemStack2 == null || itemStack2.getType() != Material.CROSSBOW || !((itemMeta = itemStack2.getItemMeta()) instanceof CrossbowMeta)) {
            this.a(player, vP2, l2, false);
            return;
        }
        CrossbowMeta crossbowMeta = (CrossbowMeta)itemMeta;
        this.bn(player);
        if (entityLoadCrossbowEvent.shouldConsumeItem() && !this.a(player, Material.ARROW)) {
            this.a(player, vP2, l2, false);
            return;
        }
        crossbowMeta.setChargedProjectiles(List.of(new ItemStack(Material.ARROW)));
        itemStack2.setItemMeta((ItemMeta)crossbowMeta);
        player.getInventory().setItem(n3, itemStack2);
        this.b(player.getLocation(), Sound.ITEM_CROSSBOW_LOADING_END, 0.65f, 1.0f);
        this.a(player, vP2, l2, true);
    }

    private void b(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2, double d2) {
        boolean bl2;
        Location location = this.a(vP2, player, 3.0, l2);
        if (location != null) {
            vP2.dDW.a(player, location, nM2.vz(), l2, vo.RANGED);
        }
        this.a(ud2, player, player2, nM2, vP2, vH.RANGED_STRAFE, l2, 0.46);
        if (vP2.dEk == null || !vP2.dEk.Rg() || !this.i(player, player2)) {
            if (vP2.dEM == 0L) {
                vP2.dEM = l2;
            }
            if (l2 - vP2.dEM > 250L) {
                this.a(player, nM2, vP2, l2, false);
                return;
            }
        } else {
            vP2.dEM = 0L;
        }
        boolean bl3 = d2 < 4.8;
        boolean bl4 = bl2 = d2 < 6.2 && this.c(vP2, player, player2, l2) && vP2.dEI - l2 > 250L;
        if (bl3 || bl2) {
            this.a(player, nM2, vP2, l2, true);
            return;
        }
        long l3 = this.bd(nM2);
        if (!this.a(player, vP2, Material.BOW, l2, l3)) {
            this.a(player, nM2, vP2, l2, false);
            return;
        }
        if (!this.f(player, Material.BOW)) {
            return;
        }
        double d3 = this.c(nM2, d2);
        if (this.bm(player) >= 20 && l2 >= vP2.dEI && location != null && vP2.dDW.q(player, location) <= d3) {
            ItemStack itemStack = player.getInventory().getItemInMainHand();
            if (itemStack == null || itemStack.getType() != Material.BOW) {
                this.a(player, nM2, vP2, l2, false);
                return;
            }
            ItemStack itemStack2 = itemStack.clone();
            this.bn(player);
            vP2.cCp = false;
            boolean bl5 = this.a(player, itemStack2, 3.0, true, true);
            if (bl5) {
                ++vP2.dFc;
                this.d(vP2, l2);
            } else {
                this.a(player, nM2, vP2, l2, false);
            }
            vP2.dEX = 0L;
            vP2.dEF = l2 + (bl5 ? ThreadLocalRandom.current().nextLong(650L, 1250L) : ThreadLocalRandom.current().nextLong(1200L, 1800L));
        } else if (this.bm(player) >= 20 && l2 > vP2.dEI + 900L || l2 - vP2.dEH > 6000L) {
            this.a(player, nM2, vP2, l2, false);
        }
    }

    private void c(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2, double d2) {
        int n2 = this.bj(player);
        if (n2 < 0) {
            this.a(player, nM2, vP2, l2, false);
            vP2.dER = false;
            return;
        }
        player.getInventory().setHeldItemSlot(n2);
        Location location = this.a(vP2, player, 3.15, l2);
        if (location != null) {
            vP2.dDW.a(player, location, nM2.vz(), l2, vo.RANGED);
        }
        this.a(ud2, player, player2, nM2, vP2, vH.RANGED_STRAFE, l2, 0.72);
        if (vP2.dEk == null || !vP2.dEk.Rg() || !this.i(player, player2)) {
            if (vP2.dEM == 0L) {
                vP2.dEM = l2;
            }
            if (l2 - vP2.dEM > 250L) {
                this.a(player, nM2, vP2, l2, false);
                return;
            }
        } else {
            vP2.dEM = 0L;
        }
        if (d2 < 4.5) {
            this.a(player, nM2, vP2, l2, true);
            return;
        }
        if (l2 >= vP2.dEI && location != null && vP2.dDW.q(player, location) <= this.c(nM2, d2) + 0.2) {
            if (this.i(player, nM2, vP2, l2)) {
                this.d(vP2, l2);
            } else {
                this.a(player, nM2, vP2, l2, false);
            }
        } else if (l2 > vP2.dEI + 650L) {
            this.a(player, nM2, vP2, l2, false);
        }
    }

    private void d(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        this.a(ud2, player, player2, nM2, vP2, vH.RANGED_STRAFE, l2, 0.62);
        if (l2 < vP2.dEI) {
            return;
        }
        vP2.dEG = vQ.NONE;
        this.d(vP2);
        this.ca(player);
    }

    private void a(Player player, vP vP2, long l2, boolean bl2) {
        this.bn(player);
        vP2.cCp = false;
        vP2.dER = bl2 && this.bj(player) >= 0;
        vP2.dEG = vQ.NONE;
        vP2.dEY = true;
        if (vP2.dER) {
            vP2.dES = 0;
            vP2.dET = 0L;
            vP2.dEU = false;
            vP2.dEF = l2 + vP2.dDY.a(90L, 220L, vP2.dDZ.nextDouble());
        } else {
            this.c(vP2, l2);
        }
        if (!vP2.dFa) {
            this.a(vP2, l2, 80L, 240L);
        }
        this.d(vP2);
        this.ca(player);
    }

    private void b(Player player, vP vP2, long l2, boolean bl2) {
        this.bn(player);
        vP2.cCp = false;
        vP2.dER = this.bj(player) >= 0;
        vP2.dEG = vQ.NONE;
        vP2.dEY = true;
        this.d(vP2);
        this.ca(player);
        if (vP2.dER) {
            vP2.dES = 0;
            vP2.dET = 0L;
            vP2.dEU = false;
        } else {
            vP2.dET = Math.max(vP2.dET, l2 + vP2.dDY.d1(ThreadLocalRandom.current().nextLong(450L, 751L)));
            vP2.dEF = l2 + vP2.dDY.a(120L, 240L, vP2.dDZ.nextDouble());
        }
        if (!vP2.dFa) {
            this.a(vP2, l2, 70L, 220L);
        }
        if (bl2 && !vP2.dER) {
            vP2.dGj = Math.max(vP2.dGj, l2 + 550L);
        }
    }

    private void c(vP vP2, long l2) {
        vP2.dES = Math.min(2, vP2.dES + 1);
        long l3 = vP2.dES >= 2 ? ThreadLocalRandom.current().nextLong(4200L, 6001L) : ThreadLocalRandom.current().nextLong(1500L, 2401L);
        vP2.dET = Math.max(vP2.dET, l2 + vP2.dDY.d1(l3));
        vP2.dEF = l2 + vP2.dDY.a(240L, 450L, vP2.dDZ.nextDouble());
        if (vP2.dES >= 2) {
            vP2.dEU = true;
        }
    }

    private boolean f(Player player, nM nM2, vP vP2, long l2) {
        int n2 = this.bj(player);
        if (n2 < 0) {
            vP2.dER = false;
            return false;
        }
        this.at(player, nM2);
        player.getInventory().setHeldItemSlot(n2);
        vP2.dEG = vQ.AIM_CROSSBOW;
        vP2.dEH = l2;
        vP2.dEI = l2 + vP2.dDY.a(50L, 110L, vP2.dDZ.nextDouble());
        vP2.dEM = 0L;
        vP2.cCp = false;
        vP2.dEN = 0;
        return true;
    }

    private void d(vP vP2, long l2) {
        vP2.dEG = vQ.RANGED_RELEASE;
        vP2.dEH = l2;
        vP2.dEI = l2 + ThreadLocalRandom.current().nextLong(100L, 161L);
        vP2.dEJ = 0L;
        vP2.dEK = 0L;
        vP2.dEN = 0;
        vP2.dEM = 0L;
        vP2.cCp = false;
    }

    private boolean a(Player player, vP vP2, Material material, long l2, long l3) {
        boolean bl2;
        int n2;
        if (this.f(player, material)) {
            vP2.cCp = true;
            vP2.dEL = 0L;
            return true;
        }
        if (vP2.cCp) {
            if (vP2.dEL == 0L) {
                vP2.dEL = l2;
            }
            if (l2 - vP2.dEL <= 150L) {
                return true;
            }
            n2 = material == Material.CROSSBOW ? 4 : 2;
            boolean bl3 = bl2 = material != Material.CROSSBOW || l2 <= vP2.dEI - l3 - 100L;
            if (vP2.dEN >= n2 || !bl2) {
                return false;
            }
            vP2.cCp = false;
            vP2.dEL = 0L;
            vP2.dEK = l2;
        }
        if (l2 < vP2.dEJ || l2 < vP2.dEK) {
            return true;
        }
        int n3 = n2 = material == Material.CROSSBOW ? 4 : 2;
        if (vP2.dEN >= n2 || this.an(player.getInventory().getItemInMainHand()) != material) {
            return false;
        }
        bl2 = this.bl(player);
        ++vP2.dEN;
        vP2.dEK = l2 + 125L;
        if (bl2) {
            vP2.cCp = this.f(player, material);
            vP2.dEL = 0L;
            if (material == Material.BOW) {
                vP2.dEI = Math.max(vP2.dEI, l2 + l3);
            } else if (material == Material.CROSSBOW && vP2.dEN == 1) {
                this.b(player.getLocation(), Sound.ITEM_CROSSBOW_LOADING_START, 0.55f, 1.0f);
            }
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

    private int u(ItemStack itemStack) {
        return Math.max(5, 25 - this.f(itemStack, "quick_charge") * 5);
    }

    private long bd(nM nM2) {
        return (switch (nM2.vz()) {
            case 0 -> 1120L;
            case 1 -> 1030L;
            case 2 -> 960L;
            default -> 900L;
        }) + 150L;
    }

    private double c(nM nM2, double d2) {
        double d3 = Math.toDegrees(Math.atan2(0.32, Math.max(1.0, d2))) + 0.15;
        return Math.max(this.bf(nM2), d3);
    }

    private void a(Player player, nM nM2, vP vP2, long l2, boolean bl2) {
        this.a(player, nM2, vP2);
        vP2.dEF = l2 + vP2.dDY.d1(this.c(nM2.vz(), bl2) + ThreadLocalRandom.current().nextLong(180L, 351L));
        if (bl2) {
            vP2.dGj = Math.max(vP2.dGj, l2 + 500L);
        }
        this.ca(player);
    }

    private void d(vP vP2) {
        vP2.dEH = 0L;
        vP2.dEI = 0L;
        vP2.dEJ = 0L;
        vP2.dEK = 0L;
        vP2.dEL = 0L;
        vP2.dEN = 0;
        vP2.dEM = 0L;
        vP2.cCp = false;
    }

    private void d(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2, double d2) {
        Location location = this.b(player, player2, vP2, 0);
        if (location != null) {
            vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
        }
        if (!vP2.dEO) {
            this.a(ud2, player, player2, nM2, vP2, vH.RETREAT, l2, 0.48);
        } else {
            this.a(ud2, player, player2, nM2, vP2, vH.BAIT, l2, 0.42);
        }
        if (vl.a(vP2.dEO, d2, vP2.dEI - l2)) {
            this.a(player, nM2, vP2);
            vP2.dFa = true;
            vP2.dGt = l2;
            vP2.dGs = l2 + 520L;
            this.ca(player);
            return;
        }
        if (vP2.cCp && !this.f(player, Material.GOLDEN_APPLE) && l2 + 80L < vP2.dEI) {
            boolean bl2 = this.c(player, vP2);
            this.c(player, vP2, l2, bl2);
            return;
        }
        if (!vP2.cCp && l2 - vP2.dEH > 250L && l2 / 220L != (l2 - 50L) / 220L) {
            this.b(player.getLocation(), Sound.ENTITY_GENERIC_EAT, 0.45f, 0.92f + ThreadLocalRandom.current().nextFloat() * 0.18f);
        }
        if (l2 < vP2.dEI) {
            return;
        }
        if (vP2.cCp) {
            if (this.f(player, Material.GOLDEN_APPLE)) {
                try {
                    player.completeUsingActiveItem();
                }
                catch (RuntimeException runtimeException) {
                    vP2.cCp = false;
                    this.bn(player);
                    boolean bl3 = this.c0(player);
                    this.c(player, vP2, l2, bl3);
                    return;
                }
            }
            boolean bl4 = this.c(player, vP2);
            this.c(player, vP2, l2, bl4);
            return;
        }
        this.bn(player);
        boolean bl5 = this.c0(player);
        this.c(player, vP2, l2, bl5);
    }

    private boolean c0(Player player) {
        ItemStack itemStack = new ItemStack(Material.GOLDEN_APPLE);
        PlayerItemConsumeEvent playerItemConsumeEvent = new PlayerItemConsumeEvent(player, itemStack, EquipmentSlot.HAND);
        Bukkit.getPluginManager().callEvent((Event)playerItemConsumeEvent);
        if (!playerItemConsumeEvent.isCancelled() && this.a(player, Material.GOLDEN_APPLE)) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 100, 1, false, true, true));
            player.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 2400, 0, false, true, true));
            player.setFoodLevel(Math.min(20, player.getFoodLevel() + 4));
            player.setSaturation(Math.min(20.0f, player.getSaturation() + 9.6f));
            this.b(player.getLocation(), Sound.ENTITY_PLAYER_BURP, 0.55f, 1.0f);
            return true;
        }
        return false;
    }

    private boolean c(Player player, vP vP2) {
        return this.y(player, Material.GOLDEN_APPLE) < vP2.dEP || player.getAbsorptionAmount() > vP2.dEQ + 0.25;
    }

    private void c(Player player, vP vP2, long l2, boolean bl2) {
        boolean bl3 = vP2.dEO;
        if (bl3) {
            vP2.dEZ = true;
        }
        vP2.dEG = vQ.NONE;
        vP2.dEO = false;
        vP2.cCp = false;
        vP2.dEP = 0;
        vP2.dEQ = 0.0;
        this.d(vP2);
        if (bl2) {
            vP2.cBb = l2;
        }
        if (!bl3) {
            if (bl2) {
                vP2.dIk = vC.REGEN_RESET;
                vP2.dIl = l2;
                vP2.dIm = l2 + this.bV(player);
                vP2.cBc = 0L;
            } else {
                vP2.dIk = vC.CREATE_SPACE;
                vP2.dIl = l2;
                vP2.cBc = l2 + vP2.dDY.a(300L, 550L, vP2.dDZ.nextDouble());
            }
            this.a(vP2, vE.DISENGAGE, l2, bl2 ? 650L : 320L);
        } else {
            boolean bl4;
            boolean bl5 = bl4 = bl2 && player.getHealth() + player.getAbsorptionAmount() <= 14.0;
            if (bl4) {
                vP2.dIk = vC.REGEN_RESET;
                vP2.dIl = l2;
                vP2.dIm = l2 + this.bV(player);
                this.a(vP2, vE.DISENGAGE, l2, 650L);
            } else {
                this.a(vP2, vE.NEUTRAL, l2, 280L);
            }
        }
        this.ca(player);
    }

    private long bV(Player player) {
        double d2 = player.getHealth();
        if (d2 <= 8.0) {
            return ThreadLocalRandom.current().nextLong(2200L, 3001L);
        }
        if (d2 <= 12.0) {
            return ThreadLocalRandom.current().nextLong(1500L, 2201L);
        }
        return ThreadLocalRandom.current().nextLong(850L, 1351L);
    }

    private void a(Player player, nM nM2, vP vP2) {
        if (vP2.dEG != vQ.NONE) {
            this.bn(player);
        }
        vP2.dEG = vQ.NONE;
        this.d(vP2);
        vP2.dEO = false;
        vP2.dEX = 0L;
        this.at(player, nM2);
    }

    private void g(Player player, nM nM2, vP vP2, long l2) {
        boolean bl2;
        boolean bl3 = bl2 = vP2.dEG == vQ.EAT_GAPPLE && !vP2.dEO;
        if (vP2.dEG == vQ.LOAD_CROSSBOW) {
            this.b(player, vP2, l2, true);
        } else {
            this.a(player, nM2, vP2);
        }
        if (bl2) {
            vP2.dIk = vC.CREATE_SPACE;
            vP2.dIl = l2;
            vP2.cBc = Math.max(vP2.cBc, l2 + vP2.dDY.a(250L, 450L, vP2.dDZ.nextDouble()));
        }
    }

    private void e(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        boolean bl2;
        boolean bl3;
        boolean bl4;
        boolean bl5;
        if (vP2.dGk > 0L || vP2.dFN > 0L) {
            this.at(player, nM2);
            return;
        }
        if (!this.a(nM2, player, l2) || vP2.dEG != vQ.NONE) {
            vP2.dGt = 0L;
            vP2.dGu = 0L;
            this.at(player, nM2);
            return;
        }
        if (nM2.at(l2)) {
            this.am(player, nM2, l2);
            vP2.dGt = 0L;
            vP2.dGu = Math.max(vP2.dGu, nM2.cdM);
            return;
        }
        double d2 = this.b(vP2, player, player2);
        boolean bl6 = vP2.dEk != null && vP2.dEk.Rg() && this.i(player, player2);
        boolean bl7 = this.a(vP2, d2, bl6, l2);
        boolean bl8 = bl5 = l2 < vP2.dGy;
        if (nM2.cdE > vP2.dGr) {
            bl4 = nM2.cdG || nM2.cdH;
            vP2.dGr = nM2.cdE;
            boolean bl9 = bl3 = l2 - vP2.dFZ <= 260L;
            if (bl4 || bl3) {
                vP2.dGs = l2 + this.c(nM2.vz(), true) + 380L;
                vP2.dFL = Math.max(vP2.dFL, l2 + Math.max(35L, this.c(nM2.vz(), true) / 2L));
                if (vl.l(bl5, true)) {
                    this.at(player, nM2);
                }
            }
        }
        if (d2 <= 4.25 && this.a(player, player2, vP2) && nM2.vJ() && this.cc(player) && vl.l(bl5, true)) {
            vP2.dGt = 0L;
            this.at(player, nM2);
            return;
        }
        if (l2 < vP2.dGm) {
            vP2.dGt = 0L;
            vP2.dGu = 0L;
            this.at(player, nM2);
            return;
        }
        bl4 = l2 - nM2.cdE < 500L;
        bl3 = vP2.dEk != null && (vP2.dEk.Rj().name().endsWith("_SWORD") || vP2.dEk.Rj().name().endsWith("_AXE"));
        boolean bl10 = this.c(vP2, player, player2, l2);
        boolean bl11 = bl2 = vP2.dEk != null && d2 <= 4.9 && (bl4 || bl6 && (bl10 || vP2.dEk.Rf() && this.a(vP2, player.getLocation()) || !vP2.dEk.Ga() && this.a(vP2, player.getLocation()) || bl3 && d2 <= 3.2 && l2 - vP2.dFZ <= 760L));
        if (vP2.dGs > l2 && d2 <= 3.3 && vl.l(bl5, true)) {
            this.at(player, nM2);
            return;
        }
        if (bl10 && d2 <= 3.23 && this.h(player, vP2, l2) && vl.l(bl5, true)) {
            this.at(player, nM2);
            return;
        }
        if (nM2.cdG && l2 >= vP2.dGu && !bl7) {
            this.at(player, nM2);
            vP2.dGs = l2 + ThreadLocalRandom.current().nextLong(260L, 470L);
            vP2.dFL = Math.max(vP2.dFL, l2 + this.c(nM2.vz(), true) / 2L);
            return;
        }
        if (vP2.dGt > l2) {
            return;
        }
        if (l2 - vP2.dGx < 70L) {
            return;
        }
        vP2.dGx = l2;
        if (bl2 || bl7) {
            boolean bl12;
            boolean bl13 = bl12 = !nM2.cdG;
            if (!nM2.cdG) {
                if (vP2.dGt == 0L) {
                    long l3 = vP2.dDY.d0(this.c(nM2.vz(), bl2));
                    if (bl7) {
                        l3 += 25L;
                    }
                    vP2.dGt = l2 + Math.max(35L, l3 / 2L);
                    return;
                }
                if (l2 < vP2.dGt) {
                    return;
                }
            }
            if (bl12 && vP2.dFd == vH.APPROACH && this.b(player, player2, vP2)) {
                player.setSprinting(true);
            }
            this.am(player, nM2, l2);
            vP2.dGt = 0L;
            if (bl12) {
                long l4 = Math.max(vP2.dGu, l2 + (bl2 ? ThreadLocalRandom.current().nextLong(360L, 541L) : ThreadLocalRandom.current().nextLong(420L, 751L)));
                if (bl7) {
                    l4 = Math.max(l4, vP2.dGy);
                }
                if (bl2 && vP2.dFZ > 0L) {
                    long l5;
                    long l6 = Math.round(Math.max(390.0, Math.min(850.0, vP2.dGb)));
                    for (l5 = vP2.dFZ + l6; l5 < l2 + 250L; l5 += l6) {
                    }
                    if (l5 <= l2 + 900L) {
                        l4 = Math.max(l4, l5 + 100L);
                    }
                }
                vP2.dGu = l4;
            }
            return;
        }
        if (nM2.cdG && l2 >= vP2.dGu) {
            this.at(player, nM2);
        }
        if (!bl2 && !bl7) {
            vP2.dGt = 0L;
        }
    }

    private boolean f(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        if (!nM2.at(l2)) {
            return false;
        }
        if (!this.a(nM2, player, l2) || vP2.dEG != vQ.NONE) {
            nM2.cdM = l2;
            return false;
        }
        this.e(vP2);
        vP2.dFM = 0L;
        if (vP2.dFG) {
            this.g(player, vP2, l2);
        }
        vP2.dGt = 0L;
        vP2.dGu = Math.max(vP2.dGu, nM2.cdM);
        this.am(player, nM2, l2);
        this.ai(ud2);
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        player.setSprinting(false);
        Location location = this.b(player, player2, vP2, 0);
        if (location == null && vP2.dEy) {
            location = this.a(player, player2, vP2, nM2.vz(), l2);
        }
        if (location != null) {
            vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
        }
        this.dDa.BF().Dc().a(player, nM2, player2.getLocation(), l2);
        return true;
    }

    private boolean a(vP vP2, double d2, boolean bl2, long l2) {
        boolean bl3;
        boolean bl4;
        if (vP2.dEk != null && vP2.dEk.Rg() && vP2.dEk.Rc() > vP2.dGz) {
            bl4 = vP2.dEk.Ri() == Material.BOW || vP2.dEk.Ri() == Material.CROSSBOW;
            bl3 = vP2.dEk.EM();
            boolean bl5 = vl.a(true, d2, vP2.dEk.Rk(), vP2.dEk.Ri() == Material.CROSSBOW, bl3);
            if (vP2.dGz > 0L && vl.a(vP2.dGA, bl4, vP2.dGB, bl3, vP2.dEk.Rc() - vP2.dGz)) {
                if (vP2.dGC) {
                    this.a(vP2, d2, l2, true);
                    vP2.dGy = 0L;
                } else {
                    long l3 = vl.h(d2, ThreadLocalRandom.current().nextDouble());
                    vP2.dGy = Math.max(vP2.dGy, l2 + l3);
                }
            }
            if (bl5) {
                this.a(vP2, d2, l2, false);
                vP2.dGy = 0L;
            }
            vP2.dGA = bl4;
            vP2.dGB = bl3;
            vP2.dGC = bl5;
            vP2.dGz = vP2.dEk.Rc();
        }
        bl4 = vP2.dEk != null && vl.a(bl2, d2, vP2.dEk.Rk(), vP2.dEk.Ri() == Material.CROSSBOW, vP2.dEk.EM());
        bl3 = bl2 && vP2.dEk != null && d2 <= 18.0 && !bl4 && (vP2.dEk.Ri() == Material.BOW || vP2.dEk.Ri() == Material.CROSSBOW || vP2.dEk.EM());
        return bl3 || l2 < vP2.dGy;
    }

    private void a(vP vP2, double d2, long l2, boolean bl2) {
        long l3;
        long l4 = d2 <= 5.0 ? ThreadLocalRandom.current().nextLong(360L, 511L) : (l3 = d2 <= 10.0 ? ThreadLocalRandom.current().nextLong(500L, 701L) : ThreadLocalRandom.current().nextLong(650L, 901L));
        if (bl2) {
            l3 = Math.min(l3, d2 <= 5.0 ? 450L : 650L);
        }
        if (l2 >= vP2.dGD) {
            if (ThreadLocalRandom.current().nextBoolean()) {
                vP2.dFi *= -1;
            }
            vP2.dGE = l2 + ThreadLocalRandom.current().nextLong(280L, 451L);
        } else if (!bl2 && l2 >= vP2.dGE) {
            vP2.dFi *= -1;
            vP2.dGE = l2 + ThreadLocalRandom.current().nextLong(380L, 601L);
        }
        vP2.dGD = Math.max(vP2.dGD, l2 + l3);
    }

    private boolean g(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        if (l2 >= vP2.dGD || vP2.dEG != vQ.NONE || vP2.dGQ != vR.NONE || vP2.dHI || vP2.dHo != null || vP2.dIk != vC.NONE) {
            return false;
        }
        this.at(player, nM2);
        Location location = this.b(player, player2, vP2, 0);
        if (location != null) {
            vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
        }
        this.a(vP2, vE.NEUTRAL, l2, 160L);
        this.a(ud2, player, player2, nM2, vP2, vH.PROJECTILE_DODGE, l2, 1.0);
        return true;
    }

    private boolean h(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        if (l2 >= vP2.dGy || !this.a(nM2, player, l2) || vP2.dEG != vQ.NONE || vP2.dGk > 0L || vP2.dFN > 0L || l2 < vP2.dGm) {
            return false;
        }
        Location location = this.a(player, player2, vP2, 0);
        if (location != null) {
            vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
        }
        double d2 = this.b(vP2, player, player2);
        this.a(vP2, vE.NEUTRAL, l2, 160L);
        this.a(ud2, player, player2, nM2, vP2, d2 <= 4.25 ? vH.FLANK : vH.STRAFE, l2, 0.58);
        return true;
    }

    private boolean i(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        boolean bl2;
        boolean bl3;
        boolean bl4 = vP2.dHi == vS.AIM_LAVA || vP2.dHi == vS.WAIT_CAPTURE && this.a(vP2, player2);
        boolean bl5 = this.h(vP2, l2);
        if (bl4 || bl5) {
            this.at(player, nM2);
            return false;
        }
        if (!nM2.cdG || l2 >= vP2.dGu || !this.a(nM2, player, l2)) {
            return false;
        }
        double d2 = this.b(vP2, player, player2);
        boolean bl6 = bl3 = this.c(vP2, player, player2, l2) || l2 - vP2.dFZ <= 500L;
        if (!bl3 || d2 > 4.55) {
            return false;
        }
        boolean bl7 = bl2 = d2 <= 3.23 && (l2 < vP2.dGd || this.g(vP2, l2)) && (this.h(player, vP2, l2) || this.a(player, player2, vP2) && nM2.vJ() && this.cc(player) && this.f(vP2, l2));
        if (bl2) {
            vP2.dGu = l2;
            this.at(player, nM2);
            return false;
        }
        Location location = this.a(player, player2, vP2, 0);
        if (location != null) {
            vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
        }
        this.a(vP2, vE.PRESSURE, l2, 220L);
        this.a(ud2, player, player2, nM2, vP2, d2 < 2.15 ? vH.RETREAT : vH.FLANK, l2, 0.62);
        return true;
    }

    private boolean a(Player player, Player player2, nM nM2, vP vP2, long l2) {
        if (!(nM2.vI() && this.k(player, Material.GOLDEN_APPLE) && this.f(player, vP2, l2) && l2 >= vP2.cBc)) {
            return false;
        }
        if (qi.g1(player) && player.getHealth() >= 10.0) {
            return false;
        }
        double d2 = player.getHealth() + player.getAbsorptionAmount();
        boolean bl2 = this.e(player2, vP2, l2);
        if (bl2 && d2 > 8.0) {
            return false;
        }
        if (player.getHealth() >= 18.0 || d2 >= 18.0) {
            return false;
        }
        boolean bl3 = l2 - vP2.cAn < 1750L;
        return d2 <= 14.0 || d2 <= 16.0 && bl3;
    }

    private void h(Player player, nM nM2, vP vP2, long l2) {
        vP2.dIk = vC.CREATE_SPACE;
        vP2.dIl = l2;
        this.d(player, vP2, l2);
        this.a(vP2, l2, false);
        this.h(vP2);
        if (vP2.dGQ != vR.NONE) {
            this.b(vP2, l2, false);
        }
        this.g(player, vP2, l2);
        this.a(player, vP2, false, l2);
        this.f(player, vP2);
        this.at(player, nM2);
        if (vP2.dHr == vA.TRAP && vP2.dHo != null) {
            vP2.dHr = vA.SEPARATION;
            vP2.dHu = l2;
            vP2.dHv = l2 + 650L;
        }
        this.a(vP2, vE.DISENGAGE, l2, 320L);
    }

    private void d(Player player, vP vP2, long l2) {
        double d2 = player.getHealth() + player.getAbsorptionAmount();
        boolean bl2 = d2 <= 8.0;
        vP2.cBc = l2 + vP2.dDY.a(bl2 ? 0L : 45L, bl2 ? 55L : 145L, vP2.dDZ.nextDouble());
    }

    private boolean j(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        boolean bl2;
        if (!nM2.vI()) {
            vP2.dIk = vC.NONE;
            return false;
        }
        if (vP2.dIk != vC.EATING && vP2.dEG == vQ.NONE && player.getHealth() + player.getAbsorptionAmount() > 8.0 && this.e(player2, vP2, l2)) {
            return false;
        }
        if (vP2.dIk == vC.EATING) {
            if (vP2.dEG != vQ.EAT_GAPPLE) {
                vP2.dIk = vC.CREATE_SPACE;
                vP2.dIl = l2;
                vP2.cBc = Math.max(vP2.cBc, l2 + vP2.dDY.d1(250L));
            }
            return true;
        }
        boolean bl3 = bl2 = vP2.dHo != null && vP2.dHr != vA.TRAP;
        if ((bl2 || vP2.dHx > 0L) && this.ad(ud2, player, player2, nM2, vP2, l2)) {
            return true;
        }
        if (vP2.dIk == vC.REGEN_RESET) {
            boolean bl4;
            if (this.k(player, Material.GOLDEN_APPLE) && this.f(player, vP2, l2) && player.getHealth() <= 8.0 && player.getAbsorptionAmount() <= 0.5) {
                vP2.dIk = vC.CREATE_SPACE;
                vP2.dIl = l2;
                this.d(player, vP2, l2);
                this.a(vP2, vE.DISENGAGE, l2, 320L);
                return this.k(ud2, player, player2, nM2, vP2, l2);
            }
            this.a(vP2, vE.DISENGAGE, l2, 260L);
            if (this.a(ud2, player, player2, nM2, vP2, l2, true)) {
                return true;
            }
            if (l2 >= vP2.dIm) {
                double d2 = player.getHealth() + player.getAbsorptionAmount();
                boolean bl5 = d2 <= 10.0 && l2 - vP2.cAn < 1300L;
                long l3 = vP2.cBb + 3500L;
                if (bl5 && l2 < l3) {
                    vP2.dIm = Math.min(l3, l2 + 350L);
                    this.a(vP2, vE.DISENGAGE, l2, 300L);
                    this.ae(ud2, player, player2, nM2, vP2, l2);
                    return true;
                }
                vP2.dIk = vC.NONE;
                vP2.dIl = 0L;
                vP2.dIm = 0L;
                this.a(vP2, vE.NEUTRAL, l2, 250L);
                return false;
            }
            this.at(player, nM2);
            boolean bl6 = this.a(player, player2, vP2) && nM2.vJ() && this.cc(player);
            boolean bl7 = bl4 = bl6 ? this.f(vP2, l2) : this.h(player, vP2, l2);
            if (this.b(vP2, player, player2) <= 3.05 && bl4) {
                return this.k(ud2, player, player2, nM2, vP2, l2);
            }
            this.ae(ud2, player, player2, nM2, vP2, l2);
            return true;
        }
        if (!this.k(player, Material.GOLDEN_APPLE)) {
            vP2.dIk = vC.NONE;
            vP2.dIl = 0L;
            return false;
        }
        this.a(vP2, vE.DISENGAGE, l2, 320L);
        if (this.b(player, player2, nM2, vP2, l2)) {
            this.a(ud2, player, nM2, vP2, l2, false);
            return true;
        }
        if (this.a(ud2, player, player2, nM2, vP2, l2, false)) {
            return true;
        }
        if (vP2.dGQ != vR.NONE && this.z(ud2, player, player2, nM2, vP2, l2)) {
            return true;
        }
        return this.k(ud2, player, player2, nM2, vP2, l2);
    }

    private boolean e(Player player, vP vP2, long l2) {
        return vP2 != null && vP2.dGk > 0L && l2 <= vP2.dGl && l2 - vP2.dFY <= 800L && vl.f(l2, vP2.dGo, this.k0(player));
    }

    private boolean b(Player player, Player player2, nM nM2, vP vP2, long l2) {
        if (!(vP2.dIk == vC.CREATE_SPACE && nM2.vI() && this.k(player, Material.GOLDEN_APPLE) && this.f(player, vP2, l2) && l2 >= vP2.cBc)) {
            return false;
        }
        if (qi.g1(player) && player.getHealth() >= 10.0) {
            return false;
        }
        double d2 = this.b(vP2, player, player2);
        if (this.bd(player, player2) && d2 >= 3.65) {
            return true;
        }
        Block block = this.g(vP2, player2);
        boolean bl2 = vl.a(block != null && (double)block.getY() <= Math.floor(this.a(vP2, player2, 0).getY()), block != null && this.f(player, player2, vP2), d2, this.a(vP2, player.getLocation()));
        if (bl2) {
            return true;
        }
        Vector vector = player.getLocation().toVector().subtract(this.a(vP2, player2, vU.MELEE, 0L, false).toVector()).setY(0.0);
        double d3 = 0.0;
        if (vector.lengthSquared() > 1.0E-5) {
            d3 = Math.max(0.0, vP2.dEq.clone().setY(0.0).dot(vector.normalize()));
        }
        if (vl.a(d2, 3.05, d3, 1610L)) {
            return true;
        }
        double d4 = player.getHealth() + player.getAbsorptionAmount();
        long l3 = l2 - vP2.dIl;
        boolean bl3 = l2 < vP2.dIn && d2 >= 3.65;
        boolean bl4 = d4 <= 8.0 && l3 >= 700L && d2 >= 4.05 && !this.c(vP2, player, player2, l2);
        boolean bl5 = d4 <= 6.0 && l3 >= 1100L && d2 >= 3.6 && l2 - vP2.cAn >= 120L;
        return bl3 || bl4 || bl5;
    }

    private boolean f(Player player, vP vP2, long l2) {
        return vl.b(l2 - vP2.cBb, player.getHealth(), player.getAbsorptionAmount());
    }

    private boolean k(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        Block block;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        double d2 = this.b(vP2, player, player2);
        boolean bl5 = bl4 = this.c(vP2, player, player2, l2) || l2 - vP2.dFZ <= 650L;
        if (player.getHealth() + player.getAbsorptionAmount() > 8.0 && !bl4 && nM2.vE() && vP2.dER && vP2.dIF != vP2.dFA && l2 >= vP2.dEF && d2 >= 3.4 && d2 <= 13.5 && this.i(player, player2)) {
            Location location;
            if (l2 >= vP2.dEX) {
                this.a(vP2, nM2, l2);
            }
            if ((location = this.a(vP2, player, 3.15, l2)) != null) {
                double d3 = vP2.dDW.a(player, location, nM2.vz(), l2, vo.RANGED);
                this.a(ud2, player, player2, nM2, vP2, vH.RETREAT, l2, 0.85);
                if (d3 <= this.c(nM2, d2) + 0.3) {
                    this.f(player, nM2, vP2, l2);
                }
                return true;
            }
        }
        boolean bl6 = this.a(player, player2, vP2) && nM2.vJ() && this.cc(player);
        boolean bl7 = bl3 = bl6 ? this.f(vP2, l2) : this.h(player, vP2, l2);
        if (d2 <= 3.05 && bl3) {
            Location location = this.a(player, player2, vP2, 0);
            if (location != null) {
                vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
            }
            this.g(player, vP2, l2);
            if (bl4) {
                this.at(player, nM2);
                vP2.dFM = 0L;
                if (bl6) {
                    this.cb(player);
                } else {
                    this.ca(player);
                }
                this.a(ud2, player, player2, nM2, vP2, d2 < 1.9 ? vH.RETREAT : vH.FLANK, l2, 1.0);
                if (this.a(player, player2, nM2, vP2, l2, bl6, false)) {
                    vP2.dIn = l2 + 650L;
                }
                return true;
            }
            if (bl6) {
                this.cb(player);
                this.a(player, player2, nM2, vP2, l2, true, false);
                return true;
            }
            this.ca(player);
            if (vP2.dFM == 0L) {
                long l3;
                this.at(player, nM2);
                this.ai(ud2);
                this.b(ud2, vP2, l2);
                ud2.NX().cancelNavigation();
                if (this.e(player, player2, nM2, vP2, l2)) {
                    vP2.dFM = l2 + ThreadLocalRandom.current().nextLong(55L, 106L);
                    return true;
                }
                long l4 = l3 = nM2.cee ? l2 - nM2.cef : Long.MAX_VALUE;
                if (!vl.e0(l3)) {
                    this.a(player, player2, nM2, vP2, l2, bl6, false);
                }
                return true;
            }
            if (l2 < vP2.dFM) {
                this.e(player, player2, nM2, vP2, l2);
                return true;
            }
            if (!this.b(player, player2, vP2)) {
                long l5;
                vP2.dFM = 0L;
                long l6 = l5 = nM2.cee ? l2 - nM2.cef : Long.MAX_VALUE;
                if (!vl.e0(l5) && this.a(player, player2, nM2, vP2, l2, false, false)) {
                    vP2.dIn = l2 + 650L;
                }
                return true;
            }
            if (this.a(player, player2, nM2, vP2, l2, bl6, true)) {
                vP2.dIn = l2 + 650L;
            }
            vP2.dFM = 0L;
            vP2.dEE = l2 + 520L;
            return true;
        }
        vP2.dFM = 0L;
        long l7 = vP2.dFZ + Math.round(Math.max(390.0, Math.min(850.0, vP2.dGb)));
        long l8 = l7 - l2;
        boolean bl8 = d2 <= 3.35 && vP2.dFZ > 0L && !this.h(player, vP2, l2) && this.a(nM2, player, l2) && l8 >= 250L && l8 <= 390L;
        boolean bl9 = bl2 = nM2.cdG && l2 < vP2.dGu;
        if (bl8 || bl2) {
            this.am(player, nM2, l2);
            if (bl8) {
                vP2.dGu = l7 + 80L;
            }
            this.l(ud2, player, player2, nM2, vP2, l2);
            return true;
        }
        if (nM2.cdG) {
            this.at(player, nM2);
        }
        if (nM2.vH() && vP2.dGQ == vR.NONE && l2 >= vP2.cAC && l2 - vP2.dHc >= 450L && d2 >= 2.75 && d2 <= 4.55 && this.w(player, Material.COBWEB) && (block = this.a(player, vP2, player2, Material.COBWEB)) != null && !this.b(vP2, vR.S_HOLD_WEB, block, l2)) {
            this.a(vP2, vR.S_HOLD_WEB, block, nM2, l2, true);
            return this.z(ud2, player, player2, nM2, vP2, l2);
        }
        if (!bl4 && nM2.vG() && l2 - vP2.dHe > 900L && l2 >= vP2.cAC && d2 >= 2.7 && d2 <= 4.8 && this.w(player, Material.WATER_BUCKET) && !this.a(ud2.mY(), vP2) && (block = this.a(vP2, player, player2)) != null) {
            this.a(vP2, vR.WATER_DUNK, block, nM2, l2, true);
            return this.z(ud2, player, player2, nM2, vP2, l2);
        }
        this.ae(ud2, player, player2, nM2, vP2, l2);
        return true;
    }

    private boolean a(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2, boolean bl2) {
        double d2;
        boolean bl3;
        boolean bl4 = this.a(nM2, player, l2) && vP2.dEG == vQ.NONE;
        double d3 = this.b(vP2, player, player2);
        boolean bl5 = vP2.dEk != null && vP2.dEk.Rg() && this.i(player, player2);
        boolean bl6 = vl.a(bl4, bl5, bl3 = this.c(vP2, player, player2, l2) || l2 - vP2.dFZ <= 750L, d3, bl2, d2 = player.getHealth() + player.getAbsorptionAmount(), l2 - vP2.cAn);
        if (!bl6) {
            boolean bl7 = vP2.dGv > l2;
            vP2.dGv = 0L;
            if (!bl4) {
                vP2.dGw = Math.max(vP2.dGw, l2 + 180L);
            }
            if (bl7) {
                vP2.dGu = Math.min(vP2.dGu, l2);
                this.at(player, nM2);
            }
            return false;
        }
        if (vP2.dGv > 0L && l2 >= vP2.dGv) {
            vP2.dGv = 0L;
            vP2.dGw = l2 + vP2.dDY.a(180L, 340L, vP2.dDZ.nextDouble());
            vP2.dGu = Math.min(vP2.dGu, l2);
            this.at(player, nM2);
            this.l(ud2, player, player2, nM2, vP2, l2);
            return true;
        }
        if (l2 < vP2.dGw) {
            this.l(ud2, player, player2, nM2, vP2, l2);
            return true;
        }
        if (vP2.dGv == 0L) {
            long l3 = bl2 ? 850L : 620L;
            long l4 = bl2 ? 1350L : 1050L;
            vP2.dGv = l2 + vP2.dDY.a(l3, l4, vP2.dDZ.nextDouble());
        }
        this.e(vP2);
        vP2.dFM = 0L;
        if (vP2.dFG) {
            this.g(player, vP2, l2);
        }
        vP2.dGt = 0L;
        vP2.dGu = Math.max(vP2.dGu, vP2.dGv);
        this.am(player, nM2, l2);
        this.a(vP2, vE.DISENGAGE, l2, 260L);
        this.l(ud2, player, player2, nM2, vP2, l2);
        return true;
    }

    private void l(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        Location location = this.a(player, player2, vP2, 0);
        if (location != null) {
            vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
        }
        this.a(ud2, player, player2, nM2, vP2, vH.STILL, l2, 1.0);
    }

    private boolean b(vP vP2, Player player, Player player2, long l2) {
        if (!vP2.dIC || vP2.dIB == 0L) {
            return false;
        }
        long l3 = l2 - vP2.dIB;
        double d2 = this.b(vP2, player, player2);
        return l3 >= 1120L && l3 <= 1800L && d2 <= 3.35 && this.i(player, player2);
    }

    private boolean e(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2, double d2) {
        boolean bl2;
        boolean bl3;
        if (qi.g1(player)) {
            return false;
        }
        int n2 = nM2.vP();
        boolean bl4 = vP2.dEk != null && vP2.dEk.Rg() && this.i(player, player2);
        boolean bl5 = l2 - vP2.dFQ < 350L || l2 - vP2.dFZ < 350L || l2 < vP2.dGd || this.g(vP2, l2);
        boolean bl6 = bl3 = bl4 && this.a(vP2, player.getLocation()) && vP2.dEq.clone().setY(0.0).lengthSquared() >= 0.01;
        if (vP2.dEU && l2 >= vP2.dET && d2 >= 9.0 && !bl3 && l2 - vP2.dFZ >= 2500L && l2 - vP2.dFQ >= 2500L) {
            vP2.dES = 0;
            vP2.dET = 0L;
            vP2.dEU = false;
        }
        boolean bl7 = n2 > 0 && bl4 && nM2.vE() && vP2.dER && vP2.dIF != vP2.dFA && d2 >= 5.2 && d2 <= 13.5;
        boolean bl8 = nM2.vE() && vl.d(vP2.dES, l2, vP2.dET);
        boolean bl9 = n2 > 0 && bl4 && nM2.vD() && vP2.dFc < this.be(nM2) && d2 >= 7.0 && d2 <= 18.0 && this.w(player, Material.BOW) && this.k(player, Material.ARROW) && !bl8;
        boolean bl10 = n2 > 0 && nM2.vE() && !vP2.dER && vP2.dIF != vP2.dFA && !vP2.dEU && vP2.dES < 2 && l2 >= vP2.dET && this.w(player, Material.CROSSBOW) && this.k(player, Material.ARROW) && d2 >= 7.0 && (!bl3 || d2 >= 10.0);
        boolean bl11 = bl2 = !bl5 && (bl7 || bl9 || bl10);
        if (d2 > 11.5 && !bl2) {
            this.ag(ud2, player, player2, nM2, vP2, l2);
            return true;
        }
        if (!bl2) {
            return false;
        }
        this.ai(ud2);
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        if (l2 < vP2.dEF) {
            Location location = this.a(vP2, player, bl7 ? 3.15 : 3.0, l2);
            if (location != null) {
                vP2.dDW.a(player, location, nM2.vz(), l2, vo.RANGED);
            }
            this.a(ud2, player, player2, nM2, vP2, bl3 ? vH.RETREAT : vH.RANGED_STRAFE, l2, 0.68);
            return true;
        }
        if (!this.c(vP2, n2)) {
            vP2.dEF = l2 + vP2.dDY.a(350L, 700L, vP2.dDZ.nextDouble());
            this.a(ud2, player, player2, nM2, vP2, bl3 ? vH.RETREAT : vH.BAIT, l2, 0.62);
            return true;
        }
        if (bl7) {
            Location location;
            if (l2 >= vP2.dEX) {
                this.a(vP2, nM2, l2);
            }
            if ((location = this.a(vP2, player, 3.15, l2)) != null) {
                double d3 = vP2.dDW.a(player, location, nM2.vz(), l2, vo.RANGED);
                this.a(ud2, player, player2, nM2, vP2, vH.RANGED_STRAFE, l2, 0.72);
                if (d3 <= this.c(nM2, d2) + 0.3) {
                    this.f(player, nM2, vP2, l2);
                }
                return true;
            }
        }
        if (bl10) {
            this.c(player, nM2, vP2, l2);
            return true;
        }
        if (bl9) {
            this.d(player, nM2, vP2, l2);
            this.a(vP2, vE.RANGED, l2, 700L);
            return true;
        }
        return false;
    }

    private boolean i(Player player, nM nM2, vP vP2, long l2) {
        ItemMeta itemMeta;
        int n2 = this.bj(player);
        if (n2 < 0) {
            vP2.dER = false;
            return false;
        }
        this.at(player, nM2);
        player.getInventory().setHeldItemSlot(n2);
        ItemStack itemStack = player.getInventory().getItem(n2);
        if (itemStack == null) {
            vP2.dER = false;
            return false;
        }
        ItemStack itemStack2 = itemStack.clone();
        if (!this.a(player, itemStack2, 3.15, false, false)) {
            vP2.dEF = l2 + ThreadLocalRandom.current().nextLong(1200L, 1800L);
            return false;
        }
        ItemStack itemStack3 = player.getInventory().getItem(n2);
        if (itemStack3 != null && itemStack3.getType() == Material.CROSSBOW && (itemMeta = itemStack3.getItemMeta()) instanceof CrossbowMeta) {
            CrossbowMeta crossbowMeta = (CrossbowMeta)itemMeta;
            crossbowMeta.setChargedProjectiles(List.of());
            itemStack3.setItemMeta((ItemMeta)crossbowMeta);
            player.getInventory().setItem(n2, itemStack3);
        }
        vP2.dER = this.bj(player) >= 0;
        vP2.dID = l2;
        vP2.dIF = vP2.dFA;
        vP2.dEX = 0L;
        vP2.dEF = l2 + ThreadLocalRandom.current().nextLong(330L, 610L);
        vP2.dGq = Math.max(2, vP2.dGq);
        return true;
    }

    private boolean a(Player player, ItemStack itemStack, double d2, boolean bl2, boolean bl3) {
        Vector vector = player.getEyeLocation().getDirection().clone();
        if (vector.lengthSquared() < 1.0E-6) {
            vector = new Vector(0.0, 0.0, 1.0);
        }
        vector.normalize().multiply(d2);
        Arrow arrow2 = (Arrow)player.launchProjectile(Arrow.class, vector, arrow -> {
            arrow.setShooter((ProjectileSource)player);
            arrow.setCritical(bl2);
            arrow.setPickupStatus(AbstractArrow.PickupStatus.ALLOWED);
            try {
                arrow.setWeapon(itemStack.clone());
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (itemStack.getType() == Material.CROSSBOW) {
                arrow.setPierceLevel(this.f(itemStack, "piercing"));
            }
        });
        if (!arrow2.isValid() || arrow2.isDead()) {
            arrow2.remove();
            return false;
        }
        EntityShootBowEvent entityShootBowEvent = new EntityShootBowEvent((LivingEntity)player, itemStack, new ItemStack(Material.ARROW), (Entity)arrow2, EquipmentSlot.HAND, 1.0f, bl3);
        Bukkit.getPluginManager().callEvent((Event)entityShootBowEvent);
        if (entityShootBowEvent.isCancelled()) {
            arrow2.remove();
            if (entityShootBowEvent.getProjectile() != arrow2) {
                entityShootBowEvent.getProjectile().remove();
            }
            return false;
        }
        Entity entity = entityShootBowEvent.getProjectile();
        if (entity != arrow2) {
            arrow2.remove();
        } else if (entityShootBowEvent.getBow() != null) {
            try {
                arrow2.setWeapon(entityShootBowEvent.getBow().clone());
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        if (bl3 && entityShootBowEvent.shouldConsumeItem() && !this.a(player, Material.ARROW)) {
            entity.remove();
            return false;
        }
        if (bl3 && !entityShootBowEvent.shouldConsumeItem() && entity instanceof AbstractArrow) {
            AbstractArrow abstractArrow = (AbstractArrow)entity;
            abstractArrow.setPickupStatus(AbstractArrow.PickupStatus.CREATIVE_ONLY);
        }
        player.swingMainHand();
        this.b(player.getLocation(), itemStack.getType() == Material.CROSSBOW ? Sound.ITEM_CROSSBOW_SHOOT : Sound.ENTITY_ARROW_SHOOT, 0.85f, 0.96f + ThreadLocalRandom.current().nextFloat() * 0.1f);
        return true;
    }

    private Location a(vP vP2, Player player, double d2, long l2) {
        Object object;
        Location location = this.a(vP2, 0);
        if (location == null) {
            return null;
        }
        Location location2 = player.getEyeLocation();
        Location location3 = location.clone().add(0.0, 1.15, 0.0);
        Vector vector = location3.toVector().subtract(location2.toVector()).setY(0.0);
        if (vector.lengthSquared() > 1.0E-5) {
            vector.normalize();
            Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX());
            location3.add(vector2.multiply(vP2.dEV));
        }
        location3.add(0.0, vP2.dEW, 0.0);
        boolean bl2 = vP2.dEk != null && this.av(vP2.dEk.Rd());
        double d3 = (double)vP2.dEa.a(vU.PROJECTILE, this.b(vP2, l2), 0L, this.b(vP2), bl2, l2) / 50.0;
        vt vt2 = null;
        if (!bl2) {
            object = this.c(vP2);
            Vector vector3 = vP2.dEs;
            vt2 = new vt(object.getX(), object.getY(), object.getZ(), vector3.getX(), vector3.getZ());
        }
        object = new double[3];
        double d4 = location2.getX();
        double d5 = location2.getY();
        double d6 = location2.getZ();
        double d7 = location3.getX();
        double d8 = location3.getY();
        double d9 = location3.getZ();
        double d10 = 0.0;
        double d11 = 0.0;
        double d12 = 0.0;
        double d13 = 0.0;
        double d14 = Double.MAX_VALUE;
        for (int i2 = 0; i2 < vt.QT(); ++i2) {
            double d15;
            double d16;
            double d17;
            double d18;
            double d19;
            double d20 = vt.dE(i2);
            if (vt2 == null) {
                object[0] = 0.0;
                object[1] = 0.0;
                object[2] = 0.0;
            } else {
                vt2.a(d3 + d20, 7.0, (double[])object);
            }
            double d21 = d7 + object[0] - d4;
            double d22 = d8 + object[1] - d5;
            double d23 = d9 + object[2] - d6;
            double d24 = vt.dF(i2);
            if (d24 < 1.0E-6 || !((d19 = Math.abs(Math.sqrt(d18 = (d17 = d21 / d24) * d17 + (d16 = (d22 + vt.dG(i2)) / d24) * d16 + (d15 = d23 / d24) * d15) - d2)) < d14)) continue;
            d14 = d19;
            d10 = d17;
            d11 = d16;
            d12 = d15;
            d13 = d18;
        }
        if (d14 == Double.MAX_VALUE || d13 < 1.0E-6) {
            return location3;
        }
        double d25 = 20.0 / Math.sqrt(d13);
        return location2.clone().add(d10 * d25, d11 * d25, d12 * d25);
    }

    private void a(vP vP2, nM nM2, long l2) {
        double d2;
        boolean bl2;
        int n2 = Math.max(0, Math.min(100, nM2.vB()));
        boolean bl3 = bl2 = ThreadLocalRandom.current().nextInt(100) < n2;
        if (bl2) {
            d2 = switch (nM2.vz()) {
                case 0 -> 0.2;
                case 1 -> 0.13;
                case 2 -> 0.085;
                default -> 0.05;
            };
        } else {
            d2 = ThreadLocalRandom.current().nextDouble(0.3, 0.78);
        }
        vP2.dEV = ThreadLocalRandom.current().nextDouble(-d2, d2);
        vP2.dEW = ThreadLocalRandom.current().nextDouble(-d2 * 0.55, d2 * 0.55);
        vP2.dEX = l2 + 1800L;
    }

    private int be(nM nM2) {
        int n2 = nM2.vP();
        if (n2 <= 0) {
            return 0;
        }
        if (n2 <= 30) {
            return 1;
        }
        if (n2 <= 65) {
            return 2;
        }
        if (n2 <= 85) {
            return 3;
        }
        return 4;
    }

    private boolean d(Player player, vP vP2) {
        if (vP2.dHp != Material.LAVA && !this.w(player, Material.LAVA_BUCKET) && this.a(player, Material.LAVA_BUCKET, 6)) {
            return true;
        }
        if (vP2.dHp != Material.WATER && !this.w(player, Material.WATER_BUCKET) && this.a(player, Material.WATER_BUCKET, 7)) {
            return true;
        }
        if (!this.w(player, Material.COBWEB) && this.a(player, Material.COBWEB, 5)) {
            return true;
        }
        if (!this.w(player, Material.OAK_PLANKS) && this.a(player, Material.OAK_PLANKS, 8)) {
            return true;
        }
        return !this.w(player, Material.GOLDEN_APPLE) && this.a(player, Material.GOLDEN_APPLE, 4);
    }

    private boolean a(Player player, Material material, int n2) {
        for (int i2 = 9; i2 < player.getInventory().getStorageContents().length; ++i2) {
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) continue;
            ItemStack itemStack2 = player.getInventory().getItem(n2);
            player.getInventory().setItem(n2, itemStack);
            player.getInventory().setItem(i2, itemStack2);
            return true;
        }
        return false;
    }

    private double bf(nM nM2) {
        return switch (nM2.vz()) {
            case 0 -> 4.5;
            case 1 -> 2.8;
            case 2 -> 1.45;
            default -> 0.72;
        };
    }

    private boolean a(Player player, Player player2, nM nM2, vP vP2) {
        if (!(nM2.vJ() && this.cc(player) && this.a(player, player2, vP2))) {
            return false;
        }
        double d2 = this.b(vP2, player, player2);
        return d2 <= 4.25 && this.a(player, player2, vP2, 0) != null;
    }

    private boolean e(Player player, vP vP2) {
        if (player == null || vP2.dEk == null || vP2.dEk.Rl() == null) {
            return false;
        }
        Vector vector = vP2.dEk.Rl().clone().setY(0.0);
        Vector vector2 = player.getLocation().toVector().subtract(vP2.dEk.Rd().toVector()).setY(0.0);
        if (vector.lengthSquared() < 1.0E-6 || vector2.lengthSquared() < 1.0E-6) {
            return false;
        }
        return vector.normalize().dot(vector2.normalize()) >= 0.0;
    }

    private boolean a(Player player, Player player2, vP vP2) {
        return player != null && player2 != null && vP2 != null && vP2.dEk != null && vP2.dEk.Rg() && vP2.dEk.GN() && this.e(player, vP2) && this.k0(player2) <= 0;
    }

    private boolean b(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2, boolean bl2) {
        boolean bl3;
        boolean bl4;
        boolean bl5;
        boolean bl6;
        double d2;
        double d3 = this.b(vP2, player, player2);
        double d4 = this.be(player, player2);
        if (d4 <= 3.05 && d3 > 3.05) {
            d3 = 3.04;
        } else if (d4 > 3.05 && d3 <= 3.05) {
            d3 = 3.0599999999999996;
        }
        if (this.af(ud2, player, player2, nM2, vP2, l2)) {
            return true;
        }
        if (d3 > 11.5) {
            this.ag(ud2, player, player2, nM2, vP2, l2);
            return true;
        }
        this.ai(ud2);
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        Location location = this.a(player, player2, vP2, d3 < 4.0 ? 0 : 1);
        double d5 = d2 = location == null ? 180.0 : vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
        if (vP2.dFP > 0L && l2 >= vP2.dFP) {
            vP2.dFP = 0L;
            this.ca(player);
        }
        boolean bl7 = l2 < vP2.dGs;
        boolean bl8 = this.a(player, player2, vP2);
        boolean bl9 = vP2.dEk != null && vP2.dEq.clone().setY(0.0).lengthSquared() < 0.018;
        boolean bl10 = bl6 = this.c(vP2, player, player2, l2) || l2 < vP2.dGg || l2 < vP2.dGj || this.a(player, vP2, l2);
        if (bl6) {
            this.a(vP2, vE.PRESSURE, l2, 320L);
            if (vP2.dFd == vH.BAIT) {
                vP2.dFe = l2;
                vP2.dFd = vH.APPROACH;
            }
        }
        if (vP2.dFG) {
            if (bl6) {
                this.g(player, vP2, l2);
            } else {
                this.a(ud2, player, player2, nM2, vP2, l2, d3, d2);
                return true;
            }
        }
        boolean bl11 = this.h(player, vP2, l2);
        boolean bl12 = bl5 = d2 <= this.d(nM2, d3);
        if (vP2.dFN > 0L) {
            bl4 = l2 > vP2.dFO;
            boolean bl13 = bl3 = !bl8 || d3 > 3.05 || !nM2.vJ() || !nM2.vK();
            if (bl4 || bl3) {
                this.f(player, vP2);
            } else {
                this.at(player, nM2);
                this.cb(player);
                bl11 = this.f(vP2, l2);
                player.setSneaking(true);
                this.a(ud2, player, player2, nM2, vP2, vH.STRAFE, l2, 0.34);
                if (l2 < vP2.dFN || !bl11 || !bl5) {
                    return true;
                }
                boolean bl14 = this.a(player, player2, nM2, vP2, l2, true, false);
                vP2.dFN = 0L;
                vP2.dFO = 0L;
                if (bl14) {
                    vP2.dFF = true;
                    if (vP2.dGk == 0L && l2 >= vP2.dGm) {
                        vP2.dFP = l2 + ThreadLocalRandom.current().nextLong(65L, 155L);
                        player.setSneaking(false);
                    }
                }
                return true;
            }
        }
        if (d3 > 3.05) {
            boolean bl15 = bl4 = this.a(player, player2, vP2) && nM2.vJ() && this.cc(player);
            if (!bl4 && vP2.dGF == vL.SHIELD_FEINT && nM2.vz() >= 2 && d3 <= 4.35 && l2 >= vP2.dGJ) {
                vP2.dGI = l2 + ThreadLocalRandom.current().nextLong(180L, 351L) + vP2.dEa.h1(l2);
                vP2.dGJ = l2 + ThreadLocalRandom.current().nextLong(1200L, 2201L);
            }
            boolean bl16 = bl3 = !bl4 && l2 < vP2.dGI;
            if (!bl6 && !bl4 && this.a(vP2, player2, nM2, d3, l2)) {
                this.a(vP2, vE.NEUTRAL, l2, 300L);
                this.a(ud2, player, player2, nM2, vP2, vH.BAIT, l2, 1.0);
            } else {
                this.a(vP2, vP2.dFx ? vE.PRESSURE : vE.ENTRY, l2, 260L);
                if (bl4 || !bl3 && !vP2.dFF && nM2.vJ()) {
                    this.cb(player);
                } else {
                    this.ca(player);
                }
                this.a(ud2, player, player2, nM2, vP2, vH.APPROACH, l2, 1.0);
            }
            return true;
        }
        if (!bl5) {
            this.a(ud2, player, player2, nM2, vP2, d3 < 1.75 ? vH.FLANK : vH.STRAFE, l2, 0.72);
            return true;
        }
        if (nM2.cdG && l2 < vP2.dGu && !bl7) {
            if (bl8 && nM2.vJ() && this.cc(player)) {
                this.at(player, nM2);
            } else if (bl6 && bl11) {
                this.at(player, nM2);
            } else {
                this.a(ud2, player, player2, nM2, vP2, vH.STRAFE, l2, 0.52);
                return true;
            }
        }
        if (bl2) {
            bl4 = l2 < vP2.dGd || this.g(vP2, l2) || l2 - vP2.dFZ <= 700L;
            boolean bl17 = bl3 = bl8 && nM2.vJ() && this.cc(player);
            if (bl3) {
                this.cb(player);
                bl11 = this.f(vP2, l2);
            } else {
                this.ca(player);
                bl11 = this.h(player, vP2, l2);
            }
            if (!bl11) {
                this.a(ud2, player, player2, nM2, vP2, d3 < 1.85 ? vH.RETREAT : vH.FLANK, l2, 0.94);
                return true;
            }
            if (bl4) {
                vP2.dFM = 0L;
                this.at(player, nM2);
                this.a(ud2, player, player2, nM2, vP2, d3 < 1.9 ? vH.RETREAT : vH.FLANK, l2, 1.0);
                this.a(player, player2, nM2, vP2, l2, bl3, false);
                return true;
            }
            if (vP2.dFM == 0L) {
                this.at(player, nM2);
                if (this.e(player, player2, nM2, vP2, l2)) {
                    vP2.dFM = l2 + ThreadLocalRandom.current().nextLong(55L, 106L);
                } else {
                    long l3;
                    long l4 = l3 = nM2.cee ? l2 - nM2.cef : Long.MAX_VALUE;
                    if (!vl.e0(l3)) {
                        this.a(player, player2, nM2, vP2, l2, false, false);
                    }
                }
                return true;
            }
            if (l2 < vP2.dFM) {
                this.e(player, player2, nM2, vP2, l2);
                return true;
            }
            if (!this.b(player, player2, vP2)) {
                long l5;
                vP2.dFM = 0L;
                long l6 = l5 = nM2.cee ? l2 - nM2.cef : Long.MAX_VALUE;
                if (!vl.e0(l5)) {
                    this.a(player, player2, nM2, vP2, l2, false, false);
                }
                return true;
            }
            this.a(player, player2, nM2, vP2, l2, false, true);
            vP2.dFM = 0L;
            return true;
        }
        if (!vP2.dFF && nM2.vJ() && this.cc(player)) {
            this.cb(player);
            boolean bl18 = bl11 = bl8 ? this.f(vP2, l2) : this.h(player, vP2, l2);
            if (bl8) {
                if (bl11) {
                    if (nM2.vK() && d3 >= 2.35 && (bl9 || nM2.vz() >= 2) && ThreadLocalRandom.current().nextDouble() < Math.max(0.72, this.bg(nM2))) {
                        this.j(player, nM2, vP2, l2);
                        return true;
                    }
                    if (nM2.vK()) {
                        player.setSneaking(true);
                    }
                    if (bl4 = this.a(player, player2, nM2, vP2, l2, true, false)) {
                        vP2.dFF = true;
                        if (vP2.dGk == 0L && l2 >= vP2.dGm) {
                            vP2.dFP = l2 + ThreadLocalRandom.current().nextLong(65L, 155L);
                            player.setSneaking(false);
                        }
                    }
                }
                return true;
            }
            if (bl11 && !bl6 && this.a(player, player2, l2, vP2)) {
                this.a(player, nM2, vP2, l2, true, false, false);
                return true;
            }
            if (bl11 && (bl7 || d3 < 2.15)) {
                if (this.a(player, player2, nM2, vP2, l2, true, false)) {
                    vP2.dFF = true;
                    vP2.dFP = l2 + ThreadLocalRandom.current().nextLong(60L, 135L);
                }
                return true;
            }
        }
        if (bl8 && nM2.vJ() && this.cc(player)) {
            this.cb(player);
            bl11 = this.f(vP2, l2);
            if (bl11) {
                if (nM2.vK() && d3 >= 2.35 && (bl9 || nM2.vz() >= 2) && ThreadLocalRandom.current().nextDouble() < Math.max(0.66, this.bg(nM2) * 0.9)) {
                    this.j(player, nM2, vP2, l2);
                    return true;
                }
                if (nM2.vK()) {
                    player.setSneaking(true);
                }
                if (this.a(player, player2, nM2, vP2, l2, true, false) && vP2.dGk == 0L && l2 >= vP2.dGm) {
                    vP2.dFP = l2 + ThreadLocalRandom.current().nextLong(70L, 165L);
                    player.setSneaking(false);
                }
            }
            return true;
        }
        this.ca(player);
        bl11 = this.h(player, vP2, l2);
        if (bl11 && bl7) {
            if (this.a(player, player2, nM2, vP2, l2, false, false)) {
                vP2.dGs = 0L;
            }
            return true;
        }
        if (bl11 && !bl6 && this.c(player, player2, nM2, vP2, l2)) {
            this.a(player, nM2, vP2, l2, false, false, false);
            return true;
        }
        if (bl11 && d3 <= 3.05) {
            this.a(player, player2, nM2, vP2, l2, false, false);
            return true;
        }
        this.a(ud2, player, player2, nM2, vP2, d3 < 1.8 ? vH.FLANK : vH.STRAFE, l2, 0.82);
        return true;
    }

    private void a(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2, double d2, double d3) {
        boolean bl2;
        boolean bl3;
        boolean bl4;
        if (l2 - vP2.dFK > 700L || d2 > 3.5 || this.a(player, player2, vP2, 0) == null) {
            this.g(player, vP2, l2);
            return;
        }
        boolean bl5 = l2 - vP2.dFK >= 275L && qh.am((Entity)player);
        boolean bl6 = bl4 = vl.bg(d2) || l2 - vP2.cAn <= 325L || l2 < vP2.dGg || this.c(vP2, player, player2, l2);
        if (bl5 || bl4) {
            boolean bl7 = vP2.dFH;
            boolean bl8 = bl7 && this.a(player, player2, vP2);
            this.g(player, vP2, l2);
            if (d2 <= 3.05 && d3 <= this.d(nM2, d2) + 1.0 && (bl8 ? this.f(vP2, l2) : this.h(player, vP2, l2))) {
                if (bl7) {
                    this.cb(player);
                } else {
                    this.ca(player);
                }
                this.a(player, player2, nM2, vP2, l2, bl7, false);
            }
            return;
        }
        this.a(ud2, player, player2, nM2, vP2, vP2.dFI ? vH.RETREAT : (d2 < 1.9 ? vH.RETREAT : (d2 < 2.4 ? vH.FLANK : vH.APPROACH)), l2, 0.48);
        boolean bl9 = bl3 = !qh.am((Entity)player);
        boolean bl10 = vP2.dFJ ? bl3 && player.getVelocity().getY() <= 0.11 : (bl2 = bl3 && player.getVelocity().getY() < -0.035 && player.getFallDistance() > 0.0f);
        if (!bl2 || !this.h(player, vP2, l2) || d3 > this.d(nM2, d2) + 1.0) {
            return;
        }
        if (vP2.dFH) {
            this.cb(player);
        } else {
            this.ca(player);
        }
        if (!this.a(player, player2, nM2, vP2, l2, vP2.dFH, vP2.dFI)) {
            return;
        }
        if (vP2.dFH) {
            vP2.dFF = true;
            vP2.dFP = l2 + ThreadLocalRandom.current().nextLong(55L, 135L);
        }
        vP2.dFG = false;
        vP2.dFH = false;
        vP2.dFI = false;
        vP2.dFJ = false;
    }

    private void a(Player player, nM nM2, vP vP2, long l2, boolean bl2, boolean bl3, boolean bl4) {
        this.at(player, nM2);
        if (bl4) {
            vP2.dFn = l2;
            player.setSprinting(true);
        } else {
            player.setSprinting(false);
            vP2.dFn = Math.max(vP2.dFn, l2 + 1100L);
        }
        vP2.dFG = true;
        vP2.dFH = bl2;
        vP2.dFI = bl3;
        vP2.dFJ = bl4;
        vP2.dFK = l2;
        Vector vector = player.getVelocity();
        vector.setY(0.42);
        player.setVelocity(vector);
        vP2.dFm = l2;
    }

    private void g(Player player, vP vP2, long l2) {
        boolean bl2 = vP2.dFG;
        vP2.dFG = false;
        vP2.dFH = false;
        vP2.dFI = false;
        vP2.dFJ = false;
        vP2.dFK = 0L;
        if (bl2) {
            vP2.dFn = Math.min(vP2.dFn, l2);
            player.setSneaking(false);
        }
    }

    private void j(Player player, nM nM2, vP vP2, long l2) {
        this.at(player, nM2);
        player.setSprinting(false);
        player.setSneaking(true);
        vP2.dFN = l2 + ThreadLocalRandom.current().nextLong(65L, 126L);
        vP2.dFO = vP2.dFN + ThreadLocalRandom.current().nextLong(260L, 421L);
    }

    private void e(vP vP2, long l2) {
        if (vP2 == null || l2 <= 0L) {
            return;
        }
        boolean bl2 = vP2.dGk <= 0L;
        long l3 = vl.e1(l2);
        if (vP2.dGk <= 0L || l3 < vP2.dGk) {
            vP2.dGk = l3;
        }
        if (bl2) {
            vP2.dGn = 0;
        }
        vP2.dGl = Math.max(vP2.dGl, l2 + 1250L);
        vP2.dGm = Math.max(vP2.dGm, l3 + 110L);
        vP2.dFP = 0L;
        vP2.dGj = Math.max(vP2.dGj, l2 + ThreadLocalRandom.current().nextLong(700L, 1001L));
    }

    private void f(Player player, vP vP2) {
        vP2.dFN = 0L;
        vP2.dFO = 0L;
        player.setSneaking(false);
    }

    private boolean a(Player player, Player player2, vP vP2, long l2) {
        return vP2 != null && vP2.dGk > 0L && l2 >= vP2.dGk && l2 <= vP2.dGl && this.ap(player, player2) && vP2.dEk != null && vP2.dEk.Rg() && this.be(player, player2) <= 3.05 && this.a(player, player2, vP2, 0) != null && this.c(player, player2, vP2) && !this.e(player, player2, vP2) && !this.d(player, player2, vP2) && vl.f(l2, vP2.dGo, this.k0(player2));
    }

    private boolean m(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        double d2;
        if (vP2.dGk <= 0L) {
            return false;
        }
        if (!(nM2.vJ() && nM2.vK() && l2 <= vP2.dGl && this.ap(player, player2))) {
            this.a(player, vP2, false, l2);
            return false;
        }
        this.at(player, nM2);
        this.cb(player);
        player.setSneaking(l2 <= vP2.dGm);
        Location location = this.a(player, player2, vP2, 0);
        double d3 = this.b(vP2, player, player2);
        double d4 = d2 = location == null ? 180.0 : vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
        if (vP2.dFd == vH.BAIT) {
            vP2.dFe = l2;
        }
        this.a(ud2, player, player2, nM2, vP2, d3 < 1.85 ? vH.FLANK : vH.APPROACH, l2, l2 <= vP2.dGm ? 0.52 : 0.92);
        if (l2 < vP2.dGk) {
            return true;
        }
        boolean bl2 = vl.f(l2, vP2.dGo, this.k0(player2));
        if (!bl2) {
            this.a(player, vP2, false, l2);
            return false;
        }
        int n2 = Math.max(1, player2.getMaximumNoDamageTicks() / 2);
        if (vP2.dGn > 0 && player2.getNoDamageTicks() > n2 && l2 + 50L <= vP2.dGl) {
            vP2.dGk = l2 + 50L;
            return true;
        }
        if (this.be(player, player2) > 3.05 || vP2.dEk == null || !vP2.dEk.Rg() || d2 > this.d(nM2, d3) + 1.0 || !this.c(player, player2, vP2) || this.e(player, player2, vP2) || this.d(player, player2, vP2)) {
            if (l2 < vP2.dGl) {
                return true;
            }
            this.a(player, vP2, false, l2);
            return false;
        }
        this.b(player, player2, vP2, l2);
        return true;
    }

    private boolean b(Player player, Player player2, vP vP2, long l2) {
        long l3 = vP2.dFW;
        player.swingMainHand();
        this.dDa.BF().Db().l(player, player2);
        ++vP2.dGn;
        boolean bl2 = vP2.dFW > l3;
        vP2.dGh = false;
        vP2.dGi = 0L;
        vP2.dFQ = l2;
        vP2.dFz = l2;
        ++vP2.dGq;
        vP2.dFL = Math.max(vP2.dFL, this.d(player, l2));
        vP2.dGj = Math.max(vP2.dGj, l2 + ThreadLocalRandom.current().nextLong(650L, 951L));
        if (bl2 || vP2.dGn >= 2 || l2 >= vP2.dGl) {
            this.a(player, vP2, bl2, l2);
            return bl2;
        }
        int n2 = Math.max(1, player2.getMaximumNoDamageTicks() / 2);
        int n3 = Math.max(1, player2.getNoDamageTicks() - n2 + 1);
        long l4 = Math.max(50L, Math.min(650L, (long)n3 * 50L));
        vP2.dGk = l2 + l4;
        return false;
    }

    private void a(Player player, vP vP2, boolean bl2, long l2) {
        boolean bl3 = vP2.dGk > 0L;
        vP2.dGk = 0L;
        vP2.dGl = 0L;
        vP2.dGm = 0L;
        vP2.dGn = 0;
        if (bl3) {
            player.setSneaking(false);
            vP2.dFP = Math.max(vP2.dFP, l2 + ThreadLocalRandom.current().nextLong(bl2 ? 45L : 65L, bl2 ? 106L : 141L));
        }
    }

    private boolean n(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        boolean bl2;
        Location location = vP2.dFR;
        if (location == null) {
            return false;
        }
        if (!this.ap(player, player2) || location.getWorld() == null || !location.getWorld().equals((Object)player.getWorld())) {
            this.e(vP2);
            return false;
        }
        double d2 = this.b(vP2, player, player2);
        double d3 = vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
        this.a(ud2, player, player2, nM2, vP2, d2 < 1.75 ? vH.RETREAT : vH.FLANK, l2, 0.42);
        boolean bl3 = bl2 = l2 >= vP2.dFT;
        if (l2 < vP2.dFS || !bl2 && d3 > this.d(nM2, d2) + 2.2) {
            return true;
        }
        if (this.c(player, player2, vP2) || this.bf(player, player2)) {
            if (vP2.dFU == 0) {
                this.a(player, player2, vP2, l2, true);
                return true;
            }
            vP2.dFL = l2 + ThreadLocalRandom.current().nextLong(80L, 141L);
            this.e(vP2);
            return true;
        }
        player.swingMainHand();
        player.resetCooldown();
        vP2.dFQ = l2;
        vP2.dFz = l2;
        ++vP2.dGq;
        vP2.dFL = l2 + ThreadLocalRandom.current().nextLong(65L, 121L);
        this.e(vP2);
        return true;
    }

    private void a(Player player, Player player2, vP vP2, long l2, boolean bl2) {
        BoundingBox boundingBox = this.i(player2, vP2);
        double d2 = (boundingBox.getMinX() + boundingBox.getMaxX()) * 0.5;
        double d3 = (boundingBox.getMinZ() + boundingBox.getMaxZ()) * 0.5;
        Vector vector = new Vector(d2 - player.getEyeLocation().getX(), 0.0, d3 - player.getEyeLocation().getZ());
        if (vector.lengthSquared() < 1.0E-6) {
            vector = player.getEyeLocation().getDirection().setY(0.0);
        }
        if (vector.lengthSquared() < 1.0E-6) {
            vector = new Vector(0.0, 0.0, 1.0);
        }
        vector.normalize();
        Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX());
        if (ThreadLocalRandom.current().nextBoolean()) {
            vector2.multiply(-1.0);
        }
        double d4 = 0.5 * Math.hypot(boundingBox.getMaxX() - boundingBox.getMinX(), boundingBox.getMaxZ() - boundingBox.getMinZ());
        double d5 = d4 + ThreadLocalRandom.current().nextDouble(0.1, 0.23) + (bl2 ? 0.2 : 0.0);
        double d6 = ThreadLocalRandom.current().nextDouble(0.62, 1.58);
        vP2.dFR = new Location(player2.getWorld(), d2 + vector2.getX() * d5, Math.min(boundingBox.getMaxY() - 0.08, boundingBox.getMinY() + d6), d3 + vector2.getZ() * d5);
        vP2.dFS = l2 + ThreadLocalRandom.current().nextLong(bl2 ? 45L : 55L, bl2 ? 91L : 116L);
        vP2.dFT = l2 + ThreadLocalRandom.current().nextLong(bl2 ? 140L : 180L, bl2 ? 211L : 281L);
        vP2.dFU = bl2 ? 1 : 0;
        vP2.dFn = Math.min(vP2.dFn, l2 + 140L);
    }

    private void e(vP vP2) {
        vP2.dFR = null;
        vP2.dFS = 0L;
        vP2.dFT = 0L;
        vP2.dFU = 0;
    }

    private boolean a(Player player, Player player2, nM nM2, vP vP2, long l2, boolean bl2, boolean bl3) {
        int n2;
        long l3;
        boolean bl4;
        double d2 = this.be(player, player2);
        if (!this.ap(player, player2) || d2 > 3.05 || vP2.dEk == null || !vP2.dEk.Rg() || !this.c(player, player2, vP2) || this.e(player, player2, vP2) || this.d(player, player2, vP2)) {
            return false;
        }
        this.at(player, nM2);
        if (bl3) {
            player.setSprinting(this.b(player, player2, vP2));
        }
        boolean bl5 = bl4 = bl2 && this.a(player, player2, vP2);
        if (!bl4 && (l3 = vl.ao(player2.getNoDamageTicks(), player2.getMaximumNoDamageTicks())) > 0L) {
            vP2.dFL = Math.max(vP2.dFL, l2 + l3);
            return false;
        }
        if (!vl.an(nM2.vO(), ThreadLocalRandom.current().nextInt(100))) {
            this.a(player, player2, vP2, l2, false);
            return true;
        }
        if (bl4 && nM2.vK()) {
            player.setSprinting(false);
            player.setSneaking(true);
        }
        int n3 = bl4 ? this.k0(player2) : -1;
        long l4 = vP2.dFX;
        player.swingMainHand();
        this.dDa.BF().Db().l(player, player2);
        vP2.dGh = false;
        vP2.dGi = 0L;
        boolean bl6 = false;
        if (bl4) {
            boolean bl7 = vP2.dFX > l4;
            bl6 = vl.a(bl7, n3, n2 = this.k0(player2));
            if (bl6) {
                vP2.dFY = l2;
                if (n2 > 0) {
                    vP2.dGo = Math.max(vP2.dGo, l2 + (long)n2 * 50L);
                }
                if (nM2.vK()) {
                    this.e(vP2, l2);
                }
            } else if (nM2.vK()) {
                vP2.dGk = l2 + 50L;
                vP2.dGl = l2 + 450L;
                vP2.dGm = l2 + 170L;
            }
        }
        vP2.dFQ = l2;
        vP2.dFz = l2;
        vP2.dFL = bl4 ? l2 + ThreadLocalRandom.current().nextLong(32L, 112L) : this.d(player, l2);
        ++vP2.dGq;
        int n4 = n2 = vP2.dEk != null && vP2.dEk.Rg() && this.b(vP2, player, player2) <= 3.65 && (this.a(vP2, player.getLocation()) || l2 - vP2.dFZ <= 760L) ? 1 : 0;
        if (!bl4 && vP2.dGk == 0L && n2 != 0 && this.a(nM2, player, l2)) {
            vP2.dGt = l2 + ThreadLocalRandom.current().nextLong(90L, 171L);
            vP2.dGu = vP2.dGt + ThreadLocalRandom.current().nextLong(450L, 651L);
        } else {
            vP2.dGt = 0L;
            vP2.dGu = 0L;
        }
        vP2.dFn = l2 + ThreadLocalRandom.current().nextLong(55L, 125L);
        player.setSprinting(false);
        if (bl2 && (!bl4 || bl6) && vP2.dGk == 0L) {
            vP2.dFP = l2 + ThreadLocalRandom.current().nextLong(65L, 165L);
        }
        return !bl4 || bl6;
    }

    private boolean h(Player player, vP vP2, long l2) {
        if (l2 < vP2.dFL) {
            return false;
        }
        try {
            return player.getCooledAttackStrength(0.0f) >= 0.91f;
        }
        catch (Throwable throwable) {
            return player.getAttackCooldown() >= 0.91f;
        }
    }

    private long d(Player player, long l2) {
        double d2;
        try {
            d2 = player.getCooldownPeriod();
        }
        catch (Throwable throwable) {
            d2 = 12.5;
        }
        long l3 = vl.i(d2, 0.91);
        return l2 > Long.MAX_VALUE - l3 ? Long.MAX_VALUE : l2 + l3;
    }

    private boolean f(vP vP2, long l2) {
        return vP2 != null && l2 >= vP2.dFL;
    }

    private boolean a(Player player, Player player2, long l2, vP vP2) {
        if (!qh.am((Entity)player) || l2 - vP2.dFm < 330L) {
            return false;
        }
        if (qi.g1(player) || player.isInsideVehicle() || player.getFallDistance() > 0.0f) {
            return false;
        }
        Location location = player.getLocation().add(0.0, 2.0, 0.0);
        double d2 = this.b(vP2, player, player2);
        return !location.getBlock().getType().isSolid() && vl.bf(d2);
    }

    private boolean c(Player player, Player player2, nM nM2, vP vP2, long l2) {
        double d2;
        if (!this.a(player, player2, l2, vP2)) {
            return false;
        }
        if (vP2.dEk != null && !vP2.dEk.Ga()) {
            return false;
        }
        switch (nM2.vz()) {
            case 0: {
                double d3 = 0.34;
                break;
            }
            case 1: {
                double d3 = 0.5;
                break;
            }
            case 2: {
                double d3 = 0.66;
                break;
            }
            default: {
                double d3 = d2 = 0.78;
            }
        }
        if (l2 - vP2.cAn < 300L) {
            d2 -= 0.18;
        }
        return vP2.dDZ.nextDouble() < vP2.dDY.ba(d2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean a(vP vP2, Player player, nM nM2, double d2, long l2) {
        double d3;
        boolean bl2;
        if (l2 < vP2.dFC) {
            return false;
        }
        if (vP2.dFx) return false;
        if (d2 < 3.8) return false;
        if (d2 > 7.2) return false;
        if (vP2.dEk == null) {
            return false;
        }
        if (l2 < vP2.dGg) return false;
        if (l2 < vP2.dGj) return false;
        if (this.g(vP2, l2)) {
            return false;
        }
        boolean bl3 = bl2 = vP2.dEk.Rf() && !vP2.dEk.Ga();
        if (bl2) {
            if (vP2.dGF == vL.CHASE_PUNISH && d2 > 4.25) {
                if (!(vP2.dDZ.nextDouble() < 0.72)) return false;
                return true;
            }
            if (nM2.vA() >= 2) {
                return false;
            }
            if (!(d2 > 4.45)) return false;
            double d4 = vP2.dDZ.nextDouble();
            double d5 = nM2.vA() == 0 ? 0.48 : 0.24;
            if (!(d4 < d5)) return false;
            return true;
        }
        if (l2 < vP2.dFe && vP2.dFd == vH.BAIT) {
            return true;
        }
        if (l2 < vP2.dFg) {
            return false;
        }
        vP2.dFg = l2 + vP2.dDY.c1(300L + Math.round(vP2.dDZ.nextDouble() * 350.0));
        switch (nM2.vA()) {
            case 0: {
                double d6 = 0.58;
                break;
            }
            case 1: {
                double d6 = 0.36;
                break;
            }
            case 2: {
                double d6 = 0.17;
                break;
            }
            default: {
                double d6 = d3 = 0.08;
            }
        }
        if (vP2.dGF == vL.CHASE_PUNISH) {
            d3 = Math.min(0.78, d3 + 0.18 + vP2.dDx * 0.22);
        } else if (vP2.dGF == vL.DIRECT_PRESSURE) {
            d3 *= 0.25;
        }
        if (!(vP2.dDZ.nextDouble() < vP2.dDY.bb(d3))) return false;
        return true;
    }

    private double d(nM nM2, double d2) {
        double d3 = switch (nM2.vz()) {
            case 0 -> 15.0;
            case 1 -> 11.0;
            case 2 -> 8.0;
            default -> 6.0;
        };
        return d3 + Math.max(0.0, 2.2 - d2) * 2.0;
    }

    private double bg(nM nM2) {
        return switch (nM2.vz()) {
            case 0 -> 0.12;
            case 1 -> 0.28;
            case 2 -> 0.46;
            default -> 0.62;
        };
    }

    private boolean c(vP vP2, Player player, Player player2, long l2) {
        if (vP2 == null || player == null || player2 == null || vP2.dEk == null || !vP2.dEk.Rg()) {
            return false;
        }
        double d2 = this.b(vP2, player, player2);
        if (d2 > 4.25) {
            return false;
        }
        boolean bl2 = l2 - vP2.dFZ <= 700L;
        boolean bl3 = this.a(vP2, player.getLocation()) && (vP2.dEk.Rf() || vP2.dEq.clone().setY(0.0).lengthSquared() >= 0.01);
        return bl2 || this.g(vP2, l2) || bl3 && d2 <= 3.85;
    }

    private boolean g(vP vP2, long l2) {
        if (vP2.dGh && l2 > vP2.dGi) {
            vP2.dGh = false;
            vP2.dGi = 0L;
        }
        return vP2.dGh;
    }

    private boolean o(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        boolean bl2;
        if (l2 >= vP2.dGd || vP2.dIk != vC.NONE || vP2.dEk == null || !vP2.dEk.Rg()) {
            return false;
        }
        Block block = this.f(vP2, player2);
        if (block != null && this.f(player, player2, vP2)) {
            return false;
        }
        double d2 = this.b(vP2, player, player2);
        if (vP2.dGQ == vR.NONE && nM2.vH() && nM2.vL() > 0 && l2 >= vP2.cAC && l2 - vP2.dHc >= Math.min(500L, this.bk(nM2)) && d2 >= 1.75 && d2 <= 3.9 && this.w(player, Material.COBWEB)) {
            double d3;
            double d4 = (double)nM2.vL() / 100.0;
            if (d4 >= 1.0) {
                v0 = 1.0;
            } else {
                v0 = d3 = d4 * (switch (nM2.vz()) {
                    case 0 -> 0.58;
                    case 1 -> 0.7;
                    case 2 -> 0.82;
                    default -> 0.92;
                });
            }
            if (ThreadLocalRandom.current().nextDouble() < d3) {
                Block block2 = this.a(player, vP2, player2, Material.COBWEB);
                if (block2 != null) {
                    this.a(vP2, vR.S_HOLD_WEB, block2, nM2, l2, true);
                    return this.z(ud2, player, player2, nM2, vP2, l2);
                }
            } else {
                vP2.cAC = l2 + ThreadLocalRandom.current().nextLong(300L, 501L);
            }
        }
        long l3 = vP2.dFZ + Math.round(Math.max(390.0, Math.min(850.0, vP2.dGb)));
        long l4 = l3 - l2;
        boolean bl3 = this.h(player, vP2, l2);
        boolean bl4 = !bl3 && this.a(nM2, player, l2) && l4 >= 250L && l4 <= 390L;
        boolean bl5 = bl2 = !bl3 && nM2.cdG && l2 < vP2.dGu;
        if (bl4 || bl2) {
            this.am(player, nM2, l2);
            if (bl4) {
                vP2.dGu = l3 + 90L;
            }
            this.a(ud2, player, player2, nM2, vP2, vH.FLANK, l2, 0.72);
            return true;
        }
        vP2.dGt = 0L;
        this.at(player, nM2);
        if (vP2.dGe > 0L && l2 >= vP2.dGe && l2 <= vP2.dGe + 140L && l2 >= vP2.dGf - 700L && qh.am((Entity)player) && d2 <= 3.85 && this.bY(player) == null) {
            Location location = this.a(player, player2, vP2, 0);
            double d5 = location == null ? 180.0 : vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
            this.a(ud2, player, player2, nM2, vP2, vH.FLANK, l2, 0.72);
            boolean bl6 = d2 <= 3.05;
            boolean bl7 = false;
            if (bl6 && bl3 && d5 <= this.d(nM2, d2)) {
                this.ca(player);
                bl7 = this.a(player, player2, nM2, vP2, l2, false, false) && vP2.dFR == null;
            }
            vP2.dFM = 0L;
            if (!vl.j(bl6, bl7)) {
                vP2.dGe = 0L;
                return true;
            }
            Vector vector = player.getVelocity();
            vector.setY(0.42);
            player.setVelocity(vector);
            player.setJumping(true);
            vP2.dFm = l2;
            vP2.dGe = 0L;
            return true;
        }
        if (d2 <= 3.23) {
            this.b(ud2, player, player2, nM2, vP2, l2, true);
        } else {
            this.a(vP2, vE.PRESSURE, l2, 280L);
            this.a(ud2, player, player2, nM2, vP2, d2 <= 4.0 ? vH.FLANK : vH.APPROACH, l2, 1.0);
        }
        return true;
    }

    private boolean c(Player player, Player player2, vP vP2, long l2) {
        if (vP2.dGQ == vR.NONE || !this.c(vP2, player, player2, l2) || this.b(vP2, player, player2) > 3.23) {
            return false;
        }
        if (this.h(vP2, l2)) {
            return false;
        }
        if (this.f(vP2, player2) != null && this.f(player, player2, vP2)) {
            return false;
        }
        return switch (vP2.dGQ.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> false;
            case 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11 -> true;
        };
    }

    private boolean h(vP vP2, long l2) {
        if (vP2 == null || vP2.dGQ == vR.NONE) {
            return false;
        }
        boolean bl2 = switch (vP2.dGQ.ordinal()) {
            default -> throw new MatchException(null, null);
            case 1, 2, 3, 4, 5, 6, 7 -> true;
            case 0, 8, 9, 10, 11 -> false;
        };
        return vl.a(bl2, l2, vP2.dGV, vP2.dGT, 1100L);
    }

    private boolean d(Player player, Player player2, nM nM2, vP vP2, long l2) {
        return false;
    }

    private boolean p(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        boolean bl2;
        vO vO2;
        boolean bl3;
        boolean bl4;
        boolean bl5;
        if (!vP2.dHI) {
            return false;
        }
        Location location = this.a(vP2, player2, 0);
        if (!this.ap(player, player2) || l2 > vP2.dHO || this.b(vP2, player, player2) > 4.45 || vP2.dEk == null || this.bY(player) != null || player.getFireTicks() > 0 || this.ce(player)) {
            this.a(vP2, l2, true);
            this.ca(player);
            return false;
        }
        boolean bl6 = this.g(player2, vP2);
        Block block = this.g(vP2, player2);
        boolean bl7 = block != null && block.getY() <= vP2.dHM;
        boolean bl8 = bl5 = vP2.dHK != null && Math.abs(vP2.dHK.getY() - location.getY()) <= 1.05;
        if (!bl6 || !bl5) {
            if (vP2.dHW == 0L) {
                vP2.dHW = l2;
            }
            if (l2 - vP2.dHW < 250L) {
                this.c(ud2, player, nM2, vP2, l2);
                return true;
            }
            this.a(vP2, l2, false);
            vP2.dHT = 0L;
            vP2.dHU = l2 + 150L;
            if (bl7) {
                vP2.dHZ = vy.FULLBOX;
                vP2.dIb = l2 + 900L;
                this.k(vP2);
                this.a(vP2, vE.PRESSURE, l2, 260L);
                this.a(ud2, player, player2, nM2, vP2, this.b(vP2, player, player2) < 1.45 ? vH.RETREAT : vH.FLANK, l2, 0.78);
                return true;
            }
            this.ca(player);
            return false;
        }
        vP2.dHW = 0L;
        Block block2 = this.c(vP2, player2);
        boolean bl9 = bl4 = block2 != null && (vP2.dEk != null && vP2.dEk.Rg() || this.ai(player.getEyeLocation(), block2.getLocation().add(0.5, 0.5, 0.5)));
        if (bl4 && (vP2.dHJ || vP2.dHg != null && l2 - vP2.dHh <= 4200L)) {
            int n2;
            vP2.dHT = 0L;
            this.a(vP2, block2, l2);
            boolean bl10 = vP2.dHo != null && vP2.dHp != null && vP2.dHo.getType() == vP2.dHp && this.dDb.a(ud2.mY(), vP2.dHo);
            int n3 = n2 = bl10 ? 1 : 0;
            if (nM2.vG() && this.x(player, Material.BUCKET) > n2) {
                this.a(vP2, l2, false);
                this.a(vP2, vR.DRAIN_WATER, block2, nM2, l2, true);
                return false;
            }
            Block block3 = this.d(vP2, player2);
            if (block3 != null && nM2.vH() && this.w(player, Material.COBWEB)) {
                this.a(vP2, l2, false);
                this.a(vP2, vR.WEB_DRAIN, block3, nM2, l2, true);
                return false;
            }
            this.a(vP2, l2, false);
            vP2.dGj = Math.max(vP2.dGj, l2 + 550L);
            this.ca(player);
            return false;
        }
        boolean bl11 = bl3 = this.b(vP2, player, player2) <= 3.05 && !this.f(player, player2, vP2);
        if (!vP2.dHQ && bl3) {
            this.ca(player);
        }
        if (!vP2.dHQ && bl3 && this.h(player, vP2, l2) && (vO2 = this.a(player, player2, vP2, 0)) != null) {
            double d2 = vP2.dDW.a(player, (Location)vO2, nM2.vz(), l2, vo.MELEE);
            this.c(ud2, player, nM2, vP2, l2);
            if (d2 <= this.d(nM2, this.b(vP2, player, player2)) + 1.0) {
                if (this.a(player, player2, nM2, vP2, l2, false, false)) {
                    vP2.dHP = Math.max(vP2.dHP, l2 + ThreadLocalRandom.current().nextLong(65L, 126L));
                }
                return true;
            }
            if (d2 <= this.d(nM2, this.b(vP2, player, player2)) + 4.0) {
                return true;
            }
        }
        while (!vP2.dHG.isEmpty() && this.a(vP2.dHG.peekFirst())) {
            vO2 = vP2.dHG.peekFirst();
            if (vO2.Rm() == vN.WEB && vO2.JI().getY() == vP2.dHM) {
                vP2.dHJ = true;
            }
            if (vO2.Rm() == vN.BLOCK && vO2.JI().getY() == vP2.dHM && !this.a(vP2, vO2.JI())) {
                vP2.dHX = true;
            }
            this.a(vP2, true);
            vP2.dId = 0;
        }
        if (vP2.dHG.isEmpty()) {
            if (l2 < vP2.dHP) {
                this.c(ud2, player, nM2, vP2, l2);
                return true;
            }
            if (vP2.dIf <= 0 || !this.h(player2, vP2)) {
                this.a(vP2, l2, true);
                this.ca(player);
            } else {
                this.k(player, nM2, vP2, l2);
            }
            return true;
        }
        vO2 = vP2.dHG.peekFirst();
        if (vP2.dHQ && (vP2.dHR == null || !vP2.dHR.equals(vO2))) {
            this.f(vP2);
        }
        if (vO2.Rm() == vN.WEB && !nM2.vH() || vO2.Rm() == vN.LAVA && !nM2.vF()) {
            this.a(vP2, l2, true);
            this.ca(player);
            return false;
        }
        if (vO2.Rm() == vN.LAVA && this.a(ud2.mY(), vP2)) {
            this.a(vP2, false);
            vP2.dHP = l2 + 55L;
            this.ca(player);
            this.c(ud2, player, nM2, vP2, l2);
            return true;
        }
        if (vO2.Rm() == vN.LAVA && !this.dDb.av(vO2.JI())) {
            this.a(vP2, vR.WEB_LAVA, vO2.JI(), l2);
            this.a(vP2, false);
            vP2.dId = 0;
            vP2.dHP = l2 + 55L;
            this.ca(player);
            this.c(ud2, player, nM2, vP2, l2);
            return true;
        }
        if (vO2.Rm() == vN.WEB && this.b(vP2, vO2.JI())) {
            vP2.dHO = Math.max(vP2.dHO, l2 + 1500L);
            vP2.dIc = l2 + 250L;
            this.c(ud2, player, nM2, vP2, l2);
            return true;
        }
        if (l2 < vP2.dHP) {
            this.c(ud2, player, nM2, vP2, l2);
            return true;
        }
        if (!this.a(player, vO2)) {
            this.a(vP2, l2, true);
            this.ca(player);
            return false;
        }
        vX vX2 = this.a(ud2.mY(), player, vO2);
        if (vX2 == null) {
            if (vO2.Rm() == vN.LAVA) {
                this.a(vP2, vR.WEB_LAVA, vO2.JI(), l2);
            }
            this.a(vP2, l2, true);
            this.ca(player);
            return false;
        }
        if (!vP2.dHQ) {
            vP2.dHQ = true;
            vP2.dHR = vO2;
            vP2.dHS = Math.min(vP2.dHO, vr.ai(l2, this.bi(nM2)));
        }
        Location location2 = vX2.Ge();
        boolean bl12 = this.dDb.a(player, vX2);
        vs vs2 = vr.a(true, false, true, true, bl12, l2, vP2.dHS);
        if (vs2 == vs.AIM) {
            double d3 = vP2.dDW.a(player, location2, nM2.vz(), l2, vo.UTILITY);
            if (d3 <= this.bq(nM2) + 1.5) {
                vP2.dDW.d(player, location2, this.bq(nM2) + 1.5);
            }
            bl12 = this.dDb.a(player, vX2);
            vs2 = vr.a(true, false, true, true, bl12, l2, vP2.dHS);
        }
        if (vs2 == vs.AIM) {
            this.a(ud2, player, nM2, vP2, vO2.JI(), l2);
            return true;
        }
        if (vs2 != vs.EXECUTE) {
            this.a(vP2, l2, true);
            this.ca(player);
            return false;
        }
        this.at(player, nM2);
        switch (vO2.Rm().ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 0: {
                boolean bl13 = this.dDb.a(ud2.mY(), player, vO2.JI(), Material.OAK_PLANKS, Material.OAK_PLANKS, this.a(vP2, vO2.JI()) ? 60L : 360L);
                break;
            }
            case 1: {
                boolean bl13 = this.dDb.a(ud2.mY(), player, vO2.JI(), Material.COBWEB, Material.COBWEB, 440L);
                break;
            }
            case 2: {
                boolean bl13 = bl2 = this.dDb.a(ud2.mY(), player, vO2.JI(), Material.LAVA_BUCKET, 220L);
            }
        }
        if (!bl2) {
            if (vO2.Rm() == vN.LAVA) {
                this.a(vP2, vR.WEB_LAVA, vO2.JI(), l2);
            }
            this.a(vP2, l2, true);
            this.ca(player);
            return false;
        }
        player.swingMainHand();
        this.a(vP2, true);
        vP2.dId = 0;
        vP2.dIe = 0;
        ++vP2.dIf;
        vP2.dGq = 0;
        vP2.dGp = 0;
        if (vO2.Rm() == vN.WEB) {
            if (vO2.JI().getY() == vP2.dHM) {
                vP2.dHJ = true;
            }
            vP2.dHc = l2;
            vP2.dHg = vO2.JI();
            vP2.dHh = l2;
            this.b(vO2.JI().getLocation(), Sound.BLOCK_COBWEB_PLACE, 0.76f, 1.0f);
        } else if (vO2.Rm() == vN.BLOCK && vO2.JI().getY() == vP2.dHM && !this.a(vP2, vO2.JI())) {
            vP2.dHX = true;
        } else if (vO2.Rm() == vN.LAVA) {
            vP2.dHd = l2;
            this.a(vP2, vO2.JI(), Material.LAVA, Material.LAVA_BUCKET, vA.TRAP, l2, ThreadLocalRandom.current().nextLong(300L, 1001L));
            this.b(vO2.JI().getLocation(), Sound.ITEM_BUCKET_EMPTY_LAVA, 0.76f, 1.0f);
            if (vP2.dIj) {
                this.g(vP2);
            }
        }
        vP2.dHP = l2 + this.bh(nM2);
        vP2.dIc = vP2.dHP + 300L;
        vP2.cAC = Math.max(vP2.cAC, vP2.dHP);
        return true;
    }

    private void k(Player player, nM nM2, vP vP2, long l2) {
        if (vP2.dIj) {
            vP2.dIj = false;
        }
        vP2.dHI = false;
        vP2.dHG.clear();
        this.f(vP2);
        vP2.dHN = 0L;
        vP2.dHO = 0L;
        vP2.dHP = 0L;
        vP2.dIc = 0L;
        vP2.dId = 0;
        vP2.dIe = 0;
        vP2.dIf = 0;
        vP2.dHW = 0L;
        vP2.dHT = l2;
        vP2.dHU = 0L;
        vP2.dHV = l2 + (switch (nM2.vz()) {
            case 0 -> 1200L;
            case 1 -> 1500L;
            case 2 -> 1800L;
            default -> 2100L;
        });
        vP2.dHZ = vy.FULLBOX;
        vP2.dIb = vP2.dHV;
        vP2.cAC = Math.max(vP2.cAC, l2 + ThreadLocalRandom.current().nextLong(450L, 851L));
        this.ca(player);
    }

    private boolean q(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        this.a(vP2, l2, false);
        vP2.dHT = 0L;
        vP2.dHU = l2 + ThreadLocalRandom.current().nextLong(150L, 301L);
        vP2.dHZ = vy.FULLBOX;
        vP2.dIb = l2 + 950L;
        this.k(vP2);
        this.a(vP2, vE.PRESSURE, l2, 300L);
        double d2 = this.b(vP2, player, player2);
        this.a(ud2, player, player2, nM2, vP2, d2 < 1.45 ? vH.RETREAT : (d2 > 3.35 ? vH.APPROACH : vH.FLANK), l2, 0.82);
        return true;
    }

    private void a(vP vP2, long l2, boolean bl2) {
        if (vP2.dIj) {
            vP2.dIj = false;
        }
        vP2.dHI = false;
        vP2.dHG.clear();
        this.f(vP2);
        vP2.dHH.clear();
        vP2.dHJ = false;
        vP2.dHK = null;
        vP2.dHL = null;
        vP2.dHM = 0;
        vP2.dHN = 0L;
        vP2.dHO = 0L;
        vP2.dHP = 0L;
        vP2.dIc = 0L;
        vP2.dId = 0;
        vP2.dIe = 0;
        vP2.dIf = 0;
        vP2.dHW = 0L;
        vP2.dHX = false;
        vP2.dHY = false;
        vP2.dHV = 0L;
        vP2.dHZ = vy.NONE;
        vP2.dIb = 0L;
        if (bl2 && l2 > 0L) {
            vP2.dHU = Math.max(vP2.dHU, l2 + 350L);
            vP2.cAC = Math.max(vP2.cAC, l2 + ThreadLocalRandom.current().nextLong(550L, 951L));
        }
    }

    private boolean a(vO vO2) {
        return switch (vO2.Rm().ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> vO2.JI().getType().isSolid();
            case 1 -> {
                if (vO2.JI().getType() == Material.COBWEB) {
                    yield true;
                }
                yield false;
            }
            case 2 -> vO2.JI().getType() == Material.LAVA;
        };
    }

    private boolean a(vP vP2, Block block) {
        return vP2.dHL != null && block != null && block.getY() == vP2.dHM && block.getX() == vP2.dHL.Gp() && block.getZ() == vP2.dHL.Gr();
    }

    private boolean a(World world, vP vP2) {
        int[][] nArrayArray;
        if (world == null || vP2 == null || vP2.dHH.isEmpty()) {
            return false;
        }
        for (int[] nArray : nArrayArray = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
            for (Block block : this.a(world, vP2.dHH, vP2.dHM, nArray[0], nArray[1])) {
                if (this.a(vP2, block) || !block.getType().isSolid()) continue;
                return true;
            }
        }
        return false;
    }

    private boolean b(vP vP2, Block block) {
        return block != null && vP2.dHr == vA.TRAP && vP2.dHp == Material.LAVA && vP2.dHo != null && vP2.dHo.equals((Object)block) && block.getType() == Material.LAVA;
    }

    private vO a(vP vP2, boolean bl2) {
        vO vO2 = vP2.dHG.removeFirst();
        this.f(vP2);
        if (vO2.Rm() == vN.LAVA && vP2.dIj) {
            if (bl2) {
                this.g(vP2);
            } else {
                vP2.dIj = false;
            }
        }
        return vO2;
    }

    private boolean a(Player player, vO vO2) {
        Material material = switch (vO2.Rm().ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> Material.OAK_PLANKS;
            case 1 -> Material.COBWEB;
            case 2 -> Material.LAVA_BUCKET;
        };
        return this.v(player, material);
    }

    private vX a(int n2, Player player, vO vO2) {
        return switch (vO2.Rm().ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> this.dDb.b(n2, player, vO2.JI(), Material.OAK_PLANKS, Material.OAK_PLANKS);
            case 1 -> this.dDb.b(n2, player, vO2.JI(), Material.COBWEB, Material.COBWEB);
            case 2 -> this.dDb.d(n2, player, vO2.JI(), Material.LAVA_BUCKET);
        };
    }

    private void f(vP vP2) {
        vP2.dHQ = false;
        vP2.dHR = null;
        vP2.dHS = 0L;
    }

    private long bh(nM nM2) {
        long l2;
        long l3 = switch (nM2.vz()) {
            case 0 -> 165L;
            case 1 -> 130L;
            case 2 -> 95L;
            default -> 70L;
        };
        switch (nM2.vz()) {
            case 0: {
                long l4 = 281L;
                break;
            }
            case 1: {
                long l4 = 221L;
                break;
            }
            case 2: {
                long l4 = 176L;
                break;
            }
            default: {
                long l4 = l2 = 136L;
            }
        }
        if (nM2.vA() >= 3) {
            l3 = Math.max(55L, l3 - 15L);
            l2 = Math.max(l3 + 1L, l2 - 20L);
        }
        return ThreadLocalRandom.current().nextLong(l3, l2);
    }

    private Set<vB> d(BoundingBox boundingBox) {
        HashSet<vB> hashSet = new HashSet<vB>();
        double d2 = 1.0E-7;
        int n2 = (int)Math.floor(boundingBox.getMinX() + d2);
        int n3 = (int)Math.floor(boundingBox.getMaxX() - d2);
        int n4 = (int)Math.floor(boundingBox.getMinZ() + d2);
        int n5 = (int)Math.floor(boundingBox.getMaxZ() - d2);
        for (int i2 = n2; i2 <= n3; ++i2) {
            for (int i3 = n4; i3 <= n5; ++i3) {
                hashSet.add(new vB(i2, i3));
            }
        }
        return hashSet;
    }

    private boolean g(Player player, vP vP2) {
        if (player == null || vP2.dHH.isEmpty()) {
            return false;
        }
        for (vB vB2 : this.d(this.i(player, vP2))) {
            if (!vP2.dHH.contains(vB2)) continue;
            return true;
        }
        return false;
    }

    private List<vB> a(Set<vB> set, int n2, int n3) {
        ArrayList<vB> arrayList = new ArrayList<vB>(set);
        arrayList.sort((vB2, vB3) -> Integer.compare(Math.abs(vB2.Gp() - n2) + Math.abs(vB2.Gr() - n3), Math.abs(vB3.Gp() - n2) + Math.abs(vB3.Gr() - n3)));
        return arrayList;
    }

    private List<Block> a(World world, Set<vB> set, int n2, int n3, int n4) {
        ArrayList<Block> arrayList = new ArrayList<Block>();
        for (vB vB2 : set) {
            vB vB3 = new vB(vB2.Gp() + n3, vB2.Gr() + n4);
            if (set.contains(vB3)) continue;
            arrayList.add(world.getBlockAt(vB3.Gp(), n2, vB3.Gr()));
        }
        double d2 = set.stream().mapToInt(vB::Gp).average().orElse(0.0);
        double d3 = set.stream().mapToInt(vB::Gr).average().orElse(0.0);
        arrayList.sort((block, block2) -> Double.compare(this.u((double)block.getX() - d2) + this.u((double)block.getZ() - d3), this.u((double)block2.getX() - d2) + this.u((double)block2.getZ() - d3)));
        return arrayList;
    }

    private double u(double d2) {
        return d2 * d2;
    }

    private String ap(Block block) {
        return block.getX() + ":" + block.getY() + ":" + block.getZ();
    }

    private vB a(World world, Set<vB> set, int n2, int n3, int n4, Player player) {
        vB vB2 = null;
        double d2 = Double.MAX_VALUE;
        for (Block block : this.a(world, set, n2, n3, n4)) {
            if (!this.ai(block.getType()) || block.isLiquid() || this.ag(block.getType()) || !block.getRelative(0, -1, 0).getType().isSolid()) continue;
            double d3 = player.getLocation().getX() - ((double)block.getX() + 0.5);
            double d4 = player.getLocation().getZ() - ((double)block.getZ() + 0.5);
            double d5 = d3 * d3 + d4 * d4;
            if (vB2 != null && !(d5 < d2)) continue;
            vB2 = new vB(block.getX(), block.getZ());
            d2 = d5;
        }
        return vB2;
    }

    private int a(World world, Set<vB> set, int n2, vB vB2) {
        int n3 = 0;
        HashSet<String> hashSet = new HashSet<String>();
        int[][] nArrayArray = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int[] nArray : nArrayArray) {
            for (Block block : this.a(world, set, n2, nArray[0], nArray[1])) {
                if (block.getX() == vB2.Gp() && block.getZ() == vB2.Gr() || !hashSet.add(this.ap(block)) || block.getType().isSolid()) continue;
                if (!this.ai(block.getType())) {
                    return Integer.MAX_VALUE;
                }
                ++n3;
            }
        }
        Object object = set.iterator();
        while (object.hasNext()) {
            vB vB3 = (vB)object.next();
            Block block = world.getBlockAt(vB3.Gp(), n2 + 2, vB3.Gr());
            if (block.getType().isSolid()) continue;
            if (!this.ai(block.getType())) {
                return Integer.MAX_VALUE;
            }
            ++n3;
        }
        object = world.getBlockAt(vB2.Gp(), n2, vB2.Gr());
        if (!object.getType().isSolid()) {
            if (!this.ai(object.getType())) {
                return Integer.MAX_VALUE;
            }
            ++n3;
        }
        return n3;
    }

    private boolean h(Player player, vP vP2) {
        if (!vP2.dHJ || this.f(vP2, player) == null || vP2.dHH.isEmpty()) {
            return false;
        }
        Object object = vP2.dHH.iterator();
        while (object.hasNext()) {
            vB iterator = object.next();
            if (player.getWorld().getBlockAt(iterator.Gp(), vP2.dHM + 1, iterator.Gr()).getType() == Material.COBWEB) continue;
            return false;
        }
        for (Object object2 : object = (Object)new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
            for (Block block : this.a(player.getWorld(), vP2.dHH, vP2.dHM, (int)object2[0], (int)object2[1])) {
                if (block.getType().isSolid()) continue;
                return false;
            }
        }
        for (vB vB2 : vP2.dHH) {
            if (player.getWorld().getBlockAt(vB2.Gp(), vP2.dHM + 2, vB2.Gr()).getType().isSolid()) continue;
            return false;
        }
        return true;
    }

    private int[] s(Vector vector) {
        if (Math.abs(vector.getX()) >= Math.abs(vector.getZ())) {
            return new int[]{vector.getX() >= 0.0 ? 1 : -1, 0};
        }
        return new int[]{0, vector.getZ() >= 0.0 ? 1 : -1};
    }

    private List<int[]> b(int[] nArray, int[] nArray2) {
        ArrayList<int[]> arrayList = new ArrayList<int[]>();
        this.a(arrayList, nArray[0], nArray[1]);
        this.a(arrayList, -nArray[1], nArray[0]);
        this.a(arrayList, nArray[1], -nArray[0]);
        this.a(arrayList, -nArray[0], -nArray[1]);
        this.a(arrayList, nArray2[0], nArray2[1]);
        return arrayList;
    }

    private void a(List<int[]> list, int n2, int n3) {
        for (int[] nArray : list) {
            if (nArray[0] != n2 || nArray[1] != n3) continue;
            return;
        }
        list.add(new int[]{n2, n3});
    }

    private void a(vP vP2, Block block, long l2) {
        boolean bl2 = vP2.dIg == null || !vP2.dIg.equals((Object)block) || l2 - vP2.dIh > 900L;
        vP2.dIg = block;
        vP2.dIh = l2;
        vP2.dIi = 0L;
        vP2.dIj = false;
        if (bl2) {
            vP2.dDz = this.be(vP2.dDz * 0.86 + 0.24);
        }
    }

    private void b(vP vP2, Player player, Player player2, nM nM2, long l2) {
        boolean bl2;
        boolean bl3;
        boolean bl4 = bl3 = vP2.dHJ || vP2.dHg != null && l2 - vP2.dHh <= 4200L;
        if (!bl3) {
            if (vP2.dIg != null && l2 - vP2.dIh > 2400L) {
                this.g(vP2);
            }
            return;
        }
        Block block = this.c(vP2, player2);
        if (block != null) {
            boolean bl5;
            boolean bl6 = bl5 = vP2.dEk != null && vP2.dEk.Rg() || this.ai(player.getEyeLocation(), block.getLocation().add(0.5, 0.5, 0.5));
            if (bl5) {
                this.a(vP2, block, l2);
            }
            return;
        }
        boolean bl7 = bl2 = vP2.dIg != null && (vP2.dEk != null && vP2.dEk.Rg() || this.ai(player.getEyeLocation(), vP2.dIg.getLocation().add(0.5, 0.5, 0.5)));
        if (vP2.dIg != null && l2 - vP2.dIh <= 2400L && vP2.dIi == 0L && bl2) {
            vP2.dIi = l2 + this.c(nM2.vz(), true);
        }
    }

    private void r(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        if (vP2.dIg == null || vP2.dIi == 0L || l2 < vP2.dIi || vP2.dIj || l2 < vP2.cAC) {
            return;
        }
        if (vP2.dIg.getType() == Material.WATER && this.at(vP2.dIg)) {
            vP2.dIi = 0L;
            return;
        }
        if (l2 - vP2.dIh > 2400L || !nM2.vF()) {
            this.g(vP2);
            return;
        }
        if (this.a(ud2.mY(), vP2)) {
            return;
        }
        if (!this.w(player, Material.LAVA_BUCKET) && this.k(player, Material.LAVA_BUCKET)) {
            this.a(player, Material.LAVA_BUCKET, 6);
        }
        if (!this.w(player, Material.LAVA_BUCKET)) {
            return;
        }
        Block block = this.a(player, vP2, player2, Material.LAVA);
        if (block == null || !this.c(player, block, 1.35)) {
            return;
        }
        if (vP2.dHI) {
            boolean bl2 = vP2.dHG.stream().anyMatch(vO2 -> vO2.Rm() == vN.LAVA);
            if (!bl2) {
                vP2.dHG.addFirst(new vO(vN.LAVA, block));
                vP2.dHP = Math.min(vP2.dHP, l2 + 55L);
                vP2.dHO = Math.max(vP2.dHO, l2 + 900L);
            }
            vP2.dIj = true;
            return;
        }
        if (vP2.dGQ != vR.NONE) {
            return;
        }
        vP2.dGQ = vR.RE_LAVA;
        vP2.dGR = block;
        vP2.dGS = l2;
        vP2.dGT = l2 + 620L;
        vP2.dGV = l2;
        vP2.dIj = true;
    }

    private boolean a(int n2, vP vP2) {
        return vP2.dHo != null && vP2.dHp != null && vP2.dHo.getType() == vP2.dHp && this.dDb.a(n2, vP2.dHo);
    }

    private void g(vP vP2) {
        vP2.dIg = null;
        vP2.dIh = 0L;
        vP2.dIi = 0L;
        vP2.dIj = false;
    }

    private boolean s(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        Block block;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        Block block2 = this.g(vP2, player2);
        boolean bl5 = bl4 = block2 != null && (double)block2.getY() <= Math.floor(this.a(vP2, player2, 0).getY());
        if (vP2.dGQ != vR.NONE || vP2.dHI || l2 < vP2.cAC || !bl4 && (vP2.dHg == null || l2 - vP2.dHh > 4200L)) {
            return false;
        }
        Block block3 = this.c(vP2, player2);
        if (block3 == null) {
            return false;
        }
        boolean bl6 = bl3 = vP2.dEk != null && vP2.dEk.Rg() || this.ai(player.getEyeLocation(), block3.getLocation().add(0.5, 0.5, 0.5));
        if (!bl3) {
            return false;
        }
        this.a(vP2, block3, l2);
        boolean bl7 = this.a(ud2.mY(), vP2);
        if (nM2.vS() && !bl7 && !this.w(player, Material.BUCKET) && this.k(player, Material.BUCKET)) {
            this.a(player, Material.BUCKET, 7);
        }
        boolean bl8 = bl2 = (block = this.d(vP2, player2)) != null && nM2.vH() && this.w(player, Material.COBWEB) && !this.b(vP2, vR.WEB_DRAIN, block, l2);
        if (nM2.vG() && l2 - vP2.dHf >= 150L && this.x(player, Material.BUCKET) > (bl7 ? 1 : 0) && !this.b(vP2, vR.DRAIN_WATER, block3, l2)) {
            this.a(vP2, vR.DRAIN_WATER, block3, nM2, l2, true);
            return true;
        }
        if (bl2) {
            this.a(vP2, vR.WEB_DRAIN, block, nM2, l2, true);
            return true;
        }
        return false;
    }

    private boolean t(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        boolean bl2;
        boolean bl3;
        boolean bl4;
        Block block = this.c(vP2, player2);
        if (block == null) {
            return false;
        }
        boolean bl5 = bl4 = vP2.dEk != null && vP2.dEk.Rg() || this.ai(player.getEyeLocation(), block.getLocation().add(0.5, 0.5, 0.5));
        if (!bl4) {
            return false;
        }
        Block block2 = this.g(vP2, player2);
        boolean bl6 = block2 != null && (double)block2.getY() <= Math.floor(this.a(vP2, player2, 0).getY());
        boolean bl7 = bl3 = bl6 || vP2.dHg != null && l2 - vP2.dHh <= 4200L;
        if (!bl3) {
            return false;
        }
        if (vP2.dHI) {
            this.a(vP2, l2, false);
            vP2.dHT = 0L;
        }
        if (vP2.dHV > 0L) {
            this.i(vP2);
            vP2.dHT = 0L;
            vP2.dHZ = vy.WEB_LAVA;
            vP2.dIb = l2 + 1200L;
        }
        boolean bl8 = bl2 = vP2.dGQ == vR.DRAIN_WATER || vP2.dGQ == vR.WEB_DRAIN;
        if (vP2.dGQ != vR.NONE && !bl2) {
            this.b(vP2, l2, true);
            vP2.cAC = Math.min(vP2.cAC, l2);
        }
        if ((vP2.dGQ == vR.DRAIN_WATER || vP2.dGQ == vR.WEB_DRAIN) && this.z(ud2, player, player2, nM2, vP2, l2)) {
            return true;
        }
        if (vP2.dGQ != vR.NONE) {
            return true;
        }
        vP2.cAC = Math.min(vP2.cAC, l2);
        return this.s(ud2, player, player2, nM2, vP2, l2) && this.z(ud2, player, player2, nM2, vP2, l2);
    }

    private boolean u(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        boolean bl2;
        Block block;
        long l3;
        double d2;
        boolean bl3;
        boolean bl4;
        boolean bl5 = l2 - vP2.dFV >= 25L && l2 - vP2.dFV <= 340L;
        boolean bl6 = l2 - vP2.dFY >= 35L && l2 - vP2.dFY <= 650L;
        boolean bl7 = bl4 = l2 - vP2.dIE >= 25L && l2 - vP2.dIE <= 600L;
        if (vP2.dGQ != vR.NONE || l2 < vP2.cAC && !bl5 && !bl6 && !bl4 || vP2.dEk == null || !vP2.dEk.Rg()) {
            return false;
        }
        if (l2 < vP2.dHb) {
            return false;
        }
        double d3 = this.b(vP2, player, player2);
        if (d3 > 5.2 || !this.i(player, player2)) {
            return false;
        }
        vP2.dHb = l2 + vP2.dDY.a(85L, 164L, vP2.dDZ.nextDouble());
        Block block2 = this.f(vP2, player2);
        Block block3 = this.c(vP2, player2);
        boolean bl8 = vP2.dHg != null && l2 - vP2.dHh <= 4200L && block3 != null;
        boolean bl9 = this.a(vP2, player.getLocation());
        boolean bl10 = bl9 && vP2.dEk.Rf() && (!vP2.dEk.Ga() || d3 <= 4.15);
        boolean bl11 = this.c(vP2, player, player2, l2);
        long l4 = this.bk(nM2);
        boolean bl12 = bl5;
        boolean bl13 = bl6 && !vP2.dEk.GN();
        boolean bl14 = vP2.dIC || vP2.dEk.GN();
        boolean bl15 = vP2.dEq.lengthSquared() >= 0.0025;
        boolean bl16 = !vP2.dEk.Ga() && vP2.dEq.getY() < -0.025 && d3 <= 3.9 && (bl12 || bl10) && this.i(vP2, player2);
        Block block4 = this.a(vP2, player2, vU.COBWEB, 75L, false).getBlock();
        int n2 = 0;
        for (Block block5 : this.au(block4)) {
            if (!block5.getType().isSolid()) continue;
            ++n2;
        }
        boolean bl17 = n2 > 0 && d3 <= 3.65 && (bl12 || vP2.dIC || this.c(vP2, block4));
        boolean bl18 = bl3 = bl10 || bl12 || bl13 || bl4 || vP2.dIC || bl17 || bl16 || bl11;
        if (vP2.dGp < this.bj(nM2) && !bl3) {
            return false;
        }
        boolean bl19 = block2 == null && d3 >= 1.9 && d3 <= 4.25 && (bl10 || bl12 || bl13 || bl14 || bl17 || bl16 || bl11 || nM2.vA() >= 2 && bl15 && d3 <= 3.75 || nM2.vA() >= 3 && d3 <= 3.35);
        double d4 = switch (nM2.vA()) {
            case 0 -> 0.34;
            case 1 -> 0.54;
            case 2 -> 0.76;
            default -> 0.92;
        };
        double d5 = (double)nM2.vL() / 100.0;
        double d6 = d4 * (0.45 + this.g(nM2, bl3) * 0.55);
        if (vP2.dGF == vL.CHASE_PUNISH) {
            d6 = Math.min(0.97, d6 + 0.06 + vP2.dDx * 0.1);
        } else if (vP2.dGF == vL.DIRECT_PRESSURE) {
            d6 = Math.min(0.95, d6 + 0.05);
        }
        if (bl3 && nM2.vz() >= 3) {
            d2 = switch (nM2.vA()) {
                case 0 -> 0.46;
                case 1 -> 0.66;
                case 2 -> 0.91;
                default -> 0.97;
            };
            d6 = Math.max(d6, d2);
        }
        d2 = vP2.dDY.bc(d6 * d5);
        long l5 = l3 = bl12 || bl13 || bl16 ? Math.min(l4, 500L) : l4;
        if (bl4 && !bl8 && block3 == null && nM2.vF() && this.w(player, Material.LAVA_BUCKET) && !this.a(ud2.mY(), vP2) && d3 <= 4.5 && l2 - vP2.dHd >= 500L && (block = this.a(player, vP2, player2, Material.LAVA)) != null && this.c(player, block, 1.45)) {
            this.a(vP2, vR.S_HOLD_LAVA, block, nM2, l2, true);
            return true;
        }
        if (bl19 && !bl8 && nM2.vH() && l2 - vP2.dHc >= l3 && this.w(player, Material.COBWEB)) {
            if (vP2.dDZ.nextDouble() < d2) {
                block = this.a(player, vP2, player2, Material.COBWEB);
                if (block != null) {
                    this.a(vP2, vR.S_HOLD_WEB, block, nM2, l2, bl10);
                    return true;
                }
                vP2.cAC = Math.max(vP2.cAC, l2 + ThreadLocalRandom.current().nextLong(250L, 451L));
                return false;
            }
            vP2.cAC = Math.max(vP2.cAC, l2 + vP2.dDY.a(450L, 800L, vP2.dDZ.nextDouble()));
            return false;
        }
        if (bl8) {
            this.a(vP2, block3, l2);
            boolean bl20 = vP2.dHo != null && vP2.dHp != null && vP2.dHo.getType() == vP2.dHp && this.dDb.a(ud2.mY(), vP2.dHo);
            int n3 = bl20 ? 1 : 0;
            Block block6 = this.d(vP2, player2);
            if (nM2.vG() && l2 - vP2.dHf >= 150L && this.x(player, Material.BUCKET) > n3 && !this.b(vP2, vR.DRAIN_WATER, block3, l2)) {
                this.a(vP2, vR.DRAIN_WATER, block3, nM2, l2, true);
                return true;
            }
            if (block6 != null && nM2.vH() && this.w(player, Material.COBWEB) && !this.b(vP2, vR.WEB_DRAIN, block6, l2)) {
                this.a(vP2, vR.WEB_DRAIN, block6, nM2, l2, true);
                return true;
            }
            vP2.cAC = Math.max(vP2.cAC, l2 + 100L);
            return false;
        }
        if (vP2.dHg != null && l2 - vP2.dHh > 4200L) {
            vP2.dHg = null;
        }
        if (block2 != null && nM2.vF() && l2 - vP2.dHd >= this.bl(nM2) && this.w(player, Material.LAVA_BUCKET) && (block = this.as(this.g(vP2, player2))) != null && this.c(player, block, this.br(nM2))) {
            this.a(vP2, vR.WEB_LAVA, block, nM2, l2, true);
            return true;
        }
        boolean bl21 = bl2 = bl10 || bl12 || bl13 || bl17 || bl16 || bl11 || nM2.vA() >= 2 && bl15 && d3 <= 4.0 || nM2.vA() >= 3 && d3 <= 3.55;
        if (bl2 && nM2.vF() && nM2.vM() > 0 && l2 - vP2.dHd >= this.bm(nM2) && this.w(player, Material.LAVA_BUCKET) && !this.a(ud2.mY(), vP2)) {
            double d7 = (double)nM2.vM() / 100.0;
            double d8 = (switch (nM2.vA()) {
                case 0 -> 0.42;
                case 1 -> 0.62;
                case 2 -> 0.82;
                default -> 0.96;
            }) * d7 * (0.55 + this.g(nM2, bl3) * 0.45);
            d8 = vP2.dDY.bc(d8);
            if (vP2.dDZ.nextDouble() < d8) {
                double d9;
                Block block7 = this.a(player, vP2, player2, Material.LAVA);
                double d10 = d9 = nM2.vA() >= 2 ? 1.25 : 1.5;
                if (block7 != null && this.c(player, block7, d9)) {
                    this.a(vP2, vR.S_HOLD_LAVA, block7, nM2, l2, true);
                    return true;
                }
            } else {
                vP2.cAC = Math.max(vP2.cAC, l2 + vP2.dDY.a(320L, 600L, vP2.dDZ.nextDouble()));
            }
        }
        if (nM2.vH() && l2 - vP2.dHc >= l4 && this.w(player, Material.COBWEB) && d3 <= 3.15) {
            Block block8 = this.e(vP2, player2);
            double d11 = vP2.dDY.bc(this.g(nM2, false) * ((double)nM2.vL() / 100.0));
            if (block8 != null && vP2.dDZ.nextDouble() < d11) {
                this.a(vP2, vR.HEAD_WEB, block8, nM2, l2, false);
                return true;
            }
        }
        return false;
    }

    private boolean a(ud ud2, Player player, Player player2, nM nM2, vP vP2, Block block, long l2) {
        boolean bl2;
        this.h(vP2);
        if (ud2 == null || block == null || block.getType() != Material.COBWEB || !nM2.vH() || !nM2.vF() || nM2.vM() <= 0 || l2 - vP2.dHd < this.bl(nM2) || this.a(ud2.mY(), vP2)) {
            return false;
        }
        if (!this.w(player, Material.LAVA_BUCKET) && this.k(player, Material.LAVA_BUCKET)) {
            this.a(player, Material.LAVA_BUCKET, 6);
        }
        Block block2 = block.getRelative(0, 1, 0);
        double d2 = (double)nM2.vM() / 100.0 * (0.45 + this.g(nM2, true) * 0.55) * vl.dA(nM2.vA());
        d2 = Math.min(1.0, d2);
        boolean bl3 = bl2 = this.c(vP2, player, player2, l2) || l2 < vP2.dGd || nM2.vA() >= 2 && vP2.dEq.clone().setY(0.0).lengthSquared() >= 0.006;
        if (bl2) {
            d2 = Math.min(1.0, d2 + 0.12);
        }
        d2 = vP2.dDY.bc(d2);
        if (!this.w(player, Material.LAVA_BUCKET) || !this.ai(block2.getType()) || !this.dDb.av(block2) || vP2.dDZ.nextDouble() >= d2) {
            return false;
        }
        vP2.dHi = vS.WAIT_CAPTURE;
        vP2.dHj = block;
        vP2.dHk = block2;
        vP2.dHl = l2 + ThreadLocalRandom.current().nextLong(500L, 701L) + vP2.dEa.h0(l2);
        vP2.dHm = 0L;
        vP2.dHn = false;
        vP2.dHZ = vy.NONE;
        vP2.dIa = block;
        vP2.dIb = 0L;
        return true;
    }

    private boolean b(ud ud2, Player player, Player player2, nM nM2, vP vP2, Block block, long l2) {
        if (ud2 == null || block == null || block.getType() != Material.COBWEB || !nM2.vF() || nM2.vM() <= 0 || l2 - vP2.dHd < this.bl(nM2) || this.a(ud2.mY(), vP2) || this.c(vP2, player2) != null) {
            return false;
        }
        if (!this.w(player, Material.LAVA_BUCKET) && this.k(player, Material.LAVA_BUCKET)) {
            this.a(player, Material.LAVA_BUCKET, 6);
        }
        Block block2 = block.getRelative(0, 1, 0);
        double d2 = (double)nM2.vM() / 100.0 * (0.62 + this.g(nM2, true) * 0.38) * vl.dA(nM2.vA());
        d2 = vP2.dDY.bc(Math.min(1.0, d2));
        if (!this.w(player, Material.LAVA_BUCKET) || !this.ai(block2.getType()) || !this.dDb.av(block2) || vP2.dDZ.nextDouble() >= d2) {
            return false;
        }
        vP2.dHi = vS.AIM_LAVA;
        vP2.dHj = block;
        vP2.dHk = block2;
        vP2.dHm = l2 + this.bp(nM2);
        vP2.dHl = l2 + 1100L + vP2.dEa.h0(l2);
        vP2.dHn = false;
        vP2.dHZ = vy.NONE;
        vP2.dIa = block;
        vP2.dIb = 0L;
        return true;
    }

    private void h(vP vP2) {
        if (vP2 == null) {
            return;
        }
        vP2.dHi = vS.NONE;
        vP2.dHj = null;
        vP2.dHk = null;
        vP2.dHl = 0L;
        vP2.dHm = 0L;
        vP2.dHn = false;
    }

    private boolean a(vP vP2, Player player) {
        if (vP2.dHi == vS.NONE || vP2.dHi == vS.LAVA_PRESSURE || vP2.dHj == null || player == null || vP2.dHj.getType() != Material.COBWEB) {
            return false;
        }
        BoundingBox boundingBox = this.ar(vP2.dHj);
        boolean bl2 = this.b(this.i(player, vP2), boundingBox) > 1.0E-6;
        boolean bl3 = vP2.dEy && this.b(player.getBoundingBox(), boundingBox) > 1.0E-6;
        Location location = bl3 ? player.getLocation() : this.a(vP2, player, 0);
        return (bl2 || bl3) && (double)vP2.dHj.getY() <= Math.floor(location.getY());
    }

    private boolean a(vP vP2, Player player, Block block) {
        return vP2 != null && player != null && block != null && vP2.dEy && block.getType() == Material.COBWEB && this.b(player.getBoundingBox(), this.ar(block)) > 1.0E-6;
    }

    private boolean b(vP vP2, Player player, Block block) {
        Vector vector;
        BoundingBox boundingBox;
        if (vP2 == null || player == null || block == null || vP2.dEk == null) {
            return false;
        }
        if (vP2.dEd - vP2.dHc < 180L + vP2.dEa.h0(vP2.dEd)) {
            return false;
        }
        BoundingBox boundingBox2 = this.i(player, vP2);
        if (this.b(boundingBox2, boundingBox = this.ar(block)) > 1.0E-6) {
            return false;
        }
        Vector vector2 = vP2.dEq.clone();
        if (vP2.dEt) {
            vector2.multiply(0.55).add(vP2.dEr.clone().multiply(0.45));
        }
        if ((vector = vector2.clone().setY(0.0)).lengthSquared() < 0.0064) {
            return false;
        }
        double d2 = (boundingBox2.getMinX() + boundingBox2.getMaxX()) * 0.5;
        double d3 = (boundingBox2.getMinZ() + boundingBox2.getMaxZ()) * 0.5;
        Vector vector3 = new Vector(d2 - ((double)block.getX() + 0.5), 0.0, d3 - ((double)block.getZ() + 0.5));
        if (vector3.lengthSquared() < 0.64 || vector3.dot(vector) <= 0.015) {
            return false;
        }
        Vector vector4 = vP2.dEs.clone().setY(0.0);
        for (int i2 = 1; i2 <= 3; ++i2) {
            BoundingBox boundingBox3 = this.a(player.getWorld(), boundingBox2, vector2, vector4, i2);
            if (!(this.b(boundingBox3, boundingBox) > 1.0E-6)) continue;
            return false;
        }
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    private boolean v(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        boolean bl2;
        boolean bl3;
        boolean bl4;
        Block block;
        boolean bl5;
        Block block2;
        if ((vP2.dHi == vS.WAIT_CAPTURE || vP2.dHi == vS.AIM_LAVA) && l2 > vP2.dHl) {
            this.h(vP2);
        }
        if ((block2 = this.f(vP2, player2)) == null && vP2.dHi == vS.WAIT_CAPTURE && this.a(vP2, player2, vP2.dHj)) {
            block2 = vP2.dHj;
        }
        if (block2 == null) {
            if (vP2.dHi == vS.WAIT_CAPTURE) {
                boolean bl6;
                boolean bl7 = bl6 = l2 > vP2.dHl || vP2.dHj == null || vP2.dHj.getType() != Material.COBWEB || !this.dDb.a(ud2.mY(), vP2.dHj) || this.b(vP2, player2, vP2.dHj);
                if (!bl6) {
                    this.b(ud2, player, player2, nM2, vP2, l2, false);
                    return true;
                }
                this.h(vP2);
            } else if (vP2.dHi == vS.AIM_LAVA) {
                this.h(vP2);
            }
            if (vP2.dHV > 0L) {
                this.i(vP2);
            }
            vP2.dHZ = vy.NONE;
            vP2.dIa = null;
            vP2.dIb = 0L;
            this.k(vP2);
            return false;
        }
        double d2 = this.b(vP2, player, player2);
        boolean bl8 = this.f(player, player2, vP2);
        boolean bl9 = !bl8 && vP2.dEk != null && vP2.dEk.Rg() && this.a(player, player2, vP2, 0) != null;
        Block block3 = this.g(vP2, player2);
        boolean bl10 = block3 != null && (double)block3.getY() <= Math.floor(this.a(vP2, player2, 0).getY());
        boolean bl11 = this.c(vP2.dIa, block3 != null ? block3 : block2);
        if (bl10 && !bl11 && vP2.dHi == vS.NONE) {
            this.b(ud2, player, player2, nM2, vP2, block3, l2);
        }
        if (bl5 = this.a(vP2, player2)) {
            block3 = vP2.dHj;
            bl10 = true;
        }
        if (bl5 && vP2.dHi == vS.WAIT_CAPTURE) {
            vP2.dHi = vS.AIM_LAVA;
            vP2.dHk = block3.getRelative(0, 1, 0);
            vP2.dHm = l2 + this.bp(nM2);
            vP2.dHl = l2 + 850L;
        }
        Block block4 = block = block3 != null ? block3 : block2;
        if (this.dDb.a(ud2.mY(), block)) {
            vP2.dHg = block;
            vP2.dHh = l2;
        }
        boolean bl12 = this.c(vP2, player, player2, l2) || l2 < vP2.dGd || this.g(vP2, l2);
        boolean bl13 = this.a(ud2.mY(), vP2) && vP2.dHr == vA.TRAP && this.d(vP2.dHo, block3);
        boolean bl14 = this.a(ud2.mY(), vP2);
        Block block5 = this.c(vP2, player2);
        int n2 = bl14 ? 1 : 0;
        boolean bl15 = bl4 = block5 == null || nM2.vG() && this.x(player, Material.BUCKET) > n2 || nM2.vH() && this.w(player, Material.COBWEB) && this.d(vP2, player2) != null;
        if (bl10 && nM2.vF() && !bl14 && !this.w(player, Material.LAVA_BUCKET) && this.k(player, Material.LAVA_BUCKET)) {
            this.a(player, Material.LAVA_BUCKET, 6);
        }
        long l3 = Math.max(0L, this.bl(nM2) - (l2 - vP2.dHd));
        boolean bl16 = bl3 = bl10 && nM2.vF() && bl4 && (bl13 || !bl14 && this.w(player, Material.LAVA_BUCKET) && (bl5 || l3 <= 750L));
        if (bl5) {
            vP2.dIa = block;
            vP2.dHZ = vy.WEB_LAVA;
            vP2.dIb = Math.max(vP2.dIb, vP2.dHl);
            this.k(vP2);
        } else if (!bl11) {
            vP2.dIa = block;
            vP2.dHZ = this.a(nM2, bl10, bl9, bl3);
            vP2.dIb = l2 + this.a(vP2.dHZ);
            this.k(vP2);
        } else {
            vP2.dIa = block;
        }
        boolean bl17 = bl2 = vP2.dHZ == vy.WEB_LAVA && bl3;
        if (!vP2.dHI && vP2.dHV <= 0L && bl9 && d2 <= 3.23 && bl12 && !bl2) {
            this.a(vP2, l2, false);
            if (vP2.dGQ != vR.NONE) {
                this.b(vP2, l2, false);
            }
            this.ca(player);
            this.b(ud2, player, player2, nM2, vP2, l2, true);
            return true;
        }
        vP2.dGt = 0L;
        this.at(player, nM2);
        if (this.t(ud2, player, player2, nM2, vP2, l2)) {
            return true;
        }
        if (vP2.dGQ != vR.NONE) {
            boolean bl18;
            boolean bl19 = bl18 = vP2.dGQ == vR.WEB_LAVA || vP2.dGQ == vR.DRAIN_WATER || vP2.dGQ == vR.WEB_DRAIN || vP2.dGQ == vR.RE_LAVA || vP2.dGQ == vR.FRONT_WEB || vP2.dGQ == vR.LAVA_BLOCK;
            if (!bl18) {
                this.b(vP2, l2, false);
            } else if (this.z(ud2, player, player2, nM2, vP2, l2)) {
                return true;
            }
        }
        if (vP2.dHI) {
            vP2.dHZ = vy.FULLBOX;
            this.k(vP2);
            if (this.x(ud2, player, player2, nM2, vP2, l2)) {
                return this.p(ud2, player, player2, nM2, vP2, l2);
            }
            if (this.p(ud2, player, player2, nM2, vP2, l2)) {
                return true;
            }
        }
        if (this.w(ud2, player, player2, nM2, vP2, l2)) {
            return true;
        }
        if (vP2.dHZ == vy.FULLBOX) {
            this.k(vP2);
            if (this.d(player, player2, nM2, vP2, l2)) {
                return this.p(ud2, player, player2, nM2, vP2, l2);
            }
            if (l2 < vP2.dIb) {
                this.a(vP2, vE.PRESSURE, l2, 260L);
                this.a(ud2, player, player2, nM2, vP2, d2 < 1.45 ? vH.RETREAT : (d2 > 3.35 ? vH.APPROACH : vH.FLANK), l2, 0.82);
                return true;
            }
            vP2.dHZ = this.f(nM2, bl9);
            vP2.dIb = l2 + this.a(vP2.dHZ);
        }
        if (vP2.dHZ == vy.WEB_LAVA) {
            this.k(vP2);
            if (!bl3) {
                vP2.dHZ = bl9 ? vy.PUNISH : vy.BREAK_ACCESS;
                vP2.dIb = l2 + this.a(vP2.dHZ);
            } else {
                if (this.y(ud2, player, player2, nM2, vP2, l2) && this.z(ud2, player, player2, nM2, vP2, l2)) {
                    return true;
                }
                if (bl13) {
                    this.a(vP2, vE.PRESSURE, l2, 260L);
                    if (!bl9) {
                        if (this.aa(ud2, player, player2, nM2, vP2, l2)) return true;
                        this.a(ud2, player, player2, nM2, vP2, vH.FLANK, l2, 0.72);
                        return true;
                    }
                    if (!vP2.dHn && this.h(player, vP2, l2) && d2 <= 3.17) {
                        vP2.dHn = true;
                    }
                    this.b(ud2, player, player2, nM2, vP2, l2, false);
                    return true;
                }
                if (vP2.dHi == vS.AIM_LAVA && l2 < vP2.dHl) {
                    if (!bl9) {
                        Block block6;
                        Block block7 = block6 = vP2.dHj == null ? null : vP2.dHj.getRelative(0, 1, 0);
                        if (block6 == null || !this.ai(block6.getType())) {
                            this.h(vP2);
                            vP2.dHZ = vy.BREAK_ACCESS;
                            vP2.dIb = l2 + this.a(vP2.dHZ);
                            if (this.aa(ud2, player, player2, nM2, vP2, l2)) {
                                return true;
                            }
                        } else {
                            Location location = this.b(player, player2, vP2, 0);
                            if (location != null) {
                                vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
                            }
                            this.a(vP2, vE.PRESSURE, l2, 220L);
                            this.a(ud2, player, player2, nM2, vP2, d2 < 1.65 ? vH.RETREAT : vH.FLANK, l2, 0.78);
                            return true;
                        }
                    }
                    this.a(vP2, vE.PRESSURE, l2, 240L);
                    Location location = this.a(player, player2, vP2, 0);
                    double d3 = location == null ? 180.0 : vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
                    this.a(ud2, player, player2, nM2, vP2, d2 < 1.45 ? vH.RETREAT : vH.FLANK, l2, 0.78);
                    if (!bl9) return true;
                    if (!(d2 <= 3.05)) return true;
                    if (!this.h(player, vP2, l2)) return true;
                    if (!(d3 <= this.d(nM2, d2) + 1.0)) return true;
                    this.ca(player);
                    this.a(player, player2, nM2, vP2, l2, false, false);
                    return true;
                }
                if (l2 < vP2.dIb) {
                    if (bl9) {
                        this.b(ud2, player, player2, nM2, vP2, l2, false);
                        return true;
                    }
                    if (this.aa(ud2, player, player2, nM2, vP2, l2)) return true;
                    this.a(vP2, vE.PRESSURE, l2, 240L);
                    this.a(ud2, player, player2, nM2, vP2, d2 > 3.45 ? vH.APPROACH : vH.FLANK, l2, 0.76);
                    return true;
                }
                this.h(vP2);
                vy vy2 = vP2.dHZ = bl9 ? vy.PUNISH : vy.BREAK_ACCESS;
            }
        }
        if (vP2.dHZ == vy.PUNISH && bl9) {
            this.b(ud2, player, player2, nM2, vP2, l2, false);
            return true;
        }
        if (vP2.dHZ != vy.BREAK_ACCESS && bl9) {
            vP2.dHZ = vy.PUNISH;
            this.b(ud2, player, player2, nM2, vP2, l2, false);
            return true;
        }
        vP2.dHZ = vy.BREAK_ACCESS;
        if (this.aa(ud2, player, player2, nM2, vP2, l2)) {
            return true;
        }
        this.a(vP2, vE.PRESSURE, l2, 220L);
        this.a(ud2, player, player2, nM2, vP2, d2 > 3.7 ? vH.APPROACH : vH.FLANK, l2, 0.88);
        return true;
    }

    private boolean c(Block block, Block block2) {
        if (block == null || block2 == null || !block.getWorld().equals((Object)block2.getWorld())) {
            return false;
        }
        return Math.abs(block.getX() - block2.getX()) <= 1 && Math.abs(block.getY() - block2.getY()) <= 1 && Math.abs(block.getZ() - block2.getZ()) <= 1;
    }

    private vy a(nM nM2, boolean bl2, boolean bl3, boolean bl4) {
        if (bl2 && bl4 && this.dH(nM2.vM())) {
            return vy.WEB_LAVA;
        }
        return bl3 ? vy.PUNISH : vy.BREAK_ACCESS;
    }

    private vy f(nM nM2, boolean bl2) {
        if (nM2.vF() && this.dH(nM2.vM())) {
            return vy.WEB_LAVA;
        }
        return bl2 ? vy.PUNISH : vy.BREAK_ACCESS;
    }

    private long a(vy vy2) {
        return switch (vy2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 1 -> 1400L;
            case 2 -> 2100L;
            case 3 -> 650L;
            case 4 -> 900L;
            case 0 -> 0L;
        };
    }

    private boolean dH(int n2) {
        return vl.an(n2, ThreadLocalRandom.current().nextInt(100));
    }

    private boolean c(vP vP2, int n2) {
        if (n2 <= 0) {
            return false;
        }
        if (n2 >= 100) {
            return true;
        }
        double d2 = (double)n2 / 100.0;
        return vP2.dDZ.nextDouble() < vP2.dDY.y(d2);
    }

    private boolean w(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        if (vP2.dHV <= 0L) {
            return false;
        }
        boolean bl2 = this.h(player2, vP2);
        if (!bl2 || l2 > vP2.dHV + 1500L) {
            this.i(vP2);
            vP2.dHZ = this.f(player, player2, vP2) ? vy.BREAK_ACCESS : vy.PUNISH;
            vP2.dIb = l2 + 800L;
            return false;
        }
        this.k(vP2);
        this.a(vP2, vE.PRESSURE, l2, 300L);
        this.at(player, nM2);
        Location location = this.a(player, player2, vP2, 0);
        if (location != null && this.h(player, vP2, l2) && this.b(vP2, player, player2) <= 3.05) {
            this.ca(player);
            double d2 = vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
            this.c(ud2, player, nM2, vP2, l2);
            if (d2 <= this.d(nM2, this.b(vP2, player, player2)) + 1.0) {
                this.a(player, player2, nM2, vP2, l2, false, false);
            }
            return true;
        }
        Location location2 = this.b(player, player2, vP2, 0);
        if (location2 != null) {
            vP2.dDW.a(player, location2, nM2.vz(), l2, vo.MELEE);
        }
        this.c(ud2, player, nM2, vP2, l2);
        return true;
    }

    private void i(vP vP2) {
        vP2.dHV = 0L;
        vP2.dHH.clear();
        vP2.dHJ = false;
        vP2.dHX = false;
        vP2.dHK = null;
        vP2.dHL = null;
        vP2.dHM = 0;
    }

    private boolean x(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        Block block;
        if (vP2.dHI) {
            vP2.dHX = this.a(player2.getWorld(), vP2);
        }
        if (!(vP2.dHI && vP2.dHX && vP2.dHY && nM2.vF() && this.w(player, Material.LAVA_BUCKET) && !this.a(ud2.mY(), vP2) && this.c(vP2, player2) == null && l2 - vP2.dHd >= this.bl(nM2))) {
            return false;
        }
        Block block2 = this.g(vP2, player2);
        if (block2 == null || (double)block2.getY() > Math.floor(this.a(vP2, player2, 0).getY())) {
            return false;
        }
        Block block3 = block = block2 == null ? null : this.a(player, block2, vP2, l2, this.br(nM2));
        if (block == null) {
            return false;
        }
        vO vO3 = vP2.dHG.peekFirst();
        if (vO3 != null && vO3.Rm() == vN.LAVA && vO3.JI().equals((Object)block)) {
            return true;
        }
        vP2.dHG.removeIf(vO2 -> vO2.Rm() == vN.LAVA);
        vP2.dHG.addFirst(new vO(vN.LAVA, block));
        vP2.dHP = Math.min(vP2.dHP, l2 + this.bp(nM2));
        vP2.dHO = Math.max(vP2.dHO, l2 + 900L);
        return true;
    }

    private boolean y(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        boolean bl2;
        Block block = this.g(vP2, player2);
        if (this.a(vP2, player2)) {
            block = vP2.dHj;
        }
        boolean bl3 = block != null && (double)block.getY() <= Math.floor(this.a(vP2, player2, 0).getY());
        boolean bl4 = bl2 = bl3 && this.a(vP2, player2) && vP2.dHi == vS.AIM_LAVA;
        if (!bl3 || vP2.dGQ != vR.NONE || vP2.dHI || !bl2 && l2 < vP2.cAC) {
            return false;
        }
        if (!this.w(player, Material.LAVA_BUCKET) && this.k(player, Material.LAVA_BUCKET)) {
            this.a(player, Material.LAVA_BUCKET, 6);
        }
        if (!nM2.vF() || !this.w(player, Material.LAVA_BUCKET) || this.a(ud2.mY(), vP2) || !bl2 && l2 - vP2.dHd < this.bl(nM2) || this.c(vP2, player2) != null) {
            vP2.dGj = Math.max(vP2.dGj, l2 + 500L);
            return false;
        }
        double d2 = this.br(nM2);
        Block block2 = this.a(player, block, vP2, l2, d2);
        if (block2 == null) {
            vP2.dGj = Math.max(vP2.dGj, l2 + 500L);
            return false;
        }
        this.a(vP2, vR.WEB_LAVA, block2, nM2, l2, true);
        vP2.dGS = bl2 ? Math.max(l2, vP2.dHm) : l2 + this.bp(nM2);
        long l3 = vP2.dGT = bl2 ? Math.max(vP2.dGS + 260L, vP2.dHl) : vP2.dGS + 350L;
        if (bl2) {
            vP2.dHk = block2;
        }
        return true;
    }

    private void a(vP vP2, vR vR2, Block block, nM nM2, long l2, boolean bl2) {
        this.j(vP2);
        vP2.dGQ = vR2;
        vP2.dGR = block;
        vP2.dGS = l2 + this.c(nM2.vz(), bl2);
        vP2.dGT = vP2.dGS + 620L;
        boolean bl3 = vR2 == vR.S_HOLD_WEB || vR2 == vR.S_HOLD_LAVA || vR2 == vR.RE_LAVA;
        vP2.dGU = l2 + (bl3 ? 70L : 220L);
        vP2.dGV = l2;
    }

    private boolean z(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        boolean bl2;
        Block block;
        Object object;
        if (vP2.dGQ == vR.NONE || vP2.dGR == null) {
            return false;
        }
        if (l2 > vP2.dGT || !this.ap(player, player2)) {
            if (this.ap(player, player2)) {
                this.a(vP2, vP2.dGQ, vP2.dGR, l2);
            }
            this.b(vP2, l2, false);
            return false;
        }
        vR vR2 = vP2.dGQ;
        Block block2 = vP2.dGR;
        if (vP2.dGW && (vP2.dGX != vR2 || vP2.dGY == null || !vP2.dGY.equals((Object)block2))) {
            this.j(vP2);
        }
        if (vR2 == vR.WATER_DUNK && this.a(ud2.mY(), vP2)) {
            this.b(vP2, l2, false);
            this.ca(player);
            return false;
        }
        if (vR2 == vR.RE_LAVA && (object = this.c(vP2, player2)) != null) {
            this.a(vP2, (Block)object, l2);
            this.b(vP2, l2, false);
            this.ca(player);
            return false;
        }
        if (vR2 == vR.WEB_LAVA) {
            object = this.c(vP2, player2);
            if (object != null) {
                this.a(vP2, (Block)object, l2);
                this.b(vP2, l2, false);
                this.ca(player);
                return false;
            }
            Block block3 = block = vP2.dHi == vS.AIM_LAVA && vP2.dHj != null && vP2.dHj.getType() == Material.COBWEB ? vP2.dHj : this.g(vP2, player2);
            if (block == null) {
                if (!vP2.dGW && l2 - vP2.dHh <= 350L) {
                    this.a(ud2, player, player2, nM2, vP2, vH.STRAFE, l2, 0.38);
                    return true;
                }
                this.b(vP2, l2, false);
                vP2.dGj = Math.max(vP2.dGj, l2 + 550L);
                this.ca(player);
                return false;
            }
            double d2 = this.br(nM2);
            boolean bl3 = bl2 = block2.equals((Object)block.getRelative(0, 1, 0)) && this.ai(block2.getType());
            if (bl2) {
                if (!this.c(player, block2, d2)) {
                    if (vP2.dGW) {
                        this.a(vP2, vR2, block2, l2);
                        this.b(vP2, l2, false);
                        this.ca(player);
                        return false;
                    }
                    Location location = this.b(player, player2, vP2, 0);
                    if (location != null) {
                        vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
                    }
                    this.a(ud2, player, player2, nM2, vP2, vH.RETREAT, l2, 0.72);
                    return true;
                }
            } else {
                Block block4 = this.a(player, block, vP2, l2, d2);
                if (block4 == null) {
                    this.a(vP2, vR2, block2, l2);
                    this.b(vP2, l2, false);
                    vP2.dGj = Math.max(vP2.dGj, l2 + 550L);
                    this.ca(player);
                    return false;
                }
                block2 = block4;
                vP2.dGR = block4;
                vP2.dGU = l2 + 180L;
            }
        }
        if (vR2 == vR.FRONT_WEB && !vP2.dGW) {
            object = this.a(player, vP2, player2);
            if (object == null) {
                this.b(vP2, l2, false);
                this.ca(player);
                return false;
            }
            block2 = object;
            vP2.dGR = object;
        }
        if (!(vP2.dGW || vR2 != vR.S_HOLD_WEB && vR2 != vR.S_HOLD_LAVA && vR2 != vR.RE_LAVA)) {
            boolean bl4;
            double d3;
            Object object2 = object = vR2 == vR.S_HOLD_WEB ? Material.COBWEB : Material.LAVA;
            double d4 = vR2 == vR.S_HOLD_LAVA ? (nM2.vA() >= 2 ? 1.25 : 1.5) : (d3 = 1.35);
            if (l2 >= vP2.dGU) {
                boolean bl5;
                bl4 = this.ai(block2.getType()) && (object != Material.LAVA || this.c(player, block2, d3));
                Block block5 = this.a(player, vP2, player2, (Material)object);
                boolean bl6 = bl5 = block5 != null && (object != Material.LAVA || this.c(player, block5, d3));
                if (bl5) {
                    if (!block5.equals((Object)block2)) {
                        block2 = block5;
                        vP2.dGR = block5;
                    }
                    vP2.dGU = l2 + 70L;
                } else if (bl4) {
                    vP2.dGU = l2 + 70L;
                }
            }
            boolean bl7 = bl4 = !this.ai(block2.getType()) || object == Material.LAVA && !this.c(player, block2, d3);
            if (bl4 && l2 >= vP2.dGU) {
                Block block6 = this.a(player, vP2, player2, (Material)object);
                if (block6 == null || object == Material.LAVA && !this.c(player, block6, d3)) {
                    this.b(vP2, l2, false);
                    this.ca(player);
                    return false;
                }
                block2 = block6;
                vP2.dGR = block6;
                vP2.dGU = l2 + 160L;
            }
        }
        if ((vR2 == vR.S_HOLD_LAVA || vR2 == vR.WEB_LAVA || vR2 == vR.RE_LAVA) && this.a(ud2.mY(), vP2)) {
            this.b(vP2, l2, true);
            this.ca(player);
            return false;
        }
        if (this.a(vR2) && !this.dDb.av(block2)) {
            this.a(vP2, vR2, block2, l2);
            this.b(vP2, l2, false);
            vP2.dGj = Math.max(vP2.dGj, l2 + 350L);
            this.ca(player);
            return false;
        }
        if (vP2.dGW && this.a(player, player2, vP2, vR2, block2)) {
            this.a(vP2, vR2, block2, l2);
            this.b(vP2, l2, false);
            this.ca(player);
            return false;
        }
        this.a(ud2, player, player2, nM2, vP2, vR2, l2);
        if (l2 < vP2.dGS) {
            return true;
        }
        if (!this.a(player, vR2)) {
            this.a(vP2, vR2, block2, l2);
            this.b(vP2, l2, false);
            this.ca(player);
            return false;
        }
        object = this.a(ud2.mY(), player, vR2, block2);
        if (object == null) {
            this.a(vP2, vR2, block2, l2);
            this.b(vP2, l2, false);
            this.ca(player);
            return false;
        }
        if (!vP2.dGW) {
            vP2.dGW = true;
            vP2.dGX = vR2;
            vP2.dGY = block2;
            vP2.dGZ = Math.min(vP2.dGT, vr.ai(l2, this.bi(nM2)));
            vP2.dHa = vP2.dEk == null ? 0L : vP2.dEk.Rc();
        }
        block = ((vX)object).Ge();
        boolean bl8 = this.dDb.a(player, (vX)object);
        vs vs2 = vr.a(true, false, true, true, bl8, l2, vP2.dGZ);
        if (vs2 == vs.AIM) {
            double d5 = vP2.dDW.a(player, (Location)block, nM2.vz(), l2, vo.UTILITY);
            if (d5 <= this.bq(nM2) + 1.5) {
                vP2.dDW.d(player, (Location)block, this.bq(nM2) + 1.5);
            }
            bl8 = this.dDb.a(player, (vX)object);
            vs2 = vr.a(true, false, true, true, bl8, l2, vP2.dGZ);
        }
        if (vs2 == vs.AIM) {
            return true;
        }
        if (vs2 != vs.EXECUTE) {
            this.a(vP2, vR2, block2, l2);
            this.b(vP2, l2, false);
            this.ca(player);
            return false;
        }
        this.at(player, nM2);
        switch (vR2.ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: 
            case 4: 
            case 5: 
            case 10: {
                boolean bl9 = this.dDb.a(ud2.mY(), player, block2, Material.COBWEB, Material.COBWEB, 440L);
                break;
            }
            case 8: 
            case 11: {
                boolean bl9 = this.dDb.a(ud2.mY(), player, block2, Material.OAK_PLANKS, Material.OAK_PLANKS, 360L);
                break;
            }
            case 2: 
            case 3: 
            case 7: {
                boolean bl9 = this.dDb.a(ud2.mY(), player, block2, Material.LAVA_BUCKET, 220L);
                break;
            }
            case 9: {
                boolean bl9 = this.dDb.a(ud2.mY(), player, block2, Material.WATER_BUCKET, 180L);
                break;
            }
            case 6: {
                boolean bl9 = this.dDb.a(ud2.mY(), player, block2, Material.WATER, Material.WATER_BUCKET);
                break;
            }
            case 0: {
                boolean bl9 = bl2 = false;
            }
        }
        if (!bl2) {
            this.a(vP2, vR2, block2, l2);
            this.b(vP2, l2, false);
            if (vR2 == vR.WEB_LAVA || vR2 == vR.S_HOLD_LAVA) {
                vP2.dGj = Math.max(vP2.dGj, l2 + 550L);
            }
            this.ca(player);
            return false;
        }
        player.swingMainHand();
        vP2.dGq = 0;
        vP2.dGp = 0;
        vP2.cAC = l2 + this.bn(nM2);
        if (vR2 == vR.DRAIN_WATER) {
            Block block7;
            vP2.dHf = l2;
            this.b(block2.getLocation(), Sound.ITEM_BUCKET_FILL, 0.76f, 1.0f);
            if (!this.a(ud2.mY(), vP2) && nM2.vF() && this.w(player, Material.LAVA_BUCKET) && (block7 = this.a(player, vP2, player2, Material.LAVA)) != null) {
                vP2.dGQ = vR.RE_LAVA;
                vP2.dGR = block7;
                vP2.dGS = l2 + ThreadLocalRandom.current().nextLong(75L, 166L);
                vP2.dGT = vP2.dGS + 480L;
                vP2.dGV = l2;
                vP2.dIj = true;
                return true;
            }
            if (vP2.dIg != null) {
                vP2.dIi = l2 + this.c(nM2.vz(), true);
            }
            this.b(vP2, l2, true);
            vP2.dHx = l2 + ThreadLocalRandom.current().nextLong(55L, 116L);
            return true;
        }
        if (vR2 == vR.S_HOLD_WEB || vR2 == vR.FRONT_WEB || vR2 == vR.WEB_DRAIN || vR2 == vR.HEAD_WEB) {
            Block block8;
            vP2.dHc = l2;
            if (this.b(this.i(player2, vP2), this.ar(block2)) > 1.0E-6) {
                vP2.dHg = block2;
                vP2.dHh = l2;
            }
            if (vR2 == vR.S_HOLD_WEB) {
                this.a(ud2, player, player2, nM2, vP2, block2, l2);
            }
            this.b(block2.getLocation(), Sound.BLOCK_COBWEB_PLACE, 0.75f, 1.0f);
            if (vR2 == vR.HEAD_WEB && this.w(player, Material.OAK_PLANKS) && (block8 = this.c(vP2, player2, block2)) != null) {
                vP2.dGQ = vR.HEAD_WEB_BLOCK;
                vP2.dGR = block8;
                vP2.dGS = l2 + ThreadLocalRandom.current().nextLong(105L, 245L);
                vP2.dGT = vP2.dGS + 420L;
                return true;
            }
        } else if (vR2 == vR.S_HOLD_LAVA || vR2 == vR.WEB_LAVA || vR2 == vR.RE_LAVA) {
            Block block9;
            vP2.dHd = l2;
            this.a(vP2, block2, Material.LAVA, Material.LAVA_BUCKET, vA.TRAP, l2, ThreadLocalRandom.current().nextLong(300L, 1001L));
            this.b(block2.getLocation(), Sound.ITEM_BUCKET_EMPTY_LAVA, 0.75f, 1.0f);
            if (vR2 == vR.WEB_LAVA) {
                vP2.dHi = vS.LAVA_PRESSURE;
                if (vP2.dHj == null || vP2.dHj.getType() != Material.COBWEB) {
                    vP2.dHj = this.g(vP2, player2);
                }
                vP2.dHk = block2;
                vP2.dHl = vP2.dHv;
                vP2.dHn = false;
                this.b(vP2, l2, true);
                this.ca(player);
                return true;
            }
            if (vR2 == vR.RE_LAVA && vP2.dIj) {
                this.g(vP2);
            }
            if ((block9 = this.a(player, vP2, player2)) != null) {
                boolean bl10;
                boolean bl11 = bl10 = this.x(player, Material.COBWEB) <= 1 && this.w(player, Material.OAK_PLANKS);
                if (nM2.vH() && this.w(player, Material.COBWEB) && !bl10) {
                    vP2.dGQ = vR.FRONT_WEB;
                    vP2.dGR = block9;
                    vP2.dGV = l2;
                } else if (this.w(player, Material.OAK_PLANKS)) {
                    vP2.dGQ = vR.LAVA_BLOCK;
                    vP2.dGR = block9;
                } else {
                    this.b(vP2, l2, true);
                    this.ca(player);
                    return true;
                }
                vP2.dGS = l2 + this.bo(nM2);
                vP2.dGT = vP2.dGS + 520L;
                return true;
            }
        } else if (vR2 == vR.WATER_DUNK) {
            vP2.dHe = l2;
            this.a(vP2, block2, Material.WATER, Material.WATER_BUCKET, vA.SEPARATION, l2, ThreadLocalRandom.current().nextLong(200L, 351L));
            this.b(block2.getLocation(), Sound.ITEM_BUCKET_EMPTY, 0.75f, 1.0f);
        }
        this.b(vP2, l2, true);
        this.ca(player);
        return true;
    }

    private void a(ud ud2, Player player, Player player2, nM nM2, vP vP2, vR vR2, long l2) {
        if (vP2.dGW || vR2 == vR.DRAIN_WATER) {
            this.a(ud2, player, player2, nM2, vP2, vH.STILL, l2, 1.0);
        } else if (vR2 == vR.S_HOLD_WEB || vR2 == vR.S_HOLD_LAVA || vR2 == vR.WATER_DUNK) {
            boolean bl2;
            double d2 = vP2.dGR == null ? Double.POSITIVE_INFINITY : this.a(player.getEyeLocation(), vP2.dGR);
            boolean bl3 = bl2 = this.a(vR2) && vP2.dGR != null && !this.c(player, vP2.dGR, 1.02);
            vH vH2 = d2 > 4.1 ? vH.APPROACH : (bl2 ? vH.RETREAT : vH.STRAFE);
            this.a(ud2, player, player2, nM2, vP2, vH2, l2, vH2 == vH.STRAFE ? 0.36 : 0.64);
        } else {
            this.a(ud2, player, player2, nM2, vP2, vH.STRAFE, l2, 0.42);
        }
    }

    private boolean a(Player player, vR vR2) {
        Material material = switch (vR2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 1, 4, 5, 10 -> Material.COBWEB;
            case 8, 11 -> Material.OAK_PLANKS;
            case 2, 3, 7 -> Material.LAVA_BUCKET;
            case 9 -> Material.WATER_BUCKET;
            case 6 -> Material.BUCKET;
            case 0 -> null;
        };
        return material != null && this.v(player, material);
    }

    private vX a(int n2, Player player, vR vR2, Block block) {
        return switch (vR2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 1, 4, 5, 10 -> this.dDb.b(n2, player, block, Material.COBWEB, Material.COBWEB);
            case 8, 11 -> this.dDb.b(n2, player, block, Material.OAK_PLANKS, Material.OAK_PLANKS);
            case 2, 3, 7 -> this.dDb.d(n2, player, block, Material.LAVA_BUCKET);
            case 9 -> this.dDb.d(n2, player, block, Material.WATER_BUCKET);
            case 6 -> this.dDb.c(n2, player, block, Material.WATER, Material.WATER_BUCKET);
            case 0 -> null;
        };
    }

    private long bi(nM nM2) {
        return switch (nM2.vz()) {
            case 0 -> 420L;
            case 1 -> 360L;
            case 2 -> 320L;
            default -> 280L;
        };
    }

    private boolean a(Player player, Player player2, vP vP2, vR vR2, Block block) {
        int n2;
        int n3;
        int n4;
        boolean bl2;
        if (vP2.dEk == null || block == null || vP2.dEk.Rc() <= vP2.dHa) {
            return false;
        }
        Block block2 = switch (vR2.ordinal()) {
            case 1 -> this.a(player, vP2, player2, Material.COBWEB);
            case 2, 7 -> this.a(player, vP2, player2, Material.LAVA);
            case 4 -> this.a(player, vP2, player2);
            case 9 -> this.a(vP2, player, player2);
            default -> block;
        };
        boolean bl3 = bl2 = vR2 == vR.S_HOLD_WEB || vR2 == vR.S_HOLD_LAVA || vR2 == vR.RE_LAVA || vR2 == vR.FRONT_WEB || vR2 == vR.WATER_DUNK;
        if (!bl2) {
            return false;
        }
        if (vr.a(true, block2 != null, n4 = block2 == null ? 0 : block2.getX() - block.getX(), n3 = block2 == null ? 0 : block2.getY() - block.getY(), n2 = block2 == null ? 0 : block2.getZ() - block.getZ())) {
            return true;
        }
        Material material = vR2 == vR.S_HOLD_WEB ? Material.COBWEB : (vR2 == vR.S_HOLD_LAVA || vR2 == vR.RE_LAVA ? Material.LAVA : null);
        return material != null && this.a(vP2, player2, material, block) < 0.1;
    }

    private double a(vP vP2, Player player, Material material, Block block) {
        if (vP2 == null || player == null || block == null || vP2.dEk == null) {
            return 0.0;
        }
        BoundingBox boundingBox = this.i(player, vP2);
        Vector vector = this.c(vP2);
        Vector vector2 = vP2.dEs.clone().setY(0.0);
        int n2 = this.a(vP2, material, vP2.dEd);
        int n3 = vP2.dEa.g0(vP2.dEd);
        int n4 = Math.max(0, n2 - 1 - n3);
        int n5 = Math.min(10, n2 + (material == Material.COBWEB ? 3 : 2) + n3);
        BoundingBox boundingBox2 = this.ar(block);
        double d2 = 0.0;
        for (int i2 = n4; i2 <= n5; ++i2) {
            BoundingBox boundingBox3 = this.a(player.getWorld(), boundingBox, vector, vector2, i2);
            double d3 = this.e(boundingBox3);
            if (!(d3 > 1.0E-9)) continue;
            d2 = Math.max(d2, this.b(boundingBox3, boundingBox2) / d3);
        }
        return d2;
    }

    private void j(vP vP2) {
        vP2.dGW = false;
        vP2.dGX = vR.NONE;
        vP2.dGY = null;
        vP2.dGZ = 0L;
        vP2.dHa = 0L;
    }

    private void b(vP vP2, long l2, boolean bl2) {
        vR vR2 = vP2.dGQ;
        this.j(vP2);
        vP2.dGQ = vR.NONE;
        vP2.dGR = null;
        vP2.dGS = 0L;
        vP2.dGT = 0L;
        vP2.dGU = 0L;
        vP2.dGV = 0L;
        if (!bl2 && vR2 == vR.RE_LAVA && vP2.dIj) {
            vP2.dIj = false;
        }
        if (!bl2 && vR2 == vR.WEB_LAVA) {
            this.h(vP2);
        }
        if (!bl2) {
            vP2.cAC = Math.max(vP2.cAC, l2 + ThreadLocalRandom.current().nextLong(320L, 720L));
        }
    }

    private boolean a(vR vR2) {
        return vR2 == vR.S_HOLD_LAVA || vR2 == vR.WEB_LAVA || vR2 == vR.RE_LAVA;
    }

    private void a(vP vP2, vR vR2, Block block, long l2) {
        if (vR2 == null || vR2 == vR.NONE || block == null) {
            return;
        }
        vP2.dIz = vR2;
        vP2.dIy = block;
        vP2.dIA = l2 + ThreadLocalRandom.current().nextLong(420L, 701L);
    }

    private boolean b(vP vP2, vR vR2, Block block, long l2) {
        if (l2 >= vP2.dIA) {
            vP2.dIz = vR.NONE;
            vP2.dIy = null;
            vP2.dIA = 0L;
            return false;
        }
        return vP2.dIz == vR2 && vP2.dIy != null && vP2.dIy.equals((Object)block);
    }

    private double g(nM nM2, boolean bl2) {
        double d2 = switch (nM2.vz()) {
            case 0 -> 0.28;
            case 1 -> 0.5;
            case 2 -> 0.74;
            default -> 0.94;
        };
        return bl2 ? d2 : d2 * 0.7;
    }

    private int bj(nM nM2) {
        return switch (nM2.vA()) {
            case 0 -> 3;
            case 1 -> 2;
            case 2 -> 1;
            default -> 0;
        };
    }

    private long bk(nM nM2) {
        int n2 = nM2.vL();
        return Math.max(450L, 2100L - (long)n2 * 15L);
    }

    private long bl(nM nM2) {
        int n2 = nM2.vM();
        return Math.max(500L, 2800L - (long)n2 * 23L);
    }

    private long bm(nM nM2) {
        int n2 = nM2.vM();
        return Math.max(900L, 3200L - (long)n2 * 23L);
    }

    private long bn(nM nM2) {
        return switch (nM2.vA()) {
            case 0 -> ThreadLocalRandom.current().nextLong(1050L, 1751L);
            case 1 -> ThreadLocalRandom.current().nextLong(850L, 1451L);
            case 2 -> ThreadLocalRandom.current().nextLong(625L, 1151L);
            default -> ThreadLocalRandom.current().nextLong(450L, 901L);
        };
    }

    private long bo(nM nM2) {
        if (nM2.vz() >= 3 && nM2.vA() >= 2) {
            return ThreadLocalRandom.current().nextLong(100L, 251L);
        }
        if (nM2.vz() >= 2) {
            return ThreadLocalRandom.current().nextLong(140L, 321L);
        }
        return ThreadLocalRandom.current().nextLong(210L, 471L);
    }

    private long bp(nM nM2) {
        if (nM2.vz() >= 3 && nM2.vA() >= 2) {
            return ThreadLocalRandom.current().nextLong(100L, 251L);
        }
        if (nM2.vz() >= 2) {
            return ThreadLocalRandom.current().nextLong(140L, 301L);
        }
        return ThreadLocalRandom.current().nextLong(210L, 421L);
    }

    private double bq(nM nM2) {
        return switch (nM2.vz()) {
            case 0 -> 8.0;
            case 1 -> 5.8;
            case 2 -> 4.0;
            default -> 2.8;
        };
    }

    private boolean aa(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        Block block = this.a(player, vP2, player2, l2);
        double d2 = this.b(vP2, player, player2);
        if (this.f(vP2, player2) == null || d2 > 4.5 || !this.f(player, player2, vP2)) {
            this.k(vP2);
            return false;
        }
        if (block == null) {
            this.k(vP2);
            if (l2 >= vP2.dIr) {
                vP2.dFi *= -1;
                vP2.dIr = l2 + ThreadLocalRandom.current().nextLong(280L, 481L);
            }
            this.a(vP2, vE.PRESSURE, l2, 220L);
            this.a(ud2, player, player2, nM2, vP2, d2 > 3.7 ? vH.APPROACH : vH.FLANK, l2, 0.82);
            return true;
        }
        return this.a(ud2, player, player2, nM2, vP2, block, l2, d2 > 3.7 ? vH.APPROACH : vH.STRAFE, vE.PRESSURE);
    }

    private boolean a(ud ud2, Player player, Player player2, nM nM2, vP vP2, Block block, long l2, vH vH2, vE vE2) {
        if (vP2.dIo == null || !vP2.dIo.equals((Object)block) || vP2.dIo.getType() != Material.COBWEB) {
            this.k(vP2);
            vP2.dIo = block;
            vP2.dIs = l2 + this.c(nM2.vz(), true);
            long l3 = switch (nM2.vz()) {
                case 0 -> ThreadLocalRandom.current().nextLong(130L, 261L);
                case 1 -> ThreadLocalRandom.current().nextLong(80L, 181L);
                case 2 -> ThreadLocalRandom.current().nextLong(35L, 121L);
                default -> ThreadLocalRandom.current().nextLong(0L, 81L);
            };
            vP2.dIt = vP2.dIs + 400L + l3;
            vP2.dIu = vP2.dIt + 650L;
            vP2.dIw = vP2.dIs;
        }
        this.a(vP2, vE2, l2, 220L);
        this.ai(ud2);
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        this.at(player, nM2);
        this.ca(player);
        Location location = this.dDb.d(player, block);
        if (location == null && vE2 == vE.RECOVER && player.getBoundingBox().overlaps(this.ar(block))) {
            location = block.getLocation().add(0.5, 0.5, 0.5);
        }
        if (location == null) {
            this.a(ud2, player, player2, nM2, vP2, vH2, l2, 1.0);
            if (l2 >= vP2.dIu) {
                this.b(vP2, block, l2);
                this.k(vP2);
                if (vE2 == vE.PRESSURE) {
                    vP2.dGj = Math.max(vP2.dGj, l2 + 450L);
                    return false;
                }
                vP2.dIL = l2 + 100L;
                this.a(ud2, player, player2, nM2, vP2, vH.FLANK, l2, 0.55);
            }
            return true;
        }
        double d2 = vP2.dDW.a(player, location, nM2.vz(), l2, vo.UTILITY);
        this.a(ud2, player, player2, nM2, vP2, vH2, l2, 1.0);
        if (l2 < vP2.dIs) {
            return true;
        }
        if (d2 > this.bq(nM2) + 0.8) {
            if (l2 < vP2.dIu) {
                vP2.dIs += 50L;
                vP2.dIt += 50L;
            } else {
                if (vE2 == vE.PRESSURE) {
                    this.b(vP2, block, l2);
                    this.k(vP2);
                    vP2.dGj = Math.max(vP2.dGj, l2 + 450L);
                    return false;
                }
                this.k(vP2);
                vP2.dIL = l2 + 100L;
                this.a(ud2, player, player2, nM2, vP2, vH.FLANK, l2, 0.55);
            }
            return true;
        }
        float f2 = (float)Math.min(0.99, (double)(l2 - vP2.dIs) / (double)Math.max(1L, vP2.dIt - vP2.dIs));
        this.dDb.a(block, f2, (Entity)player);
        if (l2 >= vP2.dIw) {
            player.swingMainHand();
            vP2.dIw = l2 + ThreadLocalRandom.current().nextLong(175L, 276L);
        }
        if (l2 >= vP2.dIt) {
            player.swingMainHand();
            if (this.dDb.c(ud2.mY(), player, block, Material.COBWEB)) {
                this.dDb.a(block, 0.0f, (Entity)player);
                this.k(vP2);
                vP2.cAC = l2 + ThreadLocalRandom.current().nextLong(180L, 361L);
                if (vE2 == vE.PRESSURE) {
                    vP2.dIx = l2 + ThreadLocalRandom.current().nextLong(520L, 751L);
                }
            } else {
                ++vP2.dIv;
                if (vP2.dIv >= 2 || l2 >= vP2.dIu) {
                    this.b(vP2, block, l2);
                    this.k(vP2);
                    if (vE2 == vE.PRESSURE) {
                        vP2.dGj = Math.max(vP2.dGj, l2 + 450L);
                        return false;
                    }
                    vP2.dIL = l2 + 100L;
                    this.a(ud2, player, player2, nM2, vP2, vH.FLANK, l2, 0.55);
                } else {
                    vP2.dIs = l2 + ThreadLocalRandom.current().nextLong(100L, 201L);
                    vP2.dIt = vP2.dIs + 400L;
                }
            }
        }
        return true;
    }

    private void k(vP vP2) {
        vP2.dIo = null;
        vP2.dIs = 0L;
        vP2.dIt = 0L;
        vP2.dIu = 0L;
        vP2.dIv = 0;
        vP2.dIw = 0L;
    }

    private void b(vP vP2, Block block, long l2) {
        vP2.dIp = block;
        vP2.dIq = l2 + ThreadLocalRandom.current().nextLong(450L, 751L);
        vP2.dIr = l2 + ThreadLocalRandom.current().nextLong(260L, 421L);
        vP2.dFi *= -1;
    }

    private boolean ab(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        boolean bl2;
        double d2;
        Block block;
        boolean bl3;
        boolean bl4;
        boolean bl5;
        Block block2;
        boolean bl6;
        vK vK2 = this.bX(player);
        boolean bl7 = bl6 = player.getFireTicks() > 0 || this.ce(player);
        if (vK2 != null && vP2.dFR != null) {
            this.e(vP2);
        } else if (bl6 && vP2.dFR != null && this.a(ud2, player, nM2, vP2, l2) != null) {
            this.e(vP2);
        }
        boolean bl8 = vl.i(vP2.dEG == vQ.EAT_GAPPLE, vP2.dEO);
        if (bl8 && (bl6 || vK2 != null)) {
            return false;
        }
        if (vP2.dEG != vQ.NONE && (vK2 != null || bl6)) {
            this.g(player, nM2, vP2, l2);
        }
        if ((vK2 != null || bl6) && vP2.dGk > 0L) {
            this.a(player, vP2, false, l2);
        }
        Block block3 = block2 = vK2 == null ? null : vK2.Dv();
        if (block2 != null) {
            Block block4;
            long l3;
            double d3;
            Location location;
            boolean bl9;
            boolean bl10;
            boolean bl11;
            boolean bl12;
            boolean bl13 = bl12 = vK2.Ra() != null;
            if (bl12 && (vP2.dIP == null || !vP2.dIP.equals((Object)vK2.Ra()))) {
                vP2.dIP = vK2.Ra();
                vP2.dIQ = false;
            }
            boolean bl14 = bl11 = vK2.Rb() > 0.08 || vP2.dIM && vK2.Rb() >= 0.04;
            if (bl11) {
                vP2.dIM = true;
            } else if (vK2.Rb() < 0.04) {
                vP2.dIM = false;
            }
            boolean bl15 = bl10 = !bl12 && !bl11 && vK2.Rb() <= 0.08 && qh.am((Entity)player);
            if (bl10) {
                vP2.dIK = 0L;
                vP2.dIL = 0L;
                this.a(vP2, vE.RECOVER, l2, 180L);
                if (vP2.dIO == 0L) {
                    vP2.dIO = l2;
                }
                vP2.dIN = block2;
                if (l2 - vP2.dIO < 300L) {
                    if (!this.a(ud2, player, nM2, vP2, vK2, l2)) {
                        this.a(ud2, player, player2, nM2, vP2, vH.STILL, l2, 1.0);
                    }
                    return true;
                }
                this.a(vP2, l2, false);
                if (vP2.dGQ != vR.NONE) {
                    this.b(vP2, l2, false);
                }
                return this.a(ud2, player, player2, nM2, vP2, block2, l2, vH.STILL, vE.RECOVER);
            }
            vP2.dIN = null;
            vP2.dIO = 0L;
            this.at(player, nM2);
            this.a(vP2, l2, false);
            if (vP2.dGQ != vR.NONE) {
                this.b(vP2, l2, false);
            }
            if (vP2.dEG != vQ.NONE) {
                this.g(player, nM2, vP2, l2);
            }
            if (vP2.dIK == 0L) {
                vP2.dIK = l2;
                vP2.dIL = l2 + this.c(nM2.vz(), bl12);
            }
            this.a(vP2, vE.RECOVER, l2, 350L);
            double d4 = this.b(vP2, player, player2);
            if (bl12 && !vP2.dIQ) {
                vP2.dIQ = true;
                if (d4 <= 3.05 && this.c(player, player2, vP2)) {
                    this.ca(player);
                    if (this.h(player, vP2, l2) && this.a(player, player2, nM2, vP2, l2, false, true)) {
                        return true;
                    }
                }
            }
            boolean bl16 = !bl12 && this.a(player, player2, vP2) && nM2.vJ() && this.cc(player);
            boolean bl17 = bl9 = bl16 ? this.f(vP2, l2) : this.h(player, vP2, l2);
            if (!bl12 && d4 <= 3.05 && bl9 && l2 - vP2.dIK < 850L && (location = this.a(player, player2, vP2, 0)) != null && (d3 = vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE)) <= this.d(nM2, d4) + 1.5) {
                boolean bl18 = bl16;
                if (bl18) {
                    this.cb(player);
                } else {
                    this.ca(player);
                }
                if (this.a(player, player2, nM2, vP2, l2, bl18, true)) {
                    return true;
                }
            }
            if (vP2.dHr == vA.WEB_ESCAPE && vP2.dHo != null) {
                boolean bl19;
                boolean bl20 = bl19 = vP2.dHo.getType() == Material.WATER && this.dDb.a(ud2.mY(), vP2.dHo);
                if (!bl19) {
                    this.n(vP2);
                } else if (l2 - vP2.dHs <= (bl12 ? 300L : 550L)) {
                    if (vP2.dHy != null && vP2.dHy.getType() == Material.COBWEB) {
                        vP2.dHt = 0L;
                    }
                    this.b(ud2, player, vP2, vP2.dHo, l2);
                    return true;
                }
            }
            if (nM2.vG() && vP2.dHr != vA.WEB_ESCAPE && !this.w(player, Material.WATER_BUCKET) && this.k(player, Material.WATER_BUCKET)) {
                this.a(player, Material.WATER_BUCKET, 7);
            }
            boolean bl21 = false;
            long l4 = l3 = bl12 ? 150L : 350L;
            if (nM2.vG() && l2 - vP2.dHe >= 150L && this.w(player, Material.WATER_BUCKET) && l2 >= vP2.dIL && l2 - vP2.dIL < l3 && (block4 = this.f(block2, player)) != null && this.v(player, Material.WATER_BUCKET)) {
                Location location2;
                vX vX2 = this.dDb.d(ud2.mY(), player, block4, Material.WATER_BUCKET);
                Location location3 = location2 = vX2 == null ? null : vX2.Ge();
                if (location2 == null) {
                    vP2.dII = block4;
                    vP2.dIJ = l2 + 260L;
                    this.ca(player);
                } else {
                    bl21 = true;
                    double d5 = vP2.dDW.a(player, location2, nM2.vz(), l2, vo.UTILITY);
                    if (d5 <= this.bq(nM2) + 1.5) {
                        vP2.dDW.d(player, location2, this.bq(nM2) + 1.5);
                    }
                    if (this.dDb.a(player, vX2)) {
                        if (this.dDb.a(ud2.mY(), player, block4, Material.WATER_BUCKET, 180L)) {
                            vP2.dHe = l2;
                            player.swingMainHand();
                            this.a(vP2, block4, Material.WATER, Material.WATER_BUCKET, vA.WEB_ESCAPE, l2, ThreadLocalRandom.current().nextLong(50L, 101L));
                            vP2.dHy = block2;
                            this.b(block4.getLocation(), Sound.ITEM_BUCKET_EMPTY, 0.75f, 1.0f);
                            this.ca(player);
                            return true;
                        }
                        bl21 = false;
                        vP2.dII = block4;
                        vP2.dIJ = l2 + 320L;
                        this.ca(player);
                    }
                }
            }
            if (bl21 && l2 - vP2.dIL < l3) {
                this.a(ud2, player, player2, nM2, vP2, vH.STILL, l2, 1.0);
                return true;
            }
            if (l2 >= vP2.dIL) {
                return this.a(ud2, player, player2, nM2, vP2, block2, l2, vH.STILL, vE.RECOVER);
            }
            this.a(ud2, player, player2, nM2, vP2, vH.STILL, l2, 1.0);
            return true;
        }
        vP2.dIM = false;
        vP2.dIN = null;
        vP2.dIO = 0L;
        vP2.dIP = null;
        vP2.dIQ = false;
        vP2.dIK = 0L;
        vP2.dIL = 0L;
        boolean bl22 = bl5 = player.getFireTicks() > 0 || this.ce(player);
        if (!bl5) {
            vP2.dIG = 0L;
            vP2.dIH = 0L;
            vP2.dII = null;
            vP2.dIJ = 0L;
            return false;
        }
        if (vP2.dEG != vQ.NONE) {
            this.g(player, nM2, vP2, l2);
        }
        this.a(vP2, l2, false);
        if (vP2.dGQ != vR.NONE) {
            this.b(vP2, l2, false);
        }
        this.g(player, vP2, l2);
        this.f(player, vP2);
        this.at(player, nM2);
        this.a(vP2, vE.RECOVER, l2, 300L);
        boolean bl23 = bl4 = player.getHealth() + player.getAbsorptionAmount() <= 6.0;
        if (vP2.dIG == 0L) {
            vP2.dIG = l2;
            vP2.dIH = l2 + this.c(nM2.vz(), bl4);
        }
        if (vP2.dHr == vA.EXTINGUISH && vP2.dHo != null) {
            boolean bl24;
            Block block5 = vP2.dHo;
            boolean bl25 = bl24 = block5.getType() == Material.WATER && this.dDb.a(ud2.mY(), block5);
            if (bl24 && l2 - vP2.dHs <= 700L && l2 < vP2.dHv) {
                vP2.dHt = 0L;
                this.b(ud2, player, vP2, block5, l2);
                return true;
            }
            if (bl24) {
                vP2.dII = block5;
                vP2.dIJ = l2 + ThreadLocalRandom.current().nextLong(350L, 501L);
                vP2.dHr = vA.SEPARATION;
                vP2.dHu = l2;
                vP2.dHv = l2 + 550L;
                if (this.ad(ud2, player, player2, nM2, vP2, l2)) {
                    return true;
                }
            }
            this.n(vP2);
        }
        if (vP2.dHr == vA.SEPARATION && vP2.dHo != null && vP2.dII != null && vP2.dHo.equals((Object)vP2.dII)) {
            if (l2 < vP2.dHv) {
                if (this.ad(ud2, player, player2, nM2, vP2, l2)) {
                    return true;
                }
                this.n(vP2);
            }
            this.n(vP2);
        }
        if (nM2.vG() && !this.w(player, Material.WATER_BUCKET) && this.k(player, Material.WATER_BUCKET)) {
            this.a(player, Material.WATER_BUCKET, 7);
        }
        boolean bl26 = bl3 = nM2.vG() && this.w(player, Material.WATER_BUCKET) && l2 - vP2.dHe >= 100L && l2 >= vP2.dIH;
        if (bl3 && (block = this.j(player, vP2, l2)) != null && this.v(player, Material.WATER_BUCKET)) {
            Location location;
            vX vX3 = this.dDb.d(ud2.mY(), player, block, Material.WATER_BUCKET);
            Location location4 = location = vX3 == null ? null : vX3.Ge();
            if (location == null) {
                vP2.dII = block;
                vP2.dIJ = l2 + 260L;
                this.ca(player);
            } else {
                this.a(ud2, player, player2, nM2, vP2, vH.STILL, l2, 1.0);
                d2 = vP2.dDW.a(player, location, nM2.vz(), l2, vo.UTILITY);
                if (d2 <= this.bq(nM2) + 1.2) {
                    vP2.dDW.d(player, location, this.bq(nM2) + 1.2);
                }
                if (!this.dDb.a(player, vX3)) {
                    return true;
                }
                if (this.dDb.a(ud2.mY(), player, block, Material.WATER_BUCKET, 180L)) {
                    vP2.dHe = l2;
                    player.swingMainHand();
                    this.a(vP2, block, Material.WATER, Material.WATER_BUCKET, vA.EXTINGUISH, l2, ThreadLocalRandom.current().nextLong(50L, 101L));
                    this.b(block.getLocation(), Sound.ITEM_BUCKET_EMPTY, 0.8f, 1.0f);
                    this.ca(player);
                    return true;
                }
                vP2.dII = block;
                vP2.dIJ = l2 + ThreadLocalRandom.current().nextLong(220L, 361L);
                this.ca(player);
            }
        }
        double d6 = player.getHealth() + player.getAbsorptionAmount();
        boolean bl27 = bl2 = vP2.dIk != vC.NONE || d6 <= 14.0 || d6 <= 16.0 && l2 - vP2.cAn < 1750L;
        if (bl2 && nM2.vI() && this.k(player, Material.GOLDEN_APPLE) && (vP2.dIk != vC.NONE || this.f(player, vP2, l2)) && this.a(ud2, player, nM2, vP2, l2) == null) {
            this.e(vP2);
            return false;
        }
        if (vP2.dFR != null && this.n(ud2, player, player2, nM2, vP2, l2)) {
            return true;
        }
        d2 = this.b(vP2, player, player2);
        Location location = this.a(player, player2, vP2, 0);
        if (l2 >= vP2.dIH && d2 <= 3.23 && location != null && vP2.dEk != null && vP2.dEk.Rg()) {
            boolean bl28;
            double d7 = vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
            this.a(ud2, player, player2, nM2, vP2, d2 < 1.85 ? vH.RETREAT : vH.STRAFE, l2, bl4 ? 0.9 : 0.72);
            boolean bl29 = this.a(player, player2, vP2) && nM2.vJ() && this.cc(player);
            boolean bl30 = bl28 = bl29 ? this.f(vP2, l2) : this.h(player, vP2, l2);
            if (d2 <= 3.05 && bl28 && d7 <= this.d(nM2, d2) + 1.25) {
                if (bl29) {
                    this.cb(player);
                } else {
                    this.ca(player);
                }
                this.a(player, player2, nM2, vP2, l2, bl29, true);
            }
            return true;
        }
        if (l2 < vP2.dIH) {
            this.a(ud2, player, player2, nM2, vP2, vH.STILL, l2, 1.0);
        } else {
            Location location5 = this.a(player, player2, vP2, 0);
            if (location5 != null) {
                vP2.dDW.a(player, location5, nM2.vz(), l2, vo.MELEE);
            }
            this.a(ud2, player, player2, nM2, vP2, vH.STRAFE, l2, bl4 ? 0.82 : 0.58);
        }
        return true;
    }

    private Block a(ud ud2, Player player, nM nM2, vP vP2, long l2) {
        if (vP2.dHr == vA.EXTINGUISH && vP2.dHo != null && vP2.dHo.getType() == Material.WATER && this.dDb.a(ud2.mY(), vP2.dHo)) {
            return vP2.dHo;
        }
        if (!nM2.vG() || l2 - vP2.dHe < 100L || !this.w(player, Material.WATER_BUCKET)) {
            return null;
        }
        return this.j(player, vP2, l2);
    }

    private boolean b(ud ud2, Player player, nM nM2, vP vP2, long l2) {
        boolean bl2 = qh.am((Entity)player);
        if (bl2 || this.z0(player)) {
            this.l(vP2);
            if (this.z0(player)) {
                this.o(vP2);
            }
            return false;
        }
        if (vl.i(vP2.dEG == vQ.EAT_GAPPLE, vP2.dEO) || !nM2.vG() || player.getWorld().isUltraWarm() || vP2.dHo != null || !this.w(player, Material.WATER_BUCKET) || player.getFallDistance() < 1.15f || player.getVelocity().getY() > -0.2) {
            return false;
        }
        vz vz2 = this.v(player, 64);
        if (vz2 == null || !vi.a(player.getFallDistance(), player.getVelocity().getY(), vz2.QV(), nM2.vz())) {
            return false;
        }
        if (vP2.dFp == null || vP2.dFp.getWorld() != player.getWorld() || !this.aq(vP2.dFp)) {
            vP2.dFp = vz2.QU();
        }
        Block block = vP2.dFp;
        double d2 = player.getLocation().getY() - (double)block.getY();
        this.q(player, block);
        this.at(player, nM2);
        if (!this.v(player, Material.WATER_BUCKET)) {
            this.l(vP2);
            return false;
        }
        vX vX2 = this.dDb.d(ud2.mY(), player, block, Material.WATER_BUCKET);
        Location location = vX2 != null ? vX2.Ge() : block.getLocation().add(0.5, 0.02, 0.5);
        double d3 = vP2.dDW.a(player, location, nM2.vz(), l2, vo.UTILITY);
        if (d3 <= this.bq(nM2) + 2.0) {
            vP2.dDW.d(player, location, this.bq(nM2) + 2.0);
        }
        if (!vi.b(vz2.QV(), d2) || vX2 == null || !this.dDb.a(player, vX2)) {
            return true;
        }
        if (this.dDb.a(ud2.mY(), player, block, Material.WATER_BUCKET, 180L)) {
            this.a(player, vP2, false, l2);
            this.a(vP2, l2, false);
            if (vP2.dGQ != vR.NONE) {
                this.b(vP2, l2, false);
            }
            if (this.a(ud2.mY(), vP2)) {
                this.n(vP2);
            }
            vP2.dHe = l2;
            player.swingMainHand();
            this.a(vP2, block, Material.WATER, Material.WATER_BUCKET, vA.CLUTCH, l2, ThreadLocalRandom.current().nextLong(70L, 151L));
            this.b(block.getLocation(), Sound.ITEM_BUCKET_EMPTY, 0.8f, 1.0f);
            this.l(vP2);
            this.o(vP2);
            this.ca(player);
            return true;
        }
        return true;
    }

    private vz v(Player player, int n2) {
        World world = player.getWorld();
        Location location = player.getLocation().clone();
        Vector vector = player.getVelocity().clone();
        double d2 = location.getY();
        int n3 = world.getMinHeight();
        for (int i2 = 1; i2 <= n2; ++i2) {
            location.add(vector);
            int n4 = location.getBlockX();
            int n5 = location.getBlockZ();
            if (!world.isChunkLoaded(n4 >> 4, n5 >> 4)) {
                return null;
            }
            int n6 = (int)Math.floor(d2 - 0.02);
            int n7 = Math.max(n3, (int)Math.floor(location.getY() - 0.02));
            for (int i3 = n6; i3 >= n7; --i3) {
                Block block = world.getBlockAt(n4, i3, n5);
                if (!block.getType().isSolid() || this.ag(block.getType())) continue;
                Block block2 = block.getRelative(BlockFace.UP);
                if (this.aq(block2)) {
                    return new vz(block2, i2);
                }
                return null;
            }
            d2 = location.getY();
            vector.setX(vector.getX() * 0.91);
            vector.setZ(vector.getZ() * 0.91);
            vector.setY((vector.getY() - 0.08) * 0.98);
        }
        return null;
    }

    private boolean aq(Block block) {
        return block != null && this.ai(block.getType()) && !block.isLiquid() && block.getRelative(BlockFace.UP).isPassable();
    }

    private void q(Player player, Block block) {
        Vector vector = player.getVelocity();
        Vector vector2 = block.getLocation().add(0.5, 0.0, 0.5).toVector().subtract(player.getLocation().toVector()).setY(0.0);
        double d2 = vector2.length();
        if (d2 > 1.0E-5) {
            vector2.normalize().multiply(Math.min(0.18, d2 * 0.12));
        }
        vector.setX(vector.getX() * 0.88 + vector2.getX() * 0.12);
        vector.setZ(vector.getZ() * 0.88 + vector2.getZ() * 0.12);
        this.c(vector, 0.3);
        player.setVelocity(vector);
        player.setSprinting(false);
        player.setJumping(false);
    }

    private void l(vP vP2) {
        vP2.dFp = null;
    }

    private void a(vP vP2, Block block, Material material, Material material2, vA vA2, long l2, long l3) {
        vP2.dHo = block;
        vP2.dHp = material;
        vP2.dHq = material2;
        vP2.dHr = vA2;
        vP2.dHs = l2;
        vP2.dHt = 0L;
        vP2.dHu = l2 + l3;
        vP2.dHv = vA2 == vA.WEB_ESCAPE || vA2 == vA.EXTINGUISH ? l2 + 2200L : vP2.dHu + 1000L;
        vP2.dHw = 0L;
        vP2.dHy = null;
    }

    private boolean ac(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        Object object;
        boolean bl2;
        if (nM2.vS() || vP2.dHo != null || vP2.dEG != vQ.NONE || vP2.dGQ != vR.NONE || vP2.dHI || vP2.dIk != vC.NONE || player.getFireTicks() > 0 || this.ce(player) || this.bY(player) != null) {
            this.m(vP2);
            return false;
        }
        double d2 = this.b(vP2, player, player2);
        boolean bl3 = bl2 = d2 < 7.0 || this.c(vP2, player, player2, l2) || l2 - vP2.cAn < 900L || this.g(vP2, l2);
        if (bl2) {
            this.m(vP2);
            return false;
        }
        if (vP2.dHz == null) {
            if (l2 < vP2.dHD) {
                return false;
            }
            vP2.dHD = l2 + 450L;
            boolean bl4 = nM2.vG() && this.y(player, Material.WATER_BUCKET) < vP2.dHE;
            boolean bl5 = nM2.vF() && this.y(player, Material.LAVA_BUCKET) < vP2.dHF;
            object = null;
            if (bl4) {
                object = Material.WATER;
            } else if (bl5) {
                object = Material.LAVA;
            }
            if (!(object != null && (this.w(player, Material.BUCKET) || this.k(player, Material.BUCKET) && this.a(player, Material.BUCKET, object == Material.WATER ? 7 : 6)))) {
                return false;
            }
            if (!this.v(player, Material.BUCKET)) {
                return false;
            }
            Block block = this.a(ud2.mY(), player, (Material)object);
            if (block == null && object == Material.WATER && bl5) {
                object = Material.LAVA;
                block = this.a(ud2.mY(), player, (Material)object);
            }
            if (block == null) {
                this.ca(player);
                return false;
            }
            vP2.dHz = block;
            vP2.dHA = object;
            vP2.dHB = l2 + vP2.dDY.d0(this.c(nM2.vz(), true));
            vP2.dHC = l2 + 950L;
        }
        Material material = vP2.dHA == Material.LAVA ? Material.LAVA_BUCKET : Material.WATER_BUCKET;
        Block block = vP2.dHz;
        if (l2 > vP2.dHC || block == null || block.getType() != vP2.dHA || !this.at(block)) {
            this.m(vP2);
            this.ca(player);
            return false;
        }
        if (!(this.w(player, Material.BUCKET) || this.k(player, Material.BUCKET) && this.a(player, Material.BUCKET, vP2.dHA == Material.WATER ? 7 : 6))) {
            this.m(vP2);
            this.ca(player);
            return false;
        }
        if (!this.v(player, Material.BUCKET)) {
            this.m(vP2);
            return false;
        }
        object = this.dDb.c(ud2.mY(), player, block, vP2.dHA, material);
        if (object == null) {
            this.m(vP2);
            this.ca(player);
            return false;
        }
        this.at(player, nM2);
        this.a(ud2, player, player2, nM2, vP2, vH.STILL, l2, 1.0);
        double d3 = vP2.dDW.a(player, ((vX)object).Ge(), nM2.vz(), l2, vo.UTILITY);
        if (l2 >= vP2.dHB && d3 <= this.bq(nM2) + 1.0) {
            vP2.dDW.d(player, ((vX)object).Ge(), this.bq(nM2) + 1.0);
            if (this.dDb.a(player, (vX)object)) {
                player.swingMainHand();
                Material material2 = vP2.dHA;
                if (this.dDb.a(ud2.mY(), player, block, material2, material)) {
                    this.b(block.getLocation(), material2 == Material.LAVA ? Sound.ITEM_BUCKET_FILL_LAVA : Sound.ITEM_BUCKET_FILL, 0.72f, 1.0f);
                    vP2.dHx = l2 + ThreadLocalRandom.current().nextLong(70L, 131L);
                    this.m(vP2);
                } else {
                    this.m(vP2);
                    this.ca(player);
                }
            }
        }
        return true;
    }

    private Block a(int n2, Player player, Material material) {
        Block block = player.getLocation().getBlock();
        Block block2 = null;
        double d2 = Double.POSITIVE_INFINITY;
        Material material2 = material == Material.LAVA ? Material.LAVA_BUCKET : Material.WATER_BUCKET;
        for (int i2 = -1; i2 <= 2; ++i2) {
            for (int i3 = -4; i3 <= 4; ++i3) {
                for (int i4 = -4; i4 <= 4; ++i4) {
                    double d3;
                    Block block3 = block.getRelative(i3, i2, i4);
                    if (block3.getType() != material || !this.at(block3) || this.dDb.a(n2, block3) || (d3 = this.a(player.getEyeLocation(), block3)) >= d2 || d3 > 4.5 || this.dDb.c(n2, player, block3, material, material2) == null) continue;
                    block2 = block3;
                    d2 = d3;
                }
            }
        }
        return block2;
    }

    private void m(vP vP2) {
        vP2.dHz = null;
        vP2.dHA = null;
        vP2.dHB = 0L;
        vP2.dHC = 0L;
    }

    private boolean ad(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        boolean bl2;
        boolean bl3;
        double d2;
        Block block;
        block44: {
            block43: {
                boolean bl4;
                if (vP2.dHx > 0L) {
                    if (l2 < vP2.dHx) {
                        return true;
                    }
                    vP2.dHx = 0L;
                    this.ca(player);
                }
                if (vP2.dHo == null) {
                    return false;
                }
                if (vP2.dIk != vC.NONE && vP2.dHr == vA.TRAP) {
                    return false;
                }
                if (l2 >= vP2.dHv) {
                    this.n(vP2);
                    return false;
                }
                block = vP2.dHo;
                if (block.getType() != vP2.dHp || !block.getWorld().equals((Object)player.getWorld()) || !this.dDb.a(ud2.mY(), block)) {
                    this.n(vP2);
                    return false;
                }
                if (vP2.dHr == vA.WEB_ESCAPE) {
                    boolean bl5 = bl4 = vP2.dHy != null && vP2.dHy.getType() != Material.COBWEB;
                    if (!bl4) {
                        vP2.dHt = 0L;
                    } else if (vP2.dHt == 0L) {
                        vP2.dHt = l2;
                        vP2.dHu = Math.max(vP2.dHs + 100L, l2 + ThreadLocalRandom.current().nextLong(50L, 101L));
                    }
                } else if (vP2.dHr == vA.EXTINGUISH) {
                    boolean bl6 = bl4 = player.getFireTicks() <= 0 && !this.ce(player);
                    if (!bl4) {
                        vP2.dHt = 0L;
                    } else if (vP2.dHt == 0L) {
                        vP2.dHt = l2;
                        vP2.dHu = Math.max(vP2.dHs + 100L, l2 + ThreadLocalRandom.current().nextLong(50L, 101L));
                    }
                } else if (vP2.dHr == vA.TRAP && vP2.dEk != null && vP2.dEk.Rg() && vP2.dEk.Rh() && vP2.dHt == 0L) {
                    vP2.dHt = l2;
                }
                boolean bl7 = bl4 = vP2.dHt > 0L && (vP2.dHr == vA.WEB_ESCAPE || vP2.dHr == vA.EXTINGUISH);
                if (l2 < vP2.dHu) {
                    boolean bl8;
                    boolean bl9 = bl8 = vP2.dHr == vA.TRAP && vP2.dHu - l2 <= 125L;
                    if ((bl4 || bl8) && this.w(player, Material.BUCKET)) {
                        this.at(player, nM2);
                        if (this.v(player, Material.BUCKET)) {
                            vX vX2 = this.dDb.c(ud2.mY(), player, block, vP2.dHp, vP2.dHq);
                            if (vX2 != null) {
                                vP2.dDW.a(player, vX2.Ge(), nM2.vz(), l2, vo.UTILITY);
                                return true;
                            }
                            this.ca(player);
                        }
                        return false;
                    }
                    return false;
                }
                d2 = this.a(player.getEyeLocation(), block);
                if (vP2.dHr == null) break block43;
                switch (vP2.dHr.ordinal()) {
                    default: {
                        throw new MatchException(null, null);
                    }
                    case 1: {
                        if (vP2.dHy != null && vP2.dHy.getType() != Material.COBWEB && vP2.dHt > 0L && l2 >= vP2.dHu) {
                            break;
                        }
                        break block43;
                    }
                    case 2: {
                        if (player.getFireTicks() <= 0 && !this.ce(player) && vP2.dHt > 0L && l2 >= vP2.dHu) {
                            break;
                        }
                        break block43;
                    }
                    case 3: {
                        if (qh.am((Entity)player) || this.z0(player) && player.getFallDistance() < 1.0f && player.getVelocity().getY() >= -0.08) {
                            break;
                        }
                        break block43;
                    }
                    case 4: {
                        break;
                    }
                    case 0: {
                        if (l2 < vP2.dHu) break block43;
                    }
                }
                bl3 = true;
                break block44;
            }
            bl3 = false;
        }
        boolean bl10 = bl3;
        boolean bl11 = bl2 = bl10 && d2 <= 4.5 && this.w(player, Material.BUCKET);
        if (bl2) {
            if (!this.v(player, Material.BUCKET)) {
                return false;
            }
            vX vX3 = this.dDb.c(ud2.mY(), player, block, vP2.dHp, vP2.dHq);
            if (vX3 == null) {
                this.ca(player);
                return false;
            }
            Location location = vX3.Ge();
            double d3 = vP2.dDW.a(player, location, nM2.vz(), l2, vo.UTILITY);
            if (d3 <= this.bq(nM2) + 1.0) {
                vP2.dDW.d(player, location, this.bq(nM2) + 1.0);
            }
            if (this.dDb.a(player, vX3)) {
                this.at(player, nM2);
                player.swingMainHand();
                Material material = vP2.dHp;
                boolean bl12 = this.dDb.a(ud2.mY(), player, block, vP2.dHp, vP2.dHq);
                if (bl12) {
                    this.b(block.getLocation(), material == Material.LAVA ? Sound.ITEM_BUCKET_FILL_LAVA : Sound.ITEM_BUCKET_FILL, 0.72f, 1.0f);
                    this.n(vP2);
                    vP2.dHx = l2 + ThreadLocalRandom.current().nextLong(55L, 116L);
                } else {
                    this.n(vP2);
                    this.ca(player);
                    return false;
                }
            }
            return true;
        }
        if (bl10 && vP2.dHr == vA.TRAP) {
            if (!this.w(player, Material.BUCKET)) {
                this.n(vP2);
                this.ca(player);
                return false;
            }
            if (this.d(player, player2, vP2, l2)) {
                vP2.dHw = l2;
                this.b(ud2, player, player2, nM2, vP2, l2, true);
                return true;
            }
            this.at(player, nM2);
            if (d2 > 4.5) {
                this.a(ud2, player, vP2, block, l2);
            } else {
                this.a(ud2, player, player2, nM2, vP2, vH.FLANK, l2, 0.48);
            }
            return true;
        }
        return false;
    }

    private boolean d(Player player, Player player2, vP vP2, long l2) {
        if (vP2.dHr != vA.TRAP || l2 - vP2.dHw < 240L || !this.c(vP2, player, player2, l2) || this.b(vP2, player, player2) > 3.23) {
            return false;
        }
        Block block = this.f(vP2, player2);
        return block == null || !this.f(player, player2, vP2);
    }

    private void a(ud ud2, Player player, vP vP2, Block block, long l2) {
        this.ai(ud2);
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        player.setSprinting(false);
        Vector vector = block.getLocation().add(0.5, 0.0, 0.5).toVector().subtract(player.getLocation().toVector()).setY(0.0);
        Vector vector2 = player.getVelocity();
        if (vector.lengthSquared() > 0.04) {
            vector.normalize().multiply(0.12);
            vector2.setX(vector.getX());
            vector2.setZ(vector.getZ());
            player.setVelocity(vector2);
        }
    }

    private void n(vP vP2) {
        if (vP2.dHi == vS.LAVA_PRESSURE) {
            this.h(vP2);
        }
        vP2.dHo = null;
        vP2.dHp = null;
        vP2.dHq = null;
        vP2.dHr = null;
        vP2.dHs = 0L;
        vP2.dHt = 0L;
        vP2.dHu = 0L;
        vP2.dHv = 0L;
        vP2.dHw = 0L;
        vP2.dHy = null;
    }

    private void b(ud ud2, Player player, vP vP2, Block block, long l2) {
        this.ai(ud2);
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        player.setSprinting(false);
        player.setJumping(false);
        Vector vector = player.getVelocity();
        Vector vector2 = block.getLocation().add(0.5, 0.0, 0.5).toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector2.lengthSquared() <= 0.3) {
            vector.setX(vector.getX() * 0.35);
            vector.setZ(vector.getZ() * 0.35);
        } else {
            vector2.normalize().multiply(0.12);
            vector.setX(vector2.getX());
            vector.setZ(vector2.getZ());
        }
        this.c(vector, 0.12);
        player.setVelocity(vector);
    }

    private void c(ud ud2, Player player, nM nM2, vP vP2, long l2) {
        long l3;
        long l4 = l3 = nM2.cee ? l2 - nM2.cef : Long.MAX_VALUE;
        if (vl.e0(l3)) {
            return;
        }
        this.ai(ud2);
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        player.setJumping(false);
        if (vP2.dFN > 0L) {
            this.f(player, vP2);
        } else {
            player.setSneaking(false);
        }
        vB vB2 = vP2.dHL;
        if (vB2 == null || vP2.dHK == null) {
            Vector vector = player.getVelocity();
            vector.setX(vector.getX() * 0.58);
            vector.setZ(vector.getZ() * 0.58);
            player.setVelocity(vector);
            player.setSprinting(false);
            return;
        }
        Vector vector = new Vector((double)vB2.Gp() + 0.5 - player.getLocation().getX(), 0.0, (double)vB2.Gr() + 0.5 - player.getLocation().getZ());
        double d2 = vector.length();
        Vector vector2 = player.getVelocity();
        if (d2 <= 0.24) {
            vector2.setX(vector2.getX() * 0.48);
            vector2.setZ(vector2.getZ() * 0.48);
            player.setSprinting(false);
        } else {
            boolean bl2 = this.l(player, vector) >= 0.82;
            boolean bl3 = d2 > 1.15 && bl2;
            double d3 = bl3 ? 0.2806 : 0.21585;
            Vector vector3 = vector.normalize().multiply(d3);
            if (!this.o(player, vector3)) {
                vector3.zero();
            }
            if (qh.am((Entity)player) && l3 >= 420L) {
                vector2.setX(vector3.getX());
                vector2.setZ(vector3.getZ());
            } else {
                double d4 = l3 < 420L ? 0.1 : 0.06;
                vector2.setX(vector2.getX() * (1.0 - d4) + vector3.getX() * d4);
                vector2.setZ(vector2.getZ() * (1.0 - d4) + vector3.getZ() * d4);
                this.c(vector2, l3 < 420L ? 0.48 : 0.3);
            }
            player.setSprinting(bl3);
        }
        player.setVelocity(vector2);
    }

    private void a(ud ud2, Player player, nM nM2, vP vP2, Block block, long l2) {
        Vector vector;
        Vector vector2;
        long l3;
        long l4 = l3 = nM2.cee ? l2 - nM2.cef : Long.MAX_VALUE;
        if (vl.e0(l3)) {
            return;
        }
        this.ai(ud2);
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        player.setJumping(false);
        if (vP2.dFN > 0L) {
            this.f(player, vP2);
        } else {
            player.setSneaking(false);
        }
        if (block == null || vP2.dHK == null) {
            this.c(ud2, player, nM2, vP2, l2);
            return;
        }
        Vector vector3 = vP2.dHK.toVector().setY(0.0);
        Vector vector4 = block.getLocation().add(0.5, 0.0, 0.5).toVector().setY(0.0);
        boolean bl2 = vP2.dHH.contains(new vB(block.getX(), block.getZ()));
        if (bl2 && vP2.dHL != null) {
            vector2 = new Vector((double)vP2.dHL.Gp() + 0.5, 0.0, (double)vP2.dHL.Gr() + 0.5);
            Vector vector5 = vector2.clone().subtract(vector3);
            if (vector5.lengthSquared() < 1.0E-5) {
                vector5 = player.getLocation().toVector().setY(0.0).subtract(vector3);
            }
            if (vector5.lengthSquared() < 1.0E-5) {
                vector5 = new Vector(1.0, 0.0, 0.0);
            }
            vector = vector2.add(vector5.normalize().multiply(0.72));
        } else {
            Vector vector6 = vector4.clone().subtract(vector3);
            if (vector6.lengthSquared() < 1.0E-5) {
                vector6 = player.getLocation().toVector().setY(0.0).subtract(vector3);
            }
            if (vector6.lengthSquared() < 1.0E-5) {
                vector6 = new Vector(1.0, 0.0, 0.0);
            }
            vector = vector4.clone().add(vector6.normalize().multiply(0.92));
        }
        vector2 = vector.subtract(player.getLocation().toVector().setY(0.0));
        Vector vector7 = player.getVelocity();
        double d2 = vector2.length();
        if (d2 <= 0.3) {
            vector7.setX(vector7.getX() * 0.45);
            vector7.setZ(vector7.getZ() * 0.45);
            player.setSprinting(false);
            player.setVelocity(vector7);
            return;
        }
        boolean bl3 = this.l(player, vector2) >= 0.82;
        boolean bl4 = d2 > 1.3 && bl3;
        double d3 = bl4 ? 0.2806 : 0.21585;
        Vector vector8 = vector2.normalize().multiply(d3);
        if (!this.o(player, vector8)) {
            Vector vector9 = new Vector(-vector8.getZ(), 0.0, vector8.getX()).normalize().multiply(d3 * (double)vP2.dFi);
            vector8 = this.o(player, vector9) ? vector9 : new Vector();
            bl4 = false;
        }
        if (qh.am((Entity)player) && l3 >= 420L) {
            vector7.setX(vector8.getX());
            vector7.setZ(vector8.getZ());
        } else {
            vector7.setX(vector7.getX() * 0.88 + vector8.getX() * 0.12);
            vector7.setZ(vector7.getZ() * 0.88 + vector8.getZ() * 0.12);
            this.c(vector7, l3 < 420L ? 0.48 : 0.3);
        }
        player.setSprinting(bl4);
        player.setVelocity(vector7);
    }

    private boolean e(Player player, Player player2, nM nM2, vP vP2, long l2) {
        long l3;
        if (!qh.am((Entity)player) || this.z0(player)) {
            return false;
        }
        if (this.b(vP2, player, player2) < 1.85) {
            return false;
        }
        long l4 = l3 = nM2.cee ? l2 - nM2.cef : Long.MAX_VALUE;
        if (vl.e0(l3)) {
            return false;
        }
        Vector vector = this.a(vP2, player2, vU.MELEE, 0L, false).toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 1.0E-5) {
            return false;
        }
        boolean bl2 = this.l(player, vector) >= 0.82;
        double d2 = bl2 ? 0.2806 : 0.21585;
        Vector vector2 = vector.normalize().multiply(d2);
        if (!this.o(player, vector2)) {
            return false;
        }
        Vector vector3 = player.getVelocity();
        if (l3 < 420L) {
            vector3.setX(vector3.getX() * 0.88 + vector2.getX() * 0.12);
            vector3.setZ(vector3.getZ() * 0.88 + vector2.getZ() * 0.12);
            this.c(vector3, 0.48);
        } else {
            vector3.setX(vector2.getX());
            vector3.setZ(vector2.getZ());
            this.c(vector3, d2);
        }
        player.setVelocity(vector3);
        player.setSprinting(bl2);
        return true;
    }

    private double l(Player player, Vector vector) {
        Vector vector2 = player.getEyeLocation().getDirection().setY(0.0);
        Vector vector3 = vector.clone().setY(0.0);
        if (vector2.lengthSquared() < 1.0E-6 || vector3.lengthSquared() < 1.0E-6) {
            return -1.0;
        }
        return vector2.normalize().dot(vector3.normalize());
    }

    private boolean b(Player player, Player player2, vP vP2) {
        Vector vector = player.getVelocity().clone().setY(0.0);
        Vector vector2 = this.a(vP2, player2, vU.MELEE, 0L, false).toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 0.0025 || vector2.lengthSquared() < 1.0E-5) {
            return false;
        }
        return player.isSprinting() && vector.normalize().dot(vector2.normalize()) > 0.35 && this.l(player, vector2) >= 0.82;
    }

    private void ae(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        double d2;
        long l3;
        long l4 = l3 = nM2.cee ? l2 - nM2.cef : Long.MAX_VALUE;
        if (vl.e0(l3)) {
            return;
        }
        this.ai(ud2);
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        if (this.z0(player)) {
            this.a(ud2, player, player2, nM2, vP2, vH.RETREAT, l2);
            return;
        }
        if (nM2.cdG || l2 < vP2.dGv || l2 < vP2.dGw) {
            this.l(ud2, player, player2, nM2, vP2, l2);
            return;
        }
        Vector vector = player.getLocation().toVector().subtract(this.a(vP2, player2, vU.MELEE, 0L, false).toVector()).setY(0.0);
        if (vector.lengthSquared() < 1.0E-5) {
            vector = player.getLocation().getDirection().setY(0.0).multiply(-1.0);
        }
        vector.normalize();
        Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX()).multiply((double)vP2.dFi * 0.18 * vP2.dDY.QN());
        Vector vector3 = vector.clone().add(vector2).normalize();
        Location location = player.getLocation().add(vector3.clone().multiply(6.0));
        tU tU2 = this.dDc.a(player, location, vector, vP2.dEb, tV.UHC, l2);
        if (!tU2.NJ()) {
            Vector vector4 = player.getVelocity();
            if (qh.am((Entity)player) && l3 >= 420L) {
                vector4.setX(vector4.getX() * 0.45);
                vector4.setZ(vector4.getZ() * 0.45);
                player.setVelocity(vector4);
            }
            player.setJumping(false);
            player.setSprinting(false);
            return;
        }
        Vector vector5 = tU2.NK();
        Location location2 = player.getEyeLocation().add(vector5.clone().multiply(7.0));
        vP2.dDW.a(player, location2, nM2.vz(), l2, vo.ESCAPE_TURN);
        Vector vector6 = player.getEyeLocation().getDirection().setY(0.0);
        boolean bl2 = vector6.lengthSquared() > 1.0E-5 && vector6.normalize().dot(vector5) >= 0.74;
        boolean bl3 = bl2 && vq.a(0.2806, false, tU2.NN(), tU2.NM());
        double d3 = d2 = bl3 ? 0.2806 : 0.21585;
        if (tU2.NM()) {
            d2 = Math.min(d2, 0.19);
        }
        Vector vector7 = vector5.multiply(d2);
        Vector vector8 = player.getVelocity();
        if (qh.am((Entity)player) && l3 >= 420L) {
            vector8.setX(vector7.getX());
            vector8.setZ(vector7.getZ());
        } else if (l3 >= 75L) {
            vector8.setX(vector8.getX() * 0.88 + vector7.getX() * 0.12);
            vector8.setZ(vector8.getZ() * 0.88 + vector7.getZ() * 0.12);
            this.c(vector8, l3 < 420L ? 0.48 : 0.3);
        }
        if (qh.am((Entity)player) && tU2.NL() && l2 - vP2.dFm >= 350L) {
            vector8.setY(0.42);
            vP2.dFm = l2;
            player.setJumping(true);
        } else {
            player.setJumping(false);
        }
        player.setVelocity(vector8);
        player.setSprinting(bl3);
    }

    private boolean af(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        tU tU2;
        vD vD2;
        boolean bl2;
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        int n2 = location2.getBlockY() - location.getBlockY();
        double d2 = location2.getY() - location.getY();
        double d3 = this.h(location, location2);
        boolean bl3 = this.bW(player);
        boolean bl4 = this.g(player, player2, nM2, vP2, l2);
        boolean bl5 = bl2 = l2 < vP2.dFo;
        if (!vq.a(n2, d2, d3, bl3, qh.am((Entity)player2))) {
            return false;
        }
        if (this.z0(player)) {
            this.a(ud2, player, player2, nM2, vP2, vH.APPROACH, l2);
            Location location3 = this.a(player, player2, vP2, 1);
            if (location3 == null) {
                location3 = player2.getEyeLocation();
            }
            vP2.dDW.a(player, location3, nM2.vz(), l2, vo.MELEE);
            return true;
        }
        vD vD3 = vD2 = bl4 || bl2 ? this.e(player, player2, vP2, l2) : null;
        if (vD2 != null) {
            this.at(player, nM2);
            this.a(player, vP2, false, l2);
            this.f(player, vP2);
            player.setSneaking(false);
            if (vP2.dGQ != vR.NONE) {
                this.b(vP2, l2, false);
            }
            if (vP2.dHI && !vP2.dHQ) {
                this.a(vP2, l2, false);
            }
            vP2.dFo = l2 + 4000L;
            this.a(ud2, player, nM2, vP2, vD2, bl3, l2);
        } else {
            tU2 = this.dDc.a(player, location2, vP2.dEb, tV.UHC, l2);
            this.a(ud2, player, nM2, vP2, tU2, bl3, l2);
        }
        tU2 = this.a(player, player2, vP2, 1);
        if (tU2 == null) {
            tU2 = player2.getEyeLocation();
        }
        vP2.dDW.a(player, (Location)tU2, nM2.vz(), l2, vo.MELEE);
        return true;
    }

    private boolean f(Player player, Player player2, nM nM2, vP vP2, long l2) {
        if (l2 < vP2.dFo) {
            return !qh.am((Entity)player) || player2.getLocation().getY() <= player.getLocation().getY() - 0.85;
        }
        return this.g(player, player2, nM2, vP2, l2);
    }

    private boolean g(Player player, Player player2, nM nM2, vP vP2, long l2) {
        if (!nM2.vG() || player.getWorld().isUltraWarm() || vP2.dEG != vQ.NONE || vP2.dHo != null || vP2.dGW || vP2.dHQ) {
            return false;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        double d2 = location2.getY() - location.getY();
        double d3 = this.h(location, location2);
        if (d2 > -3.25 || d3 > 10.0 || !qh.am((Entity)player2)) {
            return false;
        }
        if (!this.w(player, Material.WATER_BUCKET) && this.k(player, Material.WATER_BUCKET)) {
            this.a(player, Material.WATER_BUCKET, 7);
        }
        return vi.a(d2, d3, true, this.w(player, Material.WATER_BUCKET), vP2.dHo == null, qh.am((Entity)player2)) && player.hasLineOfSight((Entity)player2) && this.e(player, player2, vP2, l2) != null;
    }

    private vD e(Player player, Player player2, vP vP2, long l2) {
        int n2;
        if (vP2.dFu != null && l2 < vP2.dFs && vP2.dFr != null && vP2.dFr.getWorld() == player2.getWorld() && this.h(vP2.dFr, player2.getLocation()) <= 2.25 && this.aq(vP2.dFu.QW()) && (vP2.dFv || this.at(vP2.dFu.QX()))) {
            return vP2.dFu;
        }
        if (l2 < vP2.dFt) {
            return null;
        }
        vP2.dFt = l2 + 180L + Math.floorMod((long)player.getEntityId() * 31L, 121L);
        vP2.dFq = null;
        vP2.dFu = null;
        vP2.dFv = false;
        vP2.dFw = 0L;
        vP2.dFr = null;
        vP2.dFs = 0L;
        World world = player.getWorld();
        Location location = player2.getLocation();
        Location location2 = player.getLocation();
        int n3 = location.getBlockY();
        ArrayList<vF> arrayList = new ArrayList<vF>();
        for (n2 = -1; n2 <= 1; ++n2) {
            for (int i2 = -3; i2 <= 3; ++i2) {
                for (int i3 = -3; i3 <= 3; ++i3) {
                    Block block;
                    if (i2 * i2 + i3 * i3 > 9) continue;
                    int n4 = location.getBlockX() + i2;
                    int n5 = n3 + n2;
                    int n6 = location.getBlockZ() + i3;
                    if (!world.isChunkLoaded(n4 >> 4, n6 >> 4) || !this.aq(block = world.getBlockAt(n4, n5, n6)) || location2.getY() - (double)block.getY() < 3.25) continue;
                    double d2 = (double)n4 + 0.5 - location.getX();
                    double d3 = (double)n6 + 0.5 - location.getZ();
                    double d4 = (double)n4 + 0.5 - location2.getX();
                    double d5 = (double)n6 + 0.5 - location2.getZ();
                    double d6 = (d2 * d2 + d3 * d3) * 3.0 + d4 * d4 + d5 * d5 + (double)Math.abs(n5 - n3) * 1.5;
                    arrayList.add(new vF(block, d6));
                }
            }
        }
        arrayList.sort(Comparator.comparingDouble(vF::Dk));
        n2 = 0;
        for (vF vF2 : arrayList) {
            vD vD2;
            if (n2++ >= 20) break;
            Location location3 = this.r(player, vF2.JI());
            if (location3 == null || (vD2 = this.e(location3, vF2.JI())) == null) continue;
            vP2.dFq = vF2.JI();
            vP2.dFu = vD2;
            vP2.dFr = location.clone();
            vP2.dFs = l2 + 4000L;
            return vD2;
        }
        return null;
    }

    private Location r(Player player, Block block) {
        Location location = player.getLocation();
        Vector vector = block.getLocation().add(0.5, 0.0, 0.5).toVector().subtract(location.toVector()).setY(0.0);
        double d2 = vector.length();
        if (d2 < 0.75) {
            return null;
        }
        vector.normalize();
        double d3 = Math.min(8.5, d2 - 0.2);
        Location location2 = this.at(location) ? location.clone() : null;
        for (double d4 = 0.25; d4 <= d3; d4 += 0.25) {
            Location location3 = location.clone().add(vector.clone().multiply(d4));
            location3.setY(location.getY());
            if (!this.au(location3)) {
                return null;
            }
            if (!this.at(location3)) {
                if (location2 == null) {
                    return null;
                }
                Location location4 = location2.clone().subtract(vector.clone().multiply(0.1));
                return this.at(location4) ? location4 : location2;
            }
            location2 = location3;
        }
        return null;
    }

    private boolean at(Location location) {
        if (location == null || location.getWorld() == null || !this.au(location)) {
            return false;
        }
        Block block = location.clone().add(0.0, -0.12, 0.0).getBlock();
        return block.getType().isSolid() && !this.ag(block.getType());
    }

    private boolean au(Location location) {
        double[] dArray;
        World world = location.getWorld();
        if (world == null || !world.isChunkLoaded(location.getBlockX() >> 4, location.getBlockZ() >> 4)) {
            return false;
        }
        for (double d2 : dArray = new double[]{-0.28, 0.0, 0.28}) {
            for (double d3 : dArray) {
                for (double d4 : new double[]{0.05, 0.9, 1.7}) {
                    Block block = location.clone().add(d2, d4, d3).getBlock();
                    Material material = block.getType();
                    if (block.isPassable() && !block.isLiquid() && material != Material.COBWEB && material != Material.POWDER_SNOW && material != Material.FIRE && material != Material.SOUL_FIRE) continue;
                    return false;
                }
            }
        }
        return true;
    }

    private vD e(Location location, Block block) {
        for (boolean bl2 : new boolean[]{true, false}) {
            double d2;
            Vector vector;
            double d3;
            int n2 = this.a(location.getY(), (double)block.getY(), bl2);
            if (n2 <= 0 || (d3 = (vector = block.getLocation().add(0.5, 0.0, 0.5).toVector().subtract(location.toVector()).setY(0.0)).length()) < 0.05) continue;
            double d4 = this.dI(n2);
            double d5 = d3 / d4;
            double d6 = d2 = bl2 ? 0.36 : 0.285;
            if (d5 < 0.055 || d5 > d2) continue;
            Vector vector2 = vector.normalize().multiply(d5).setY(bl2 ? 0.42 : 0.0);
            if (!this.a(location, block, vector2, n2)) continue;
            return new vD(block, location.clone(), vector2, n2, bl2);
        }
        return null;
    }

    private double dI(int n2) {
        double d2 = 1.0;
        double d3 = 0.0;
        for (int i2 = 0; i2 < n2; ++i2) {
            d3 += d2;
            d2 = d2 * 0.91 * 0.6 + 0.4;
        }
        return d3;
    }

    private int a(double d2, double d3, boolean bl2) {
        double d4 = d2;
        double d5 = bl2 ? 0.42 : 0.0;
        for (int i2 = 1; i2 <= 64; ++i2) {
            d4 += d5;
            if (i2 >= 3 && d4 <= d3 + 0.04) {
                return i2;
            }
            d5 = (d5 - 0.08) * 0.98;
        }
        return -1;
    }

    private boolean a(Location location, Block block, Vector vector, int n2) {
        Location location2 = location.clone();
        Vector vector2 = vector.clone();
        Vector vector3 = vector.clone().setY(0.0);
        for (int i2 = 1; i2 <= n2; ++i2) {
            location2.add(vector2);
            if (i2 < n2 && !this.au(location2)) {
                return false;
            }
            vector2.setX(vector2.getX() * 0.91 * 0.6 + vector3.getX() * 0.4);
            vector2.setZ(vector2.getZ() * 0.91 * 0.6 + vector3.getZ() * 0.4);
            vector2.setY((vector2.getY() - 0.08) * 0.98);
        }
        return location2.getWorld() == block.getWorld() && location2.getBlockX() == block.getX() && location2.getBlockZ() == block.getZ();
    }

    private void a(ud ud2, Player player, nM nM2, vP vP2, vD vD2, boolean bl2, long l2) {
        boolean bl3 = qh.am((Entity)player);
        if (!vP2.dFv) {
            double d2 = this.h(player.getLocation(), vD2.QX());
            if (d2 > 0.7) {
                tU tU2 = this.dDc.a(player, vD2.QX(), vP2.dEb, tV.UHC, l2);
                if (!tU2.NJ()) {
                    this.o(vP2);
                    vP2.dFt = Math.min(vP2.dFt, l2 + 100L);
                    return;
                }
                this.a(ud2, player, nM2, vP2, tU2, bl2, l2);
                return;
            }
            if (d2 > 0.14) {
                this.a(ud2, player, vP2, vD2.QX(), d2, l2);
                return;
            }
            this.a(ud2, player, vP2, vD2, l2);
            return;
        }
        if (bl3 && l2 - vP2.dFw <= 250L) {
            this.a(ud2, player, vP2, vD2, l2);
            return;
        }
        if (bl3) {
            this.o(vP2);
            return;
        }
        this.ai(ud2);
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        Vector vector = vD2.QW().getLocation().add(0.5, 0.0, 0.5).toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() > 1.0E-5) {
            vector.normalize();
            Vector vector2 = player.getVelocity();
            double d3 = Math.sqrt(vD2.QY().getX() * vD2.QY().getX() + vD2.QY().getZ() * vD2.QY().getZ());
            Vector vector3 = vector.multiply(d3);
            vector2.setX(vector2.getX() * 0.6 + vector3.getX() * 0.4);
            vector2.setZ(vector2.getZ() * 0.6 + vector3.getZ() * 0.4);
            this.c(vector2, 0.36);
            player.setVelocity(vector2);
        }
        player.setSprinting(true);
        player.setJumping(false);
    }

    private void a(ud ud2, Player player, vP vP2, Location location, double d2, long l2) {
        this.ai(ud2);
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        Vector vector = location.toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 1.0E-6) {
            return;
        }
        double d3 = Math.min(0.16, Math.max(0.055, d2 * 0.48));
        vector.normalize().multiply(d3);
        Vector vector2 = player.getVelocity();
        vector2.setX(vector.getX());
        vector2.setZ(vector.getZ());
        player.setSneaking(false);
        player.setJumping(false);
        player.setSprinting(true);
        player.setVelocity(vector2);
    }

    private void a(ud ud2, Player player, vP vP2, vD vD2, long l2) {
        this.ai(ud2);
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        Vector vector = player.getVelocity();
        vector.setX(vD2.QY().getX());
        vector.setZ(vD2.QY().getZ());
        if (vD2.NL()) {
            vector.setY(Math.max(0.42, vector.getY()));
        }
        player.setSprinting(true);
        player.setJumping(vD2.NL());
        player.setVelocity(vector);
        vP2.dFv = true;
        if (vP2.dFw == 0L) {
            vP2.dFw = l2;
        }
    }

    private void o(vP vP2) {
        vP2.dFu = null;
        vP2.dFq = null;
        vP2.dFr = null;
        vP2.dFs = 0L;
        vP2.dFv = false;
        vP2.dFw = 0L;
        vP2.dFo = 0L;
    }

    private void a(ud ud2, Player player, nM nM2, vP vP2, tU tU2, boolean bl2, long l2) {
        double d2;
        long l3;
        long l4 = l3 = nM2.cee ? l2 - nM2.cef : Long.MAX_VALUE;
        if (vl.e0(l3)) {
            return;
        }
        this.ai(ud2);
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        player.setJumping(false);
        boolean bl3 = qh.am((Entity)player);
        Vector vector = player.getVelocity();
        if (!tU2.NJ()) {
            if (bl3) {
                vector.setX(vector.getX() * 0.35);
                vector.setZ(vector.getZ() * 0.35);
                player.setVelocity(vector);
            }
            player.setSprinting(false);
            return;
        }
        boolean bl4 = nM2.cdG;
        boolean bl5 = player.isSneaking();
        double d3 = tU2.NM() ? 0.19 : (d2 = bl2 || tU2.NN() ? 0.205 : 0.24);
        if (bl4) {
            d2 *= 0.2;
        }
        if (bl5) {
            d2 *= 0.3;
        }
        Vector vector2 = tU2.NK().multiply(d2);
        if (bl3 && l3 >= 420L) {
            double d4 = tU2.NN() ? 0.9 : 0.82;
            vector.setX(vector.getX() * (1.0 - d4) + vector2.getX() * d4);
            vector.setZ(vector.getZ() * (1.0 - d4) + vector2.getZ() * d4);
        } else {
            double d5 = l3 < 420L ? 0.1 : 0.07;
            vector.setX(vector.getX() * (1.0 - d5) + vector2.getX() * d5);
            vector.setZ(vector.getZ() * (1.0 - d5) + vector2.getZ() * d5);
        }
        this.c(vector, bl3 ? d2 : (l3 < 420L ? 0.48 : 0.3));
        if (bl3 && tU2.NL() && l2 - vP2.dFm >= 350L) {
            vector.setY(Math.max(0.42, vector.getY()));
            vP2.dFm = l2;
            player.setJumping(true);
        }
        player.setVelocity(vector);
        player.setSprinting(!bl4 && !bl5 && vq.a(d2, bl2, tU2.NN(), tU2.NM()));
    }

    private void a(ud ud2, Player player, Player player2, nM nM2, vP vP2, vH vH2, long l2, double d2) {
        double d3;
        boolean bl2;
        Object object;
        double d4;
        Vector vector;
        Vector vector2;
        Vector vector3;
        boolean bl3;
        long l3;
        long l4 = l3 = nM2.cee ? l2 - nM2.cef : Long.MAX_VALUE;
        if (vl.e0(l3)) {
            return;
        }
        boolean bl4 = this.a(player, vP2, l2);
        if (bl4 && (vH2 == vH.RETREAT || vH2 == vH.BAIT || vH2 == vH.RANGED_STRAFE)) {
            double d5 = this.b(vP2, player, player2);
            vH vH3 = vH2 = d5 < 1.75 ? vH.FLANK : vH.APPROACH;
        }
        if (bl4) {
            d2 = Math.max(0.92, d2);
        }
        this.ai(ud2);
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        if (this.z0(player)) {
            this.a(ud2, player, player2, nM2, vP2, vH2, l2);
            return;
        }
        player.setJumping(false);
        boolean bl5 = bl3 = vP2.dEG == vQ.LOAD_CROSSBOW && (vH2 == vH.RANGED_STRAFE || vH2 == vH.RETREAT || vH2 == vH.STILL) || vH2 == vH.PROJECTILE_DODGE || vP2.dHi == vS.AIM_LAVA || this.h(vP2, l2) || vP2.dGk > 0L || bl4;
        if ((bl3 || l2 >= vP2.dFe || vP2.dFd == vH.STILL || vH2 == vH.STILL || vH2 == vH.RETREAT || vH2 == vH.APPROACH && nM2.vA() >= 2 && vP2.dFd == vH.BAIT) && (vP2.dFd != vH2 || l2 >= vP2.dFe)) {
            if (l2 >= vP2.dFk && vP2.dDZ.nextDouble() < vP2.dDY.bd(0.27)) {
                vP2.dFi *= -1;
            } else if (vP2.dFi != vP2.dDY.QL() && l2 >= vP2.dFk && vP2.dDZ.nextDouble() < vP2.dDY.bd(0.18)) {
                vP2.dFi = vP2.dDY.QL();
            }
            vP2.dFd = vH2;
            vP2.dFe = l2 + vP2.dDY.c1(vl.c(nM2.vz(), vP2.dDZ.nextDouble()));
        }
        vH vH4 = bl3 || vH2 == vH.RETREAT || vH2 == vH.STILL || vH2 == vH.APPROACH && nM2.vA() >= 2 ? vH2 : vP2.dFd;
        Location location = this.a(vP2, player2, vU.MELEE, 0L, false);
        if (location == null) {
            location = player2.getLocation();
        }
        if ((vector3 = location.toVector().subtract(player.getLocation().toVector()).setY(0.0)).lengthSquared() < 1.0E-5) {
            vector3 = player.getLocation().getDirection().setY(0.0);
        }
        vector3.normalize();
        Vector vector4 = player.getEyeLocation().getDirection().setY(0.0);
        if (vector4.lengthSquared() < 1.0E-5) {
            vector4 = vector3.clone();
        }
        vector4.normalize();
        Vector vector5 = new Vector(-vector4.getZ(), 0.0, vector4.getX()).multiply(vP2.dFi);
        double d6 = this.h(player.getLocation(), location);
        double d7 = vP2.dFl + vl.dx(nM2.vA());
        vG vG2 = this.a(this.a(vH4, d6 - d7), vH4, nM2);
        double d8 = vG2.GA();
        double d9 = vG2.Gw() * vP2.dDY.QN() * vl.dw(nM2.vz());
        boolean bl6 = vG2.GB();
        if (l2 < vP2.dFn) {
            bl6 = false;
        }
        boolean bl7 = nM2.cdG || vP2.dEG == vQ.LOAD_CROSSBOW || vP2.dEG == vQ.DRAW_BOW || vP2.dEG == vQ.EAT_GAPPLE;
        boolean bl8 = player.isSneaking();
        if (bl7) {
            bl6 = false;
        }
        if (bl8) {
            bl6 = false;
        }
        if ((vector2 = vector4.clone().multiply(d8).add(vector5.clone().multiply(d9))).lengthSquared() > 1.0) {
            vector2.normalize();
        }
        Vector vector6 = vector = d8 < -0.25 ? vector3.clone().multiply(-1.0) : null;
        if (vector != null && vector2.dot(vector) < 0.0) {
            Vector vector7 = new Vector(-vector3.getZ(), 0.0, vector3.getX()).multiply(vP2.dFi);
            vector2 = vector3.clone().multiply(d8).add(vector7.multiply(d9));
            if (vector2.lengthSquared() > 1.0) {
                vector2.normalize();
            }
        }
        double d10 = d4 = bl6 ? 0.2806 : 0.21585;
        if (bl7) {
            d4 *= 0.2;
        }
        if (bl8) {
            d4 *= 0.3;
        }
        double d11 = Math.max(0.0, Math.min(1.0, d2));
        Vector vector8 = vector2.multiply(d4);
        boolean bl9 = this.bW(player);
        boolean bl10 = false;
        if (vector8.lengthSquared() > 1.0E-6 && (vector != null || bl9 || !this.o(player, vector8))) {
            bl10 = true;
            Location location2 = player.getLocation().add(vector8.clone().setY(0.0).normalize().multiply(6.0));
            tU tU2 = object = vector == null ? this.dDc.a(player, location2, vP2.dEb, tV.UHC, l2) : this.dDc.a(player, location2, vector, vP2.dEb, tV.UHC, l2);
            if (((tU)object).NJ()) {
                if (((tU)object).NM()) {
                    d4 = Math.min(d4, 0.19);
                } else if (bl9 || ((tU)object).NN()) {
                    d4 = Math.min(d4, 0.205);
                }
                vector8 = ((tU)object).NK().multiply(d4);
                boolean bl11 = bl2 = ((tU)object).NL() || this.m(player, vector8);
                if (bl9 || ((tU)object).NN() || ((tU)object).NM()) {
                    bl6 = false;
                }
            } else {
                vector8.zero();
                bl2 = false;
                bl6 = false;
            }
        } else {
            bl2 = this.m(player, vector8);
        }
        if (!(bl10 || bl2 || this.o(player, vector8))) {
            int n2 = -vP2.dFi;
            vector5 = vector5.multiply(-1.0);
            vector2 = vector4.clone().multiply(d8).add(vector5.clone().multiply(d9));
            if (vector2.lengthSquared() > 1.0) {
                vector2.normalize();
            }
            if ((bl2 = this.m(player, vector8 = vector2.multiply(d4))) || this.o(player, vector8)) {
                vP2.dFi = n2;
                vP2.dFj = n2;
                vP2.dFk = l2 + 550L;
            } else {
                boolean bl12 = vH4 == vH.RETREAT || d6 < 1.9;
                Vector vector9 = vector3.clone().multiply(bl12 ? -d4 : d4);
                if (this.m(player, vector9) || this.o(player, vector9)) {
                    vector8 = vector9;
                    d8 = bl12 ? -1.0 : 1.0;
                    bl6 = !bl12;
                    bl2 = this.m(player, vector8);
                } else {
                    Vector vector10;
                    Vector vector11 = new Vector(-vector3.getZ(), 0.0, vector3.getX());
                    Vector vector12 = vector11.clone().multiply((double)vP2.dFj * d4);
                    Vector vector13 = vector12.clone().multiply(-1.0);
                    Object object2 = this.m(player, vector12) || this.o(player, vector12) ? vector12 : (vector10 = this.m(player, vector13) || this.o(player, vector13) ? vector13 : null);
                    if (vector10 != null) {
                        int n3;
                        vector8 = vector10;
                        d8 = 0.0;
                        bl6 = false;
                        bl2 = this.m(player, vector8);
                        vP2.dFi = n3 = vector10.dot(vector11) >= 0.0 ? 1 : -1;
                        vP2.dFj = n3;
                        vP2.dFk = l2 + 550L;
                    } else {
                        vector8.zero();
                        bl6 = false;
                    }
                }
            }
        }
        if (d6 < 1.7 + d7 && qh.am((Entity)player) && (d3 = vector8.dot(vector3)) > 0.0) {
            vector8.subtract(vector3.clone().multiply(d3));
            bl6 = false;
        }
        boolean bl13 = qh.am((Entity)player);
        object = player.getVelocity();
        if (bl13 && l3 >= 420L) {
            double d12;
            if (vector8.lengthSquared() < 1.0E-6) {
                object.setX(object.getX() * 0.58);
                object.setZ(object.getZ() * 0.58);
            } else {
                double d13 = 0.72 + d11 * 0.28;
                object.setX(object.getX() * (1.0 - d13) + vector8.getX() * d13);
                object.setZ(object.getZ() * (1.0 - d13) + vector8.getZ() * d13);
            }
            if (d6 < 1.7 + d7 && (d12 = object.clone().setY(0.0).dot(vector3)) > 0.0) {
                object.subtract(vector3.clone().multiply(d12));
            }
            this.c((Vector)object, d4);
        } else {
            double d14 = l3 < 420L ? 0.1 : 0.06;
            object.setX(object.getX() * (1.0 - d14) + vector8.getX() * d14);
            object.setZ(object.getZ() * (1.0 - d14) + vector8.getZ() * d14);
            this.c((Vector)object, l3 < 420L ? 0.48 : 0.3);
        }
        if (bl13 && bl2 && l2 - vP2.dFm >= 350L) {
            object.setY(0.42);
            vP2.dFm = l2;
            player.setJumping(true);
        }
        player.setVelocity((Vector)object);
        player.setSprinting(bl6 && d8 > 0.0);
    }

    private void a(ud ud2, Player player, Player player2, nM nM2, vP vP2, vH vH2, long l2) {
        Vector vector;
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        this.ai(ud2);
        nM2.ceY = qi.g1(player);
        Location location = player.getLocation();
        Location location2 = this.a(vP2, player2, vU.MELEE, 0L, false);
        if (location2 == null) {
            location2 = player2.getLocation();
        }
        if ((vector = location2.toVector().subtract(location.toVector()).setY(0.0)).lengthSquared() < 1.0E-5) {
            vector = location.getDirection().setY(0.0);
        }
        if (vector.lengthSquared() < 1.0E-5) {
            vector = new Vector(0.0, 0.0, 1.0);
        }
        vector.normalize();
        Vector vector2 = player.getEyeLocation().getDirection().setY(0.0);
        if (vector2.lengthSquared() < 1.0E-5) {
            vector2 = vector.clone();
        }
        vector2.normalize();
        Vector vector3 = new Vector(-vector2.getZ(), 0.0, vector2.getX()).multiply(vP2.dFi);
        double d2 = this.h(location, location2);
        double d3 = vP2.dFl + vl.dx(nM2.vA());
        vG vG2 = this.a(this.a(vH2, d2 - d3), vH2, nM2);
        boolean bl2 = nM2.cdG || vP2.dEG == vQ.LOAD_CROSSBOW || vP2.dEG == vQ.DRAW_BOW || vP2.dEG == vQ.EAT_GAPPLE;
        qi.a(ud2, player, location2, nM2, new qj(vG2.GA(), vG2.Gw(), vG2.GB()), vP2.dFi, vP2.dDY.QN() * vl.dw(nM2.vz()), bl2, l2);
        vP2.dFf = l2;
    }

    private void s(ud ud2, Player player, Player player2, nM nM2, long l2) {
        vH vH2;
        if (!(ud2 != null && player != null && player2 != null && nM2 != null && nM2.vy() && this.ap(player, player2) && qi.g1(player))) {
            return;
        }
        if (this.dDa.BC() != null && this.dDa.BC().cy(ud2.mY())) {
            return;
        }
        vP vP2 = this.dDd.get(ud2.mY());
        if (vP2 == null || vP2.dFf == l2) {
            return;
        }
        vH vH3 = vH2 = vP2.dFd == null ? vH.APPROACH : vP2.dFd;
        if (vH2 == vH.STILL && vP2.dEG == vQ.NONE && player2.getLocation().getY() - player.getLocation().getY() > 0.65) {
            vH2 = vH.APPROACH;
        }
        this.a(ud2, player, player2, nM2, vP2, vH2, l2);
    }

    private vG a(vH vH2, double d2) {
        return switch (vH2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 1 -> {
                if (d2 < 1.7) {
                    yield new vG(-0.82, 0.62, false);
                }
                if (d2 < 2.2) {
                    yield new vG(-0.42, 0.88, false);
                }
                if (d2 < 2.7) {
                    yield new vG(0.04, 0.96, false);
                }
                yield new vG(1.0, 0.24, true);
            }
            case 2 -> {
                if (d2 < 4.8) {
                    yield new vG(-1.0, 0.55, false);
                }
                if (d2 > 6.3) {
                    yield new vG(1.0, 0.25, true);
                }
                yield new vG(0.0, 0.85, false);
            }
            case 3 -> {
                if (d2 > 2.75) {
                    yield new vG(0.82, 0.55, false);
                }
                if (d2 < 2.15) {
                    yield new vG(-0.72, 0.7, false);
                }
                yield new vG(0.12, 0.92, false);
            }
            case 4, 6 -> new vG(-1.0, 0.45, false);
            case 7 -> new vG(0.1, 1.0, false);
            case 5 -> {
                if (d2 < 1.7) {
                    yield new vG(-0.82, 0.68, false);
                }
                if (d2 < 2.2) {
                    yield new vG(-0.46, 1.0, false);
                }
                if (d2 < 2.7) {
                    yield new vG(0.02, 1.0, false);
                }
                yield new vG(0.34, 1.0, false);
            }
            case 0 -> new vG(0.0, 0.0, false);
        };
    }

    private vG a(vG vG2, vH vH2, nM nM2) {
        if (vH2 != vH.APPROACH && vH2 != vH.STRAFE && vH2 != vH.FLANK) {
            return vG2;
        }
        int n2 = nM2.vA();
        double d2 = Math.max(-1.0, Math.min(1.0, vG2.GA() + vl.dy(n2)));
        double d3 = Math.max(-1.0, Math.min(1.0, vG2.Gw() * vl.dz(n2)));
        boolean bl2 = vG2.GB() || n2 >= 3 && d2 >= 0.82;
        return new vG(d2, d3, bl2);
    }

    private boolean m(Player player, Vector vector) {
        if (vector.lengthSquared() < 1.0E-6 || !qh.am((Entity)player)) {
            return false;
        }
        if (!player.getLocation().add(0.0, 2.0, 0.0).getBlock().isPassable()) {
            return false;
        }
        Location location = player.getLocation().add(vector.clone().normalize().multiply(0.75));
        return location.getBlock().getType().isSolid() && !location.clone().add(0.0, 1.0, 0.0).getBlock().getType().isSolid() && !location.clone().add(0.0, 2.0, 0.0).getBlock().getType().isSolid();
    }

    private boolean n(Player player, Vector vector) {
        if (vector.lengthSquared() < 1.0E-5) {
            return true;
        }
        Location location = player.getLocation().add(vector.clone().normalize().multiply(0.75));
        Material material = location.getBlock().getType();
        Material material2 = location.clone().add(0.0, 1.0, 0.0).getBlock().getType();
        Material material3 = location.clone().add(0.0, -0.35, 0.0).getBlock().getType();
        if (material.isSolid() || material2.isSolid() || this.ag(material) || this.ag(material3)) {
            return false;
        }
        if (!material3.isSolid()) {
            Material material4 = location.clone().add(0.0, -1.35, 0.0).getBlock().getType();
            return material4.isSolid() && !this.ag(material4);
        }
        return true;
    }

    private boolean o(Player player, Vector vector) {
        if (!this.n(player, vector) || vector.lengthSquared() < 1.0E-5) {
            return vector.lengthSquared() < 1.0E-5;
        }
        Location location = player.getLocation().add(vector.clone().normalize().multiply(0.75));
        return location.getBlock().getType() != Material.COBWEB && location.clone().add(0.0, 1.0, 0.0).getBlock().getType() != Material.COBWEB;
    }

    private boolean bW(Player player) {
        Block block = player.getLocation().getBlock();
        Block block2 = block.getRelative(BlockFace.UP);
        int n2 = 0;
        for (BlockFace blockFace : dCZ) {
            if (block.getRelative(blockFace).isPassable() && block2.getRelative(blockFace).isPassable()) continue;
            ++n2;
        }
        return n2 >= 2;
    }

    private boolean ag(Material material) {
        return material == Material.LAVA || material == Material.FIRE || material == Material.SOUL_FIRE || material == Material.CACTUS || material == Material.SWEET_BERRY_BUSH || material == Material.POWDER_SNOW || material == Material.MAGMA_BLOCK;
    }

    private void ag(ud ud2, Player player, Player player2, nM nM2, vP vP2, long l2) {
        Location location;
        if (this.z0(player)) {
            this.a(ud2, player, player2, nM2, vP2, vH.APPROACH, l2);
            Location location2 = this.b(player, player2, vP2, 2);
            if (location2 != null) {
                vP2.dDW.a(player, location2, nM2.vz(), l2, vo.MELEE);
            }
            return;
        }
        boolean bl2 = (vP2.dEk == null || vP2.dEk.Rg()) && this.i(player, player2);
        double d2 = switch (nM2.vA()) {
            case 0 -> 0.86;
            case 1 -> 0.92;
            case 2 -> 0.97;
            default -> 1.0;
        };
        Location location3 = this.a(vP2, player2, bl2 ? 2 : 0);
        this.a(ud2, player, player2, nM2, vP2, location3, bl2, l2, d2);
        if (bl2 && (location = this.b(player, player2, vP2, 1)) != null) {
            vP2.dDW.a(player, location, nM2.vz(), l2, vo.MELEE);
        }
    }

    private void a(ud ud2, Player player, Player player2, nM nM2, vP vP2, Location location, boolean bl2, long l2, double d2) {
        this.ai(ud2);
        ud2.NX().cancelNavigation();
        if (location == null || location.getWorld() == null || !location.getWorld().equals((Object)player.getWorld())) {
            this.a(ud2, player, player2, nM2, vP2, vH.FLANK, l2, 0.58);
            return;
        }
        tU tU2 = this.dDc.a(player, location, vP2.dEb, tV.UHC, l2);
        if (bl2 && tU2.NI()) {
            this.i(player, vP2, l2);
            vP2.dEu = true;
            this.a(ud2, player, player2, nM2, vP2, vH.APPROACH, l2, d2);
            return;
        }
        vP2.dEu = false;
        this.a(player, nM2, vP2, tU2, l2, d2);
    }

    private void a(Player player, nM nM2, vP vP2, tU tU2, long l2, double d2) {
        long l3;
        long l4 = l3 = nM2.cee ? l2 - nM2.cef : Long.MAX_VALUE;
        if (vl.e0(l3)) {
            return;
        }
        player.setJumping(false);
        Vector vector = tU2.NK();
        boolean bl2 = nM2.cdG || vP2.dEG == vQ.LOAD_CROSSBOW || vP2.dEG == vQ.DRAW_BOW || vP2.dEG == vQ.EAT_GAPPLE;
        boolean bl3 = player.isSneaking();
        double d3 = 0.2806 * Math.max(0.82, Math.min(1.0, d2));
        if (bl2) {
            d3 *= 0.2;
        }
        if (bl3) {
            d3 *= 0.3;
        }
        Vector vector2 = player.getVelocity();
        boolean bl4 = qh.am((Entity)player);
        if (!tU2.NJ()) {
            if (bl4) {
                vector2.setX(vector2.getX() * 0.45);
                vector2.setZ(vector2.getZ() * 0.45);
                player.setVelocity(vector2);
            }
            player.setSprinting(false);
            return;
        }
        Vector vector3 = vector.multiply(d3);
        if (bl4 && l3 >= 420L) {
            double d4 = 0.82 + Math.max(0.0, Math.min(1.0, d2)) * 0.18;
            vector2.setX(vector2.getX() * (1.0 - d4) + vector3.getX() * d4);
            vector2.setZ(vector2.getZ() * (1.0 - d4) + vector3.getZ() * d4);
        } else {
            double d5 = l3 < 420L ? 0.1 : 0.07;
            vector2.setX(vector2.getX() * (1.0 - d5) + vector3.getX() * d5);
            vector2.setZ(vector2.getZ() * (1.0 - d5) + vector3.getZ() * d5);
        }
        this.c(vector2, bl4 ? d3 : (l3 < 420L ? 0.48 : 0.3));
        if (bl4 && tU2.NL() && l2 - vP2.dFm >= 350L) {
            vector2.setY(Math.max(0.42, vector2.getY()));
            vP2.dFm = l2;
            player.setJumping(true);
        }
        player.setVelocity(vector2);
        player.setSprinting(!bl2 && !bl3);
    }

    private void i(Player player, vP vP2, long l2) {
        double d2;
        if (l2 < vP2.dEx) {
            return;
        }
        Location location = player.getLocation();
        if (!vP2.dEu || vP2.dEv == null || vP2.dEv.getWorld() == null || !vP2.dEv.getWorld().equals((Object)location.getWorld())) {
            vP2.dEv = location;
            vP2.dEw = l2;
            return;
        }
        long l3 = l2 - vP2.dEw;
        double d3 = location.getX() - vP2.dEv.getX();
        double d4 = d3 * d3 + (d2 = location.getZ() - vP2.dEv.getZ()) * d2;
        if (vq.a(l3, d4, qh.am((Entity)player))) {
            int n2;
            int n3 = n2 = vP2.dFj == 0 ? -vP2.dFi : -vP2.dFj;
            if (n2 == 0) {
                n2 = 1;
            }
            vP2.dFi = n2;
            vP2.dFj = n2;
            vP2.dFk = l2 + 550L;
            vP2.dEx = l2 + 700L;
            vP2.dEv = location;
            vP2.dEw = l2;
            return;
        }
        if (l3 >= 700L) {
            vP2.dEv = location;
            vP2.dEw = l2;
        }
    }

    private void a(ud ud2, vP vP2, long l2) {
        ud2.NX().cancelNavigation();
        this.dDc.a(vP2.dEb);
        vP2.dEu = false;
        vP2.dEv = null;
        vP2.dEw = 0L;
        vP2.dEx = 0L;
    }

    private void b(ud ud2, vP vP2, long l2) {
        if (ud2.NX().isNavigating()) {
            ud2.NX().cancelNavigation();
        }
    }

    private void ai(ud ud2) {
        ub ub2 = ud2.ah(ub.class);
        if (ub2 != null && ub2.getFollowing() != null) {
            ub2.follow(null);
        }
    }

    private Block a(Player player, vP vP2, Player player2, Material material) {
        if (player == null || vP2.dEk == null || !vP2.dEk.Rg()) {
            return null;
        }
        BoundingBox boundingBox = this.i(player2, vP2);
        Vector vector = this.c(vP2);
        vector.setY(Math.max(-0.32, Math.min(0.32, vector.getY())));
        Vector vector2 = vP2.dEs.clone().setY(0.0);
        int n2 = this.a(vP2, material, vP2.dEd);
        int n3 = vP2.dEa.g0(vP2.dEd);
        int n4 = Math.max(0, n2 - 1 - n3);
        int n5 = Math.min(10, n2 + (material == Material.COBWEB ? 3 : 2) + n3);
        ArrayList<Block> arrayList = new ArrayList<Block>();
        HashSet<String> hashSet = new HashSet<String>();
        for (int i2 = n4; i2 <= n5; ++i2) {
            BoundingBox boundingBox2 = this.a(player2.getWorld(), boundingBox, vector, vector2, i2);
            int n6 = (int)Math.floor(boundingBox2.getMinY() + 0.06);
            int n7 = (int)Math.floor(boundingBox2.getMinX() + 1.0E-6);
            int n8 = (int)Math.floor(boundingBox2.getMaxX() - 1.0E-6);
            int n9 = (int)Math.floor(boundingBox2.getMinZ() + 1.0E-6);
            int n10 = (int)Math.floor(boundingBox2.getMaxZ() - 1.0E-6);
            for (int i3 = n7; i3 <= n8; ++i3) {
                for (int i4 = n9; i4 <= n10; ++i4) {
                    Block block = player2.getWorld().getBlockAt(i3, n6, i4);
                    if (!hashSet.add(this.ap(block))) continue;
                    arrayList.add(block);
                }
            }
        }
        Block block = null;
        double d2 = Double.NEGATIVE_INFINITY;
        BoundingBox boundingBox3 = player.getBoundingBox().clone().expand(0.035, 0.0, 0.035);
        for (Block block2 : arrayList) {
            BoundingBox boundingBox4;
            if (!this.ai(block2.getType()) || material == Material.LAVA && !this.dDb.av(block2) || this.dDb.s(player, block2) == null || boundingBox3.overlaps(boundingBox4 = this.ar(block2))) continue;
            double d3 = 0.0;
            for (int i5 = n4; i5 <= n5; ++i5) {
                BoundingBox boundingBox5 = this.a(player2.getWorld(), boundingBox, vector, vector2, i5);
                double d4 = this.e(boundingBox5);
                if (d4 <= 1.0E-9) continue;
                double d5 = this.b(boundingBox5, boundingBox4) / d4;
                int n11 = i5 - n2;
                double d6 = switch (n11) {
                    case -1 -> 0.72;
                    case 0 -> 1.12;
                    case 1 -> 1.3;
                    case 2 -> 1.02;
                    default -> 0.68 / (1.0 + (double)Math.max(0, Math.abs(n11) - 2) * 0.42);
                };
                d3 += d5 * d6;
            }
            if (block2.getRelative(0, -1, 0).getType().isSolid()) {
                d3 += 0.16;
            }
            if (!((d3 -= this.a(player.getEyeLocation(), block2) * 0.025) > d2)) continue;
            block = block2;
            d2 = d3;
        }
        return d2 >= 0.1 ? block : null;
    }

    private int a(vP vP2, Material material, long l2) {
        long l3;
        long l4 = l3 = material == Material.COBWEB ? 75L : 65L;
        if (vP2.dGQ != vR.NONE && vP2.dGS > 0L) {
            l4 = Math.max(l3, Math.max(0L, vP2.dGS - l2) + 50L);
        }
        vU vU2 = switch (material) {
            case Material.COBWEB -> vU.COBWEB;
            case Material.WATER -> vU.WATER;
            default -> vU.LAVA;
        };
        return vP2.dEa.b(vU2, this.b(vP2, l2), l4, this.b(vP2), false, l2);
    }

    private long p(vP vP2) {
        if (vP2 == null || vP2.dGQ == vR.NONE || vP2.dGS <= 0L) {
            return 50L;
        }
        return Math.max(50L, vP2.dGS - vP2.dEd + 50L);
    }

    private BoundingBox a(World world, BoundingBox boundingBox, Vector vector, Vector vector2, int n2) {
        double d2 = n2 <= 1 ? 0.0 : 0.04 * (double)n2 * (double)(n2 - 1);
        double d3 = 0.0;
        double d4 = 0.0;
        double d5 = vector.getX();
        double d6 = vector.getZ();
        double d7 = Math.sqrt(d5 * d5 + d6 * d6);
        double d8 = Math.max(0.34, Math.min(1.0, d7 + 0.16));
        for (int i2 = 0; i2 < n2; ++i2) {
            double d9;
            d3 += d5;
            d4 += d6;
            double d10 = Math.pow(0.58, i2);
            if (!((d9 = Math.sqrt((d5 += vector2.getX() * d10) * d5 + (d6 += vector2.getZ() * d10) * d6)) > d8)) continue;
            double d11 = d8 / d9;
            d5 *= d11;
            d6 *= d11;
        }
        Vector vector3 = new Vector(d3, vector.getY() * (double)n2 - d2, d4);
        BoundingBox boundingBox2 = boundingBox.clone().shift(vector3);
        if (world == null || boundingBox2.getMinY() >= boundingBox.getMinY()) {
            return boundingBox2;
        }
        double d12 = Double.NEGATIVE_INFINITY;
        int n3 = (int)Math.floor(boundingBox2.getMinX() + 1.0E-6);
        int n4 = (int)Math.floor(boundingBox2.getMaxX() - 1.0E-6);
        int n5 = (int)Math.floor(boundingBox2.getMinZ() + 1.0E-6);
        int n6 = (int)Math.floor(boundingBox2.getMaxZ() - 1.0E-6);
        int n7 = (int)Math.floor(boundingBox.getMinY() + 0.1);
        int n8 = (int)Math.floor(boundingBox2.getMinY() - 0.15);
        for (int i3 = n3; i3 <= n4; ++i3) {
            for (int i4 = n5; i4 <= n6; ++i4) {
                for (int i5 = n7; i5 >= n8; --i5) {
                    double d13;
                    Block block = world.getBlockAt(i3, i5, i4);
                    if (!block.getType().isSolid() || !((d13 = block.getBoundingBox().getMaxY()) > boundingBox2.getMinY() - 0.02) || !(d13 <= boundingBox.getMinY() + 0.1)) continue;
                    d12 = Math.max(d12, d13);
                }
            }
        }
        if (d12 > boundingBox2.getMinY()) {
            boundingBox2.shift(0.0, d12 - boundingBox2.getMinY(), 0.0);
        }
        return boundingBox2;
    }

    private BoundingBox ar(Block block) {
        return new BoundingBox((double)block.getX(), (double)block.getY(), (double)block.getZ(), (double)block.getX() + 1.0, (double)block.getY() + 1.0, (double)block.getZ() + 1.0);
    }

    private double e(BoundingBox boundingBox) {
        return Math.max(0.0, boundingBox.getMaxX() - boundingBox.getMinX()) * Math.max(0.0, boundingBox.getMaxY() - boundingBox.getMinY()) * Math.max(0.0, boundingBox.getMaxZ() - boundingBox.getMinZ());
    }

    private double b(BoundingBox boundingBox, BoundingBox boundingBox2) {
        double d2 = Math.max(0.0, Math.min(boundingBox.getMaxX(), boundingBox2.getMaxX()) - Math.max(boundingBox.getMinX(), boundingBox2.getMinX()));
        double d3 = Math.max(0.0, Math.min(boundingBox.getMaxY(), boundingBox2.getMaxY()) - Math.max(boundingBox.getMinY(), boundingBox2.getMinY()));
        double d4 = Math.max(0.0, Math.min(boundingBox.getMaxZ(), boundingBox2.getMaxZ()) - Math.max(boundingBox.getMinZ(), boundingBox2.getMinZ()));
        return d2 * d3 * d4;
    }

    private Block as(Block block) {
        if (block == null) {
            return null;
        }
        Block block2 = block.getRelative(0, 1, 0);
        return this.ai(block2.getType()) && this.dDb.av(block2) ? block2 : null;
    }

    private boolean d(Block block, Block block2) {
        if (block == null || block2 == null || !block.getWorld().equals((Object)block2.getWorld())) {
            return false;
        }
        return block.getX() == block2.getX() && block.getZ() == block2.getZ() && block.getY() == block2.getY() + 1;
    }

    private Block a(Player player, Block block, vP vP2, long l2, double d2) {
        if (block == null) {
            return null;
        }
        Block block2 = block.getRelative(0, 1, 0);
        if (!this.ai(block2.getType()) || !this.dDb.av(block2) || !this.c(player, block2, d2) || this.dDb.s(player, block2) == null || this.b(vP2, vR.WEB_LAVA, block2, l2)) {
            return null;
        }
        return block2;
    }

    private double br(nM nM2) {
        return nM2 != null && nM2.vA() >= 2 ? 0.82 : 1.02;
    }

    private boolean b(vP vP2, Player player) {
        if (this.c(vP2, player) != null) {
            return true;
        }
        Block block = this.a(vP2, player, 0).getBlock();
        if (block.getType() == Material.WATER || block.getRelative(0, 1, 0).getType() == Material.WATER) {
            return true;
        }
        for (Block block2 : this.au(block)) {
            if (block2.getType() != Material.WATER) continue;
            return true;
        }
        return false;
    }

    private Block c(vP vP2, Player player) {
        Location location;
        ArrayList<Block> arrayList = new ArrayList<Block>();
        HashSet<String> hashSet = new HashSet<String>();
        this.a(arrayList, hashSet, vP2.dIg);
        this.a(arrayList, hashSet, vP2.dHg);
        this.a(arrayList, hashSet, vP2.dHj);
        this.a(arrayList, hashSet, vP2.dIa);
        this.a(arrayList, hashSet, this.a(vP2, player, 0).getBlock());
        Location location2 = location = vP2.dEk == null ? null : vP2.dEk.Rd();
        if (location != null) {
            long l2 = vP2.dEd > 0L ? vP2.dEd : vP2.dEk.Rc();
            int n2 = vP2.dEa.b(vU.WATER, this.b(vP2, l2), 0L, this.b(vP2), this.av(location), l2);
            int n3 = vP2.dEa.g0(l2);
            for (int i2 = Math.max(0, n2 - n3 - 1); i2 <= Math.min(10, n2 + n3 + 1); ++i2) {
                Location location3 = location.clone().add(this.a(vP2, (double)i2, 4.5));
                this.a(arrayList, hashSet, location3.getBlock());
            }
        }
        for (Block block : arrayList) {
            if (block.getType() != Material.WATER || !this.at(block)) continue;
            return block;
        }
        return null;
    }

    private void a(List<Block> list, Set<String> set, Block block) {
        if (block == null) {
            return;
        }
        ArrayList<Block> arrayList = new ArrayList<Block>();
        arrayList.add(block);
        arrayList.add(block.getRelative(0, 1, 0));
        arrayList.add(block.getRelative(0, -1, 0));
        arrayList.addAll(this.au(block));
        for (Block block2 : arrayList) {
            if (!set.add(this.ap(block2))) continue;
            list.add(block2);
        }
    }

    private boolean at(Block block) {
        Levelled levelled;
        BlockData blockData = block.getBlockData();
        return !(blockData instanceof Levelled) || (levelled = (Levelled)blockData).getLevel() == levelled.getMinimumLevel();
    }

    private Block d(vP vP2, Player player) {
        Block block = this.a(vP2, player, vU.COBWEB, this.p(vP2), false).getBlock();
        Block block2 = block.getRelative(0, 1, 0);
        if (this.ai(block2.getType())) {
            return block2;
        }
        if (this.ai(block.getType())) {
            return block;
        }
        return null;
    }

    private Block e(vP vP2, Player player) {
        Block block = this.a(vP2, player, vU.COBWEB, this.p(vP2), false).getBlock();
        Block block2 = block.getRelative(0, 1, 0);
        if (!this.ai(block2.getType())) {
            return null;
        }
        for (Block block3 : this.au(block2)) {
            if (!block3.getType().isSolid()) continue;
            return block2;
        }
        return null;
    }

    private Block c(vP vP2, Player player, Block block) {
        Vector vector = this.h(vP2, player);
        if (vector.lengthSquared() < 1.0E-4) {
            vector = new Vector(1.0, 0.0, 0.0);
        }
        vector.normalize();
        Block block2 = block.getWorld().getBlockAt(block.getX() + (int)Math.round(vector.getX()), block.getY() - 1, block.getZ() + (int)Math.round(vector.getZ()));
        return this.ai(block2.getType()) ? block2 : null;
    }

    private Block a(Player player, vP vP2, Player player2) {
        int n2;
        Vector vector = vP2.dEq.clone().setY(0.0);
        if (vector.lengthSquared() < 0.01) {
            vector = this.h(vP2, player2);
        }
        if ((vector = this.a(player, vP2, player2, vector)).lengthSquared() < 0.01) {
            return null;
        }
        vector.normalize();
        int n3 = Math.abs(vector.getX()) >= Math.abs(vector.getZ()) ? (vector.getX() >= 0.0 ? 1 : -1) : (n2 = 0);
        int n4 = n2 == 0 ? (vector.getZ() >= 0.0 ? 1 : -1) : 0;
        Block block = this.a(vP2, player2, vU.COBWEB, this.p(vP2), false).getBlock();
        Block block2 = block.getRelative(n2, 0, n4);
        if (this.ai(block2.getType()) && block2.getRelative(0, -1, 0).getType().isSolid() && this.dDb.s(player, block2) != null) {
            return block2;
        }
        return null;
    }

    private Vector a(Player player, vP vP2, Player player2, Vector vector) {
        Vector vector2;
        Vector vector3 = vector2 = vector == null ? new Vector() : vector.clone().setY(0.0);
        if (Math.abs(vP2.dDB) < 0.35) {
            return vector2;
        }
        Vector vector4 = this.a(vP2, player2, vU.MELEE, 0L, false).toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector4.lengthSquared() < 1.0E-6) {
            return vector2;
        }
        vector4.normalize();
        Vector vector5 = new Vector(-vector4.getZ(), 0.0, vector4.getX()).multiply(Math.signum(vP2.dDB));
        if (vector2.lengthSquared() < 0.006) {
            return vector5;
        }
        double d2 = Math.min(0.42, 0.18 + (Math.abs(vP2.dDB) - 0.35) * 0.37);
        return vector2.normalize().multiply(1.0 - d2).add(vector5.multiply(d2));
    }

    private Block a(vP vP2, Player player, Player player2) {
        Vector vector = this.a(vP2, player2, vU.WATER, this.p(vP2), false).toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 0.01) {
            return null;
        }
        Location location = player.getLocation().add(vector.normalize().multiply(1.25));
        Block block = location.getBlock();
        if (this.ai(block.getType()) && block.getRelative(0, -1, 0).getType().isSolid()) {
            return block;
        }
        return null;
    }

    private Block f(Block block, Player player) {
        ArrayList<Block> arrayList = new ArrayList<Block>();
        arrayList.add(block.getRelative(0, 1, 0));
        arrayList.addAll(this.au(block));
        HashSet<CallSite> hashSet = new HashSet<CallSite>();
        for (Block block2 : arrayList) {
            String string = block2.getX() + ":" + block2.getY() + ":" + block2.getZ();
            if (!hashSet.add((CallSite)((Object)string)) || !this.ai(block2.getType()) || this.dDb.s(player, block2) == null) continue;
            return block2;
        }
        return null;
    }

    private Block j(Player player, vP vP2, long l2) {
        Block block = player.getLocation().getBlock();
        ArrayList<Block> arrayList = new ArrayList<Block>();
        arrayList.add(block);
        arrayList.addAll(this.au(block));
        for (Block block2 : arrayList) {
            if (vP2.dII != null && l2 < vP2.dIJ && vP2.dII.equals((Object)block2) || !this.ai(block2.getType()) || this.dDb.s(player, block2) == null) continue;
            return block2;
        }
        return null;
    }

    private vK bX(Player player) {
        if (player == null || player.getWorld() == null) {
            return null;
        }
        BoundingBox boundingBox = player.getBoundingBox();
        double d2 = Math.max(1.0E-6, boundingBox.getMaxX() - boundingBox.getMinX());
        double d3 = Math.max(1.0E-6, boundingBox.getMaxY() - boundingBox.getMinY());
        double d4 = Math.max(1.0E-6, boundingBox.getMaxZ() - boundingBox.getMinZ());
        double d5 = d2 * d3 * d4;
        double d6 = Math.max(boundingBox.getMinY() + d3 * 0.68, player.getEyeLocation().getY() - 0.3);
        double d7 = 1.0E-7;
        int n2 = (int)Math.floor(boundingBox.getMinX() + d7);
        int n3 = (int)Math.floor(boundingBox.getMaxX() - d7);
        int n4 = (int)Math.floor(boundingBox.getMinY() + d7);
        int n5 = (int)Math.floor(boundingBox.getMaxY() - d7);
        int n6 = (int)Math.floor(boundingBox.getMinZ() + d7);
        int n7 = (int)Math.floor(boundingBox.getMaxZ() - d7);
        Block block = null;
        double d8 = -1.0;
        Block block2 = null;
        double d9 = -1.0;
        double d10 = 0.0;
        World world = player.getWorld();
        for (int i2 = n2; i2 <= n3; ++i2) {
            for (int i3 = n4; i3 <= n5; ++i3) {
                for (int i4 = n6; i4 <= n7; ++i4) {
                    double d11;
                    double d12;
                    double d13;
                    double d14;
                    Block block3 = world.getBlockAt(i2, i3, i4);
                    if (block3.getType() != Material.COBWEB || (d14 = (d13 = Math.max(0.0, Math.min(boundingBox.getMaxX(), (double)i2 + 1.0) - Math.max(boundingBox.getMinX(), (double)i2))) * (d12 = Math.max(0.0, Math.min(boundingBox.getMaxY(), (double)i3 + 1.0) - Math.max(boundingBox.getMinY(), (double)i3))) * (d11 = Math.max(0.0, Math.min(boundingBox.getMaxZ(), (double)i4 + 1.0) - Math.max(boundingBox.getMinZ(), (double)i4)))) <= 1.0E-9) continue;
                    d10 += d14;
                    double d15 = Math.max(0.0, Math.min(boundingBox.getMaxY(), (double)i3 + 1.0) - Math.max(d6, (double)i3));
                    double d16 = d13 * d15 * d11;
                    if (d16 > 1.0E-9 && (block2 == null || d16 > d9 || Math.abs(d16 - d9) < 1.0E-9 && i3 > block2.getY())) {
                        block2 = block3;
                        d9 = d16;
                    }
                    if (block != null && !(d14 > d8) && (!(Math.abs(d14 - d8) < 1.0E-9) || i3 >= block.getY())) continue;
                    block = block3;
                    d8 = d14;
                }
            }
        }
        if (block == null) {
            return null;
        }
        if (block2 != null) {
            block = block2;
        }
        double d17 = Math.min(1.0, d10 / d5);
        return new vK(block, block2, d17);
    }

    private boolean a(ud ud2, Player player, nM nM2, vP vP2, vK vK2, long l2) {
        if (vK2.Dv() == null) {
            return false;
        }
        double d2 = 0.0539625;
        if (player.isSneaking()) {
            d2 *= 0.3;
        }
        if (nM2 != null && nM2.cdG) {
            d2 *= 0.2;
        }
        BoundingBox boundingBox = player.getBoundingBox();
        Block block = vK2.Dv();
        double[] dArray = new double[]{boundingBox.getMaxX() - (double)block.getX(), (double)block.getX() + 1.0 - boundingBox.getMinX(), boundingBox.getMaxZ() - (double)block.getZ(), (double)block.getZ() + 1.0 - boundingBox.getMinZ()};
        Vector[] vectorArray = new Vector[]{new Vector(-1.0, 0.0, 0.0), new Vector(1.0, 0.0, 0.0), new Vector(0.0, 0.0, -1.0), new Vector(0.0, 0.0, 1.0)};
        boolean[] blArray = new boolean[vectorArray.length];
        Vector vector = null;
        for (int i2 = 0; i2 < vectorArray.length; ++i2) {
            int n2 = -1;
            for (int i3 = 0; i3 < dArray.length; ++i3) {
                if (blArray[i3] || n2 >= 0 && !(dArray[i3] < dArray[n2])) continue;
                n2 = i3;
            }
            if (n2 < 0) break;
            blArray[n2] = true;
            Vector vector2 = vectorArray[n2].clone().multiply(d2);
            if (!this.n(player, vector2)) continue;
            vector = vector2;
            break;
        }
        if (vector == null) {
            return false;
        }
        this.ai(ud2);
        this.b(ud2, vP2, l2);
        ud2.NX().cancelNavigation();
        player.setSprinting(false);
        player.setJumping(false);
        Vector vector3 = player.getVelocity();
        vector3.setX(vector.getX());
        vector3.setZ(vector.getZ());
        this.c(vector3, d2);
        player.setVelocity(vector3);
        return true;
    }

    private Block bY(Player player) {
        vK vK2 = this.bX(player);
        return vK2 == null ? null : vK2.Dv();
    }

    private boolean av(Location location) {
        if (location == null || location.getWorld() == null) {
            return false;
        }
        return location.getBlock().getType() == Material.COBWEB || location.clone().add(0.0, 0.9, 0.0).getBlock().getType() == Material.COBWEB || location.clone().add(0.0, 1.55, 0.0).getBlock().getType() == Material.COBWEB;
    }

    private Block f(vP vP2, Player player) {
        return this.a(player.getWorld(), this.i(player, vP2), false);
    }

    private Block g(vP vP2, Player player) {
        return this.a(player.getWorld(), this.i(player, vP2), true);
    }

    private Block a(Player player, vP vP2, Player player2, long l2) {
        if (l2 >= vP2.dIq) {
            vP2.dIp = null;
            vP2.dIq = 0L;
        }
        Block block = null;
        double d2 = Double.POSITIVE_INFINITY;
        for (Block block2 : this.a(player2.getWorld(), this.i(player2, vP2))) {
            if (vP2.dIp != null && vP2.dIp.equals((Object)block2) && l2 < vP2.dIq || this.dDb.d(player, block2) == null) continue;
            double d3 = this.a(player.getEyeLocation(), block2);
            if (block != null && block2.getY() >= block.getY() && (block2.getY() != block.getY() || !(d3 < d2))) continue;
            block = block2;
            d2 = d3;
        }
        return block;
    }

    private List<Block> a(World world, BoundingBox boundingBox) {
        ArrayList<Block> arrayList = new ArrayList<Block>();
        if (world == null || boundingBox == null) {
            return arrayList;
        }
        double d2 = 1.0E-7;
        int n2 = (int)Math.floor(boundingBox.getMinX() + d2);
        int n3 = (int)Math.floor(boundingBox.getMaxX() - d2);
        int n4 = (int)Math.floor(boundingBox.getMinY() + d2);
        int n5 = (int)Math.floor(boundingBox.getMaxY() - d2);
        int n6 = (int)Math.floor(boundingBox.getMinZ() + d2);
        int n7 = (int)Math.floor(boundingBox.getMaxZ() - d2);
        for (int i2 = n2; i2 <= n3; ++i2) {
            for (int i3 = n4; i3 <= n5; ++i3) {
                for (int i4 = n6; i4 <= n7; ++i4) {
                    Block block = world.getBlockAt(i2, i3, i4);
                    if (block.getType() != Material.COBWEB || !this.ar(block).overlaps(boundingBox)) continue;
                    arrayList.add(block);
                }
            }
        }
        return arrayList;
    }

    private Block a(World world, BoundingBox boundingBox, boolean bl2) {
        if (world == null || boundingBox == null) {
            return null;
        }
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
                    boolean bl3;
                    double d4;
                    double d5;
                    double d6;
                    double d7;
                    Block block2 = world.getBlockAt(i2, i3, i4);
                    if (block2.getType() != Material.COBWEB || (d7 = (d6 = Math.max(0.0, Math.min(boundingBox.getMaxX(), (double)i2 + 1.0) - Math.max(boundingBox.getMinX(), (double)i2))) * (d5 = Math.max(0.0, Math.min(boundingBox.getMaxY(), (double)i3 + 1.0) - Math.max(boundingBox.getMinY(), (double)i3))) * (d4 = Math.max(0.0, Math.min(boundingBox.getMaxZ(), (double)i4 + 1.0) - Math.max(boundingBox.getMinZ(), (double)i4)))) <= 1.0E-9) continue;
                    boolean bl4 = bl3 = block == null || bl2 && (i3 < block.getY() || i3 == block.getY() && d7 > d3) || !bl2 && (d7 > d3 || Math.abs(d7 - d3) < 1.0E-9 && i3 < block.getY());
                    if (!bl3) continue;
                    block = block2;
                    d3 = d7;
                }
            }
        }
        return block;
    }

    private Location a(vP vP2, Player player, int n2) {
        Location location = this.a(vP2, n2);
        return location != null ? location : player.getLocation();
    }

    private double b(vP vP2, Player player, Player player2) {
        Location location = this.a(vP2, player2, vU.MELEE, 0L, false);
        return this.h(player.getLocation(), location != null ? location : player2.getLocation());
    }

    private Vector h(vP vP2, Player player) {
        if (vP2.dEk != null) {
            if (vP2.dEk.Rl() != null && vP2.dEk.Rl().lengthSquared() > 1.0E-5) {
                return vP2.dEk.Rl().clone().setY(0.0);
            }
            Vector vector = vP2.dEm.clone().setY(0.0);
            return vector.lengthSquared() > 1.0E-5 ? vector : new Vector();
        }
        return player.getLocation().getDirection().setY(0.0);
    }

    private Vector aw(Location location) {
        if (location == null) {
            return new Vector();
        }
        double d2 = Math.toRadians(location.getYaw());
        return new Vector(-Math.sin(d2), 0.0, Math.cos(d2));
    }

    private List<Block> au(Block block) {
        return List.of(block.getRelative(1, 0, 0), block.getRelative(-1, 0, 0), block.getRelative(0, 0, 1), block.getRelative(0, 0, -1));
    }

    private boolean c(Player player, Block block, double d2) {
        Location location = block.getLocation().add(0.5, 0.0, 0.5);
        BoundingBox boundingBox = this.ar(block);
        return this.h(player.getLocation(), location) >= d2 && !player.getBoundingBox().clone().expand(0.18, 0.0, 0.18).overlaps(boundingBox);
    }

    private boolean a(vP vP2, Location location) {
        if (vP2.dEk == null || vP2.dEq.lengthSquared() < 1.0E-4) {
            return false;
        }
        long l2 = vP2.dEd > 0L ? vP2.dEd : vP2.dEk.Rc();
        long l3 = vP2.dEa.a(vU.MELEE, this.b(vP2, l2), 0L, this.b(vP2), this.av(vP2.dEk.Rd()), l2);
        Location location2 = vP2.dEk.Rd().clone().add(this.a(vP2, (double)l3 / 50.0, 1.65));
        Vector vector = location.toVector().subtract(location2.toVector()).setY(0.0);
        Vector vector2 = vP2.dEq.clone().setY(0.0);
        if (vector.lengthSquared() < 1.0E-4 || vector2.lengthSquared() < 1.0E-4) {
            return false;
        }
        return vector.normalize().dot(vector2.normalize()) > 0.48;
    }

    private boolean i(vP vP2, Player player) {
        Location location = this.a(vP2, player, vU.COBWEB, 75L, false);
        if (location == null || location.getWorld() == null) {
            return false;
        }
        Location location2 = location.clone().add(0.0, 0.32, 0.0);
        RayTraceResult rayTraceResult = location.getWorld().rayTraceBlocks(location2, new Vector(0.0, -1.0, 0.0), 1.55, FluidCollisionMode.NEVER, true);
        return rayTraceResult != null && rayTraceResult.getHitBlock() != null && rayTraceResult.getHitBlock().getType().isSolid();
    }

    private boolean c(vP vP2, Block block) {
        if (vP2 == null || block == null) {
            return false;
        }
        Vector vector = vP2.dEq.clone().setY(0.0);
        if (vector.lengthSquared() < 0.0025) {
            return false;
        }
        vector.normalize();
        for (Block block2 : this.au(block)) {
            Vector vector2;
            if (!block2.getType().isSolid() || !((vector2 = new Vector((double)(block2.getX() - block.getX()), 0.0, (double)(block2.getZ() - block.getZ()))).lengthSquared() > 0.0) || !(vector.dot(vector2.normalize()) > 0.42)) continue;
            return true;
        }
        return false;
    }

    private boolean ai(Material material) {
        return material == Material.AIR || material == Material.CAVE_AIR || material == Material.VOID_AIR || material == Material.FIRE || material == Material.SOUL_FIRE || material == Material.TALL_GRASS || material == Material.SHORT_GRASS || material == Material.SNOW;
    }

    private void am(Player player, nM nM2, long l2) {
        if (!this.a(nM2, player, l2)) {
            return;
        }
        if (!nM2.cdG) {
            nM2.cdG = true;
            nM2.cdI = l2;
        }
        nM2.cdH = true;
        this.dDa.BF().Dc().q(player, nM2);
    }

    private void at(Player player, nM nM2) {
        if (nM2 != null) {
            nM2.cdG = false;
            nM2.cdH = false;
        }
        this.dDa.BF().Dc().i1(player);
    }

    private void j(ud ud2, Player player, nM nM2, long l2) {
        boolean bl2;
        boolean bl3;
        if (ud2 == null || player == null || nM2 == null) {
            return;
        }
        vP vP2 = this.dDd.get(ud2.mY());
        boolean bl4 = bl3 = nM2.cdG || this.cd(player);
        if (!bl3) {
            if (vP2 != null) {
                vP2.dIS = 0L;
            }
            return;
        }
        this.ai(ud2);
        if (vP2 != null) {
            this.b(ud2, vP2, l2);
        }
        ud2.NX().cancelNavigation();
        player.setSprinting(false);
        long l3 = nM2.cdI > 0L ? Math.max(0L, l2 - nM2.cdI) : Long.MAX_VALUE;
        long l4 = Math.max(250L, this.dDa.Bs().yG());
        if (vP2 != null && nM2.cdG && l3 < l4 && vP2.dEk != null && vP2.dEk.Rg()) {
            this.dDa.BF().Dc().a(player, nM2, vP2.dEk.Rd(), l2);
        }
        if (vP2 == null) {
            return;
        }
        if (vP2.dIS <= 0L || vP2.dIS > l2) {
            vP2.dIS = l2;
        }
        long l5 = vP2.dIS;
        if (nM2.cdG && nM2.cdI > 0L && nM2.cdI <= l2) {
            l5 = Math.min(l5, nM2.cdI);
        }
        long l6 = Math.max(0L, l2 - l5);
        long l7 = nM2.cee ? Math.max(0L, l2 - nM2.cef) : Long.MAX_VALUE;
        boolean bl5 = bl2 = this.z0(player) || this.ce(player);
        if (!vl.a(true, qh.am((Entity)player), bl2, l6, l7)) {
            return;
        }
        Vector vector = player.getVelocity();
        double d2 = vl.aD(player.isSneaking());
        double d3 = vector.getX() * vector.getX() + vector.getZ() * vector.getZ();
        if (d3 > d2 * d2) {
            this.c(vector, d2);
            player.setVelocity(vector);
        }
    }

    private boolean bZ(Player player) {
        return this.an(player.getInventory().getItemInOffHand()) == Material.SHIELD || this.an(player.getInventory().getItemInMainHand()) == Material.SHIELD;
    }

    private boolean a(nM nM2, Player player, long l2) {
        return nM2 != null && nM2.vR() && nM2.ua() && !this.dDa.BF().Dc().k(player, nM2, l2) && this.bZ(player);
    }

    private void b(Player player, nM nM2, vP vP2) {
        if (player == null || nM2 == null || vP2 == null || nM2.tU() || !nM2.vS()) {
            return;
        }
        if (vP2.dEG != vQ.NONE) {
            return;
        }
        this.b(player, Material.GOLDEN_APPLE, 4);
        this.b(player, Material.COBWEB, 5);
        this.b(player, Material.OAK_PLANKS, 8);
        this.a(player, Material.GOLDEN_APPLE, 24, 4, 14);
        this.a(player, Material.COBWEB, 32, 5, 16);
        this.a(player, Material.OAK_PLANKS, 128, 8, 17);
        this.a(player, Material.ARROW, 16, 9);
        if (vP2.dHo == null) {
            this.b(player, Material.LAVA_BUCKET, 6);
            this.b(player, Material.WATER_BUCKET, 7);
            this.a(player, Material.LAVA_BUCKET, 2, true, 6, 10);
            this.a(player, Material.WATER_BUCKET, 4, true, 7, 11, 12, 13);
            this.b(player, Material.LAVA_BUCKET, 6);
            this.b(player, Material.WATER_BUCKET, 7);
        }
        this.a(player, 1, 18);
    }

    private void a(Player player, int n2, int n3) {
        int n4;
        int n5 = player.getInventory().getStorageContents().length;
        int n6 = 0;
        for (n4 = 0; n4 < n5; ++n4) {
            if (this.an(player.getInventory().getItem(n4)) != Material.BUCKET) continue;
            ++n6;
        }
        while (n6 < n2) {
            int n7 = n4 = n3 >= 0 && n3 < n5 && this.an(player.getInventory().getItem(n3)) == Material.AIR ? n3 : -1;
            if (n4 < 0) {
                for (int i2 = 0; i2 < n5; ++i2) {
                    if (this.an(player.getInventory().getItem(i2)) != Material.AIR) continue;
                    n4 = i2;
                    break;
                }
            }
            if (n4 < 0) {
                return;
            }
            player.getInventory().setItem(n4, new ItemStack(Material.BUCKET));
            ++n6;
        }
    }

    private void b(Player player, Material material, int n2) {
        if (this.w(player, material)) {
            return;
        }
        if (this.k(player, material) && this.a(player, material, n2)) {
            return;
        }
        Material material2 = this.an(player.getInventory().getItem(n2));
        if (material2 == Material.AIR || material2 == Material.BUCKET) {
            player.getInventory().setItem(n2, new ItemStack(material));
        }
    }

    private void a(Player player, Material material, int n2, int ... nArray) {
        ItemStack itemStack;
        int n3;
        int n4 = player.getInventory().getStorageContents().length;
        int n5 = n2;
        for (n3 = 0; n3 < n4; ++n3) {
            itemStack = player.getInventory().getItem(n3);
            if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) continue;
            n5 -= itemStack.getAmount();
        }
        if (n5 <= 0) {
            return;
        }
        for (n3 = 0; n3 < n4 && n5 > 0; ++n3) {
            itemStack = player.getInventory().getItem(n3);
            if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() >= itemStack.getMaxStackSize()) continue;
            int n6 = Math.min(n5, itemStack.getMaxStackSize() - itemStack.getAmount());
            itemStack.setAmount(itemStack.getAmount() + n6);
            player.getInventory().setItem(n3, itemStack);
            n5 -= n6;
        }
        for (int n7 : nArray) {
            if (n5 <= 0) break;
            if (n7 < 0 || n7 >= n4 || this.an(player.getInventory().getItem(n7)) != Material.AIR) continue;
            int n8 = Math.min(n5, material.getMaxStackSize());
            player.getInventory().setItem(n7, new ItemStack(material, n8));
            n5 -= n8;
        }
        for (int i2 = 0; i2 < n4 && n5 > 0; ++i2) {
            if (this.an(player.getInventory().getItem(i2)) != Material.AIR) continue;
            int n9 = Math.min(n5, material.getMaxStackSize());
            player.getInventory().setItem(i2, new ItemStack(material, n9));
            n5 -= n9;
        }
    }

    private void a(Player player, Material material, int n2, boolean bl2, int ... nArray) {
        int n3;
        int n4 = player.getInventory().getStorageContents().length;
        int n5 = 0;
        for (n3 = 0; n3 < n4; ++n3) {
            if (this.an(player.getInventory().getItem(n3)) != material) continue;
            ++n5;
        }
        while (n5 < n2) {
            n3 = -1;
            for (int n6 : nArray) {
                Material material2;
                if (n6 < 0 || n6 >= n4 || (material2 = this.an(player.getInventory().getItem(n6))) != Material.AIR && (!bl2 || material2 != Material.BUCKET)) continue;
                n3 = n6;
                break;
            }
            if (n3 < 0) {
                for (int i2 = 0; i2 < n4; ++i2) {
                    Material material3 = this.an(player.getInventory().getItem(i2));
                    if (material3 != Material.AIR && (!bl2 || material3 != Material.BUCKET)) continue;
                    n3 = i2;
                    break;
                }
            }
            if (n3 < 0) {
                return;
            }
            player.getInventory().setItem(n3, new ItemStack(material));
            ++n5;
        }
    }

    private boolean ca(Player player) {
        return this.a(player, (Material material) -> material.name().endsWith("_SWORD"));
    }

    private boolean cb(Player player) {
        return this.a(player, (Material material) -> material.name().endsWith("_AXE"));
    }

    private boolean v(Player player, Material material) {
        int n2 = this.b(player, (Material material2) -> material2 == material);
        if (n2 < 0) {
            return false;
        }
        player.getInventory().setHeldItemSlot(n2);
        return true;
    }

    private boolean a(Player player, Predicate<Material> predicate) {
        int n2 = this.b(player, predicate);
        if (n2 < 0) {
            return false;
        }
        player.getInventory().setHeldItemSlot(n2);
        return true;
    }

    private int b(Player player, Predicate<Material> predicate) {
        for (int i2 = 0; i2 < 9; ++i2) {
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType().isAir() || !predicate.test(itemStack.getType())) continue;
            return i2;
        }
        return -1;
    }

    private boolean w(Player player, Material material) {
        return this.b(player, (Material material2) -> material2 == material) >= 0;
    }

    private int x(Player player, Material material) {
        int n2 = 0;
        for (int i2 = 0; i2 < 9; ++i2) {
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) continue;
            n2 += itemStack.getAmount();
        }
        return n2;
    }

    private int y(Player player, Material material) {
        int n2 = 0;
        for (int i2 = 0; i2 < player.getInventory().getStorageContents().length; ++i2) {
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) continue;
            n2 += itemStack.getAmount();
        }
        return n2;
    }

    private boolean cc(Player player) {
        return this.b(player, (Material material) -> material.name().endsWith("_AXE")) >= 0;
    }

    private boolean k(Player player, Material material) {
        for (ItemStack itemStack : player.getInventory().getContents()) {
            if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) continue;
            return true;
        }
        return false;
    }

    private boolean a(Player player, Material material) {
        for (int i2 = 0; i2 < player.getInventory().getStorageContents().length; ++i2) {
            ItemStack itemStack = player.getInventory().getItem(i2);
            if (itemStack == null || itemStack.getType() != material || itemStack.getAmount() <= 0) continue;
            if (itemStack.getAmount() == 1) {
                player.getInventory().setItem(i2, null);
            } else {
                itemStack.setAmount(itemStack.getAmount() - 1);
                player.getInventory().setItem(i2, itemStack);
            }
            return true;
        }
        return false;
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

    private boolean bl(Player player) {
        Method method = this.dDa.BT();
        if (method == null) {
            return false;
        }
        try {
            method.invoke((Object)player, EquipmentSlot.HAND);
            Material material = this.an(player.getInventory().getItemInMainHand());
            return material != Material.AIR;
        }
        catch (ReflectiveOperationException | RuntimeException exception) {
            return false;
        }
    }

    private boolean f(Player player, Material material) {
        if (player == null || material == null) {
            return false;
        }
        try {
            return player.isHandRaised() && this.an(player.getActiveItem()) == material;
        }
        catch (RuntimeException runtimeException) {
            return false;
        }
    }

    private void bn(Player player) {
        try {
            player.clearActiveItem();
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
    }

    private boolean ap(Player player, Player player2) {
        return player != null && player2 != null && nM.al(player2) && player2.getGameMode() != GameMode.SPECTATOR && player.getWorld().equals((Object)player2.getWorld()) && !player.getUniqueId().equals(player2.getUniqueId());
    }

    private boolean i(Player player, Player player2) {
        if (!player.hasLineOfSight((Entity)player2)) {
            return false;
        }
        Vector vector = player2.getEyeLocation().toVector().subtract(player.getEyeLocation().toVector());
        double d2 = vector.length();
        if (d2 < 0.1) {
            return true;
        }
        RayTraceResult rayTraceResult = player.getWorld().rayTraceBlocks(player.getEyeLocation(), vector.normalize(), d2, FluidCollisionMode.NEVER, true);
        return rayTraceResult == null || rayTraceResult.getHitBlock() == null;
    }

    private boolean i(Player player, Player player2, double d2) {
        Vector vector = player.getEyeLocation().getDirection();
        Vector vector2 = player2.getEyeLocation().toVector().subtract(player.getEyeLocation().toVector());
        if (vector.lengthSquared() < 1.0E-6 || vector2.lengthSquared() < 1.0E-6) {
            return true;
        }
        double d3 = Math.max(1.0, Math.min(179.0, d2));
        double d4 = Math.cos(Math.toRadians(d3));
        return vector.normalize().dot(vector2.normalize()) >= d4;
    }

    private boolean bd(Player player, Player player2) {
        return !this.i(player, player2);
    }

    private boolean j(Player player, Player player2, double d2) {
        return d2 >= 10.0 || this.bd(player, player2);
    }

    private boolean cd(Player player) {
        try {
            if (player.getCooldown(Material.SHIELD) > 0) {
                return false;
            }
            if (player.isBlocking()) {
                return true;
            }
            if (!player.isHandRaised()) {
                return false;
            }
            ItemStack itemStack = player.getActiveItem();
            return itemStack != null && itemStack.getType() == Material.SHIELD;
        }
        catch (RuntimeException runtimeException) {
            return player.isBlocking();
        }
    }

    private int k0(Player player) {
        try {
            return player == null ? 0 : Math.max(0, player.getCooldown(Material.SHIELD));
        }
        catch (RuntimeException runtimeException) {
            return 0;
        }
    }

    private Material bo(Player player) {
        try {
            if (!player.isHandRaised()) {
                return Material.AIR;
            }
            return this.an(player.getActiveItem());
        }
        catch (RuntimeException runtimeException) {
            return Material.AIR;
        }
    }

    private Material an(ItemStack itemStack) {
        return itemStack == null ? Material.AIR : itemStack.getType();
    }

    private boolean ao(ItemStack itemStack) {
        CrossbowMeta crossbowMeta;
        ItemMeta itemMeta;
        return itemStack != null && itemStack.getType() == Material.CROSSBOW && (itemMeta = itemStack.getItemMeta()) instanceof CrossbowMeta && (crossbowMeta = (CrossbowMeta)itemMeta).hasChargedProjectiles();
    }

    private boolean ap(ItemStack itemStack) {
        return itemStack != null && itemStack.getType() == Material.CROSSBOW && this.f(itemStack, "piercing") > 0;
    }

    private boolean z0(Player player) {
        return qi.g1(player);
    }

    private boolean ce(Player player) {
        Material material = player.getLocation().getBlock().getType();
        Material material2 = player.getLocation().add(0.0, 0.9, 0.0).getBlock().getType();
        return material == Material.LAVA || material2 == Material.LAVA;
    }

    private boolean j(vP vP2, Player player) {
        Location location = this.a(vP2, player, 0);
        Material material = location.getBlock().getType();
        Material material2 = location.clone().add(0.0, 0.9, 0.0).getBlock().getType();
        return material == Material.LAVA || material2 == Material.LAVA;
    }

    private long dJ(int n2) {
        return switch (Math.max(0, Math.min(3, n2))) {
            case 0 -> ThreadLocalRandom.current().nextLong(175L, 255L);
            case 1 -> ThreadLocalRandom.current().nextLong(135L, 205L);
            case 2 -> ThreadLocalRandom.current().nextLong(95L, 160L);
            default -> ThreadLocalRandom.current().nextLong(65L, 125L);
        };
    }

    private long c(int n2, boolean bl2) {
        long l2;
        int n3 = Math.max(0, Math.min(3, n2));
        long l3 = switch (n3) {
            case 0 -> 235L;
            case 1 -> 175L;
            case 2 -> 120L;
            default -> 75L;
        };
        switch (n3) {
            case 0: {
                long l4 = 440L;
                break;
            }
            case 1: {
                long l4 = 330L;
                break;
            }
            case 2: {
                long l4 = 245L;
                break;
            }
            default: {
                long l4 = l2 = 170L;
            }
        }
        if (bl2) {
            l3 = Math.max(50L, Math.round((double)l3 * 0.68));
            l2 = Math.max(l3 + 1L, Math.round((double)l2 * 0.72));
        }
        return ThreadLocalRandom.current().nextLong(l3, l2 + 1L);
    }

    private int f(ItemStack itemStack, String string) {
        if (itemStack == null || string == null) {
            return 0;
        }
        Enchantment enchantment = (Enchantment)Registry.ENCHANTMENT.get(NamespacedKey.minecraft((String)string));
        return enchantment == null ? 0 : itemStack.getEnchantmentLevel(enchantment);
    }

    private double h(Location location, Location location2) {
        if (location == null || location2 == null || location.getWorld() == null || !location.getWorld().equals((Object)location2.getWorld())) {
            return Double.POSITIVE_INFINITY;
        }
        double d2 = location.getX() - location2.getX();
        double d3 = location.getZ() - location2.getZ();
        return Math.sqrt(d2 * d2 + d3 * d3);
    }

    private double a(Location location, Block block) {
        double d2 = Math.max((double)block.getX(), Math.min(location.getX(), (double)block.getX() + 1.0));
        double d3 = Math.max((double)block.getY(), Math.min(location.getY(), (double)block.getY() + 1.0));
        double d4 = Math.max((double)block.getZ(), Math.min(location.getZ(), (double)block.getZ() + 1.0));
        double d5 = location.getX() - d2;
        double d6 = location.getY() - d3;
        double d7 = location.getZ() - d4;
        return Math.sqrt(d5 * d5 + d6 * d6 + d7 * d7);
    }

    private double be(Player player, Player player2) {
        Location location = player.getEyeLocation();
        BoundingBox boundingBox = player2.getBoundingBox();
        double d2 = Math.max(boundingBox.getMinX(), Math.min(location.getX(), boundingBox.getMaxX()));
        double d3 = Math.max(boundingBox.getMinY(), Math.min(location.getY(), boundingBox.getMaxY()));
        double d4 = Math.max(boundingBox.getMinZ(), Math.min(location.getZ(), boundingBox.getMaxZ()));
        double d5 = location.getX() - d2;
        double d6 = location.getY() - d3;
        double d7 = location.getZ() - d4;
        return Math.sqrt(d5 * d5 + d6 * d6 + d7 * d7);
    }

    private boolean c(Player player, Player player2, vP vP2) {
        BoundingBox boundingBox = this.b(player2, vP2).expand(0.08);
        return this.b(player, boundingBox);
    }

    private boolean bf(Player player, Player player2) {
        return player2 != null && this.b(player, player2.getBoundingBox().clone().expand(0.08));
    }

    private boolean b(Player player, BoundingBox boundingBox) {
        if (player == null || boundingBox == null) {
            return false;
        }
        Vector vector = player.getEyeLocation().getDirection();
        if (vector.lengthSquared() < 1.0E-6) {
            return false;
        }
        return boundingBox.rayTrace(player.getEyeLocation().toVector(), vector.normalize(), 3.25) != null;
    }

    private boolean d(Player player, Player player2, vP vP2) {
        BoundingBox boundingBox = this.b(player2, vP2).expand(0.04);
        Vector vector = player.getEyeLocation().getDirection();
        if (vector.lengthSquared() < 1.0E-6) {
            return false;
        }
        vector.normalize();
        RayTraceResult rayTraceResult = boundingBox.rayTrace(player.getEyeLocation().toVector(), vector, 3.25);
        if (rayTraceResult == null || rayTraceResult.getHitPosition() == null) {
            return false;
        }
        double d2 = rayTraceResult.getHitPosition().distance(player.getEyeLocation().toVector());
        return this.a(player.getEyeLocation(), vector, d2);
    }

    private boolean e(Player player, Player player2, vP vP2) {
        BoundingBox boundingBox = this.b(player2, vP2).expand(0.04);
        Location location = player.getEyeLocation();
        Vector vector = location.getDirection();
        if (vector.lengthSquared() < 1.0E-6) {
            return true;
        }
        vector.normalize();
        RayTraceResult rayTraceResult = boundingBox.rayTrace(location.toVector(), vector, 3.25);
        if (rayTraceResult == null || rayTraceResult.getHitPosition() == null) {
            return true;
        }
        double d2 = rayTraceResult.getHitPosition().distance(location.toVector());
        if (d2 <= 0.06) {
            return false;
        }
        RayTraceResult rayTraceResult2 = player.getWorld().rayTraceBlocks(location, vector, Math.max(0.01, d2 - 0.04), FluidCollisionMode.NEVER, false);
        return rayTraceResult2 != null && rayTraceResult2.getHitBlock() != null;
    }

    private boolean f(Player player, Player player2, vP vP2) {
        return !this.c(player, this.i(player2, vP2));
    }

    private boolean c(Player player, BoundingBox boundingBox) {
        double d2 = (boundingBox.getMinX() + boundingBox.getMaxX()) * 0.5;
        double d3 = (boundingBox.getMinZ() + boundingBox.getMaxZ()) * 0.5;
        double d4 = Math.min(0.22, (boundingBox.getMaxX() - boundingBox.getMinX()) * 0.32);
        double d5 = Math.min(0.22, (boundingBox.getMaxZ() - boundingBox.getMinZ()) * 0.32);
        double[] dArray = new double[]{boundingBox.getMinY() + 0.22, Math.min(boundingBox.getMaxY() - 0.08, boundingBox.getMinY() + 0.88), Math.min(boundingBox.getMaxY() - 0.04, boundingBox.getMinY() + 1.48), boundingBox.getMaxY() - 0.04};
        double[][] dArrayArray = new double[][]{{0.0, 0.0}, {d4, 0.0}, {-d4, 0.0}, {0.0, d5}, {0.0, -d5}};
        Location location = player.getEyeLocation();
        for (double d6 : dArray) {
            for (double[] dArray2 : dArrayArray) {
                Location location2 = new Location(player.getWorld(), d2 + dArray2[0], d6, d3 + dArray2[1]);
                if (!this.ai(location, location2)) continue;
                return true;
            }
        }
        return false;
    }

    private BoundingBox i(Player player, vP vP2) {
        Location location = player.getLocation();
        Location location2 = this.a(vP2, player, 0);
        Vector vector = location2.toVector().subtract(location.toVector());
        return player.getBoundingBox().clone().shift(vector);
    }

    private boolean ai(Location location, Location location2) {
        if (location2.getBlock().getType() == Material.COBWEB) {
            return false;
        }
        Vector vector = location2.toVector().subtract(location.toVector());
        double d2 = vector.length();
        if (d2 < 1.0E-6) {
            return true;
        }
        vector.normalize();
        RayTraceResult rayTraceResult = location.getWorld().rayTraceBlocks(location, vector, Math.max(0.01, d2 - 0.04), FluidCollisionMode.NEVER, false);
        if (rayTraceResult != null && rayTraceResult.getHitBlock() != null) {
            return false;
        }
        for (double d3 = 0.08; d3 < d2; d3 += 0.08) {
            Material material = location.clone().add(vector.clone().multiply(d3)).getBlock().getType();
            if (material != Material.COBWEB && !material.isOccluding()) continue;
            return false;
        }
        return true;
    }

    private boolean a(Location location, Vector vector, double d2) {
        for (double d3 = 0.05; d3 < d2; d3 += 0.05) {
            if (location.clone().add(vector.clone().multiply(d3)).getBlock().getType() != Material.COBWEB) continue;
            return true;
        }
        return false;
    }

    private void c(Vector vector, double d2) {
        double d3 = vector.getX() * vector.getX() + vector.getZ() * vector.getZ();
        if (d3 <= d2 * d2 || d3 < 1.0E-8) {
            return;
        }
        double d4 = d2 / Math.sqrt(d3);
        vector.setX(vector.getX() * d4);
        vector.setZ(vector.getZ() * d4);
    }

    private void b(Location location, Sound sound, float f2, float f3) {
        if (location != null && location.getWorld() != null) {
            location.getWorld().playSound(location, sound, SoundCategory.PLAYERS, f2, f3);
        }
    }
}

