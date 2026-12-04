package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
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
   private final ThreadLocal<rn> cOr = new ThreadLocal<>();
   private final AtomicLong cOs = new AtomicLong(ak(Integer.MIN_VALUE, 0));
   private final List<ru> cOt = new ArrayList<>();
   private final List<rv> cOu = new ArrayList<>();
   private final AtomicLong cOv = new AtomicLong();
   private final AtomicLong cOw = new AtomicLong(ak(Integer.MIN_VALUE, 0));
   private final AtomicLong cOx = new AtomicLong(ak(Integer.MIN_VALUE, 0));
   private final AtomicLong cOy = new AtomicLong(ak(Integer.MIN_VALUE, 0));
   private final AtomicReference<ro> cOz = new AtomicReference<>(new ro(Integer.MIN_VALUE));
   private final AtomicReference<rp> cOA = new AtomicReference<>(new rp(Integer.MIN_VALUE));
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

   public rl(PracticeBotPlugin var1) {
      this.cOo = var1;
      this.cOD = new sF();
      this.cOE = new sK();
      this.cOF = new sN(this);
      this.cOG = new sG(this.cOF, this);
      this.cOH = new sw(this);
      this.cOI = new rV(var1);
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

   public void b(ud var1, Player var2, Player var3, nM var4) {
      this.cOX.b(var1, var2, var3, var4);
   }

   void x(Player var1, Player var2) {
      this.cOr.set(new rn(Bukkit.getCurrentTick(), rm.H(var1), rm.H(var2)));
   }

   void IE() {
      this.cOr.remove();
   }

   public rm u0(Player var1) {
      rn var2 = this.cOr.get();
      if (var2 != null && var2.cPg == Bukkit.getCurrentTick() && var1 != null) {
         UUID var3 = var1.getUniqueId();
         if (var2.cPh != null && var3.equals(var2.cPh.IK())) {
            return var2.cPh;
         }

         if (var2.cPi != null && var3.equals(var2.cPi.IK())) {
            return var2.cPi;
         }
      }

      return rm.H(var1);
   }

   public void a(ud var1, Player var2, Player var3, qQ var4) {
      this.cOV.a(var1, var2, var3, var4);
   }

   public void b(ud var1, Player var2, Player var3, qQ var4) {
      this.cOV.b(var1, var2, var3, var4);
   }

   public void a(ud var1, Player var2, Player var3, sR var4, long var5) {
      this.cOV.a(var1, var2, var3, var4, var5);
   }

   public void b(ud var1, Player var2, Player var3, sR var4, long var5) {
      this.cOV.b(var1, var2, var3, var4, var5);
   }

   public void a(ud var1, Player var2, Player var3, sR var4) {
      this.c(var1, var2, var3, var4, 2L);
   }

   private void c(ud var1, Player var2, Player var3, sR var4, long var5) {
      this.cOo.BD().b(var2, () -> {
         if (var2 != null && var2.isValid() && !var2.isDead() && this.F(var3)) {
            this.v0(var2);
            this.b(var1, var2, var3, var4, System.currentTimeMillis());
         }
      }, var5);
   }

   public void n0(Player var1) {
      this.cOV.n0(var1);
   }

   public void r(Player var1, Player var2) {
      this.cOV.r(var1, var2);
   }

   public float[] n1(Player var1) {
      return this.cOV.n1(var1);
   }

   public boolean u1(Player var1) {
      if (var1 != null && uk.ir()) {
         ud var2 = uk.Oa().at(var1);
         nM var3 = var2 == null ? null : var2.ah(nM.class);
         return var3 != null && var3.ai(System.currentTimeMillis());
      } else {
         return false;
      }
   }

   public void o0(Player var1) {
      if (var1 != null) {
         sR var2 = this.cOB.ar(var1.getUniqueId());
         if (var2 != null) {
            this.cOJ.o(var2);
            this.cOJ.n(var2);
            this.cOJ.r(var2);
            this.cOJ.m(var2);
            this.cOL.j(var2);
            this.cOK.q(var2);
            this.cOK.p(var2);
            if (var2.dao) {
               this.cOW.m(var1, var2);
            }

            var2.dbS = false;
            var2.dbT = false;
            var2.dbN = null;
            var2.daJ = false;
            var2.daB = false;
            this.cOV.f(var2);
         }
      }
   }

   public boolean f(Player var1, sR var2) {
      return this.cOV.b(var1, var2, System.currentTimeMillis());
   }

   public void a(ud var1, Player var2, Location var3, sR var4) {
      this.cOV.a(var1, var2, var3, var4);
   }

   public void a(ud var1, Player var2, Location var3, sR var4, boolean var5) {
      this.cOV.a(var1, var2, var3, var4, var5);
   }

   public void c(ud var1, Player var2, Location var3, sR var4) {
      this.cOV.c(var1, var2, var3, var4);
   }

   public void a(ud var1, Player var2, Block var3, sR var4) {
      this.cOV.a(var1, var2, var3, var4);
   }

   public void a(ud var1, Player var2, EnderCrystal var3, sR var4) {
      this.cOV.a(var1, var2, var3, var4);
   }

   public boolean c(Player var1, sR var2) {
      return this.cOV.c(var1, var2);
   }

   public boolean d(Player var1, sR var2) {
      return this.cOV.d(var1, var2);
   }

   public void a(ud var1, Player var2, Player var3, sR var4, double var5) {
      this.cOV.a(var1, var2, var3, var4, var5);
   }

   public void b(ud var1, Player var2, Player var3, sR var4, double var5) {
      this.cOV.b(var1, var2, var3, var4, var5);
   }

   public void a(ud var1, Player var2, Vector var3, sR var4) {
      this.cOV.a(var1, var2, var3, var4);
   }

   public boolean a(ud var1, Player var2, Vector var3, sR var4, float var5, float var6, float var7) {
      return this.cOV.a(var1, var2, var3, var4, var5, var6, var7);
   }

   public void f(sR var1) {
      this.cOV.f(var1);
   }

   public void a(Player var1, Player var2, sR var3, long var4) {
      this.cOV.a(var1, var2, var3, var4);
   }

   public void o1(Player var1) {
      if (var1 != null) {
         sR var2 = this.cOB.ar(var1.getUniqueId());
         if (var2 != null) {
            this.cOV.a(var1, null, var2, System.currentTimeMillis());
         }
      }
   }

   public void b(ud var1, Player var2, Location var3, sR var4) {
      this.cOV.b(var1, var2, var3, var4);
   }

   public boolean b(Player var1, Player var2, sR var3) {
      return this.cOV.b(var1, var2, var3);
   }

   public void an(ud var1) {
      this.cOV.an(var1);
   }

   public void c(Player var1, Location var2) {
      this.cOV.c(var1, var2);
   }

   public void d(ud var1, Player var2, Location var3, sR var4) {
      this.cOV.d(var1, var2, var3, var4);
   }

   public Location p1(Player var1) {
      return this.cOV.p1(var1);
   }

   public void r(Player var1, nM var2) {
      this.cOI.r(var1, var2);
   }

   public void s(Player var1, nM var2) {
      this.cOI.s(var1, var2);
   }

   public void v0(Player var1) {
      this.cOL.v0(var1);
   }

   public void am(UUID var1) {
      this.cOB.ap(var1);
      this.cOC.ap(var1);
   }

   public boolean f(qQ var1) {
      return this.cOD.f(var1);
   }

   public boolean g(qQ var1) {
      return this.cOD.g(var1);
   }

   public boolean h(qQ var1) {
      return this.cOD.h(var1);
   }

   public boolean i(qQ var1) {
      return this.cOD.i(var1);
   }

   public boolean j(qQ var1) {
      return this.cOD.j(var1);
   }

   public boolean k(qQ var1) {
      return this.cOD.k(var1);
   }

   public long l(qQ var1) {
      return this.cOD.l(var1);
   }

   public double m(qQ var1) {
      return this.cOW.m(var1);
   }

   public boolean a(Player var1, Location var2, qQ var3) {
      return this.cOF.a(var1, var2, var3);
   }

   public boolean a(Player var1, Block var2, qQ var3) {
      return this.cOF.a(var1, var2, var3);
   }

   public boolean n(Location var1, Location var2) {
      return this.cOF.n(var1, var2);
   }

   public boolean aa(Block var1) {
      return this.cOF.aa(var1);
   }

   public double h(Location var1, Location var2) {
      return this.cOF.h(var1, var2);
   }

   public List<EnderCrystal> c(Location var1, double var2) {
      if (var1 != null && var1.getWorld() != null && !(var2 <= 0.0)) {
         double var4 = Math.max(0.1, var2);
         rw var6 = this.IJ();
         int var7 = (int)Math.floor(var1.getX() / 4.0);
         int var8 = (int)Math.floor(var1.getY() / 4.0);
         int var9 = (int)Math.floor(var1.getZ() / 4.0);
         int var10 = (int)Math.ceil(var4 * 4.0);
         rr var11 = new rr(var1.getWorld().getUID(), var7, var8, var9, var10);
         Object var12 = var6.cPY.get(var11);
         if (var12 == null) {
            double var13 = (var7 + 0.5) * 4.0;
            double var15 = (var8 + 0.5) * 4.0;
            double var17 = (var9 + 0.5) * 4.0;
            Location var19 = new Location(var1.getWorld(), var13, var15, var17);
            double var20 = var10 / 4.0 + 2.0;
            int var22 = (int)Math.floor(var13 - var20) >> 4;
            int var23 = (int)Math.floor(var17 - var20) >> 4;
            int var24 = (int)Math.floor(var13 + var20) >> 4;
            int var25 = (int)Math.floor(var17 + var20) >> 4;
            if (!Bukkit.isOwnedByCurrentRegion(var1.getWorld(), var22, var23, var24, var25)) {
               return this.d(var1, var4);
            }

            var12 = new ArrayList();

            for (Entity var27 : var1.getWorld().getNearbyEntities(var19, var20, var20, var20)) {
               if (var27 instanceof EnderCrystal var28 && Bukkit.isOwnedByCurrentRegion(var27) && var28.isValid() && !var28.isDead()) {
                  var12.add(var28);
               }
            }

            if (var6.cPY.size() < 2048) {
               var6.cPY.put(var11, (List<EnderCrystal>)var12);
            }
         }

         ArrayList var29 = new ArrayList();

         for (EnderCrystal var30 : var12) {
            if (Bukkit.isOwnedByCurrentRegion(var30) && var30.isValid() && !var30.isDead()) {
               Location var16 = var30.getLocation();
               if (!(Math.abs(var16.getX() - var1.getX()) > var4)
                  && !(Math.abs(var16.getY() - var1.getY()) > var4)
                  && !(Math.abs(var16.getZ() - var1.getZ()) > var4)) {
                  var29.add(var30);
               }
            }
         }

         return var29;
      } else {
         return List.of();
      }
   }

   private List<EnderCrystal> d(Location var1, double var2) {
      double var4 = var1.getX();
      double var6 = var1.getZ();
      int var8 = (int)Math.floor(var4 - var2) >> 4;
      int var9 = (int)Math.floor(var6 - var2) >> 4;
      int var10 = (int)Math.floor(var4 + var2) >> 4;
      int var11 = (int)Math.floor(var6 + var2) >> 4;
      if (!Bukkit.isOwnedByCurrentRegion(var1.getWorld(), var8, var9, var10, var11)) {
         return List.of();
      } else {
         ArrayList var12 = new ArrayList();

         for (Entity var14 : var1.getWorld().getNearbyEntities(var1, var2, var2, var2)) {
            if (var14 instanceof EnderCrystal var15 && Bukkit.isOwnedByCurrentRegion(var15) && var15.isValid() && !var15.isDead()) {
               var12.add(var15);
            }
         }

         return var12;
      }
   }

   public List<EnderCrystal> a(Player var1, double var2) {
      return var1 == null ? List.of() : this.c(var1.getLocation(), var2);
   }

   public boolean o(Location var1, Location var2) {
      return this.cOF.o(var1, var2);
   }

   public double c(Location var1, Player var2) {
      if (var1 != null && var2 != null && var2.getWorld() != null && var1.getWorld() != null) {
         rw var3 = this.IJ();
         Location var4 = var2.getLocation();
         rq var5 = new rq(
            var1.getWorld().getUID(),
            this.an(var1.getX()),
            this.an(var1.getY()),
            this.an(var1.getZ()),
            var2.getUniqueId(),
            var4.getBlockX(),
            var4.getBlockY(),
            var4.getBlockZ()
         );
         Double var6 = var3.cPX.get(var5);
         if (var6 != null) {
            return var6;
         } else {
            double var7 = this.cOG.c(var1, var2);
            if (var3.cPX.size() < 4096) {
               var3.cPX.put(var5, var7);
            }

            return var7;
         }
      } else {
         return this.cOG.c(var1, var2);
      }
   }

   public double b(Location var1, Player var2) {
      return this.c(var1, var2) * 0.9;
   }

   public synchronized void ai(Location var1) {
      if (var1 != null && var1.getWorld() != null) {
         long var2 = System.currentTimeMillis();
         this.br(var2);
         this.cOt.add(new ru(var1.getWorld().getUID(), var1.clone(), var2 + 750L));
      }
   }

   public synchronized Location p0(Player var1) {
      if (var1 != null && var1.getWorld() != null) {
         long var2 = System.currentTimeMillis();
         this.br(var2);
         Location var4 = var1.getLocation();
         double var5 = 121.0;
         double var7 = Double.MAX_VALUE;
         Location var9 = null;

         for (ru var11 : this.cOt) {
            if (var11.Da().equals(var1.getWorld().getUID())) {
               double var12 = var11.DY().distanceSquared(var4);
               if (var12 <= var5 && var12 < var7) {
                  var7 = var12;
                  var9 = var11.DY();
               }
            }
         }

         return var9 == null ? null : var9.clone();
      } else {
         return null;
      }
   }

   private void br(long var1) {
      this.cOt.removeIf(var2 -> var2.Jb() <= var1);
   }

   public synchronized void b(EnderCrystal var1) {
      if (var1 != null && var1.getWorld() != null) {
         Location var2 = var1.getLocation();
         long var3 = System.currentTimeMillis();
         this.bs(var3);
         this.cOu.add(new rv(var1.getUniqueId(), var2.getWorld().getUID(), var2.clone(), var3 + 350L));
      }
   }

   public synchronized Location c(Player var1, UUID var2) {
      if (var1 != null && var1.getWorld() != null) {
         long var3 = System.currentTimeMillis();
         this.bs(var3);
         Location var5 = var1.getLocation();
         double var6 = 144.0;
         double var8 = Double.MAX_VALUE;
         Location var10 = null;

         for (rv var12 : this.cOu) {
            if (var12.Da().equals(var1.getWorld().getUID()) && (var2 == null || var2.equals(var12.Jc()))) {
               double var13 = var12.DY().distanceSquared(var5);
               if (var13 <= var6 && var13 < var8) {
                  var8 = var13;
                  var10 = var12.DY();
               }
            }
         }

         return var10 == null ? null : var10.clone();
      } else {
         return null;
      }
   }

   public synchronized boolean a(Location var1, UUID var2) {
      if (var1 != null && var1.getWorld() != null) {
         long var3 = System.currentTimeMillis();
         this.br(var3);
         this.bs(var3);
         UUID var5 = var1.getWorld().getUID();

         for (rv var7 : this.cOu) {
            if (var7.Da().equals(var5) && (var2 == null || var2.equals(var7.Jc())) && var7.DY().distanceSquared(var1) <= 4.0) {
               return true;
            }
         }

         for (ru var9 : this.cOt) {
            if (var9.Da().equals(var5) && var9.DY().distanceSquared(var1) <= 4.0) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   public void HY() {
      this.IH();
      this.cOR.Ic();
   }

   private void bs(long var1) {
      this.cOu.removeIf(var2 -> var2.Jb() <= var1);
   }

   public boolean j(double var1, double var3, double var5) {
      return this.cOG.j(var1, var3, var5);
   }

   public sH a(Player var1, double var2, double var4) {
      return this.cOG.a(var1, var2, var4);
   }

   public boolean ab(Block var1) {
      return this.cOE.ab(var1);
   }

   public boolean ac(Block var1) {
      return this.cOE.ac(var1);
   }

   public boolean a(sR var1, qQ var2, long var3) {
      return this.cOL.a(var1, var2, var3);
   }

   public void a(sR var1, long var2, long var4) {
      this.cOL.a(var1, var2, var4);
   }

   public void j(sR var1, long var2) {
      this.cOL.j(var1, var2);
   }

   public void j(sR var1) {
      this.cOL.j(var1);
   }

   public void b(sR var1, qQ var2, long var3) {
      this.cOL.b(var1, var2, var3);
   }

   public void a(sR var1, qQ var2, long var3, EnderPearl var5) {
      this.cOL.a(var1, var2, var3, var5);
   }

   public void k(sR var1) {
      this.cOL.k(var1);
   }

   public void al(UUID var1) {
      if (var1 != null) {
         sR var2 = this.cOB.ar(var1);
         if (var2 != null) {
            this.cOL.k(var2);
         }
      }
   }

   public void k(sR var1, long var2) {
      this.cOL.k(var1, var2);
   }

   public void c(Player var1, sR var2, long var3) {
      this.cOL.c(var1, var2, var3);
   }

   public boolean l(sR var1, long var2) {
      return this.cOL.l(var1, var2);
   }

   public boolean c(sR var1, qQ var2, long var3) {
      return this.cOL.c(var1, var2, var3);
   }

   public boolean a(sR var1, qQ var2, long var3, boolean var5) {
      return this.cOL.a(var1, var2, var3, var5);
   }

   public boolean m(sR var1, long var2) {
      return this.cOL.m(var1, var2);
   }

   public boolean n(sR var1, long var2) {
      return this.cOL.n(var1, var2);
   }

   public EnderCrystal a(Player var1, qQ var2) {
      return this.cOL.a(var1, var2);
   }

   public int a(Player var1, qQ var2, long var3, int var5) {
      return this.cOL.a(var1, var2, var3, var5);
   }

   public boolean a(ud var1, Player var2, Player var3, qQ var4, sR var5, Location var6, Vector var7) {
      return !qi.h0(var2) && this.cOL.a(var1, var2, var3, var4, var5, var6, var7);
   }

   public boolean c(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return !qi.h0(var2) && this.cOM.c(var1, var2, var3, var4, var5, var6);
   }

   public boolean d(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cOM.d(var1, var2, var3, var4, var5);
   }

   public boolean a(qQ var1, sR var2, Player var3, long var4, long var6) {
      return this.cOM.a(var1, var2, var3, var4, var6);
   }

   public boolean a(Player var1, Player var2, qQ var3, sR var4, long var5, long var7) {
      return this.cOM.a(var1, var2, var3, var4, var5, var7);
   }

   public boolean d(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return !qi.h0(var2) && this.cOM.d(var1, var2, var3, var4, var5, var6);
   }

   public boolean e(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return !qi.h0(var2) && this.cOM.e(var1, var2, var3, var4, var5, var6);
   }

   public double n(qQ var1) {
      return this.cOM.n(var1);
   }

   public int o(qQ var1) {
      return this.cOM.o(var1);
   }

   public boolean g(Player var1, sR var2) {
      return this.y0(var1) != null;
   }

   public boolean e(double var1, double var3) {
      return this.cOJ.e(var1, var3);
   }

   public boolean f(Player var1, Player var2, Block var3) {
      return this.cOJ.f(var1, var2, var3);
   }

   public boolean a(Player var1, Player var2, Block var3, sR var4, long var5) {
      return this.cOJ.a(var1, var2, var3, var4, var5);
   }

   public double g(Player var1, Player var2, Block var3) {
      return this.cOJ.g(var1, var2, var3);
   }

   public boolean h(Player var1, sR var2) {
      return this.cOJ.h(var1, var2);
   }

   public boolean d(sR var1, qQ var2, long var3) {
      return this.cOJ.d(var1, var2, var3);
   }

   public void o(sR var1, long var2) {
      this.cOJ.o(var1, var2);
   }

   public boolean l(sR var1) {
      return this.cOJ.l(var1);
   }

   public void p(sR var1, long var2) {
      this.cOJ.p(var1, var2);
   }

   public void m(sR var1) {
      this.cOJ.m(var1);
   }

   public boolean c(sR var1, Block var2, long var3) {
      return this.cOJ.c(var1, var2, var3);
   }

   public boolean d(sR var1, Block var2, long var3) {
      return this.cOJ.d(var1, var2, var3);
   }

   public boolean a(sR var1, EnderCrystal var2, long var3) {
      return this.cOJ.a(var1, var2, var3);
   }

   public void n(sR var1) {
      this.cOJ.n(var1);
   }

   public boolean q(sR var1, long var2) {
      return this.cOJ.q(var1, var2);
   }

   public void d(Player var1, sR var2, long var3) {
      this.cOJ.d(var1, var2, var3);
   }

   public void o(sR var1) {
      this.cOJ.o(var1);
   }

   public int y(Player var1, Player var2) {
      return this.cOH.y(var1, var2);
   }

   public Integer o(Player var1, int var2) {
      return this.cOH.o(var1, var2);
   }

   public Location p(Player var1, int var2) {
      return this.cOH.p(var1, var2);
   }

   public Location q(Player var1, int var2) {
      return this.cOH.q(var1, var2);
   }

   public se d(Location var1, Player var2) {
      return this.cOH.d(var1, var2);
   }

   public Location a(World var1, Location var2, double var3) {
      return this.cOH.a(var1, var2, var3);
   }

   public Vector p(Location var1, Location var2) {
      return this.cOH.p(var1, var2);
   }

   public Vector d(Vector var1, double var2) {
      return this.cOH.d(var1, var2);
   }

   public Vector q(Location var1, Location var2) {
      return this.cOH.q(var1, var2);
   }

   public boolean b(Location var1, Vector var2, Location var3) {
      return this.cOH.b(var1, var2, var3);
   }

   public boolean a(Location var1, Vector var2, Player var3) {
      return this.cOH.a(var1, var2, var3);
   }

   public Location r(Player var1, int var2) {
      return this.cOH.r(var1, var2);
   }

   public boolean p(Vector var1) {
      return this.cOH.p(var1);
   }

   public void p(sR var1) {
      this.cOK.p(var1);
   }

   public boolean r(sR var1, long var2) {
      return this.cOK.r(var1, var2);
   }

   public long a(Player var1, sR var2, qQ var3, long var4) {
      return this.cOK.a(var1, var2, var3, var4);
   }

   public boolean b(sR var1, long var2, long var4) {
      return this.cOK.b(var1, var2, var4);
   }

   public void q(sR var1) {
      this.cOK.q(var1);
   }

   public boolean b(Player var1, sR var2, qQ var3, long var4) {
      return this.cOK.b(var1, var2, var3, var4);
   }

   public long c(Player var1, sR var2, qQ var3, long var4) {
      return this.cOK.c(var1, var2, var3, var4);
   }

   public boolean d(Player var1, sR var2, qQ var3, long var4) {
      return this.cOK.d(var1, var2, var3, var4);
   }

   public boolean f(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return !qi.h0(var2) && this.cOK.f(var1, var2, var3, var4, var5, var6);
   }

   public boolean a(ud var1, Player var2, Player var3, qQ var4, sR var5, nM var6, long var7) {
      return this.cOK.a(var1, var2, var3, var4, var5, var6, var7);
   }

   public boolean b(ud var1, Player var2, Player var3, sR var4, long var5, qQ var7) {
      return this.cOK.b(var1, var2, var3, var4, var5, var7);
   }

   public boolean g(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return !qi.h0(var2) && this.cOK.g(var1, var2, var3, var4, var5, var6);
   }

   public void h(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      if (!qi.h0(var2)) {
         this.cOK.h(var1, var2, var3, var4, var5, var6);
      }
   }

   public void i(Player var1, sR var2) {
      this.cOK.i(var1, var2);
   }

   public double v1(Player var1) {
      return this.cOK.v1(var1);
   }

   public boolean c(ud var1, Player var2, Player var3, sR var4, long var5, qQ var7) {
      return this.cOK.c(var1, var2, var3, var4, var5, var7);
   }

   public boolean i(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cOK.i(var1, var2, var3, var4, var5, var6);
   }

   public void a(sR var1, Player var2, Player var3, long var4) {
      this.cOK.a(var1, var2, var3, var4);
   }

   public boolean b(Block var1, Player var2) {
      return this.cONN.b(var1, var2);
   }

   public boolean w0(Player var1) {
      return this.cONN.w0(var1);
   }

   public Block w1(Player var1) {
      return this.cONN.w1(var1);
   }

   public Block x0(Player var1) {
      return this.cONN.x0(var1);
   }

   public boolean c(Block var1, Player var2) {
      return this.cONN.c(var1, var2);
   }

   public Block z(Player var1, Player var2) {
      return this.cONN.z(var1, var2);
   }

   public Block c(Player var1, Player var2, qQ var3) {
      return this.cONN.c(var1, var2, var3);
   }

   public Block d(Player var1, Player var2, qQ var3) {
      return this.cONN.e(var1, var2, var3, null, 0L);
   }

   public Block e(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cONN.e(var1, var2, var3, var4, var5);
   }

   public boolean a(ud var1, Player var2, Player var3, Block var4, qQ var5, sR var6, long var7) {
      return !qi.h0(var2) && this.cOP.a(var1, var2, var3, var4, var5, var6, var7);
   }

   public double am(double var1) {
      return this.cOP.am(var1);
   }

   public boolean j(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return !qi.h0(var2) && this.cOP.j(var1, var2, var3, var4, var5, var6);
   }

   public boolean ad(Block var1) {
      return this.cOP.ad(var1);
   }

   public boolean a(Block var1, Player var2, sR var3, long var4) {
      return this.cOP.a(var1, var2, var3, var4);
   }

   public boolean a(Player var1, sR var2, Block var3, long var4) {
      return this.cOP.a(var1, var2, var3, var4);
   }

   public boolean k(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return !qi.h0(var2) && this.cOP.k(var1, var2, var3, var4, var5, var6);
   }

   public boolean a(Entity var1, sR var2, qQ var3, long var4) {
      return this.cOQ.a(var1, var2, var3, var4);
   }

   public boolean a(Player var1, Player var2, qQ var3, EnderCrystal var4, sR var5, long var6) {
      return this.cOQ.a(var1, var2, var3, var4, var5, var6);
   }

   public boolean a(ud var1, Player var2, EnderCrystal var3, Player var4, qQ var5, sR var6, long var7) {
      return !qi.h0(var2) && this.cOQ.a(var1, var2, var3, var4, var5, var6, var7);
   }

   public void x1(Player var1) {
      this.cOL.x1(var1);
   }

   public boolean b(Player var1, sR var2, Block var3, long var4) {
      return this.cOJ.b(var1, var2, var3, var4);
   }

   public boolean a(Player var1, Player var2, qQ var3, sR var4, long var5, Location var7) {
      return this.cOO.a(var1, var2, var3, var4, var5, var7);
   }

   public boolean a(ud var1, Player var2, Block var3, Player var4, qQ var5, sR var6, long var7) {
      return !qi.h0(var2) && this.cOP.a(var1, var2, var4, var3, var5, var6, var7);
   }

   public EnderCrystal y0(Player var1) {
      return this.cOQ.y0(var1);
   }

   public boolean a(ud var1, Player var2, Player var3, EnderCrystal var4, qQ var5, sR var6, long var7) {
      return !qi.h0(var2) && this.cOQ.a(var1, var2, var3, var4, var5, var6, var7);
   }

   public rF h(Player var1, Player var2, Block var3) {
      if (var1 != null && var2 != null && var3 != null && var3.getWorld() != null) {
         int var4 = Bukkit.getCurrentTick();
         rw var5 = this.IJ();
         rm var6 = this.u0(var1);
         rm var7 = this.u0(var2);
         rx var8 = new rx(
            var4,
            var3.getWorld().getUID(),
            var3.getX(),
            var3.getY(),
            var3.getZ(),
            var1.getUniqueId(),
            var2.getUniqueId(),
            var6.IL(),
            var6.IM(),
            var6.IN(),
            var7.IL(),
            var7.IM(),
            var7.IN()
         );
         rF var9 = var5.cPZ.get(var8);
         if (var9 != null) {
            return var9;
         } else {
            rF var10 = this.cOQ.h(var1, var2, var3);
            if (var5.cPZ.size() < 8192) {
               var5.cPZ.put(var8, var10);
            }

            return var10;
         }
      } else {
         return this.cOQ.h(var1, var2, var3);
      }
   }

   public boolean b(Player var1, Location var2, Block var3) {
      return this.cOQ.b(var1, var2, var3);
   }

   public boolean j(Player var1, Block var2) {
      return this.cOQ.j(var1, var2);
   }

   public boolean e(Player var1, Location var2) {
      return this.cOQ.e(var1, var2);
   }

   public boolean l(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return !qi.h0(var2) && this.cOQ.l(var1, var2, var3, var4, var5, var6);
   }

   public boolean a(ud var1, Player var2, qQ var3, sR var4, long var5) {
      return !qi.h0(var2) && this.cOQ.a(var1, var2, var3, var4, var5);
   }

   public boolean m(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cOQ.m(var1, var2, var3, var4, var5, var6);
   }

   public void f(Player var1, Player var2, qQ var3, sR var4, long var5) {
      this.cOQ.f(var1, var2, var3, var4, var5);
   }

   public boolean g(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cOQ.g(var1, var2, var3, var4, var5);
   }

   public boolean h(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cOQ.h(var1, var2, var3, var4, var5);
   }

   public boolean i(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cOQ.i(var1, var2, var3, var4, var5);
   }

   public boolean a(Player var1, Player var2, sR var3, qQ var4, long var5) {
      return this.cOQ.a(var1, var2, var3, var4, var5);
   }

   public boolean j(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cOQ.j(var1, var2, var3, var4, var5);
   }

   public sc n(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cOQ.n(var1, var2, var3, var4, var5, var6);
   }

   public sc k(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cOQ.k(var1, var2, var3, var4, var5);
   }

   public boolean l(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.k(var1, var2, var3, var4, var5).Kw();
   }

   public boolean m(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cOQ.m(var1, var2, var3, var4, var5);
   }

   public boolean n(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cOQ.n(var1, var2, var3, var4, var5);
   }

   public boolean o(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cOQ.o(var1, var2, var3, var4, var5);
   }

   public boolean p(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cOQ.p(var1, var2, var3, var4, var5);
   }

   public boolean q(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cOQ.q(var1, var2, var3, var4, var5);
   }

   public boolean r(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cOQ.r(var1, var2, var3, var4, var5);
   }

   public boolean o(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cOQ.o(var1, var2, var3, var4, var5, var6);
   }

   public double a(Player var1, Player var2, qQ var3, Block var4) {
      return this.cOR.a(var1, var2, var3, var4);
   }

   public double b(Player var1, Player var2, qQ var3) {
      return this.cOR.b(var1, var2, var3);
   }

   public boolean i(World var1) {
      return this.cOR.i(var1);
   }

   public boolean a(Location var1, Block var2, double var3) {
      return this.cOF.a(var1, var2, var3);
   }

   public boolean u(Player var1, Player var2) {
      return this.cOR.u(var1, var2);
   }

   public Block v(Player var1, Player var2) {
      return this.cOR.v(var1, var2);
   }

   public boolean d(Player var1, Player var2, sR var3) {
      return this.cOO.d(var1, var2, var3);
   }

   public long a(qQ var1, boolean var2) {
      return this.cOQ.a(var1, var2);
   }

   public long b(qQ var1, boolean var2) {
      return this.cOQ.b(var1, var2);
   }

   public boolean y1(Player var1) {
      return this.cOQ.y1(var1);
   }

   public boolean a(Block var1, Player var2, Player var3, qQ var4, boolean var5) {
      return this.cOO.a(var1, var2, var3, var4, var5);
   }

   public boolean a(Block var1, Player var2, Player var3, qQ var4, boolean var5, boolean var6) {
      return this.cOO.a(var1, var2, var3, var4, var5, var6);
   }

   public boolean k(Player var1, Block var2) {
      return !qi.h0(var1) && this.cOQ.k(var1, var2);
   }

   public boolean a(Player var1, Player var2, qQ var3, Block var4, double var5) {
      return this.cOO.a(var1, var2, var3, var4, var5);
   }

   public boolean a(Player var1, Player var2, qQ var3, Block var4, double var5, boolean var7, boolean var8, boolean var9) {
      return this.cOO.a(var1, var2, var3, var4, var5, var7, var8, var9);
   }

   public boolean p(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cOO.p(var1, var2, var3, var4, var5, var6);
   }

   public boolean a(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cOR.a(var1, var2, var3, var4, var5, var6);
   }

   public boolean b(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cOR.b(var1, var2, var3, var4, var5, var6);
   }

   public sb b(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cOR.b(var1, var2, var3, var4, var5);
   }

   public boolean a(sb var1, double var2, Player var4, Player var5, qQ var6, sR var7, long var8) {
      return this.cOR.a(var1, var2, var4, var5, var6, var7, var8);
   }

   public double a(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cOR.a(var1, var2, var3, var4, var5);
   }

   public double a(Player var1, Player var2, qQ var3) {
      return this.cOR.a(var1, var2, var3);
   }

   public void e(Player var1, sR var2) {
      this.cOR.e(var1, var2);
   }

   public boolean b(Player var1, Block var2, double var3) {
      return this.cOR.b(var1, var2, var3);
   }

   public boolean h(Player var1, Player var2, sR var3, long var4) {
      return this.cOR.h(var1, var2, var3, var4);
   }

   public Location b(Player var1, Player var2, Location var3) {
      return this.cOR.b(var1, var2, var3);
   }

   public Location e(Player var1, Player var2, sR var3) {
      return this.cOS.e(var1, var2, var3);
   }

   public Vector b(Location var1, Location var2, Vector var3) {
      return this.cOS.b(var1, var2, var3);
   }

   public boolean r(Material var1) {
      return var1 == Material.OBSIDIAN || var1 == Material.BEDROCK || var1 == Material.RESPAWN_ANCHOR;
   }

   public boolean s(Material var1) {
      return var1 == Material.OBSIDIAN || var1 == Material.BEDROCK;
   }

   public boolean z0(Player var1) {
      return qi.g1(var1);
   }

   public boolean z1(Player var1) {
      Block var2 = this.ak(var1.getEyeLocation());
      return var2.getType() == Material.WATER || var2.isLiquid();
   }

   public boolean A(Player var1) {
      return this.w0(var1);
   }

   public int Cu() {
      int var1 = Bukkit.getCurrentTick();
      long var2 = this.cOs.get();
      if (bt(var2) == var1) {
         return bu(var2);
      } else {
         int var4 = this.cOo != null && this.cOo.BE() != null ? this.cOo.BE().Cu() : 0;
         this.cOs.compareAndSet(var2, ak(var1, var4));
         return var4;
      }
   }

   public int O(boolean var1) {
      if (!var1 && this.cOo != null && this.cOo.Bs() != null && this.cOo.Bs().zs()) {
         int var2 = this.Cu();
         int var3 = this.cOo.Bs().zz();
         if (var2 >= 350) {
            return Math.max(var3, 16);
         } else if (var2 >= 300) {
            return Math.max(var3, 14);
         } else if (var2 >= 250) {
            return Math.max(var3, 12);
         } else if (var2 >= 200) {
            return Math.max(var3, 10);
         } else if (var2 >= 150) {
            return Math.max(var3, 8);
         } else if (var2 >= this.cOo.Bs().zw()) {
            return var3;
         } else if (var2 >= this.cOo.Bs().zv()) {
            return this.cOo.Bs().zy();
         } else {
            return var2 >= this.cOo.Bs().zu() ? this.cOo.Bs().zx() : 1;
         }
      } else {
         return 1;
      }
   }

   public int IF() {
      if (this.cOo != null && this.cOo.Bs() != null && this.cOo.Bs().zs()) {
         return this.Cu() < this.cOo.Bs().zv() ? 1 : this.cOo.Bs().zA();
      } else {
         return 1;
      }
   }

   public boolean a(Player var1, String var2, boolean var3) {
      int var4 = this.O(var3);
      if (var4 <= 1) {
         return true;
      } else {
         int var5 = var2 == null ? 0 : var2.hashCode();
         if (var1 != null) {
            var5 ^= var1.getUniqueId().hashCode();
         }

         return Math.floorMod(Bukkit.getCurrentTick() + var5, var4) == 0;
      }
   }

   public boolean b(Player var1, String var2, boolean var3) {
      if (!var3 && this.cOo != null && this.cOo.Bs() != null && this.cOo.Bs().zs()) {
         int var4 = this.Cu();
         if (var4 < this.cOo.Bs().zu()) {
            return true;
         } else {
            int var5 = this.P(false);
            if (var5 > 1) {
               int var6 = var2 == null ? 0 : var2.hashCode();
               if (var1 != null) {
                  var6 ^= var1.getUniqueId().hashCode();
               }

               if (Math.floorMod(Bukkit.getCurrentTick() + var6, var5) != 0) {
                  return false;
               }
            }

            return a(this.cOw, Bukkit.getCurrentTick(), this.cL(var4));
         }
      } else {
         return true;
      }
   }

   public int P(boolean var1) {
      if (!var1 && this.cOo != null && this.cOo.Bs() != null && this.cOo.Bs().zs()) {
         int var2 = this.Cu();
         if (var2 >= 350) {
            return 70;
         } else if (var2 >= 300) {
            return 56;
         } else if (var2 >= 250) {
            return 44;
         } else if (var2 >= 200) {
            return 36;
         } else if (var2 >= 150) {
            return 28;
         } else if (var2 >= 100) {
            return 20;
         } else if (var2 >= this.cOo.Bs().zw()) {
            return 12;
         } else if (var2 >= this.cOo.Bs().zv()) {
            return 8;
         } else {
            return var2 >= this.cOo.Bs().zu() ? 5 : 1;
         }
      } else {
         return 1;
      }
   }

   private int cL(int var1) {
      if (var1 >= 350) {
         return 2;
      } else if (var1 >= 300) {
         return 3;
      } else if (var1 >= 250) {
         return 4;
      } else if (var1 >= 150) {
         return 5;
      } else if (var1 >= 100) {
         return 7;
      } else if (this.cOo != null && this.cOo.Bs() != null && var1 >= this.cOo.Bs().zw()) {
         return 9;
      } else {
         return this.cOo != null && this.cOo.Bs() != null && var1 >= this.cOo.Bs().zv() ? 12 : 24;
      }
   }

   public boolean a(Player var1, Player var2, sR var3, double var4, boolean var6) {
      if (!var6 && var1 != null && var2 != null && var3 != null && this.cOo != null && this.cOo.Bs() != null && this.cOo.Bs().zs()) {
         int var7 = this.Cu();
         if (var7 < this.cOo.Bs().zw()) {
            return false;
         } else if (var3.cew || var3.dae || var3.del || var3.dai > 1300L || var3.ddE > 6) {
            return false;
         } else if (var7 >= 150) {
            return var4 <= 18.0;
         } else {
            return var7 >= 100 ? var4 <= 16.0 : var4 <= 12.0;
         }
      } else {
         return false;
      }
   }

   public boolean c(Player var1, String var2, boolean var3) {
      if (!var3 && this.cOo != null && this.cOo.Bs() != null && this.cOo.Bs().zs()) {
         int var4 = this.Cu();
         if (var4 < this.cOo.Bs().zw()) {
            return true;
         } else {
            int var5 = this.cS(var4);
            if (var5 > 1) {
               int var6 = var2 == null ? 0 : var2.hashCode();
               if (var1 != null) {
                  var6 ^= var1.getUniqueId().hashCode();
               }

               if (Math.floorMod(Bukkit.getCurrentTick() + var6, var5) != 0) {
                  return false;
               }
            }

            return a(this.cOx, Bukkit.getCurrentTick(), this.cT(var4));
         }
      } else {
         return true;
      }
   }

   public boolean d(Player var1, String var2, boolean var3) {
      if (!var3 && this.cOo != null && this.cOo.Bs() != null && this.cOo.Bs().zs()) {
         int var4 = this.Cu();
         if (var4 < this.cOo.Bs().zw()) {
            return true;
         } else {
            int var5 = var4 >= 350 ? 10 : (var4 >= 300 ? 9 : (var4 >= 250 ? 8 : (var4 >= 150 ? 6 : (var4 >= 100 ? 5 : 3))));
            int var6 = var2 == null ? 0 : var2.hashCode();
            if (var1 != null) {
               var6 ^= var1.getUniqueId().hashCode();
            }

            if (Math.floorMod(Bukkit.getCurrentTick() + var6, var5) != 0) {
               return false;
            } else {
               int var7 = var4 >= 350 ? 8 : (var4 >= 300 ? 9 : (var4 >= 250 ? 10 : (var4 >= 150 ? 12 : (var4 >= 100 ? 14 : 18))));
               return a(this.cOy, Bukkit.getCurrentTick(), var7);
            }
         }
      } else {
         return true;
      }
   }

   public boolean b(Player var1, Player var2, boolean var3) {
      int var4 = this.Cu();
      if (this.cP(var4) && !var3 && var1 != null && var2 != null) {
         int var5 = cM(var4);
         return var5 <= 1 || Math.floorMod(Bukkit.getCurrentTick() + var1.getEntityId(), var5) == 0;
      } else {
         return true;
      }
   }

   public boolean c(Player var1, Player var2, boolean var3) {
      int var4 = this.Cu();
      if (!this.cP(var4) || var1 == null || var2 == null) {
         return true;
      } else {
         return !this.b(var1, var2, var3) ? false : a(this.cQ(Bukkit.getCurrentTick()), var4, var3);
      }
   }

   public boolean a(Player var1, Player var2, EnderCrystal var3, boolean var4) {
      int var5 = this.Cu();
      if (!this.cP(var5) || var1 == null || var2 == null || var3 == null) {
         return true;
      } else if (!this.b(var1, var2, var4)) {
         return false;
      } else {
         int var6 = Bukkit.getCurrentTick();
         rp var7 = this.cR(var6);
         UUID var8 = var3.getUniqueId();
         if (!var7.cPn.add(var8)) {
            return false;
         } else {
            ro var9 = this.cQ(var6);
            if (a(var9, var5, var4)) {
               return true;
            } else {
               var7.cPn.remove(var8);
               return false;
            }
         }
      }
   }

   static int cM(int var0) {
      if (var0 < 150) {
         return 1;
      } else {
         int var1 = cN(var0);
         return Math.max(1, (var0 + var1 - 1) / var1);
      }
   }

   static int cN(int var0) {
      if (var0 >= 350) {
         return 14;
      } else if (var0 >= 300) {
         return 16;
      } else if (var0 >= 250) {
         return 18;
      } else if (var0 >= 200) {
         return 20;
      } else {
         return var0 >= 150 ? 24 : Integer.MAX_VALUE;
      }
   }

   static int cO(int var0) {
      if (var0 >= 350) {
         return 8;
      } else if (var0 >= 300) {
         return 9;
      } else if (var0 >= 250) {
         return 10;
      } else if (var0 >= 200) {
         return 12;
      } else {
         return var0 >= 150 ? 14 : Integer.MAX_VALUE;
      }
   }

   private boolean cP(int var1) {
      return var1 >= 150 && this.cOo != null && this.cOo.Bs() != null && this.cOo.Bs().zs();
   }

   private ro cQ(int var1) {
      ro var2;
      ro var3;
      do {
         var2 = this.cOz.get();
         if (var2 != null && var2.cPj == var1) {
            return var2;
         }

         var3 = new ro(var1);
      } while (!this.cOz.compareAndSet(var2, var3));

      return var3;
   }

   private rp cR(int var1) {
      rp var2;
      rp var3;
      do {
         var2 = this.cOA.get();
         if (var2.cPm == var1) {
            return var2;
         }

         var3 = new rp(var1);
      } while (!this.cOA.compareAndSet(var2, var3));

      return var3;
   }

   private static boolean a(ro var0, int var1, boolean var2) {
      AtomicInteger var3 = var2 ? var0.cPl : var0.cPk;
      int var4 = var2 ? cO(var1) : cN(var1);

      int var5;
      do {
         var5 = var3.get();
         if (var5 >= var4) {
            return false;
         }
      } while (!var3.compareAndSet(var5, var5 + 1));

      return true;
   }

   public boolean c(Player var1, boolean var2) {
      if (var1 != null && this.cOo != null && this.cOo.Bs() != null && this.cOo.Bs().zs()) {
         int var3 = a(this.Cu(), var2);
         return var3 <= 1 || Math.floorMod(Bukkit.getCurrentTick() + var1.getEntityId(), var3) == 0;
      } else {
         return true;
      }
   }

   static int a(int var0, boolean var1) {
      if (var0 >= 300) {
         return var1 ? 2 : 3;
      } else if (var0 >= 200) {
         return var1 ? 2 : 3;
      } else if (var0 >= 150) {
         return var1 ? 2 : 3;
      } else if (var0 >= 100) {
         return var1 ? 1 : 2;
      } else {
         return 1;
      }
   }

   private int cS(int var1) {
      if (var1 >= 350) {
         return 72;
      } else if (var1 >= 300) {
         return 60;
      } else if (var1 >= 250) {
         return 48;
      } else if (var1 >= 150) {
         return 36;
      } else if (var1 >= 100) {
         return 28;
      } else {
         return this.cOo != null && this.cOo.Bs() != null && var1 >= this.cOo.Bs().zw() ? 14 : 8;
      }
   }

   private int cT(int var1) {
      if (var1 >= 350) {
         return 1;
      } else if (var1 >= 300) {
         return 1;
      } else if (var1 >= 250) {
         return 2;
      } else if (var1 >= 150) {
         return 2;
      } else if (var1 >= 100) {
         return 3;
      } else {
         return this.cOo != null && this.cOo.Bs() != null && var1 >= this.cOo.Bs().zw() ? 5 : 8;
      }
   }

   public long Q(boolean var1) {
      int var2 = this.O(var1);
      int var3 = this.cOo != null && this.cOo.Bs() != null ? Math.max(1, this.cOo.Bs().xV()) : 1;
      return Math.max(55L, Math.max(var2, var3) * 50L + 90L);
   }

   public long R(boolean var1) {
      int var2 = this.P(var1);
      int var3 = this.cOo != null && this.cOo.Bs() != null ? Math.max(1, this.cOo.Bs().xV()) : 1;
      return Math.max(this.Q(var1), Math.max(var2, var3) * 50L + 120L);
   }

   public long b(Player var1, Player var2, sR var3, boolean var4) {
      if (this.cOo != null && this.cOo.Bs() != null && this.cOo.Bs().zs()) {
         if (!var4 && this.Cu() >= this.cOo.Bs().zv()) {
            int var5 = this.Cu();
            long var6 = this.cOo.Bs().zD();
            if (var5 >= 150) {
               return Math.max(var6, 3200L);
            } else if (var5 >= 100) {
               return Math.max(var6, 2400L);
            } else {
               return var5 >= this.cOo.Bs().zw() ? Math.max(var6, 1600L) : Math.max(var6, 800L);
            }
         } else {
            return this.cOo.Bs().zC();
         }
      } else {
         return var4 ? 90L : 160L;
      }
   }

   public int S(boolean var1) {
      if (this.cOo != null && this.cOo.Bs() != null && this.cOo.Bs().zs()) {
         int var2 = Math.max(1, this.cOo.Bs().xV());
         int var3 = this.cOo.Bs().zB();
         int var4 = this.O(var1);
         int var5 = var2 + 1;
         if (var1) {
            int var6 = this.Cu();
            int var7 = var6 >= 150 ? 4 : (var6 >= this.cOo.Bs().zv() ? 3 : 2);
            return Math.max(var7, var5);
         } else {
            return Math.max(var3, Math.max(var4, var5));
         }
      } else {
         return 1;
      }
   }

   public boolean IG() {
      return this.cOo != null && this.cOo.Bs() != null && this.cOo.Bs().zs() && this.Cu() >= this.cOo.Bs().zv();
   }

   public Block c(World var1, int var2, int var3, int var4) {
      return var1.getBlockAt(var2, var3, var4);
   }

   public Block ak(Location var1) {
      return this.c(var1.getWorld(), var1.getBlockX(), var1.getBlockY(), var1.getBlockZ());
   }

   public Block a(Location var1, int var2, int var3, int var4) {
      return this.c(var1.getWorld(), var1.getBlockX() + var2, var1.getBlockY() + var3, var1.getBlockZ() + var4);
   }

   public Block a(Block var1, BlockFace var2) {
      return this.c(var1.getWorld(), var1.getX() + var2.getModX(), var1.getY() + var2.getModY(), var1.getZ() + var2.getModZ());
   }

   public Block a(Block var1, int var2, int var3, int var4) {
      return this.c(var1.getWorld(), var1.getX() + var2, var1.getY() + var3, var1.getZ() + var4);
   }

   public boolean aa(Player var1, Player var2) {
      return this.a(var1, var2, 13.0);
   }

   public boolean ab(Player var1, Player var2) {
      return this.a(var1, var2, 26.0);
   }

   private boolean a(Player var1, Player var2, double var3) {
      if (var1 != null && var2 != null && !var2.isOnGround()) {
         if (!var1.getWorld().equals(var2.getWorld())) {
            return false;
         } else {
            rm var5 = this.u0(var1);
            rm var6 = this.u0(var2);
            double var7 = var6.y() - var5.y();
            if (!(var7 <= 0.5) && !(var7 > var3)) {
               double var9 = var5.x() - var6.x();
               double var11 = var5.z() - var6.z();
               return var9 * var9 + var11 * var11 <= 144.0;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public int c(Location var1, int var2, int var3) {
      if (var1 != null && var1.getWorld() != null) {
         int var4 = Bukkit.getCurrentTick();
         rw var5 = this.IJ();
         long var6 = this.cOv.get();
         int var8 = var1.getBlockX();
         int var9 = var1.getBlockZ();
         rs var10 = new rs(var4, var6, var1.getWorld().getUID(), var8, var9, var2, var3);
         Integer var11 = var5.cQa.get(var10);
         if (var11 != null) {
            return var11;
         } else {
            int var12 = 0;
            World var13 = var1.getWorld();

            for (int var14 = -var2; var14 <= var2; var14++) {
               for (int var15 = -var2; var15 <= var2; var15++) {
                  if (var13.getType(var8 + var14, var3, var9 + var15) == Material.OBSIDIAN) {
                     var12++;
                  }

                  if (var13.getType(var8 + var14, var3 - 1, var9 + var15) == Material.OBSIDIAN) {
                     var12++;
                  }
               }
            }

            if (var5.cQa.size() < 8192) {
               var5.cQa.put(var10, var12);
            }

            return var12;
         }
      } else {
         return 0;
      }
   }

   public boolean b(Location var1, Location var2, double var3) {
      if (var1 != null && var2 != null) {
         double var5 = var1.getX() - var2.getX();
         double var7 = var1.getZ() - var2.getZ();
         return var5 * var5 + var7 * var7 <= var3 * var3;
      } else {
         return false;
      }
   }

   public int b(Block var1, int var2, int var3) {
      int var4 = Bukkit.getCurrentTick();
      rw var5 = this.IJ();
      long var6 = this.cOv.get();
      rt var8 = new rt(var4, var6, var1.getWorld().getUID(), var1.getX(), var1.getY(), var1.getZ(), var2, var3);
      Integer var9 = var5.cQb.get(var8);
      if (var9 != null) {
         return var9;
      } else {
         int var10 = 0;
         World var11 = var1.getWorld();
         int var12 = var1.getX();
         int var13 = var1.getY();
         int var14 = var1.getZ();

         for (int var15 = -var2; var15 <= var2; var15++) {
            for (int var16 = -var3; var16 <= var3; var16++) {
               for (int var17 = -var2; var17 <= var2; var17++) {
                  if (var11.getType(var12 + var15, var13 + var16, var14 + var17) == Material.OBSIDIAN) {
                     var10++;
                  }
               }
            }
         }

         if (var5.cQb.size() < 8192) {
            var5.cQb.put(var8, var10);
         }

         return var10;
      }
   }

   public void IH() {
      this.cOv.incrementAndGet();
   }

   public long II() {
      return this.cOv.get();
   }

   public int a(Location var1, double var2, Player var4, Player var5, sR var6, qQ var7, long var8) {
      return this.cOQ.a(var1, var2, var4, var5, var6, var7, var8);
   }

   public Vector ac(Player var1, Player var2) {
      return this.cOT.ac(var1, var2);
   }

   public Vector f(Player var1, Player var2, sR var3) {
      return this.cOS.f(var1, var2, var3);
   }

   public boolean a(ud var1, Player var2, Player var3, sR var4, Location var5, double var6) {
      return this.cOS.a(var1, var2, var3, var4, var5, var6);
   }

   public boolean a(ud var1, Player var2, Player var3, Vector var4, sR var5, long var6) {
      return this.cOS.a(var1, var2, var3, var4, var5, var6);
   }

   public boolean a(ud var1, Player var2, Player var3, Location var4, sR var5, long var6) {
      return this.cOS.a(var1, var2, var3, var4, var5, var6);
   }

   public boolean ad(Player var1, Player var2) {
      return this.cOS.ad(var1, var2);
   }

   public Block a(Player var1, Player var2, Vector var3, World var4) {
      return this.cOS.a(var1, var2, var3, var4);
   }

   public Vector a(Player var1, Block var2, Vector var3) {
      return this.cOS.a(var1, var2, var3);
   }

   public Location ae(Block var1) {
      return this.cOS.ae(var1);
   }

   public Location b(Player var1, Block var2, Vector var3) {
      return this.cOS.b(var1, var2, var3);
   }

   public Vector a(Player var1, Vector var2) {
      return this.cOS.a(var1, var2);
   }

   public boolean a(Block var1, sR var2, long var3) {
      return this.cOS.a(var1, var2, var3);
   }

   public boolean c(Player var1, Block var2, Vector var3) {
      return this.cOS.c(var1, var2, var3);
   }

   public void j(Player var1, sR var2) {
      this.cOS.j(var1, var2);
   }

   public boolean e(Player var1, sR var2, long var3) {
      return this.cOS.e(var1, var2, var3);
   }

   public void s(sR var1, long var2) {
      this.cOS.s(var1, var2);
   }

   public void f(Player var1, sR var2, long var3) {
      this.cOS.f(var1, var2, var3);
   }

   public boolean a(ud var1, Player var2, Block var3, Vector var4, sR var5, long var6) {
      return this.cOS.a(var1, var2, var3, var4, var5, var6);
   }

   public boolean a(Player var1, Vector var2, World var3) {
      return this.cOS.a(var1, var2, var3);
   }

   public boolean b(Player var1, Vector var2, World var3) {
      return this.cOS.b(var1, var2, var3);
   }

   public Block c(Player var1, Vector var2, World var3) {
      return this.cOS.c(var1, var2, var3);
   }

   public Block a(Player var1, Vector var2, World var3, double var4) {
      return this.cOS.a(var1, var2, var3, var4);
   }

   public boolean l(Player var1, Block var2) {
      return this.cOS.l(var1, var2);
   }

   public boolean b(Player var1, Vector var2) {
      return this.cOS.b(var1, var2);
   }

   public boolean c(Player var1, Vector var2) {
      return this.cOS.c(var1, var2);
   }

   public boolean B(Player var1) {
      return this.cOS.B(var1);
   }

   public boolean a(Player var1, Player var2, sR var3, double var4) {
      return this.cOS.a(var1, var2, var3, var4);
   }

   public boolean q(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cOS.q(var1, var2, var3, var4, var5, var6);
   }

   public boolean r(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cOS.r(var1, var2, var3, var4, var5, var6);
   }

   public boolean d(Player var1, Vector var2, World var3) {
      return this.cOT.d(var1, var2, var3);
   }

   public void s(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      this.cOT.s(var1, var2, var3, var4, var5, var6);
   }

   public void a(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6, boolean var8) {
      this.cOT.a(var1, var2, var3, var4, var5, var6, var8);
   }

   public boolean t(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cOT.t(var1, var2, var3, var4, var5, var6);
   }

   public void u(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      this.cOT.u(var1, var2, var3, var4, var5, var6);
   }

   public boolean C(Player var1) {
      return this.cOU.C(var1);
   }

   public boolean d(Player var1, boolean var2) {
      return this.cOU.d(var1, var2);
   }

   public void k(Player var1, sR var2) {
      this.cOU.k(var1, var2);
   }

   public void a(Player var1, sR var2, Vector var3, long var4, boolean var6) {
      this.cOU.a(var1, var2, var3, var4, var6);
   }

   public boolean a(Player var1, Material... var2) {
      return this.cOI.a(var1, var2);
   }

   public boolean D(Player var1) {
      return this.cOI.D(var1);
   }

   public boolean k(Player var1, Material var2) {
      return this.cOI.k(var1, var2);
   }

   public int l(Player var1, Material var2) {
      return this.cOI.l(var1, var2);
   }

   public void E(Player var1) {
      this.cOI.E(var1);
   }

   public void m(Player var1, Material var2) {
      this.cOI.m(var1, var2);
   }

   public boolean F(Player var1) {
      return this.cOI.F(var1);
   }

   public int G(Player var1) {
      return this.cOI.G(var1);
   }

   public boolean g(Player var1, sR var2, long var3) {
      return this.cOW.g(var1, var2, var3);
   }

   public boolean h(Player var1, sR var2, long var3) {
      return this.cOW.h(var1, var2, var3);
   }

   public void l(Player var1, sR var2) {
      this.cOW.l(var1, var2);
   }

   public void m(Player var1, sR var2) {
      this.cOW.m(var1, var2);
   }

   public boolean b(Player var1, Player var2, sR var3, long var4, double var6) {
      return this.cOW.b(var1, var2, var3, var4, var6);
   }

   public void i(Player var1, sR var2, long var3) {
      this.cOL.i(var1, var2, var3);
   }

   public void a(sR var1, Player var2, long var3) {
      this.cOJ.a(var1, var2, var3);
   }

   public boolean b(sR var1, Player var2, long var3) {
      return this.cOJ.b(var1, var2, var3);
   }

   public void r(sR var1) {
      this.cOJ.r(var1);
   }

   public long a(qQ var1, sR var2) {
      return this.cOQ.e(var1, var2);
   }

   public long b(qQ var1, sR var2) {
      return this.cOQ.f(var1, var2);
   }

   public void c(qQ var1, sR var2) {
      this.cOQ.c(var1, var2);
   }

   public void d(qQ var1, sR var2) {
      this.cOQ.d(var1, var2);
   }

   public boolean a(qQ var1, sR var2, long var3, String var5, boolean var6) {
      return this.cOQ.a(var1, var2, var3, var5, var6);
   }

   public void s(sR var1) {
      this.cOQ.s(var1);
   }

   public void a(sR var1, qQ var2, Player var3, long var4) {
      var1.daJ = true;
      var1.dcf = 0;
      var1.dcg = 0L;
      this.p(var1);
      boolean var6 = var3 != null && this.y1(var3);
      long var7 = var2 == null ? 0L : Math.max(0L, this.a(var2, var6));
      long var9 = var2 == null ? 0L : Math.max(0L, this.b(var2, var6));
      long var11 = Math.max(var7, var9);
      long var13 = Math.max(200L, var11 + 110L);
      long var15 = Math.max(120L, Math.min(300L, var11 + 60L));
      var1.daI = Math.max(var1.daI, var4 + var13);
      var1.deh = Math.max(var1.deh, var4 + var15);
      this.a(var1, var3, var4 + Math.max(var13, var15));
   }

   public boolean s(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var4 == null) {
         return false;
      } else if (var4.daJ || var4.daB || var4.dbC || var5 < var4.deh) {
         return true;
      } else if (var5 < var4.daI || this.q(var4, var5)) {
         return true;
      } else if (var5 < var4.dbH && var4.dbI != null) {
         return true;
      } else if (this.b(var4, var2, var5)) {
         return true;
      } else {
         if (var4.dbB != null) {
            Entity var7 = Bukkit.getEntity(var4.dbB);
            if (var7 instanceof EnderCrystal var8 && Bukkit.isOwnedByCurrentRegion(var7) && var8.isValid() && !var8.isDead()) {
               return true;
            }

            this.o(var4);
         }

         return false;
      }
   }

   public boolean t(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var4 != null && !var4.ddJ) {
         boolean var7 = this.aa(var1, var2) || this.d(var1, var2, var4);
         boolean var8 = this.s(var1, var2, var3, var4, var5);
         if (!var8 && !var7) {
            return false;
         } else {
            return !var7 ? var8 : var8 || this.g(var1, var2, var3, var4, var5) || this.h(var1, var2, var3, var4, var5);
         }
      } else {
         return false;
      }
   }

   public void u(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var4 != null && var3 != null) {
         long var7 = Math.max(0L, this.a(var3, this.y1(var2)));
         long var9 = Math.max(0L, this.b(var3, this.y1(var2)));
         long var11 = Math.max(140L, Math.max(var7, var9) + 90L);
         long var13 = var4.dbD > 0L ? var4.dbD : Math.max(var4.cZu, var4.cZv);
         if (var4.dbC && (var13 <= 0L || var5 - var13 > Math.max(160L, var9 + 90L))) {
            this.m(var4);
         }

         if (var4.daB && !var4.dbS) {
            long var15 = Math.max(Math.max(var4.cZu, var4.cZv), var4.ddx);
            if (var15 <= 0L || var5 - var15 > var11) {
               var4.daB = false;
            }
         }

         if (var4.deh > 0L && var5 - var4.deh > var11) {
            var4.deh = 0L;
         }

         if (var4.dbB != null && var4.dbE > 0L && var5 - var4.dbE > Math.max(260L, var9 + 180L) && !this.cOQ.z(var1, var2, var3, var4, var5)) {
            this.o(var4);
         }

         if (var5 > var4.daI + var11) {
            var4.daI = 0L;
         }

         if (var4.daK > 0L && var5 > var4.daK + var11) {
            this.r(var4);
         }

         if (var4.cZI > 0L && var5 > var4.cZI + 120L) {
            this.q(var4);
         }
      }
   }

   private int an(double var1) {
      return (int)Math.round(var1 * 1000.0);
   }

   private rw IJ() {
      int var1 = Bukkit.getCurrentTick();
      rw var2 = this.cOq.get();
      if (var2.tick != var1) {
         var2.tick = var1;
         var2.cPX.clear();
         var2.cPY.clear();
         var2.cPZ.clear();
         var2.cQa.clear();
         var2.cQb.clear();
      }

      return var2;
   }

   private static boolean a(AtomicLong var0, int var1, int var2) {
      long var3;
      int var5;
      do {
         var3 = var0.get();
         var5 = bt(var3) == var1 ? bu(var3) : 0;
         if (var5 >= var2) {
            return false;
         }
      } while (!var0.compareAndSet(var3, ak(var1, var5 + 1)));

      return true;
   }

   private static long ak(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   private static int bt(long var0) {
      return (int)(var0 >> 32);
   }

   private static int bu(long var0) {
      return (int)var0;
   }
}
