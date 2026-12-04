/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.World$Environment
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.qZ;
import com.sheldera.practicebot.x.ra;
import com.sheldera.practicebot.x.rc;
import com.sheldera.practicebot.x.re;
import com.sheldera.practicebot.x.rf;
import com.sheldera.practicebot.x.rg;
import com.sheldera.practicebot.x.rh;
import com.sheldera.practicebot.x.ri;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sb;
import com.sheldera.practicebot.x.ud;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;

public final class rd {
    static final double cMX = 4.5;
    static final double cMY = 4.5;
    static final double cMZ = 4.15;
    static final double cNa = 3.15;
    static final double cNb = 0.95;
    static final long cNc = 110L;
    static final long cNd = 900L;
    static final double cNe = 5.0;
    static final double cNf = 1.25;
    static final double cNg = 0.48;
    static final long cNh = 980L;
    private final rl cNi;
    private final PracticeBotPlugin cNj;
    private final Random cNk;
    private final rc cNl;
    private final qZ cNm;
    private final ra cNn;
    private final ThreadLocal<re> cNo = ThreadLocal.withInitial(re::new);
    private final AtomicLong cNp = new AtomicLong();
    private final ThreadLocal<rh> cNq = ThreadLocal.withInitial(rh::new);

    public rd(rl rl2) {
        this.cNi = rl2;
        this.cNj = rl2.Ia();
        this.cNk = rl2.Ib();
        this.cNl = new rc(this);
        this.cNm = new qZ(this);
        this.cNn = new ra(this);
    }

    rl HZ() {
        return this.cNi;
    }

    PracticeBotPlugin Ia() {
        return this.cNj;
    }

    Random Ib() {
        return this.cNk;
    }

    public boolean a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cNl.a(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean b(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cNl.b(ud2, player, player2, qQ2, sR2, l2);
    }

    public sb b(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        if (player == null || player2 == null || sR2 == null) {
            return this.cNl.b(player, player2, qQ2, sR2, l2);
        }
        boolean bl3 = sR2.dcf >= 3 || l2 <= sR2.dci;
        boolean bl4 = this.cNi.IG();
        boolean bl5 = this.cNl.h(player, player2, sR2, l2) && this.cNi.h(player.getLocation(), player2.getLocation()) <= 3.4;
        boolean bl6 = bl4 && bl5 && this.cNi.a(qQ2, sR2, player2, l2, 160L) && this.cNi.k(player, Material.RESPAWN_ANCHOR) && this.cNi.k(player, Material.GLOWSTONE);
        boolean bl7 = bl2 = bl3 || sR2.dbS || sR2.dbT || l2 < sR2.dbM || player2.getHealth() <= 8.0 || bl6 || !bl4 && bl5;
        if (this.b(player, player2, sR2, l2, bl3)) {
            return sR2.dck;
        }
        if (bl6 && !this.cNi.d(player, "anchor-close-plan", false)) {
            if (this.a(player, player2, sR2, l2, bl3, 900L)) {
                return sR2.dck;
            }
            return null;
        }
        if (!bl2 && !this.cNi.b(player, "anchor-plan", false)) {
            if (this.a(player, player2, sR2, l2, bl3, this.cNi.R(false))) {
                return sR2.dck;
            }
            return null;
        }
        sb sb2 = this.cNl.b(player, player2, qQ2, sR2, l2);
        this.a(player, player2, sR2, l2, bl3, sb2);
        return sb2;
    }

    public boolean a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, sb sb2, long l2) {
        return this.cNn.a(ud2, player, player2, qQ2, sR2, sb2, l2);
    }

    public boolean h(Player player, Player player2, sR sR2, long l2) {
        return this.cNl.h(player, player2, sR2, l2);
    }

    public boolean a(double d2, double d3, double d4, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        return this.cNm.a(d2, d3, d4, bl2, bl3, bl4, bl5);
    }

    public long c(qQ qQ2) {
        return this.cNn.c(qQ2);
    }

    public long d(qQ qQ2) {
        return this.cNn.d(qQ2);
    }

    public long e(qQ qQ2) {
        return this.cNn.e(qQ2);
    }

    public long af(long l2, long l3) {
        return this.cNn.af(l2, l3);
    }

    public boolean a(sb sb2, double d2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cNm.a(sb2, d2, player, player2, qQ2, sR2, l2);
    }

    public boolean a(sb sb2, sR sR2, long l2) {
        return this.cNm.a(sb2, sR2, l2);
    }

    public double a(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (player == null || player2 == null || sR2 == null) {
            return this.cNm.a(player, player2, qQ2, sR2, l2);
        }
        if (this.i(player, player2, sR2, l2)) {
            return sR2.dcT;
        }
        double d2 = this.cNm.a(player, player2, qQ2, sR2, l2);
        this.a(player, player2, sR2, l2, d2);
        return d2;
    }

    public double a(Player player, Player player2, qQ qQ2, Block block) {
        return this.cNm.a(player, player2, qQ2, block);
    }

    public double a(Player player, Player player2, qQ qQ2) {
        return this.cNm.a(player, player2, qQ2);
    }

    public boolean a(Player player, Player player2, qQ qQ2, sR sR2, long l2, Block block, double d2) {
        return this.cNm.a(player, player2, qQ2, sR2, l2, block, d2);
    }

    public int a(Block block, int n2) {
        return this.cNm.a(block, n2);
    }

    public boolean o(Material material) {
        return this.cNm.o(material);
    }

    public boolean i(World world) {
        return world != null && world.getEnvironment() != World.Environment.NETHER;
    }

    public boolean b(Player player, Player player2, Block block) {
        return this.cNn.b(player, player2, block);
    }

    boolean a(Player player, Player player2, Block block, boolean bl2) {
        return this.cNn.a(player, player2, block, bl2);
    }

    public boolean c(Player player, Player player2, Block block) {
        return this.cNn.c(player, player2, block);
    }

    public boolean d(Player player, Player player2, Block block) {
        return this.cNn.d(player, player2, block);
    }

    public boolean a(Player player, Block block, double d2) {
        return this.cNn.a(player, block, d2);
    }

    public boolean h(Player player, Block block) {
        return this.cNn.h(player, block);
    }

    public boolean a(Player player, sb sb2) {
        return this.cNn.a(player, sb2);
    }

    public boolean a(Player player, Block block, Block block2) {
        return this.cNn.a(player, block, block2);
    }

    public boolean b(Player player, Block block, double d2) {
        return this.cNn.b(player, block, d2);
    }

    public boolean a(Location location, Block block, double d2) {
        return this.cNn.a(location, block, d2);
    }

    public boolean b(Location location, Location location2, Block block) {
        return this.cNn.b(location, location2, block);
    }

    public int a(Block block, int n2, int n3) {
        if (block == null || block.getWorld() == null) {
            return 0;
        }
        re re2 = this.Ie();
        rf rf2 = new rf(block.getWorld().getUID(), block.getX(), block.getY(), block.getZ(), Math.max(0, n2), Math.max(0, n3));
        Integer n4 = re2.cNs.get(rf2);
        if (n4 != null) {
            return n4;
        }
        int n5 = this.cNn.a(block, n2, n3);
        re2.cNs.put(rf2, n5);
        return n5;
    }

    public void Ic() {
        this.cNp.incrementAndGet();
    }

    public long Id() {
        return this.cNp.get();
    }

    List<Block> s1(Player player) {
        rg rg2 = this.t0(player);
        return rg2 == null ? List.of() : rg2.cNA;
    }

    int a(Player player, Block block, int n2, int n3) {
        if (player == null || block == null || block.getWorld() == null || player.getWorld() == null || !player.getWorld().equals((Object)block.getWorld())) {
            return 0;
        }
        rg rg2 = this.t0(player);
        if (rg2 == null) {
            return this.a(block, n2, n3);
        }
        this.a(player.getWorld(), rg2);
        int n4 = Math.max(0, n2);
        int n5 = Math.max(0, n3);
        int n6 = 0;
        for (Block block2 : rg2.cNB) {
            if (Math.abs(block2.getX() - block.getX()) > n4 || Math.abs(block2.getY() - block.getY()) > n5 || Math.abs(block2.getZ() - block.getZ()) > n4) continue;
            ++n6;
        }
        return n6;
    }

    private rg t0(Player player) {
        rg rg2;
        if (player == null || player.getWorld() == null) {
            return null;
        }
        int n2 = Bukkit.getCurrentTick();
        long l2 = this.cNp.get();
        Location location = player.getLocation();
        ri ri2 = new ri(player.getWorld().getUID(), location.getBlockX(), (int)Math.floor(location.getY()), location.getBlockZ());
        rh rh2 = this.cNq.get();
        if (rh2.tick != n2 || rh2.cNr != l2) {
            rh2.tick = n2;
            rh2.cNr = l2;
            rh2.cNC.clear();
        }
        if ((rg2 = rh2.cNC.get(ri2)) != null) {
            return rg2;
        }
        ArrayList<Block> arrayList = new ArrayList<Block>();
        World world = player.getWorld();
        for (int i2 = -4; i2 <= 4; ++i2) {
            for (int i3 = -4; i3 <= 4; ++i3) {
                for (int i4 = -2; i4 <= 4; ++i4) {
                    Block block = this.cNi.c(world, ri2.Gp() + i2, ri2.Gq() + i4, ri2.Gr() + i3);
                    if (block.getType() != Material.RESPAWN_ANCHOR) continue;
                    arrayList.add(block);
                }
            }
        }
        rg rg3 = new rg(ri2, List.copyOf(arrayList));
        rh2.cNC.put(ri2, rg3);
        return rg3;
    }

    private void a(World world, rg rg2) {
        if (rg2.cNB != null) {
            return;
        }
        ArrayList<Block> arrayList = new ArrayList<Block>(rg2.cNA);
        ri ri2 = rg2.cNz;
        for (int i2 = -6; i2 <= 6; ++i2) {
            for (int i3 = -6; i3 <= 6; ++i3) {
                for (int i4 = -3; i4 <= 5; ++i4) {
                    Block block;
                    int n2;
                    if (i2 >= -4 && i2 <= 4 && i3 >= -4 && i3 <= 4 && i4 >= -2 && i4 <= 4 || (n2 = ri2.Gq() + i4) < world.getMinHeight() || n2 >= world.getMaxHeight() || (block = this.cNi.c(world, ri2.Gp() + i2, n2, ri2.Gr() + i3)).getType() != Material.RESPAWN_ANCHOR) continue;
                    arrayList.add(block);
                }
            }
        }
        rg2.cNB = List.copyOf(arrayList);
    }

    public Block e(Player player, Player player2, Block block) {
        return this.cNn.e(player, player2, block);
    }

    public boolean b(Player player, Block block, Block block2) {
        return this.cNn.b(player, block, block2);
    }

    public BlockFace m(Location location, Location location2) {
        return this.cNn.m(location, location2);
    }

    public boolean u(Block block) {
        return this.cNn.u(block);
    }

    public boolean w(Block block) {
        return this.cNn.w(block);
    }

    public boolean a(Block block, Player player) {
        return this.cNn.a(block, player);
    }

    public boolean b(Player player, Player player2, sb sb2) {
        return this.cNn.b(player, player2, sb2);
    }

    public boolean a(Player player, Player player2, sb sb2, boolean bl2) {
        return this.cNn.a(player, player2, sb2, bl2);
    }

    public boolean w(Player player, Player player2) {
        return this.cNn.w(player, player2);
    }

    public boolean a(Player player, Player player2, sb sb2, qQ qQ2) {
        return this.cNn.a(player, player2, sb2, qQ2);
    }

    public boolean c(Player player, sb sb2) {
        return this.cNn.c(player, sb2);
    }

    public boolean a(double d2, double d3, double d4, boolean bl2) {
        return this.cNm.a(d2, d3, d4, bl2);
    }

    public double b(Location location, Player player) {
        return this.cNm.b(location, player);
    }

    public double b(Player player, Player player2, qQ qQ2) {
        return this.cNm.b(player, player2, qQ2);
    }

    public boolean q1(Player player) {
        return this.cNm.q1(player);
    }

    public boolean r0(Player player) {
        return this.cNm.r0(player);
    }

    public boolean t(Player player, Player player2) {
        return this.cNm.t(player, player2);
    }

    public int r1(Player player) {
        return this.cNm.r1(player);
    }

    public boolean p(Material material) {
        return this.cNm.p(material);
    }

    public boolean q(Material material) {
        return this.cNm.q(material);
    }

    public boolean u(Player player, Player player2) {
        return this.cNm.u(player, player2);
    }

    public boolean g(Player player, Block block) {
        return this.cNm.g(player, block);
    }

    public boolean a(Player player, Player player2, Block block) {
        return this.cNm.a(player, player2, block);
    }

    public Block v(Player player, Player player2) {
        return this.cNm.v(player, player2);
    }

    public boolean a(Player player, Player player2, sb sb2) {
        return this.cNm.a(player, player2, sb2);
    }

    public void x(Block block) {
        this.cNn.x(block);
    }

    public boolean z(Block block) {
        return this.cNn.z(block);
    }

    public void a(sR sR2, Location location) {
        this.cNn.a(sR2, location);
    }

    public void e(Player player, sR sR2) {
        this.cNn.e(player, sR2);
    }

    public Location b(Player player, Player player2, Location location) {
        return this.cNn.b(player, player2, location);
    }

    public void a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, sb sb2) {
        this.cNn.a(ud2, player, player2, qQ2, sR2, sb2);
    }

    private re Ie() {
        int n2 = Bukkit.getCurrentTick();
        int n3 = this.cNi.IF();
        long l2 = this.cNp.get();
        re re2 = this.cNo.get();
        if (re2.tick == Integer.MIN_VALUE || n2 - re2.tick >= n3 || re2.cNr != l2) {
            re2.tick = n2;
            re2.cNr = l2;
            re2.cNs.clear();
        }
        return re2;
    }

    private boolean b(Player player, Player player2, sR sR2, long l2, boolean bl2) {
        return this.a(player, player2, sR2, bl2) && sR2.dcl == l2;
    }

    private boolean a(Player player, Player player2, sR sR2, long l2, boolean bl2, long l3) {
        return this.a(player, player2, sR2, bl2) && l2 - sR2.dcl >= 0L && l2 - sR2.dcl <= l3;
    }

    private boolean a(Player player, Player player2, sR sR2, boolean bl2) {
        return sR2.dcu && bl2 == sR2.dct && player2.getUniqueId().equals(sR2.dcm) && player.getLocation().getBlockX() == sR2.dcn && player.getLocation().getBlockY() == sR2.dco && player.getLocation().getBlockZ() == sR2.dcp && player2.getLocation().getBlockX() == sR2.dcq && player2.getLocation().getBlockY() == sR2.dcr && player2.getLocation().getBlockZ() == sR2.dcs;
    }

    private void a(Player player, Player player2, sR sR2, long l2, boolean bl2, sb sb2) {
        sR2.dck = sb2;
        sR2.dcl = l2;
        sR2.dcm = player2.getUniqueId();
        sR2.dcn = player.getLocation().getBlockX();
        sR2.dco = player.getLocation().getBlockY();
        sR2.dcp = player.getLocation().getBlockZ();
        sR2.dcq = player2.getLocation().getBlockX();
        sR2.dcr = player2.getLocation().getBlockY();
        sR2.dcs = player2.getLocation().getBlockZ();
        sR2.dct = bl2;
        sR2.dcu = true;
    }

    private boolean i(Player player, Player player2, sR sR2, long l2) {
        return sR2.dcU == l2 && player2.getUniqueId().equals(sR2.dcV) && player.getLocation().getBlockX() == sR2.dcW && player.getLocation().getBlockY() == sR2.dcX && player.getLocation().getBlockZ() == sR2.dcY && player2.getLocation().getBlockX() == sR2.dcZ && player2.getLocation().getBlockY() == sR2.dda && player2.getLocation().getBlockZ() == sR2.ddb;
    }

    private void a(Player player, Player player2, sR sR2, long l2, double d2) {
        sR2.dcT = d2;
        sR2.dcU = l2;
        sR2.dcV = player2.getUniqueId();
        sR2.dcW = player.getLocation().getBlockX();
        sR2.dcX = player.getLocation().getBlockY();
        sR2.dcY = player.getLocation().getBlockZ();
        sR2.dcZ = player2.getLocation().getBlockX();
        sR2.dda = player2.getLocation().getBlockY();
        sR2.ddb = player2.getLocation().getBlockZ();
    }
}

