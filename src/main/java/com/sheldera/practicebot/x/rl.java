/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.entity.EnderCrystal
 *  org.bukkit.entity.EnderPearl
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.qX;
import com.sheldera.practicebot.x.qi;
import com.sheldera.practicebot.x.rE;
import com.sheldera.practicebot.x.rF;
import com.sheldera.practicebot.x.rG;
import com.sheldera.practicebot.x.rL;
import com.sheldera.practicebot.x.rM;
import com.sheldera.practicebot.x.rN;
import com.sheldera.practicebot.x.rU;
import com.sheldera.practicebot.x.rV;
import com.sheldera.practicebot.x.rY;
import com.sheldera.practicebot.x.rd;
import com.sheldera.practicebot.x.rj;
import com.sheldera.practicebot.x.rm;
import com.sheldera.practicebot.x.rn;
import com.sheldera.practicebot.x.ro;
import com.sheldera.practicebot.x.rp;
import com.sheldera.practicebot.x.rq;
import com.sheldera.practicebot.x.rr;
import com.sheldera.practicebot.x.rs;
import com.sheldera.practicebot.x.rt;
import com.sheldera.practicebot.x.ru;
import com.sheldera.practicebot.x.rv;
import com.sheldera.practicebot.x.rw;
import com.sheldera.practicebot.x.rx;
import com.sheldera.practicebot.x.sF;
import com.sheldera.practicebot.x.sG;
import com.sheldera.practicebot.x.sH;
import com.sheldera.practicebot.x.sK;
import com.sheldera.practicebot.x.sN;
import com.sheldera.practicebot.x.sQ;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sT;
import com.sheldera.practicebot.x.sb;
import com.sheldera.practicebot.x.sc;
import com.sheldera.practicebot.x.se;
import com.sheldera.practicebot.x.si;
import com.sheldera.practicebot.x.sj;
import com.sheldera.practicebot.x.so;
import com.sheldera.practicebot.x.ss;
import com.sheldera.practicebot.x.st;
import com.sheldera.practicebot.x.sw;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class rl {
    private static final long cOf = 200L;
    private static final double cOg = 13.0;
    private static final double cOh = 26.0;
    private static final double cOi = 12.0;
    private static final long cOj = 750L;
    private static final double cOk = 11.0;
    private static final long cOl = 350L;
    private static final double cOm = 12.0;
    private static final int cOnn = 8192;
    private final PracticeBotPlugin cOo;
    private final Random cOp = new Random();
    private final ThreadLocal<rw> cOq = ThreadLocal.withInitial(rw::new);
    private final ThreadLocal<rn> cOr = new ThreadLocal();
    private final AtomicLong cOs = new AtomicLong(rl.ak(Integer.MIN_VALUE, 0));
    private final List<ru> cOt = new ArrayList<ru>();
    private final List<rv> cOu = new ArrayList<rv>();
    private final AtomicLong cOv = new AtomicLong();
    private final AtomicLong cOw = new AtomicLong(rl.ak(Integer.MIN_VALUE, 0));
    private final AtomicLong cOx = new AtomicLong(rl.ak(Integer.MIN_VALUE, 0));
    private final AtomicLong cOy = new AtomicLong(rl.ak(Integer.MIN_VALUE, 0));
    private final AtomicReference<ro> cOz = new AtomicReference<ro>(new ro(Integer.MIN_VALUE));
    private final AtomicReference<rp> cOA = new AtomicReference<rp>(new rp(Integer.MIN_VALUE));
    private final sT cOB = new sT();
    private final sQ cOC = new sQ();
    private final sF cOD;
    private final sK cOE;
    private final sN cOF;
    private final sG cOG;
    private final sw cOH;
    private final rV cOI;
    private final rM cOJ;
    private final rY cOK;
    private final ss cOL;
    private final st cOM;
    private final rL cONN;
    private final rN cOO;
    private final rG cOP;
    private final rE cOQ;
    private final rd cOR;
    private final so cOS;
    private final sj cOT;
    private final si cOU;
    private final qX cOV;
    private final rU cOW;
    private final rj cOX;

    public rl(PracticeBotPlugin practiceBotPlugin) {
        this.cOo = practiceBotPlugin;
        this.cOD = new sF();
        this.cOE = new sK();
        this.cOF = new sN(this);
        this.cOG = new sG(this.cOF, this);
        this.cOH = new sw(this);
        this.cOI = new rV(practiceBotPlugin);
        this.cOJ = new rM(this);
        this.cOK = new rY(this);
        this.cOL = new ss(this);
        this.cOM = new st(this);
        this.cONN = new rL(this);
        this.cOO = new rN(this);
        this.cOP = new rG(this);
        this.cOQ = new rE(this);
        this.cOR = new rd(this);
        this.cOS = new so(this);
        this.cOT = new sj(this);
        this.cOU = new si(this);
        this.cOV = new qX(this, this.cOB, this.cOC);
        this.cOW = new rU(this, this.cOC);
        this.cOX = new rj(this);
    }

    public PracticeBotPlugin Ia() {
        return this.cOo;
    }

    public boolean Ih() {
        return this.cOo != null && this.cOo.Bs() != null && this.cOo.Bs().zK();
    }

    public Random Ib() {
        return this.cOp;
    }

    public sT Ii() {
        return this.cOB;
    }

    public sQ Ij() {
        return this.cOC;
    }

    public sF Ik() {
        return this.cOD;
    }

    public sK Il() {
        return this.cOE;
    }

    public sN Im() {
        return this.cOF;
    }

    public sG In() {
        return this.cOG;
    }

    public sw Io() {
        return this.cOH;
    }

    public rV Ip() {
        return this.cOI;
    }

    public rM Iq() {
        return this.cOJ;
    }

    public rY Ir() {
        return this.cOK;
    }

    public ss Is() {
        return this.cOL;
    }

    public st It() {
        return this.cOM;
    }

    public rL Iu() {
        return this.cONN;
    }

    public rN Iv() {
        return this.cOO;
    }

    public rG Iw() {
        return this.cOP;
    }

    public rE Ix() {
        return this.cOQ;
    }

    public rd Iy() {
        return this.cOR;
    }

    public so Iz() {
        return this.cOS;
    }

    public sj IA() {
        return this.cOT;
    }

    public si IB() {
        return this.cOU;
    }

    public qX IC() {
        return this.cOV;
    }

    public rU ID() {
        return this.cOW;
    }

    public void b(ud ud2, Player player, Player player2, nM nM2) {
        this.cOX.b(ud2, player, player2, nM2);
    }

    void x(Player player, Player player2) {
        this.cOr.set(new rn(Bukkit.getCurrentTick(), rm.H(player), rm.H(player2)));
    }

    void IE() {
        this.cOr.remove();
    }

    public rm u0(Player player) {
        rn rn2 = this.cOr.get();
        if (rn2 != null && rn2.cPg == Bukkit.getCurrentTick() && player != null) {
            UUID uUID = player.getUniqueId();
            if (rn2.cPh != null && uUID.equals(rn2.cPh.IK())) {
                return rn2.cPh;
            }
            if (rn2.cPi != null && uUID.equals(rn2.cPi.IK())) {
                return rn2.cPi;
            }
        }
        return rm.H(player);
    }

    public void a(ud ud2, Player player, Player player2, qQ qQ2) {
        this.cOV.a(ud2, player, player2, qQ2);
    }

    public void b(ud ud2, Player player, Player player2, qQ qQ2) {
        this.cOV.b(ud2, player, player2, qQ2);
    }

    public void a(ud ud2, Player player, Player player2, sR sR2, long l2) {
        this.cOV.a(ud2, player, player2, sR2, l2);
    }

    public void b(ud ud2, Player player, Player player2, sR sR2, long l2) {
        this.cOV.b(ud2, player, player2, sR2, l2);
    }

    public void a(ud ud2, Player player, Player player2, sR sR2) {
        this.c(ud2, player, player2, sR2, 2L);
    }

    private void c(ud ud2, Player player, Player player2, sR sR2, long l2) {
        this.cOo.BD().b((Entity)player, () -> {
            if (player == null || !player.isValid() || player.isDead() || !this.F(player2)) {
                return;
            }
            this.v0(player);
            this.b(ud2, player, player2, sR2, System.currentTimeMillis());
        }, l2);
    }

    public void n0(Player player) {
        this.cOV.n0(player);
    }

    public void r(Player player, Player player2) {
        this.cOV.r(player, player2);
    }

    public float[] n1(Player player) {
        return this.cOV.n1(player);
    }

    public boolean u1(Player player) {
        if (player == null || !uk.ir()) {
            return false;
        }
        ud ud2 = uk.Oa().at((Entity)player);
        nM nM2 = ud2 == null ? null : ud2.ah(nM.class);
        return nM2 != null && nM2.ai(System.currentTimeMillis());
    }

    public void o0(Player player) {
        if (player == null) {
            return;
        }
        sR sR2 = this.cOB.ar(player.getUniqueId());
        if (sR2 == null) {
            return;
        }
        this.cOJ.o(sR2);
        this.cOJ.n(sR2);
        this.cOJ.r(sR2);
        this.cOJ.m(sR2);
        this.cOL.j(sR2);
        this.cOK.q(sR2);
        this.cOK.p(sR2);
        if (sR2.dao) {
            this.cOW.m(player, sR2);
        }
        sR2.dbS = false;
        sR2.dbT = false;
        sR2.dbN = null;
        sR2.daJ = false;
        sR2.daB = false;
        this.cOV.f(sR2);
    }

    public boolean f(Player player, sR sR2) {
        return this.cOV.b(player, sR2, System.currentTimeMillis());
    }

    public void a(ud ud2, Player player, Location location, sR sR2) {
        this.cOV.a(ud2, player, location, sR2);
    }

    public void a(ud ud2, Player player, Location location, sR sR2, boolean bl2) {
        this.cOV.a(ud2, player, location, sR2, bl2);
    }

    public void c(ud ud2, Player player, Location location, sR sR2) {
        this.cOV.c(ud2, player, location, sR2);
    }

    public void a(ud ud2, Player player, Block block, sR sR2) {
        this.cOV.a(ud2, player, block, sR2);
    }

    public void a(ud ud2, Player player, EnderCrystal enderCrystal, sR sR2) {
        this.cOV.a(ud2, player, enderCrystal, sR2);
    }

    public boolean c(Player player, sR sR2) {
        return this.cOV.c(player, sR2);
    }

    public boolean d(Player player, sR sR2) {
        return this.cOV.d(player, sR2);
    }

    public void a(ud ud2, Player player, Player player2, sR sR2, double d2) {
        this.cOV.a(ud2, player, player2, sR2, d2);
    }

    public void b(ud ud2, Player player, Player player2, sR sR2, double d2) {
        this.cOV.b(ud2, player, player2, sR2, d2);
    }

    public void a(ud ud2, Player player, Vector vector, sR sR2) {
        this.cOV.a(ud2, player, vector, sR2);
    }

    public boolean a(ud ud2, Player player, Vector vector, sR sR2, float f2, float f3, float f4) {
        return this.cOV.a(ud2, player, vector, sR2, f2, f3, f4);
    }

    public void f(sR sR2) {
        this.cOV.f(sR2);
    }

    public void a(Player player, Player player2, sR sR2, long l2) {
        this.cOV.a(player, player2, sR2, l2);
    }

    public void o1(Player player) {
        if (player == null) {
            return;
        }
        sR sR2 = this.cOB.ar(player.getUniqueId());
        if (sR2 != null) {
            this.cOV.a(player, (Player)null, sR2, System.currentTimeMillis());
        }
    }

    public void b(ud ud2, Player player, Location location, sR sR2) {
        this.cOV.b(ud2, player, location, sR2);
    }

    public boolean b(Player player, Player player2, sR sR2) {
        return this.cOV.b(player, player2, sR2);
    }

    public void an(ud ud2) {
        this.cOV.an(ud2);
    }

    public void c(Player player, Location location) {
        this.cOV.c(player, location);
    }

    public void d(ud ud2, Player player, Location location, sR sR2) {
        this.cOV.d(ud2, player, location, sR2);
    }

    public Location p1(Player player) {
        return this.cOV.p1(player);
    }

    public void r(Player player, nM nM2) {
        this.cOI.r(player, nM2);
    }

    public void s(Player player, nM nM2) {
        this.cOI.s(player, nM2);
    }

    public void v0(Player player) {
        this.cOL.v0(player);
    }

    public void am(UUID uUID) {
        this.cOB.ap(uUID);
        this.cOC.ap(uUID);
    }

    public boolean f(qQ qQ2) {
        return this.cOD.f(qQ2);
    }

    public boolean g(qQ qQ2) {
        return this.cOD.g(qQ2);
    }

    public boolean h(qQ qQ2) {
        return this.cOD.h(qQ2);
    }

    public boolean i(qQ qQ2) {
        return this.cOD.i(qQ2);
    }

    public boolean j(qQ qQ2) {
        return this.cOD.j(qQ2);
    }

    public boolean k(qQ qQ2) {
        return this.cOD.k(qQ2);
    }

    public long l(qQ qQ2) {
        return this.cOD.l(qQ2);
    }

    public double m(qQ qQ2) {
        return this.cOW.m(qQ2);
    }

    public boolean a(Player player, Location location, qQ qQ2) {
        return this.cOF.a(player, location, qQ2);
    }

    public boolean a(Player player, Block block, qQ qQ2) {
        return this.cOF.a(player, block, qQ2);
    }

    public boolean n(Location location, Location location2) {
        return this.cOF.n(location, location2);
    }

    public boolean aa(Block block) {
        return this.cOF.aa(block);
    }

    public double h(Location location, Location location2) {
        return this.cOF.h(location, location2);
    }

    public List<EnderCrystal> c(Location location, double d2) {
        if (location == null || location.getWorld() == null || d2 <= 0.0) {
            return List.of();
        }
        double d3 = Math.max(0.1, d2);
        rw rw2 = this.IJ();
        int n2 = (int)Math.floor(location.getX() / 4.0);
        int n3 = (int)Math.floor(location.getY() / 4.0);
        int n4 = (int)Math.floor(location.getZ() / 4.0);
        int n5 = (int)Math.ceil(d3 * 4.0);
        rr rr2 = new rr(location.getWorld().getUID(), n2, n3, n4, n5);
        List<EnderCrystal> list = rw2.cPY.get(rr2);
        if (list == null) {
            double d4 = ((double)n2 + 0.5) * 4.0;
            double d5 = ((double)n3 + 0.5) * 4.0;
            double d6 = ((double)n4 + 0.5) * 4.0;
            Location location2 = new Location(location.getWorld(), d4, d5, d6);
            double d7 = (double)n5 / 4.0 + 2.0;
            int n6 = (int)Math.floor(d4 - d7) >> 4;
            int n7 = (int)Math.floor(d6 - d7) >> 4;
            int n8 = (int)Math.floor(d4 + d7) >> 4;
            int n9 = (int)Math.floor(d6 + d7) >> 4;
            if (!Bukkit.isOwnedByCurrentRegion((World)location.getWorld(), (int)n6, (int)n7, (int)n8, (int)n9)) {
                return this.d(location, d3);
            }
            list = new ArrayList<EnderCrystal>();
            for (Entity entity : location.getWorld().getNearbyEntities(location2, d7, d7, d7)) {
                if (!(entity instanceof EnderCrystal)) continue;
                EnderCrystal enderCrystal = (EnderCrystal)entity;
                if (!Bukkit.isOwnedByCurrentRegion((Entity)entity) || !enderCrystal.isValid() || enderCrystal.isDead()) continue;
                list.add(enderCrystal);
            }
            if (rw2.cPY.size() < 2048) {
                rw2.cPY.put(rr2, list);
            }
        }
        ArrayList<EnderCrystal> arrayList = new ArrayList<EnderCrystal>();
        for (EnderCrystal enderCrystal : list) {
            Location location3;
            if (!Bukkit.isOwnedByCurrentRegion((Entity)enderCrystal) || !enderCrystal.isValid() || enderCrystal.isDead() || Math.abs((location3 = enderCrystal.getLocation()).getX() - location.getX()) > d3 || Math.abs(location3.getY() - location.getY()) > d3 || Math.abs(location3.getZ() - location.getZ()) > d3) continue;
            arrayList.add(enderCrystal);
        }
        return arrayList;
    }

    private List<EnderCrystal> d(Location location, double d2) {
        double d3 = location.getX();
        double d4 = location.getZ();
        int n2 = (int)Math.floor(d3 - d2) >> 4;
        int n3 = (int)Math.floor(d4 - d2) >> 4;
        int n4 = (int)Math.floor(d3 + d2) >> 4;
        int n5 = (int)Math.floor(d4 + d2) >> 4;
        if (!Bukkit.isOwnedByCurrentRegion((World)location.getWorld(), (int)n2, (int)n3, (int)n4, (int)n5)) {
            return List.of();
        }
        ArrayList<EnderCrystal> arrayList = new ArrayList<EnderCrystal>();
        for (Entity entity : location.getWorld().getNearbyEntities(location, d2, d2, d2)) {
            EnderCrystal enderCrystal;
            if (!(entity instanceof EnderCrystal) || !Bukkit.isOwnedByCurrentRegion((Entity)(enderCrystal = (EnderCrystal)entity)) || !enderCrystal.isValid() || enderCrystal.isDead()) continue;
            arrayList.add(enderCrystal);
        }
        return arrayList;
    }

    public List<EnderCrystal> a(Player player, double d2) {
        return player == null ? List.of() : this.c(player.getLocation(), d2);
    }

    public boolean o(Location location, Location location2) {
        return this.cOF.o(location, location2);
    }

    public double c(Location location, Player player) {
        if (location == null || player == null || player.getWorld() == null || location.getWorld() == null) {
            return this.cOG.c(location, player);
        }
        rw rw2 = this.IJ();
        Location location2 = player.getLocation();
        rq rq2 = new rq(location.getWorld().getUID(), this.an(location.getX()), this.an(location.getY()), this.an(location.getZ()), player.getUniqueId(), location2.getBlockX(), location2.getBlockY(), location2.getBlockZ());
        Double d2 = rw2.cPX.get(rq2);
        if (d2 != null) {
            return d2;
        }
        double d3 = this.cOG.c(location, player);
        if (rw2.cPX.size() < 4096) {
            rw2.cPX.put(rq2, d3);
        }
        return d3;
    }

    public double b(Location location, Player player) {
        return this.c(location, player) * 0.9;
    }

    public synchronized void ai(Location location) {
        if (location == null || location.getWorld() == null) {
            return;
        }
        long l2 = System.currentTimeMillis();
        this.br(l2);
        this.cOt.add(new ru(location.getWorld().getUID(), location.clone(), l2 + 750L));
    }

    public synchronized Location p0(Player player) {
        if (player == null || player.getWorld() == null) {
            return null;
        }
        long l2 = System.currentTimeMillis();
        this.br(l2);
        Location location = player.getLocation();
        double d2 = 121.0;
        double d3 = Double.MAX_VALUE;
        Location location2 = null;
        for (ru ru2 : this.cOt) {
            double d4;
            if (!ru2.Da().equals(player.getWorld().getUID()) || !((d4 = ru2.DY().distanceSquared(location)) <= d2) || !(d4 < d3)) continue;
            d3 = d4;
            location2 = ru2.DY();
        }
        return location2 == null ? null : location2.clone();
    }

    private void br(long l2) {
        this.cOt.removeIf(ru2 -> ru2.Jb() <= l2);
    }

    public synchronized void b(EnderCrystal enderCrystal) {
        if (enderCrystal == null || enderCrystal.getWorld() == null) {
            return;
        }
        Location location = enderCrystal.getLocation();
        long l2 = System.currentTimeMillis();
        this.bs(l2);
        this.cOu.add(new rv(enderCrystal.getUniqueId(), location.getWorld().getUID(), location.clone(), l2 + 350L));
    }

    public synchronized Location c(Player player, UUID uUID) {
        if (player == null || player.getWorld() == null) {
            return null;
        }
        long l2 = System.currentTimeMillis();
        this.bs(l2);
        Location location = player.getLocation();
        double d2 = 144.0;
        double d3 = Double.MAX_VALUE;
        Location location2 = null;
        for (rv rv2 : this.cOu) {
            double d4;
            if (!rv2.Da().equals(player.getWorld().getUID()) || uUID != null && !uUID.equals(rv2.Jc()) || !((d4 = rv2.DY().distanceSquared(location)) <= d2) || !(d4 < d3)) continue;
            d3 = d4;
            location2 = rv2.DY();
        }
        return location2 == null ? null : location2.clone();
    }

    public synchronized boolean a(Location location, UUID uUID) {
        if (location == null || location.getWorld() == null) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        this.br(l2);
        this.bs(l2);
        UUID uUID2 = location.getWorld().getUID();
        for (rv record : this.cOu) {
            if (!record.Da().equals(uUID2) || uUID != null && !uUID.equals(record.Jc()) || !(record.DY().distanceSquared(location) <= 4.0)) continue;
            return true;
        }
        for (ru ru2 : this.cOt) {
            if (!ru2.Da().equals(uUID2) || !(ru2.DY().distanceSquared(location) <= 4.0)) continue;
            return true;
        }
        return false;
    }

    public void HY() {
        this.IH();
        this.cOR.Ic();
    }

    private void bs(long l2) {
        this.cOu.removeIf(rv2 -> rv2.Jb() <= l2);
    }

    public boolean j(double d2, double d3, double d4) {
        return this.cOG.j(d2, d3, d4);
    }

    public sH a(Player player, double d2, double d3) {
        return this.cOG.a(player, d2, d3);
    }

    public boolean ab(Block block) {
        return this.cOE.ab(block);
    }

    public boolean ac(Block block) {
        return this.cOE.ac(block);
    }

    public boolean a(sR sR2, qQ qQ2, long l2) {
        return this.cOL.a(sR2, qQ2, l2);
    }

    public void a(sR sR2, long l2, long l3) {
        this.cOL.a(sR2, l2, l3);
    }

    public void j(sR sR2, long l2) {
        this.cOL.j(sR2, l2);
    }

    public void j(sR sR2) {
        this.cOL.j(sR2);
    }

    public void b(sR sR2, qQ qQ2, long l2) {
        this.cOL.b(sR2, qQ2, l2);
    }

    public void a(sR sR2, qQ qQ2, long l2, EnderPearl enderPearl) {
        this.cOL.a(sR2, qQ2, l2, enderPearl);
    }

    public void k(sR sR2) {
        this.cOL.k(sR2);
    }

    public void al(UUID uUID) {
        if (uUID == null) {
            return;
        }
        sR sR2 = this.cOB.ar(uUID);
        if (sR2 != null) {
            this.cOL.k(sR2);
        }
    }

    public void k(sR sR2, long l2) {
        this.cOL.k(sR2, l2);
    }

    public void c(Player player, sR sR2, long l2) {
        this.cOL.c(player, sR2, l2);
    }

    public boolean l(sR sR2, long l2) {
        return this.cOL.l(sR2, l2);
    }

    public boolean c(sR sR2, qQ qQ2, long l2) {
        return this.cOL.c(sR2, qQ2, l2);
    }

    public boolean a(sR sR2, qQ qQ2, long l2, boolean bl2) {
        return this.cOL.a(sR2, qQ2, l2, bl2);
    }

    public boolean m(sR sR2, long l2) {
        return this.cOL.m(sR2, l2);
    }

    public boolean n(sR sR2, long l2) {
        return this.cOL.n(sR2, l2);
    }

    public EnderCrystal a(Player player, qQ qQ2) {
        return this.cOL.a(player, qQ2);
    }

    public int a(Player player, qQ qQ2, long l2, int n2) {
        return this.cOL.a(player, qQ2, l2, n2);
    }

    public boolean a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, Location location, Vector vector) {
        return !qi.h0(player) && this.cOL.a(ud2, player, player2, qQ2, sR2, location, vector);
    }

    public boolean c(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return !qi.h0(player) && this.cOM.c(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean d(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOM.d(player, player2, qQ2, sR2, l2);
    }

    public boolean a(qQ qQ2, sR sR2, Player player, long l2, long l3) {
        return this.cOM.a(qQ2, sR2, player, l2, l3);
    }

    public boolean a(Player player, Player player2, qQ qQ2, sR sR2, long l2, long l3) {
        return this.cOM.a(player, player2, qQ2, sR2, l2, l3);
    }

    public boolean d(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return !qi.h0(player) && this.cOM.d(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean e(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return !qi.h0(player) && this.cOM.e(ud2, player, player2, qQ2, sR2, l2);
    }

    public double n(qQ qQ2) {
        return this.cOM.n(qQ2);
    }

    public int o(qQ qQ2) {
        return this.cOM.o(qQ2);
    }

    public boolean g(Player player, sR sR2) {
        return this.y0(player) != null;
    }

    public boolean e(double d2, double d3) {
        return this.cOJ.e(d2, d3);
    }

    public boolean f(Player player, Player player2, Block block) {
        return this.cOJ.f(player, player2, block);
    }

    public boolean a(Player player, Player player2, Block block, sR sR2, long l2) {
        return this.cOJ.a(player, player2, block, sR2, l2);
    }

    public double g(Player player, Player player2, Block block) {
        return this.cOJ.g(player, player2, block);
    }

    public boolean h(Player player, sR sR2) {
        return this.cOJ.h(player, sR2);
    }

    public boolean d(sR sR2, qQ qQ2, long l2) {
        return this.cOJ.d(sR2, qQ2, l2);
    }

    public void o(sR sR2, long l2) {
        this.cOJ.o(sR2, l2);
    }

    public boolean l(sR sR2) {
        return this.cOJ.l(sR2);
    }

    public void p(sR sR2, long l2) {
        this.cOJ.p(sR2, l2);
    }

    public void m(sR sR2) {
        this.cOJ.m(sR2);
    }

    public boolean c(sR sR2, Block block, long l2) {
        return this.cOJ.c(sR2, block, l2);
    }

    public boolean d(sR sR2, Block block, long l2) {
        return this.cOJ.d(sR2, block, l2);
    }

    public boolean a(sR sR2, EnderCrystal enderCrystal, long l2) {
        return this.cOJ.a(sR2, enderCrystal, l2);
    }

    public void n(sR sR2) {
        this.cOJ.n(sR2);
    }

    public boolean q(sR sR2, long l2) {
        return this.cOJ.q(sR2, l2);
    }

    public void d(Player player, sR sR2, long l2) {
        this.cOJ.d(player, sR2, l2);
    }

    public void o(sR sR2) {
        this.cOJ.o(sR2);
    }

    public int y(Player player, Player player2) {
        return this.cOH.y(player, player2);
    }

    public Integer o(Player player, int n2) {
        return this.cOH.o(player, n2);
    }

    public Location p(Player player, int n2) {
        return this.cOH.p(player, n2);
    }

    public Location q(Player player, int n2) {
        return this.cOH.q(player, n2);
    }

    public se d(Location location, Player player) {
        return this.cOH.d(location, player);
    }

    public Location a(World world, Location location, double d2) {
        return this.cOH.a(world, location, d2);
    }

    public Vector p(Location location, Location location2) {
        return this.cOH.p(location, location2);
    }

    public Vector d(Vector vector, double d2) {
        return this.cOH.d(vector, d2);
    }

    public Vector q(Location location, Location location2) {
        return this.cOH.q(location, location2);
    }

    public boolean b(Location location, Vector vector, Location location2) {
        return this.cOH.b(location, vector, location2);
    }

    public boolean a(Location location, Vector vector, Player player) {
        return this.cOH.a(location, vector, player);
    }

    public Location r(Player player, int n2) {
        return this.cOH.r(player, n2);
    }

    public boolean p(Vector vector) {
        return this.cOH.p(vector);
    }

    public void p(sR sR2) {
        this.cOK.p(sR2);
    }

    public boolean r(sR sR2, long l2) {
        return this.cOK.r(sR2, l2);
    }

    public long a(Player player, sR sR2, qQ qQ2, long l2) {
        return this.cOK.a(player, sR2, qQ2, l2);
    }

    public boolean b(sR sR2, long l2, long l3) {
        return this.cOK.b(sR2, l2, l3);
    }

    public void q(sR sR2) {
        this.cOK.q(sR2);
    }

    public boolean b(Player player, sR sR2, qQ qQ2, long l2) {
        return this.cOK.b(player, sR2, qQ2, l2);
    }

    public long c(Player player, sR sR2, qQ qQ2, long l2) {
        return this.cOK.c(player, sR2, qQ2, l2);
    }

    public boolean d(Player player, sR sR2, qQ qQ2, long l2) {
        return this.cOK.d(player, sR2, qQ2, l2);
    }

    public boolean f(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return !qi.h0(player) && this.cOK.f(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, nM nM2, long l2) {
        return this.cOK.a(ud2, player, player2, qQ2, sR2, nM2, l2);
    }

    public boolean b(ud ud2, Player player, Player player2, sR sR2, long l2, qQ qQ2) {
        return this.cOK.b(ud2, player, player2, sR2, l2, qQ2);
    }

    public boolean g(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return !qi.h0(player) && this.cOK.g(ud2, player, player2, qQ2, sR2, l2);
    }

    public void h(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (!qi.h0(player)) {
            this.cOK.h(ud2, player, player2, qQ2, sR2, l2);
        }
    }

    public void i(Player player, sR sR2) {
        this.cOK.i(player, sR2);
    }

    public double v1(Player player) {
        return this.cOK.v1(player);
    }

    public boolean c(ud ud2, Player player, Player player2, sR sR2, long l2, qQ qQ2) {
        return this.cOK.c(ud2, player, player2, sR2, l2, qQ2);
    }

    public boolean i(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOK.i(ud2, player, player2, qQ2, sR2, l2);
    }

    public void a(sR sR2, Player player, Player player2, long l2) {
        this.cOK.a(sR2, player, player2, l2);
    }

    public boolean b(Block block, Player player) {
        return this.cONN.b(block, player);
    }

    public boolean w0(Player player) {
        return this.cONN.w0(player);
    }

    public Block w1(Player player) {
        return this.cONN.w1(player);
    }

    public Block x0(Player player) {
        return this.cONN.x0(player);
    }

    public boolean c(Block block, Player player) {
        return this.cONN.c(block, player);
    }

    public Block z(Player player, Player player2) {
        return this.cONN.z(player, player2);
    }

    public Block c(Player player, Player player2, qQ qQ2) {
        return this.cONN.c(player, player2, qQ2);
    }

    public Block d(Player player, Player player2, qQ qQ2) {
        return this.cONN.e(player, player2, qQ2, null, 0L);
    }

    public Block e(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cONN.e(player, player2, qQ2, sR2, l2);
    }

    public boolean a(ud ud2, Player player, Player player2, Block block, qQ qQ2, sR sR2, long l2) {
        return !qi.h0(player) && this.cOP.a(ud2, player, player2, block, qQ2, sR2, l2);
    }

    public double am(double d2) {
        return this.cOP.am(d2);
    }

    public boolean j(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return !qi.h0(player) && this.cOP.j(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean ad(Block block) {
        return this.cOP.ad(block);
    }

    public boolean a(Block block, Player player, sR sR2, long l2) {
        return this.cOP.a(block, player, sR2, l2);
    }

    public boolean a(Player player, sR sR2, Block block, long l2) {
        return this.cOP.a(player, sR2, block, l2);
    }

    public boolean k(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return !qi.h0(player) && this.cOP.k(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean a(Entity entity, sR sR2, qQ qQ2, long l2) {
        return this.cOQ.a(entity, sR2, qQ2, l2);
    }

    public boolean a(Player player, Player player2, qQ qQ2, EnderCrystal enderCrystal, sR sR2, long l2) {
        return this.cOQ.a(player, player2, qQ2, enderCrystal, sR2, l2);
    }

    public boolean a(ud ud2, Player player, EnderCrystal enderCrystal, Player player2, qQ qQ2, sR sR2, long l2) {
        return !qi.h0(player) && this.cOQ.a(ud2, player, enderCrystal, player2, qQ2, sR2, l2);
    }

    public void x1(Player player) {
        this.cOL.x1(player);
    }

    public boolean b(Player player, sR sR2, Block block, long l2) {
        return this.cOJ.b(player, sR2, block, l2);
    }

    public boolean a(Player player, Player player2, qQ qQ2, sR sR2, long l2, Location location) {
        return this.cOO.a(player, player2, qQ2, sR2, l2, location);
    }

    public boolean a(ud ud2, Player player, Block block, Player player2, qQ qQ2, sR sR2, long l2) {
        return !qi.h0(player) && this.cOP.a(ud2, player, player2, block, qQ2, sR2, l2);
    }

    public EnderCrystal y0(Player player) {
        return this.cOQ.y0(player);
    }

    public boolean a(ud ud2, Player player, Player player2, EnderCrystal enderCrystal, qQ qQ2, sR sR2, long l2) {
        return !qi.h0(player) && this.cOQ.a(ud2, player, player2, enderCrystal, qQ2, sR2, l2);
    }

    public rF h(Player player, Player player2, Block block) {
        if (player == null || player2 == null || block == null || block.getWorld() == null) {
            return this.cOQ.h(player, player2, block);
        }
        int n2 = Bukkit.getCurrentTick();
        rw rw2 = this.IJ();
        rm rm2 = this.u0(player);
        rm rm3 = this.u0(player2);
        rx rx2 = new rx(n2, block.getWorld().getUID(), block.getX(), block.getY(), block.getZ(), player.getUniqueId(), player2.getUniqueId(), rm2.IL(), rm2.IM(), rm2.IN(), rm3.IL(), rm3.IM(), rm3.IN());
        rF rF2 = rw2.cPZ.get(rx2);
        if (rF2 != null) {
            return rF2;
        }
        rF rF3 = this.cOQ.h(player, player2, block);
        if (rw2.cPZ.size() < 8192) {
            rw2.cPZ.put(rx2, rF3);
        }
        return rF3;
    }

    public boolean b(Player player, Location location, Block block) {
        return this.cOQ.b(player, location, block);
    }

    public boolean j(Player player, Block block) {
        return this.cOQ.j(player, block);
    }

    public boolean e(Player player, Location location) {
        return this.cOQ.e(player, location);
    }

    public boolean l(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return !qi.h0(player) && this.cOQ.l(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean a(ud ud2, Player player, qQ qQ2, sR sR2, long l2) {
        return !qi.h0(player) && this.cOQ.a(ud2, player, qQ2, sR2, l2);
    }

    public boolean m(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOQ.m(ud2, player, player2, qQ2, sR2, l2);
    }

    public void f(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        this.cOQ.f(player, player2, qQ2, sR2, l2);
    }

    public boolean g(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOQ.g(player, player2, qQ2, sR2, l2);
    }

    public boolean h(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOQ.h(player, player2, qQ2, sR2, l2);
    }

    public boolean i(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOQ.i(player, player2, qQ2, sR2, l2);
    }

    public boolean a(Player player, Player player2, sR sR2, qQ qQ2, long l2) {
        return this.cOQ.a(player, player2, sR2, qQ2, l2);
    }

    public boolean j(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOQ.j(player, player2, qQ2, sR2, l2);
    }

    public sc n(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOQ.n(ud2, player, player2, qQ2, sR2, l2);
    }

    public sc k(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOQ.k(player, player2, qQ2, sR2, l2);
    }

    public boolean l(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.k(player, player2, qQ2, sR2, l2).Kw();
    }

    public boolean m(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOQ.m(player, player2, qQ2, sR2, l2);
    }

    public boolean n(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOQ.n(player, player2, qQ2, sR2, l2);
    }

    public boolean o(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOQ.o(player, player2, qQ2, sR2, l2);
    }

    public boolean p(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOQ.p(player, player2, qQ2, sR2, l2);
    }

    public boolean q(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOQ.q(player, player2, qQ2, sR2, l2);
    }

    public boolean r(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOQ.r(player, player2, qQ2, sR2, l2);
    }

    public boolean o(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOQ.o(ud2, player, player2, qQ2, sR2, l2);
    }

    public double a(Player player, Player player2, qQ qQ2, Block block) {
        return this.cOR.a(player, player2, qQ2, block);
    }

    public double b(Player player, Player player2, qQ qQ2) {
        return this.cOR.b(player, player2, qQ2);
    }

    public boolean i(World world) {
        return this.cOR.i(world);
    }

    public boolean a(Location location, Block block, double d2) {
        return this.cOF.a(location, block, d2);
    }

    public boolean u(Player player, Player player2) {
        return this.cOR.u(player, player2);
    }

    public Block v(Player player, Player player2) {
        return this.cOR.v(player, player2);
    }

    public boolean d(Player player, Player player2, sR sR2) {
        return this.cOO.d(player, player2, sR2);
    }

    public long a(qQ qQ2, boolean bl2) {
        return this.cOQ.a(qQ2, bl2);
    }

    public long b(qQ qQ2, boolean bl2) {
        return this.cOQ.b(qQ2, bl2);
    }

    public boolean y1(Player player) {
        return this.cOQ.y1(player);
    }

    public boolean a(Block block, Player player, Player player2, qQ qQ2, boolean bl2) {
        return this.cOO.a(block, player, player2, qQ2, bl2);
    }

    public boolean a(Block block, Player player, Player player2, qQ qQ2, boolean bl2, boolean bl3) {
        return this.cOO.a(block, player, player2, qQ2, bl2, bl3);
    }

    public boolean k(Player player, Block block) {
        return !qi.h0(player) && this.cOQ.k(player, block);
    }

    public boolean a(Player player, Player player2, qQ qQ2, Block block, double d2) {
        return this.cOO.a(player, player2, qQ2, block, d2);
    }

    public boolean a(Player player, Player player2, qQ qQ2, Block block, double d2, boolean bl2, boolean bl3, boolean bl4) {
        return this.cOO.a(player, player2, qQ2, block, d2, bl2, bl3, bl4);
    }

    public boolean p(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOO.p(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOR.a(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean b(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOR.b(ud2, player, player2, qQ2, sR2, l2);
    }

    public sb b(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOR.b(player, player2, qQ2, sR2, l2);
    }

    public boolean a(sb sb2, double d2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOR.a(sb2, d2, player, player2, qQ2, sR2, l2);
    }

    public double a(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOR.a(player, player2, qQ2, sR2, l2);
    }

    public double a(Player player, Player player2, qQ qQ2) {
        return this.cOR.a(player, player2, qQ2);
    }

    public void e(Player player, sR sR2) {
        this.cOR.e(player, sR2);
    }

    public boolean b(Player player, Block block, double d2) {
        return this.cOR.b(player, block, d2);
    }

    public boolean h(Player player, Player player2, sR sR2, long l2) {
        return this.cOR.h(player, player2, sR2, l2);
    }

    public Location b(Player player, Player player2, Location location) {
        return this.cOR.b(player, player2, location);
    }

    public Location e(Player player, Player player2, sR sR2) {
        return this.cOS.e(player, player2, sR2);
    }

    public Vector b(Location location, Location location2, Vector vector) {
        return this.cOS.b(location, location2, vector);
    }

    public boolean r(Material material) {
        return material == Material.OBSIDIAN || material == Material.BEDROCK || material == Material.RESPAWN_ANCHOR;
    }

    public boolean s(Material material) {
        return material == Material.OBSIDIAN || material == Material.BEDROCK;
    }

    public boolean z0(Player player) {
        return qi.g1(player);
    }

    public boolean z1(Player player) {
        Block block = this.ak(player.getEyeLocation());
        return block.getType() == Material.WATER || block.isLiquid();
    }

    public boolean A(Player player) {
        return this.w0(player);
    }

    public int Cu() {
        int n2 = Bukkit.getCurrentTick();
        long l2 = this.cOs.get();
        if (rl.bt(l2) == n2) {
            return rl.bu(l2);
        }
        int n3 = this.cOo != null && this.cOo.BE() != null ? this.cOo.BE().Cu() : 0;
        this.cOs.compareAndSet(l2, rl.ak(n2, n3));
        return n3;
    }

    public int O(boolean bl2) {
        if (bl2 || this.cOo == null || this.cOo.Bs() == null || !this.cOo.Bs().zs()) {
            return 1;
        }
        int n2 = this.Cu();
        int n3 = this.cOo.Bs().zz();
        if (n2 >= 350) {
            return Math.max(n3, 16);
        }
        if (n2 >= 300) {
            return Math.max(n3, 14);
        }
        if (n2 >= 250) {
            return Math.max(n3, 12);
        }
        if (n2 >= 200) {
            return Math.max(n3, 10);
        }
        if (n2 >= 150) {
            return Math.max(n3, 8);
        }
        if (n2 >= this.cOo.Bs().zw()) {
            return n3;
        }
        if (n2 >= this.cOo.Bs().zv()) {
            return this.cOo.Bs().zy();
        }
        if (n2 >= this.cOo.Bs().zu()) {
            return this.cOo.Bs().zx();
        }
        return 1;
    }

    public int IF() {
        if (this.cOo == null || this.cOo.Bs() == null || !this.cOo.Bs().zs()) {
            return 1;
        }
        if (this.Cu() < this.cOo.Bs().zv()) {
            return 1;
        }
        return this.cOo.Bs().zA();
    }

    public boolean a(Player player, String string, boolean bl2) {
        int n2;
        int n3 = this.O(bl2);
        if (n3 <= 1) {
            return true;
        }
        int n4 = n2 = string == null ? 0 : string.hashCode();
        if (player != null) {
            n2 ^= player.getUniqueId().hashCode();
        }
        return Math.floorMod(Bukkit.getCurrentTick() + n2, n3) == 0;
    }

    public boolean b(Player player, String string, boolean bl2) {
        if (bl2 || this.cOo == null || this.cOo.Bs() == null || !this.cOo.Bs().zs()) {
            return true;
        }
        int n2 = this.Cu();
        if (n2 < this.cOo.Bs().zu()) {
            return true;
        }
        int n3 = this.P(false);
        if (n3 > 1) {
            int n4;
            int n5 = n4 = string == null ? 0 : string.hashCode();
            if (player != null) {
                n4 ^= player.getUniqueId().hashCode();
            }
            if (Math.floorMod(Bukkit.getCurrentTick() + n4, n3) != 0) {
                return false;
            }
        }
        return rl.a(this.cOw, Bukkit.getCurrentTick(), this.cL(n2));
    }

    public int P(boolean bl2) {
        if (bl2 || this.cOo == null || this.cOo.Bs() == null || !this.cOo.Bs().zs()) {
            return 1;
        }
        int n2 = this.Cu();
        if (n2 >= 350) {
            return 70;
        }
        if (n2 >= 300) {
            return 56;
        }
        if (n2 >= 250) {
            return 44;
        }
        if (n2 >= 200) {
            return 36;
        }
        if (n2 >= 150) {
            return 28;
        }
        if (n2 >= 100) {
            return 20;
        }
        if (n2 >= this.cOo.Bs().zw()) {
            return 12;
        }
        if (n2 >= this.cOo.Bs().zv()) {
            return 8;
        }
        if (n2 >= this.cOo.Bs().zu()) {
            return 5;
        }
        return 1;
    }

    private int cL(int n2) {
        if (n2 >= 350) {
            return 2;
        }
        if (n2 >= 300) {
            return 3;
        }
        if (n2 >= 250) {
            return 4;
        }
        if (n2 >= 150) {
            return 5;
        }
        if (n2 >= 100) {
            return 7;
        }
        if (this.cOo != null && this.cOo.Bs() != null && n2 >= this.cOo.Bs().zw()) {
            return 9;
        }
        if (this.cOo != null && this.cOo.Bs() != null && n2 >= this.cOo.Bs().zv()) {
            return 12;
        }
        return 24;
    }

    public boolean a(Player player, Player player2, sR sR2, double d2, boolean bl2) {
        if (bl2 || player == null || player2 == null || sR2 == null || this.cOo == null || this.cOo.Bs() == null || !this.cOo.Bs().zs()) {
            return false;
        }
        int n2 = this.Cu();
        if (n2 < this.cOo.Bs().zw()) {
            return false;
        }
        if (sR2.cew || sR2.dae || sR2.del || sR2.dai > 1300L || sR2.ddE > 6) {
            return false;
        }
        if (n2 >= 150) {
            return d2 <= 18.0;
        }
        if (n2 >= 100) {
            return d2 <= 16.0;
        }
        return d2 <= 12.0;
    }

    public boolean c(Player player, String string, boolean bl2) {
        if (bl2 || this.cOo == null || this.cOo.Bs() == null || !this.cOo.Bs().zs()) {
            return true;
        }
        int n2 = this.Cu();
        if (n2 < this.cOo.Bs().zw()) {
            return true;
        }
        int n3 = this.cS(n2);
        if (n3 > 1) {
            int n4;
            int n5 = n4 = string == null ? 0 : string.hashCode();
            if (player != null) {
                n4 ^= player.getUniqueId().hashCode();
            }
            if (Math.floorMod(Bukkit.getCurrentTick() + n4, n3) != 0) {
                return false;
            }
        }
        return rl.a(this.cOx, Bukkit.getCurrentTick(), this.cT(n2));
    }

    public boolean d(Player player, String string, boolean bl2) {
        int n2;
        if (bl2 || this.cOo == null || this.cOo.Bs() == null || !this.cOo.Bs().zs()) {
            return true;
        }
        int n3 = this.Cu();
        if (n3 < this.cOo.Bs().zw()) {
            return true;
        }
        int n4 = n3 >= 350 ? 10 : (n3 >= 300 ? 9 : (n3 >= 250 ? 8 : (n3 >= 150 ? 6 : (n3 >= 100 ? 5 : 3))));
        int n5 = n2 = string == null ? 0 : string.hashCode();
        if (player != null) {
            n2 ^= player.getUniqueId().hashCode();
        }
        if (Math.floorMod(Bukkit.getCurrentTick() + n2, n4) != 0) {
            return false;
        }
        int n6 = n3 >= 350 ? 8 : (n3 >= 300 ? 9 : (n3 >= 250 ? 10 : (n3 >= 150 ? 12 : (n3 >= 100 ? 14 : 18))));
        return rl.a(this.cOy, Bukkit.getCurrentTick(), n6);
    }

    public boolean b(Player player, Player player2, boolean bl2) {
        int n2 = this.Cu();
        if (!this.cP(n2) || bl2 || player == null || player2 == null) {
            return true;
        }
        int n3 = rl.cM(n2);
        return n3 <= 1 || Math.floorMod(Bukkit.getCurrentTick() + player.getEntityId(), n3) == 0;
    }

    public boolean c(Player player, Player player2, boolean bl2) {
        int n2 = this.Cu();
        if (!this.cP(n2) || player == null || player2 == null) {
            return true;
        }
        if (!this.b(player, player2, bl2)) {
            return false;
        }
        return rl.a(this.cQ(Bukkit.getCurrentTick()), n2, bl2);
    }

    public boolean a(Player player, Player player2, EnderCrystal enderCrystal, boolean bl2) {
        int n2 = this.Cu();
        if (!this.cP(n2) || player == null || player2 == null || enderCrystal == null) {
            return true;
        }
        if (!this.b(player, player2, bl2)) {
            return false;
        }
        int n3 = Bukkit.getCurrentTick();
        rp rp2 = this.cR(n3);
        UUID uUID = enderCrystal.getUniqueId();
        if (!rp2.cPn.add(uUID)) {
            return false;
        }
        ro ro2 = this.cQ(n3);
        if (rl.a(ro2, n2, bl2)) {
            return true;
        }
        rp2.cPn.remove(uUID);
        return false;
    }

    static int cM(int n2) {
        if (n2 < 150) {
            return 1;
        }
        int n3 = rl.cN(n2);
        return Math.max(1, (n2 + n3 - 1) / n3);
    }

    static int cN(int n2) {
        if (n2 >= 350) {
            return 14;
        }
        if (n2 >= 300) {
            return 16;
        }
        if (n2 >= 250) {
            return 18;
        }
        if (n2 >= 200) {
            return 20;
        }
        if (n2 >= 150) {
            return 24;
        }
        return Integer.MAX_VALUE;
    }

    static int cO(int n2) {
        if (n2 >= 350) {
            return 8;
        }
        if (n2 >= 300) {
            return 9;
        }
        if (n2 >= 250) {
            return 10;
        }
        if (n2 >= 200) {
            return 12;
        }
        if (n2 >= 150) {
            return 14;
        }
        return Integer.MAX_VALUE;
    }

    private boolean cP(int n2) {
        return n2 >= 150 && this.cOo != null && this.cOo.Bs() != null && this.cOo.Bs().zs();
    }

    private ro cQ(int n2) {
        ro ro2;
        ro ro3;
        do {
            if ((ro3 = this.cOz.get()) == null || ro3.cPj != n2) continue;
            return ro3;
        } while (!this.cOz.compareAndSet(ro3, ro2 = new ro(n2)));
        return ro2;
    }

    private rp cR(int n2) {
        rp rp2;
        rp rp3;
        do {
            rp3 = this.cOA.get();
            if (rp3.cPm != n2) continue;
            return rp3;
        } while (!this.cOA.compareAndSet(rp3, rp2 = new rp(n2)));
        return rp2;
    }

    private static boolean a(ro ro2, int n2, boolean bl2) {
        int n3;
        int n4;
        AtomicInteger atomicInteger = bl2 ? ro2.cPl : ro2.cPk;
        int n5 = n4 = bl2 ? rl.cO(n2) : rl.cN(n2);
        do {
            if ((n3 = atomicInteger.get()) < n4) continue;
            return false;
        } while (!atomicInteger.compareAndSet(n3, n3 + 1));
        return true;
    }

    public boolean c(Player player, boolean bl2) {
        if (player == null || this.cOo == null || this.cOo.Bs() == null || !this.cOo.Bs().zs()) {
            return true;
        }
        int n2 = rl.a(this.Cu(), bl2);
        return n2 <= 1 || Math.floorMod(Bukkit.getCurrentTick() + player.getEntityId(), n2) == 0;
    }

    static int a(int n2, boolean bl2) {
        if (n2 >= 300) {
            return bl2 ? 2 : 3;
        }
        if (n2 >= 200) {
            return bl2 ? 2 : 3;
        }
        if (n2 >= 150) {
            return bl2 ? 2 : 3;
        }
        if (n2 >= 100) {
            return bl2 ? 1 : 2;
        }
        return 1;
    }

    private int cS(int n2) {
        if (n2 >= 350) {
            return 72;
        }
        if (n2 >= 300) {
            return 60;
        }
        if (n2 >= 250) {
            return 48;
        }
        if (n2 >= 150) {
            return 36;
        }
        if (n2 >= 100) {
            return 28;
        }
        if (this.cOo != null && this.cOo.Bs() != null && n2 >= this.cOo.Bs().zw()) {
            return 14;
        }
        return 8;
    }

    private int cT(int n2) {
        if (n2 >= 350) {
            return 1;
        }
        if (n2 >= 300) {
            return 1;
        }
        if (n2 >= 250) {
            return 2;
        }
        if (n2 >= 150) {
            return 2;
        }
        if (n2 >= 100) {
            return 3;
        }
        if (this.cOo != null && this.cOo.Bs() != null && n2 >= this.cOo.Bs().zw()) {
            return 5;
        }
        return 8;
    }

    public long Q(boolean bl2) {
        int n2 = this.O(bl2);
        int n3 = this.cOo != null && this.cOo.Bs() != null ? Math.max(1, this.cOo.Bs().xV()) : 1;
        return Math.max(55L, (long)Math.max(n2, n3) * 50L + 90L);
    }

    public long R(boolean bl2) {
        int n2 = this.P(bl2);
        int n3 = this.cOo != null && this.cOo.Bs() != null ? Math.max(1, this.cOo.Bs().xV()) : 1;
        return Math.max(this.Q(bl2), (long)Math.max(n2, n3) * 50L + 120L);
    }

    public long b(Player player, Player player2, sR sR2, boolean bl2) {
        if (this.cOo == null || this.cOo.Bs() == null || !this.cOo.Bs().zs()) {
            return bl2 ? 90L : 160L;
        }
        if (bl2 || this.Cu() < this.cOo.Bs().zv()) {
            return this.cOo.Bs().zC();
        }
        int n2 = this.Cu();
        long l2 = this.cOo.Bs().zD();
        if (n2 >= 150) {
            return Math.max(l2, 3200L);
        }
        if (n2 >= 100) {
            return Math.max(l2, 2400L);
        }
        if (n2 >= this.cOo.Bs().zw()) {
            return Math.max(l2, 1600L);
        }
        return Math.max(l2, 800L);
    }

    public int S(boolean bl2) {
        if (this.cOo == null || this.cOo.Bs() == null || !this.cOo.Bs().zs()) {
            return 1;
        }
        int n2 = Math.max(1, this.cOo.Bs().xV());
        int n3 = this.cOo.Bs().zB();
        int n4 = this.O(bl2);
        int n5 = n2 + 1;
        if (bl2) {
            int n6 = this.Cu();
            int n7 = n6 >= 150 ? 4 : (n6 >= this.cOo.Bs().zv() ? 3 : 2);
            return Math.max(n7, n5);
        }
        return Math.max(n3, Math.max(n4, n5));
    }

    public boolean IG() {
        return this.cOo != null && this.cOo.Bs() != null && this.cOo.Bs().zs() && this.Cu() >= this.cOo.Bs().zv();
    }

    public Block c(World world, int n2, int n3, int n4) {
        return world.getBlockAt(n2, n3, n4);
    }

    public Block ak(Location location) {
        return this.c(location.getWorld(), location.getBlockX(), location.getBlockY(), location.getBlockZ());
    }

    public Block a(Location location, int n2, int n3, int n4) {
        return this.c(location.getWorld(), location.getBlockX() + n2, location.getBlockY() + n3, location.getBlockZ() + n4);
    }

    public Block a(Block block, BlockFace blockFace) {
        return this.c(block.getWorld(), block.getX() + blockFace.getModX(), block.getY() + blockFace.getModY(), block.getZ() + blockFace.getModZ());
    }

    public Block a(Block block, int n2, int n3, int n4) {
        return this.c(block.getWorld(), block.getX() + n2, block.getY() + n3, block.getZ() + n4);
    }

    public boolean aa(Player player, Player player2) {
        return this.a(player, player2, 13.0);
    }

    public boolean ab(Player player, Player player2) {
        return this.a(player, player2, 26.0);
    }

    private boolean a(Player player, Player player2, double d2) {
        double d3;
        if (player == null || player2 == null || player2.isOnGround()) {
            return false;
        }
        if (!player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        rm rm2 = this.u0(player);
        rm rm3 = this.u0(player2);
        double d4 = rm3.y() - rm2.y();
        if (d4 <= 0.5 || d4 > d2) {
            return false;
        }
        double d5 = rm2.x() - rm3.x();
        return d5 * d5 + (d3 = rm2.z() - rm3.z()) * d3 <= 144.0;
    }

    public int c(Location location, int n2, int n3) {
        if (location == null || location.getWorld() == null) {
            return 0;
        }
        int n4 = Bukkit.getCurrentTick();
        rw rw2 = this.IJ();
        long l2 = this.cOv.get();
        int n5 = location.getBlockX();
        int n6 = location.getBlockZ();
        rs rs2 = new rs(n4, l2, location.getWorld().getUID(), n5, n6, n2, n3);
        Integer n7 = rw2.cQa.get(rs2);
        if (n7 != null) {
            return n7;
        }
        int n8 = 0;
        World world = location.getWorld();
        for (int i2 = -n2; i2 <= n2; ++i2) {
            for (int i3 = -n2; i3 <= n2; ++i3) {
                if (world.getType(n5 + i2, n3, n6 + i3) == Material.OBSIDIAN) {
                    ++n8;
                }
                if (world.getType(n5 + i2, n3 - 1, n6 + i3) != Material.OBSIDIAN) continue;
                ++n8;
            }
        }
        if (rw2.cQa.size() < 8192) {
            rw2.cQa.put(rs2, n8);
        }
        return n8;
    }

    public boolean b(Location location, Location location2, double d2) {
        double d3;
        if (location == null || location2 == null) {
            return false;
        }
        double d4 = location.getX() - location2.getX();
        return d4 * d4 + (d3 = location.getZ() - location2.getZ()) * d3 <= d2 * d2;
    }

    public int b(Block block, int n2, int n3) {
        int n4 = Bukkit.getCurrentTick();
        rw rw2 = this.IJ();
        long l2 = this.cOv.get();
        rt rt2 = new rt(n4, l2, block.getWorld().getUID(), block.getX(), block.getY(), block.getZ(), n2, n3);
        Integer n5 = rw2.cQb.get(rt2);
        if (n5 != null) {
            return n5;
        }
        int n6 = 0;
        World world = block.getWorld();
        int n7 = block.getX();
        int n8 = block.getY();
        int n9 = block.getZ();
        for (int i2 = -n2; i2 <= n2; ++i2) {
            for (int i3 = -n3; i3 <= n3; ++i3) {
                for (int i4 = -n2; i4 <= n2; ++i4) {
                    if (world.getType(n7 + i2, n8 + i3, n9 + i4) != Material.OBSIDIAN) continue;
                    ++n6;
                }
            }
        }
        if (rw2.cQb.size() < 8192) {
            rw2.cQb.put(rt2, n6);
        }
        return n6;
    }

    public void IH() {
        this.cOv.incrementAndGet();
    }

    public long II() {
        return this.cOv.get();
    }

    public int a(Location location, double d2, Player player, Player player2, sR sR2, qQ qQ2, long l2) {
        return this.cOQ.a(location, d2, player, player2, sR2, qQ2, l2);
    }

    public Vector ac(Player player, Player player2) {
        return this.cOT.ac(player, player2);
    }

    public Vector f(Player player, Player player2, sR sR2) {
        return this.cOS.f(player, player2, sR2);
    }

    public boolean a(ud ud2, Player player, Player player2, sR sR2, Location location, double d2) {
        return this.cOS.a(ud2, player, player2, sR2, location, d2);
    }

    public boolean a(ud ud2, Player player, Player player2, Vector vector, sR sR2, long l2) {
        return this.cOS.a(ud2, player, player2, vector, sR2, l2);
    }

    public boolean a(ud ud2, Player player, Player player2, Location location, sR sR2, long l2) {
        return this.cOS.a(ud2, player, player2, location, sR2, l2);
    }

    public boolean ad(Player player, Player player2) {
        return this.cOS.ad(player, player2);
    }

    public Block a(Player player, Player player2, Vector vector, World world) {
        return this.cOS.a(player, player2, vector, world);
    }

    public Vector a(Player player, Block block, Vector vector) {
        return this.cOS.a(player, block, vector);
    }

    public Location ae(Block block) {
        return this.cOS.ae(block);
    }

    public Location b(Player player, Block block, Vector vector) {
        return this.cOS.b(player, block, vector);
    }

    public Vector a(Player player, Vector vector) {
        return this.cOS.a(player, vector);
    }

    public boolean a(Block block, sR sR2, long l2) {
        return this.cOS.a(block, sR2, l2);
    }

    public boolean c(Player player, Block block, Vector vector) {
        return this.cOS.c(player, block, vector);
    }

    public void j(Player player, sR sR2) {
        this.cOS.j(player, sR2);
    }

    public boolean e(Player player, sR sR2, long l2) {
        return this.cOS.e(player, sR2, l2);
    }

    public void s(sR sR2, long l2) {
        this.cOS.s(sR2, l2);
    }

    public void f(Player player, sR sR2, long l2) {
        this.cOS.f(player, sR2, l2);
    }

    public boolean a(ud ud2, Player player, Block block, Vector vector, sR sR2, long l2) {
        return this.cOS.a(ud2, player, block, vector, sR2, l2);
    }

    public boolean a(Player player, Vector vector, World world) {
        return this.cOS.a(player, vector, world);
    }

    public boolean b(Player player, Vector vector, World world) {
        return this.cOS.b(player, vector, world);
    }

    public Block c(Player player, Vector vector, World world) {
        return this.cOS.c(player, vector, world);
    }

    public Block a(Player player, Vector vector, World world, double d2) {
        return this.cOS.a(player, vector, world, d2);
    }

    public boolean l(Player player, Block block) {
        return this.cOS.l(player, block);
    }

    public boolean b(Player player, Vector vector) {
        return this.cOS.b(player, vector);
    }

    public boolean c(Player player, Vector vector) {
        return this.cOS.c(player, vector);
    }

    public boolean B(Player player) {
        return this.cOS.B(player);
    }

    public boolean a(Player player, Player player2, sR sR2, double d2) {
        return this.cOS.a(player, player2, sR2, d2);
    }

    public boolean q(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOS.q(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean r(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOS.r(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean d(Player player, Vector vector, World world) {
        return this.cOT.d(player, vector, world);
    }

    public void s(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        this.cOT.s(ud2, player, player2, qQ2, sR2, l2);
    }

    public void a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2, boolean bl2) {
        this.cOT.a(ud2, player, player2, qQ2, sR2, l2, bl2);
    }

    public boolean t(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cOT.t(ud2, player, player2, qQ2, sR2, l2);
    }

    public void u(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        this.cOT.u(ud2, player, player2, qQ2, sR2, l2);
    }

    public boolean C(Player player) {
        return this.cOU.C(player);
    }

    public boolean d(Player player, boolean bl2) {
        return this.cOU.d(player, bl2);
    }

    public void k(Player player, sR sR2) {
        this.cOU.k(player, sR2);
    }

    public void a(Player player, sR sR2, Vector vector, long l2, boolean bl2) {
        this.cOU.a(player, sR2, vector, l2, bl2);
    }

    public boolean a(Player player, Material ... materialArray) {
        return this.cOI.a(player, materialArray);
    }

    public boolean D(Player player) {
        return this.cOI.D(player);
    }

    public boolean k(Player player, Material material) {
        return this.cOI.k(player, material);
    }

    public int l(Player player, Material material) {
        return this.cOI.l(player, material);
    }

    public void E(Player player) {
        this.cOI.E(player);
    }

    public void m(Player player, Material material) {
        this.cOI.m(player, material);
    }

    public boolean F(Player player) {
        return this.cOI.F(player);
    }

    public int G(Player player) {
        return this.cOI.G(player);
    }

    public boolean g(Player player, sR sR2, long l2) {
        return this.cOW.g(player, sR2, l2);
    }

    public boolean h(Player player, sR sR2, long l2) {
        return this.cOW.h(player, sR2, l2);
    }

    public void l(Player player, sR sR2) {
        this.cOW.l(player, sR2);
    }

    public void m(Player player, sR sR2) {
        this.cOW.m(player, sR2);
    }

    public boolean b(Player player, Player player2, sR sR2, long l2, double d2) {
        return this.cOW.b(player, player2, sR2, l2, d2);
    }

    public void i(Player player, sR sR2, long l2) {
        this.cOL.i(player, sR2, l2);
    }

    public void a(sR sR2, Player player, long l2) {
        this.cOJ.a(sR2, player, l2);
    }

    public boolean b(sR sR2, Player player, long l2) {
        return this.cOJ.b(sR2, player, l2);
    }

    public void r(sR sR2) {
        this.cOJ.r(sR2);
    }

    public long a(qQ qQ2, sR sR2) {
        return this.cOQ.e(qQ2, sR2);
    }

    public long b(qQ qQ2, sR sR2) {
        return this.cOQ.f(qQ2, sR2);
    }

    public void c(qQ qQ2, sR sR2) {
        this.cOQ.c(qQ2, sR2);
    }

    public void d(qQ qQ2, sR sR2) {
        this.cOQ.d(qQ2, sR2);
    }

    public boolean a(qQ qQ2, sR sR2, long l2, String string, boolean bl2) {
        return this.cOQ.a(qQ2, sR2, l2, string, bl2);
    }

    public void s(sR sR2) {
        this.cOQ.s(sR2);
    }

    public void a(sR sR2, qQ qQ2, Player player, long l2) {
        sR2.daJ = true;
        sR2.dcf = 0;
        sR2.dcg = 0L;
        this.p(sR2);
        boolean bl2 = player != null && this.y1(player);
        long l3 = qQ2 == null ? 0L : Math.max(0L, this.a(qQ2, bl2));
        long l4 = qQ2 == null ? 0L : Math.max(0L, this.b(qQ2, bl2));
        long l5 = Math.max(l3, l4);
        long l6 = Math.max(200L, l5 + 110L);
        long l7 = Math.max(120L, Math.min(300L, l5 + 60L));
        sR2.daI = Math.max(sR2.daI, l2 + l6);
        sR2.deh = Math.max(sR2.deh, l2 + l7);
        this.a(sR2, player, l2 + Math.max(l6, l7));
    }

    public boolean s(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (sR2 == null) {
            return false;
        }
        if (sR2.daJ || sR2.daB || sR2.dbC || l2 < sR2.deh) {
            return true;
        }
        if (l2 < sR2.daI || this.q(sR2, l2)) {
            return true;
        }
        if (l2 < sR2.dbH && sR2.dbI != null) {
            return true;
        }
        if (this.b(sR2, player2, l2)) {
            return true;
        }
        if (sR2.dbB != null) {
            Entity entity = Bukkit.getEntity((UUID)sR2.dbB);
            if (entity instanceof EnderCrystal) {
                EnderCrystal enderCrystal = (EnderCrystal)entity;
                if (Bukkit.isOwnedByCurrentRegion((Entity)entity) && enderCrystal.isValid() && !enderCrystal.isDead()) {
                    return true;
                }
            }
            this.o(sR2);
        }
        return false;
    }

    public boolean t(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (sR2 == null || sR2.ddJ) {
            return false;
        }
        boolean bl2 = this.aa(player, player2) || this.d(player, player2, sR2);
        boolean bl3 = this.s(player, player2, qQ2, sR2, l2);
        if (!bl3 && !bl2) {
            return false;
        }
        if (bl2) {
            return bl3 || this.g(player, player2, qQ2, sR2, l2) || this.h(player, player2, qQ2, sR2, l2);
        }
        return bl3;
    }

    public void u(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        long l3;
        long l4;
        if (sR2 == null || qQ2 == null) {
            return;
        }
        long l5 = Math.max(0L, this.a(qQ2, this.y1(player2)));
        long l6 = Math.max(0L, this.b(qQ2, this.y1(player2)));
        long l7 = Math.max(140L, Math.max(l5, l6) + 90L);
        long l8 = l4 = sR2.dbD > 0L ? sR2.dbD : Math.max(sR2.cZu, sR2.cZv);
        if (sR2.dbC && (l4 <= 0L || l2 - l4 > Math.max(160L, l6 + 90L))) {
            this.m(sR2);
        }
        if (sR2.daB && !sR2.dbS && ((l3 = Math.max(Math.max(sR2.cZu, sR2.cZv), sR2.ddx)) <= 0L || l2 - l3 > l7)) {
            sR2.daB = false;
        }
        if (sR2.deh > 0L && l2 - sR2.deh > l7) {
            sR2.deh = 0L;
        }
        if (sR2.dbB != null && sR2.dbE > 0L && l2 - sR2.dbE > Math.max(260L, l6 + 180L) && !this.cOQ.z(player, player2, qQ2, sR2, l2)) {
            this.o(sR2);
        }
        if (l2 > sR2.daI + l7) {
            sR2.daI = 0L;
        }
        if (sR2.daK > 0L && l2 > sR2.daK + l7) {
            this.r(sR2);
        }
        if (sR2.cZI > 0L && l2 > sR2.cZI + 120L) {
            this.q(sR2);
        }
    }

    private int an(double d2) {
        return (int)Math.round(d2 * 1000.0);
    }

    private rw IJ() {
        int n2 = Bukkit.getCurrentTick();
        rw rw2 = this.cOq.get();
        if (rw2.tick != n2) {
            rw2.tick = n2;
            rw2.cPX.clear();
            rw2.cPY.clear();
            rw2.cPZ.clear();
            rw2.cQa.clear();
            rw2.cQb.clear();
        }
        return rw2;
    }

    private static boolean a(AtomicLong atomicLong, int n2, int n3) {
        int n4;
        long l2;
        do {
            int n5 = n4 = rl.bt(l2 = atomicLong.get()) == n2 ? rl.bu(l2) : 0;
            if (n4 < n3) continue;
            return false;
        } while (!atomicLong.compareAndSet(l2, rl.ak(n2, n4 + 1)));
        return true;
    }

    private static long ak(int n2, int n3) {
        return (long)n2 << 32 | (long)n3 & 0xFFFFFFFFL;
    }

    private static int bt(long l2) {
        return (int)(l2 >> 32);
    }

    private static int bu(long l2) {
        return (int)l2;
    }
}

