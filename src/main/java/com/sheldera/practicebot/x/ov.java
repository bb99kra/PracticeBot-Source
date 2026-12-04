/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.papermc.paper.threadedregions.scheduler.ScheduledTask
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.api.event.PracticeBotTargetChangeCause;
import com.sheldera.practicebot.x.nL;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.nO;
import com.sheldera.practicebot.x.ow;
import com.sheldera.practicebot.x.ox;
import com.sheldera.practicebot.x.qb;
import com.sheldera.practicebot.x.qd;
import com.sheldera.practicebot.x.qh;
import com.sheldera.practicebot.x.qi;
import com.sheldera.practicebot.x.qq;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uf;
import com.sheldera.practicebot.x.uk;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public class ov {
    private static final float cwN = 1.0f;
    private static final float cwO = 0.8f;
    private static final float cwP = 0.4f;
    private final PracticeBotPlugin cwQ;
    private final nO cwR;
    private final qb cwS;
    private final qq cwT;
    private final qh cwU;
    private final Map<Integer, ow> cwV = new ConcurrentHashMap<Integer, ow>();
    private volatile boolean running;
    private static final /* synthetic */ String cwW;

    public ov(PracticeBotPlugin practiceBotPlugin) {
        this.cwQ = practiceBotPlugin;
        this.cwR = practiceBotPlugin.Bs();
        this.cwT = new qq(practiceBotPlugin);
        this.cwS = new qb(practiceBotPlugin, this.cwT);
        this.cwU = new qh(practiceBotPlugin);
    }

    public qb Db() {
        return this.cwS;
    }

    public qq Dc() {
        return this.cwT;
    }

    public qh Dd() {
        return this.cwU;
    }

    public void De() {
        this.running = true;
        for (ud ud2 : this.cwQ.BE().Cp()) {
            this.ag(ud2);
        }
    }

    public synchronized void ag(ud ud2) {
        Entity entity;
        if (!(this.running && ud2 != null && ud2.nv() && (entity = ud2.jw()) instanceof Player)) {
            return;
        }
        Player player = (Player)entity;
        int n2 = ud2.mY();
        ow ow2 = this.cwV.get(n2);
        if (ow2 != null) {
            if (ow2.cwX == player && ow2.isActive()) {
                return;
            }
            this.cwV.remove(n2, ow2);
            ow2.cancel();
        }
        int n3 = Math.max(1, this.cwR.xV());
        ow ow3 = new ow(player);
        ScheduledTask scheduledTask = this.cwQ.BD().b((Entity)player, () -> this.a(ud2, player, ow3), () -> this.a(n2, ow3), 1L, n3);
        if (scheduledTask == null) {
            return;
        }
        ow3.aOf = scheduledTask;
        this.cwV.put(n2, ow3);
    }

    public synchronized void cr(int n2) {
        ow ow2 = this.cwV.remove(n2);
        if (ow2 != null) {
            ow2.cancel();
        }
    }

    private synchronized void a(int n2, ow ow2) {
        if (this.cwV.remove(n2, ow2)) {
            ow2.cancel();
        }
    }

    public boolean ah(ud ud2) {
        Object object;
        if (ud2 == null || !((object = ud2.jw()) instanceof Player)) {
            return false;
        }
        Player player = (Player)object;
        object = this.cwV.get(ud2.mY());
        return object != null && object.cwX == player;
    }

    public void e(ud ud2, Player player, nM nM2) {
        if (ud2 == null || player == null || nM2 == null) {
            return;
        }
        ud2.NX().cancelNavigation();
        ub ub2 = ud2.ah(ub.class);
        if (ub2 != null && ub2.getFollowing() != null) {
            ub2.follow(null);
        }
        if (nM2.tp() == nN.CPVP && this.cwQ.Bv() != null) {
            this.cwQ.Bv().am(player.getUniqueId());
        } else if (nM2.us() && this.cwQ.Bx() != null) {
            this.cwQ.Bx().p(ud2, player, nM2);
        } else if (nM2.ut() && this.cwQ.Bz() != null) {
            this.cwQ.Bz().i(ud2, player, nM2);
        } else if (nM2.uu() && this.cwQ.BB() != null) {
            this.cwQ.BB().s(ud2, player, nM2);
        } else {
            this.cwS.j(player, nM2);
        }
        nM2.wX();
        nM2.cdG = false;
        nM2.cdH = false;
        nM2.cdV = false;
        nM2.cdY = null;
        nM2.cey = false;
        this.cwT.i1(player);
        player.setSprinting(false);
        player.setSneaking(false);
        player.setJumping(false);
        try {
            player.clearActiveItem();
        }
        catch (Exception exception) {
            // empty catch block
        }
        Vector vector = player.getVelocity();
        player.setVelocity(new Vector(0.0, vector.getY(), 0.0));
    }

    public void shutdown() {
        this.running = false;
        for (ow ow2 : this.cwV.values()) {
            ow2.cancel();
        }
        this.cwV.clear();
    }

    private void a(ud ud2, Player player, ow ow2) {
        boolean bl2;
        nM nM2;
        if (!this.cwQ.Bi()) {
            return;
        }
        if (!this.cwQ.Br()) {
            return;
        }
        if (!ud2.nv() || ud2.jw() != player || !Bukkit.isOwnedByCurrentRegion((Entity)player)) {
            this.a(ud2.mY(), ow2);
            return;
        }
        Location location = player.getLocation();
        if (!location.getWorld().isChunkLoaded(location.getBlockX() >> 4, location.getBlockZ() >> 4)) {
            return;
        }
        long l2 = System.currentTimeMillis();
        ox ox2 = this.cwQ.BG();
        if (ox2 != null) {
            ox2.c(ud2, l2);
        }
        if ((nM2 = ud2.ah(nM.class)) == null) {
            return;
        }
        this.f(ud2, nM2);
        nM2.wB();
        if (nM2.tL()) {
            ud2.NX().cancelNavigation();
            player.setVelocity(player.getVelocity().zero());
            return;
        }
        if (nM2.tu()) {
            nM2.cdG = false;
            nM2.cdH = false;
            this.cwT.i1(player);
            ud2.NX().cancelNavigation();
            player.setSprinting(false);
            player.setJumping(false);
            Vector vector = player.getVelocity();
            player.setVelocity(new Vector(0.0, vector.getY(), 0.0));
            return;
        }
        Player player2 = this.h(ud2, player, nM2);
        if (nM2.ai(l2)) {
            this.f(ud2, player, nM2);
            return;
        }
        if (nM2.uc()) {
            this.a(ud2, player, player2, nM2, l2);
            return;
        }
        if (nM2.ud()) {
            this.g(ud2, player, nM2);
            return;
        }
        if (ox2 != null && ox2.f(ud2.mY(), l2)) {
            nM2.cdG = false;
            nM2.cdH = false;
            this.cwT.i1(player);
            ud2.NX().cancelNavigation();
            player.setSprinting(false);
            player.setJumping(false);
            Vector vector = player.getVelocity();
            player.setVelocity(new Vector(0.0, vector.getY(), 0.0));
            return;
        }
        boolean bl3 = qh.am((Entity)player);
        double d2 = player.getVelocity().getY();
        double d3 = location.getY();
        nM2.ceY = false;
        if (qi.g1(player)) {
            boolean bl4;
            bl2 = nM2.uu() || nM2.ut() || nM2.tp() == nN.CPVP || nM2.us();
            boolean bl5 = bl4 = nM2.wP() || nM2.us() && nM2.uv() || nM2.ut() && nM2.uQ() || nM2.uu() && nM2.vy();
            if (bl2) {
                qi.m(player, nM2);
                if (!bl4) {
                    ud2.NX().cancelNavigation();
                    ub ub2 = ud2.ah(ub.class);
                    if (ub2 != null && ub2.getFollowing() != null) {
                        ub2.follow(null);
                    }
                    player.setSprinting(false);
                    player.setJumping(false);
                }
            } else if (nM2.tO() || nM2.tX()) {
                this.cwU.a(player, player2, nM2, ud2);
            } else {
                this.cwU.a(player, null, nM2, ud2);
            }
        } else {
            qi.n(player, nM2);
        }
        if (bl3) {
            nM2.ced = l2;
            nM2.ceb = 0;
            nM2.cec = d3;
            nM2.cdZ = false;
        } else {
            ++nM2.ceb;
            nM2.cec = d3;
        }
        this.a(nM2, d3, bl3, l2);
        if (nM2.ww() && !nM2.uu() && !nM2.ut()) {
            if (nM2.cdV && l2 < nM2.cdW && nM2.cdY != null) {
                if (bl3) {
                    this.cwU.a(player, nM2, ud2.NX());
                }
            } else if (nM2.cdV && l2 >= nM2.cdW) {
                nM2.cdV = false;
                nM2.cdY = null;
            }
        } else {
            nM2.cdV = false;
            nM2.cdY = null;
        }
        if (nM2.cey && l2 >= nM2.cez) {
            nM2.wY();
        }
        if ((nM2.wP() || nM2.tO() || nM2.us() || nM2.ut() || nM2.uu()) && nM2.af(l2)) {
            if (!nM2.tU()) {
                if (nM2.wP() && !nM2.tS()) {
                    this.cwQ.Bv().r(player, nM2);
                } else if (nM2.us() && this.cwQ.Bx() != null) {
                    this.cwQ.Bx().u(player, nM2);
                } else if (nM2.ut() && this.cwQ.Bz() != null) {
                    this.cwQ.Bz().h(player, nM2);
                } else if (nM2.uu() && this.cwQ.BB() != null) {
                    this.cwQ.BB().ar(player, nM2);
                }
            }
            nM2.cdG = false;
            nM2.cdH = false;
            this.cwT.i1(player);
            ud2.NX().cancelNavigation();
            player.setSprinting(false);
            return;
        }
        if (!nM2.tO() && nM2.wH()) {
            this.cwS.j(player, nM2);
        }
        if (!(nM2.us() || nM2.ut() || nM2.uu())) {
            this.cwT.a(ud2, player, nM2, player2, l2);
        }
        if (nM2.wP()) {
            if (!nM2.tS() && !nM2.tU()) {
                this.cwQ.Bv().r(player, nM2);
            }
            if (nM.al(player2)) {
                this.cwQ.Bv().b(ud2, player, player2, nM2);
            } else {
                this.cwQ.Bv().o1(player);
                ud2.NX().cancelNavigation();
                player.setSprinting(false);
            }
            return;
        }
        if (nM2.us()) {
            if (nM.al(player2) && this.cwQ.Bx() != null) {
                this.cwQ.Bx().i(ud2, player, player2, nM2, l2);
            } else if (this.cwQ.Bx() != null && nM2.uv()) {
                this.cwQ.Bx().p(ud2, player, nM2);
            } else {
                ud2.NX().cancelNavigation();
            }
            return;
        }
        if (nM2.ut()) {
            if (nM.al(player2) && this.cwQ.Bz() != null) {
                this.cwQ.Bz().c(ud2, player, player2, nM2, l2);
            } else if (this.cwQ.Bz() != null && nM2.uQ()) {
                this.cwQ.Bz().i(ud2, player, nM2);
            } else {
                ud2.NX().cancelNavigation();
            }
            return;
        }
        if (nM2.uu()) {
            if (nM2.vy() && nM.al(player2) && this.cwQ.BB() != null) {
                this.cwQ.BB().p(ud2, player, player2, nM2, l2);
            } else if (this.cwQ.BB() != null && nM2.vy()) {
                this.cwQ.BB().s(ud2, player, nM2);
            } else {
                ud2.NX().cancelNavigation();
            }
            return;
        }
        if (nM2.tO()) {
            if (!nM2.ceY) {
                player.setSprinting(false);
            }
            if (nM2.cee) {
                if (nM2.ceb > 40) {
                    nM2.cee = false;
                    nM2.cdZ = false;
                    nM2.ceb = 0;
                    player.setGravity(true);
                }
                boolean bl6 = bl2 = l2 - nM2.cef > 500L;
                if (nM2.cee && bl2 && d2 < 0.05 && qh.am((Entity)player)) {
                    nM2.cee = false;
                    nM2.cdZ = false;
                    nM2.ceb = 0;
                    player.setGravity(true);
                }
            }
            if (bl3 && ud2.NX().isNavigating() && !this.cwS.a(player, player2, nM2, l2)) {
                this.cwU.c(player, player2, nM2, l2);
            }
            if (nM.al(player2)) {
                this.cwS.d(ud2, player, player2, nM2, l2);
                if (qi.g1(player)) {
                    this.cwU.a(player, player2, nM2, ud2);
                }
            } else {
                ud2.NX().cancelNavigation();
                ub ub3 = ud2.ah(ub.class);
                if (ub3 != null && ub3.getFollowing() != null) {
                    ub3.follow(null);
                }
            }
            return;
        }
        if (nM2.tX()) {
            this.a(ud2, player, player2, nM2, bl3, l2);
            return;
        }
        if (nM2.tY()) {
            this.a(ud2, player, nM2, location, bl3, l2);
        }
    }

    private void f(ud ud2, nM nM2) {
        Boolean bl2;
        boolean bl3 = nM2.tL() || nM2.tu() || nM2.uc() || nM2.ud();
        boolean bl4 = !bl3 && (nM2.tO() || nM2.wP() || nM2.uv() || nM2.uQ() || nM2.vy() || nM2.tX() || nM2.tY() || ud2.NX().isNavigating());
        Object t2 = ud2.NW().get(cwW);
        if (!(t2 instanceof Boolean) || (bl2 = (Boolean)t2) != bl4) {
            ud2.NW().set(cwW, bl4);
        }
    }

    private void a(ud ud2, Player player, Player player2, nM nM2, boolean bl2, long l2) {
        Entity entity;
        ub ub2 = ud2.ah(ub.class);
        if (!nM.am(player2)) {
            if (ub2 != null && ub2.getFollowing() != null) {
                ub2.follow(null);
            }
            ud2.NX().cancelNavigation();
            nM2.wX();
            nM2.cfu = false;
            player.setGravity(true);
            return;
        }
        boolean bl3 = nM2.an(l2);
        if (bl3 || nM2.cee && !bl2 && !nM2.ceY) {
            if (ub2 != null && ub2.getFollowing() != null) {
                ub2.follow(null);
            }
            nM2.cfu = true;
            ud2.NX().cancelNavigation();
            return;
        }
        if (nM2.cfu || nM2.cee) {
            nM2.wX();
            nM2.cfu = false;
            player.setGravity(true);
        }
        if (nM2.ceY) {
            return;
        }
        if (this.cwU.b(ud2, player, nM2, l2)) {
            return;
        }
        if (!(ub2 == null || player2 == null || (entity = ub2.getFollowing()) != null && entity.getUniqueId().equals(player2.getUniqueId()))) {
            ub2.follow((Entity)player2);
        }
        this.a(ud2, this.a(nM2, 1.0f));
        if (bl2 && ud2.NX().isNavigating()) {
            this.cwU.c(player, player2, nM2, l2);
        }
    }

    private void a(ud ud2, Player player, nM nM2, Location location, boolean bl2, long l2) {
        Location location2;
        boolean bl3;
        if (nM2.an(l2) || nM2.cee && !bl2 && !nM2.ceY) {
            ud2.NX().cancelNavigation();
            return;
        }
        if (nM2.cee) {
            nM2.wX();
            player.setGravity(true);
        }
        if (nM2.ceY) {
            return;
        }
        ub ub2 = ud2.ah(ub.class);
        if (ub2 != null && ub2.getFollowing() != null) {
            ub2.follow(null);
        }
        uf uf2 = ud2.NX();
        float f2 = this.a(nM2, 0.8f);
        this.a(ud2, f2);
        boolean bl4 = bl3 = !uf2.isNavigating() || l2 - nM2.cfv > 5000L;
        if (bl3 && bl2 && (location2 = this.ac(location)) != null) {
            uf2.setTarget(location2);
            uf2.getDefaultParameters().distanceMargin(0.75);
            uf2.getLocalParameters().speedModifier(f2);
            nM2.cfv = l2;
        }
        if (bl2 && uf2.isNavigating()) {
            this.cwU.c(player, null, nM2, l2);
        }
    }

    private float a(nM nM2, float f2) {
        return nM2.cdG ? f2 * 0.4f : f2;
    }

    private void a(ud ud2, float f2) {
        uf uf2 = ud2.NX();
        uf2.getDefaultParameters().speedModifier(f2);
        try {
            uf2.getLocalParameters().speedModifier(f2);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private Location ac(Location location) {
        if (location == null || location.getWorld() == null) {
            return null;
        }
        double d2 = Math.max(3.0, this.cwR.xW());
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        for (int i2 = 0; i2 < 16; ++i2) {
            double d3 = threadLocalRandom.nextDouble(0.0, Math.PI * 2);
            double d4 = threadLocalRandom.nextDouble(1.75, d2 + 0.001);
            Location location2 = location.clone().add(Math.cos(d3) * d4, 0.0, Math.sin(d3) * d4);
            Location location3 = this.d(location, location2);
            if (location3 == null || !(this.e(location, location3) > 1.44)) continue;
            return location3;
        }
        return null;
    }

    private Location d(Location location, Location location2) {
        int[] nArray;
        if (location == null || location2 == null || location.getWorld() == null) {
            return null;
        }
        int n2 = location.getBlockY();
        for (int n3 : nArray = new int[]{0, -1, 1, -2, 2, -3, 3, -4, 4}) {
            int n4 = n2 + n3;
            if (!this.c(location2, n4)) continue;
            return new Location(location.getWorld(), (double)location2.getBlockX() + 0.5, (double)n4, (double)location2.getBlockZ() + 0.5, location.getYaw(), location.getPitch());
        }
        return null;
    }

    private boolean c(Location location, int n2) {
        if (location == null || location.getWorld() == null) {
            return false;
        }
        Block block = location.getWorld().getBlockAt(location.getBlockX(), n2 - 1, location.getBlockZ());
        Block block2 = location.getWorld().getBlockAt(location.getBlockX(), n2, location.getBlockZ());
        Block block3 = location.getWorld().getBlockAt(location.getBlockX(), n2 + 1, location.getBlockZ());
        if (!block.getType().isSolid() || this.m(block.getType())) {
            return false;
        }
        return this.i(block2) && this.i(block3);
    }

    private boolean i(Block block) {
        if (block == null) {
            return false;
        }
        Material material = block.getType();
        return !material.isSolid() && material != Material.WATER && material != Material.LAVA && material != Material.POWDER_SNOW;
    }

    private boolean m(Material material) {
        return material == Material.CACTUS || material == Material.MAGMA_BLOCK || material == Material.CAMPFIRE || material == Material.SOUL_CAMPFIRE || material == Material.FIRE || material == Material.SOUL_FIRE || material == Material.LAVA;
    }

    private double e(Location location, Location location2) {
        double d2 = location.getX() - location2.getX();
        double d3 = location.getZ() - location2.getZ();
        return d2 * d2 + d3 * d3;
    }

    private boolean ad(Location location) {
        Block block = location.getBlock();
        Block block2 = location.clone().add(0.0, 1.0, 0.0).getBlock();
        return block.getType() == Material.WATER || block2.getType() == Material.WATER;
    }

    private void a(nM nM2, double d2, boolean bl2, long l2) {
        if (nM2.ceg && !bl2) {
            double d3;
            ++nM2.cep;
            nM2.cen = d3 = d2 - nM2.cem;
            if (d3 > 0.01) {
                nM2.ceo = Math.max(nM2.ceo, d2);
                nM2.cer = true;
                nM2.cek = 1;
            } else if (nM2.cer && d3 < -0.01) {
                nM2.ces = true;
                ++nM2.ceq;
                nM2.cek = 2;
            }
            nM2.cem = d2;
        }
        if (nM2.cej && bl2) {
            nM2.cei = l2;
            if (nM2.ceg) {
                nM2.z0(true);
            } else {
                nM2.cek = 0;
            }
        }
        nM2.cej = !bl2;
    }

    private void f(ud ud2, Player player, nM nM2) {
        nM2.cdV = false;
        nM2.cdY = null;
        nM2.cdG = false;
        nM2.cdH = false;
        ud2.NX().cancelNavigation();
        ub ub2 = ud2.ah(ub.class);
        if (ub2 != null && ub2.getFollowing() != null) {
            ub2.follow(null);
        }
        this.cwT.i1(player);
        player.setGravity(true);
        player.setSprinting(false);
        try {
            player.clearActiveItem();
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (nM2.ty()) {
            uk.applyPlayerRotation(player, nM2.tz(), nM2.tA());
        }
    }

    private void a(ud ud2, Player player, Player player2, nM nM2, long l2) {
        Location location;
        Location location2;
        nM2.z(player.getLocation());
        nM2.cee = false;
        nM2.cew = false;
        nM2.cev = 0L;
        nM2.cfu = false;
        nM2.cdV = false;
        nM2.cdY = null;
        nM2.cey = false;
        ud2.NX().cancelNavigation();
        ub ub2 = ud2.ah(ub.class);
        if (ub2 != null && ub2.getFollowing() != null) {
            ub2.follow(null);
        }
        if ((location2 = nM2.wV()) != null && location2.getWorld() != null && (!(location = player.getLocation()).getWorld().getUID().equals(location2.getWorld().getUID()) || location.distanceSquared(location2) > 4.0E-4)) {
            player.teleportAsync(location2.clone());
        }
        player.setGravity(false);
        player.setSprinting(false);
        player.setVelocity(player.getVelocity().zero());
        player.setFireTicks(0);
        player.setFallDistance(0.0f);
        this.cwT.a(ud2, player, nM2, player2, l2);
        if (nM.al(player2) && player2.getWorld().equals((Object)player.getWorld()) && nM2.tN()) {
            this.b(player, player2);
        } else if (location2 != null) {
            uk.applyPlayerRotation(player, location2.getYaw(), location2.getPitch());
        }
    }

    private void g(ud ud2, Player player, nM nM2) {
        ud2.NX().cancelNavigation();
        ub ub2 = ud2.ah(ub.class);
        if (ub2 != null && ub2.getFollowing() != null) {
            ub2.follow(null);
        }
        nM2.wX();
        nM2.cdG = false;
        nM2.cdH = false;
        nM2.cdV = false;
        nM2.cdY = null;
        nM2.cey = false;
        this.cwT.i1(player);
        player.setGravity(true);
        player.setSprinting(false);
        player.setSneaking(false);
        player.setJumping(false);
        try {
            player.clearActiveItem();
        }
        catch (Exception exception) {
            // empty catch block
        }
        Vector vector = player.getVelocity();
        player.setVelocity(new Vector(0.0, vector.getY(), 0.0));
    }

    private void b(Player player, Player player2) {
        Location location = player.getEyeLocation();
        Location location2 = qd.f0(player2);
        double d2 = location2.getX() - location.getX();
        double d3 = location2.getY() - location.getY();
        double d4 = location2.getZ() - location.getZ();
        double d5 = Math.sqrt(d2 * d2 + d4 * d4);
        if (d5 < 0.001) {
            d5 = 0.001;
        }
        float f2 = (float)Math.toDegrees(Math.atan2(-d2, d4));
        float f3 = (float)(-Math.toDegrees(Math.atan2(d3, d5)));
        f3 = Math.max(-90.0f, Math.min(90.0f, f3));
        uk.applyPlayerRotation(player, f2, f3);
    }

    private Player h(ud ud2, Player player, nM nM2) {
        if (!nM2.tH()) {
            Player player2 = nM2.tK();
            return this.c(player, player2) ? player2 : null;
        }
        Player player3 = nM2.tJ();
        if (this.a(player, player3, nM2.tI())) {
            return player3;
        }
        Player player4 = nM2.tI() ? this.f(ud2, player) : this.bc(player);
        UUID uUID = player4 != null ? player4.getUniqueId() : null;
        UUID uUID2 = nM2.tG();
        if (!Objects.equals(uUID2, uUID)) {
            this.cwQ.BE().a(ud2, uUID, player4 == null ? PracticeBotTargetChangeCause.AUTO_CLEAR : PracticeBotTargetChangeCause.AUTO_ACQUIRE);
        }
        return player4;
    }

    private boolean a(Player player, Player player2, boolean bl2) {
        if (!this.c(player, player2)) {
            return false;
        }
        boolean bl3 = bl2 ? nM.ao(player2) : nM.an(player2);
        return bl3;
    }

    private boolean c(Player player, Player player2) {
        return player2 != null && player2 != player && !player2.getUniqueId().equals(player.getUniqueId()) && Bukkit.isOwnedByCurrentRegion((Entity)player2) && nM.al(player2) && player2.getWorld().getUID().equals(player.getWorld().getUID());
    }

    private Player bc(Player player) {
        Player player2 = null;
        double d2 = Double.MAX_VALUE;
        Location location = player.getLocation();
        for (Player player3 : Bukkit.getOnlinePlayers()) {
            double d3;
            if (player3 == null || player3.getUniqueId().equals(player.getUniqueId()) || !Bukkit.isOwnedByCurrentRegion((Entity)player3) || !player3.getWorld().getUID().equals(player.getWorld().getUID()) || !nM.an(player3) || !((d3 = player3.getLocation().distanceSquared(location)) < d2)) continue;
            d2 = d3;
            player2 = player3;
        }
        return player2;
    }

    private Player f(ud ud2, Player player) {
        Player player2 = null;
        double d2 = Double.MAX_VALUE;
        Location location = player.getLocation();
        for (ud ud3 : this.cwQ.BE().Cs()) {
            double d3;
            Player player3;
            Entity entity;
            if (ud3 == null || ud3.equals(ud2) || !((entity = ud3.jw()) instanceof Player) || (player3 = (Player)entity) == player || player3.getUniqueId().equals(player.getUniqueId()) || !Bukkit.isOwnedByCurrentRegion((Entity)player3) || !nM.ao(player3) || !player3.getWorld().getUID().equals(player.getWorld().getUID()) || !((d3 = player3.getLocation().distanceSquared(location)) < d2)) continue;
            d2 = d3;
            player2 = player3;
        }
        return player2;
    }

    static {
        cwW = nL.h("Zv5j3resX2yLGx42Z/g6oFfesaHgTC/cWqUtk0WV", 786784150);
    }
}

