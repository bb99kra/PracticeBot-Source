package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.World.Environment;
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

   public rd(rl var1) {
      this.cNi = var1;
      this.cNj = var1.Ia();
      this.cNk = var1.Ib();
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

   public boolean a(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cNl.a(var1, var2, var3, var4, var5, var6);
   }

   public boolean b(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cNl.b(var1, var2, var3, var4, var5, var6);
   }

   public sb b(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var1 != null && var2 != null && var4 != null) {
         boolean var7 = var4.dcf >= 3 || var5 <= var4.dci;
         boolean var8 = this.cNi.IG();
         boolean var9 = this.cNl.h(var1, var2, var4, var5) && this.cNi.h(var1.getLocation(), var2.getLocation()) <= 3.4;
         boolean var10 = var8
            && var9
            && this.cNi.a(var3, var4, var2, var5, 160L)
            && this.cNi.k(var1, Material.RESPAWN_ANCHOR)
            && this.cNi.k(var1, Material.GLOWSTONE);
         boolean var11 = var7 || var4.dbS || var4.dbT || var5 < var4.dbM || var2.getHealth() <= 8.0 || var10 || !var8 && var9;
         if (this.b(var1, var2, var4, var5, var7)) {
            return var4.dck;
         } else if (var10 && !this.cNi.d(var1, "anchor-close-plan", false)) {
            return this.a(var1, var2, var4, var5, var7, 900L) ? var4.dck : null;
         } else if (var11 || this.cNi.b(var1, "anchor-plan", false)) {
            sb var12 = this.cNl.b(var1, var2, var3, var4, var5);
            this.a(var1, var2, var4, var5, var7, var12);
            return var12;
         } else {
            return this.a(var1, var2, var4, var5, var7, this.cNi.R(false)) ? var4.dck : null;
         }
      } else {
         return this.cNl.b(var1, var2, var3, var4, var5);
      }
   }

   public boolean a(ud var1, Player var2, Player var3, qQ var4, sR var5, sb var6, long var7) {
      return this.cNn.a(var1, var2, var3, var4, var5, var6, var7);
   }

   public boolean h(Player var1, Player var2, sR var3, long var4) {
      return this.cNl.h(var1, var2, var3, var4);
   }

   public boolean a(double var1, double var3, double var5, boolean var7, boolean var8, boolean var9, boolean var10) {
      return this.cNm.a(var1, var3, var5, var7, var8, var9, var10);
   }

   public long c(qQ var1) {
      return this.cNn.c(var1);
   }

   public long d(qQ var1) {
      return this.cNn.d(var1);
   }

   public long e(qQ var1) {
      return this.cNn.e(var1);
   }

   public long af(long var1, long var3) {
      return this.cNn.af(var1, var3);
   }

   public boolean a(sb var1, double var2, Player var4, Player var5, qQ var6, sR var7, long var8) {
      return this.cNm.a(var1, var2, var4, var5, var6, var7, var8);
   }

   public boolean a(sb var1, sR var2, long var3) {
      return this.cNm.a(var1, var2, var3);
   }

   public double a(Player var1, Player var2, qQ var3, sR var4, long var5) {
      if (var1 == null || var2 == null || var4 == null) {
         return this.cNm.a(var1, var2, var3, var4, var5);
      } else if (this.i(var1, var2, var4, var5)) {
         return var4.dcT;
      } else {
         double var7 = this.cNm.a(var1, var2, var3, var4, var5);
         this.a(var1, var2, var4, var5, var7);
         return var7;
      }
   }

   public double a(Player var1, Player var2, qQ var3, Block var4) {
      return this.cNm.a(var1, var2, var3, var4);
   }

   public double a(Player var1, Player var2, qQ var3) {
      return this.cNm.a(var1, var2, var3);
   }

   public boolean a(Player var1, Player var2, qQ var3, sR var4, long var5, Block var7, double var8) {
      return this.cNm.a(var1, var2, var3, var4, var5, var7, var8);
   }

   public int a(Block var1, int var2) {
      return this.cNm.a(var1, var2);
   }

   public boolean o(Material var1) {
      return this.cNm.o(var1);
   }

   public boolean i(World var1) {
      return var1 != null && var1.getEnvironment() != Environment.NETHER;
   }

   public boolean b(Player var1, Player var2, Block var3) {
      return this.cNn.b(var1, var2, var3);
   }

   boolean a(Player var1, Player var2, Block var3, boolean var4) {
      return this.cNn.a(var1, var2, var3, var4);
   }

   public boolean c(Player var1, Player var2, Block var3) {
      return this.cNn.c(var1, var2, var3);
   }

   public boolean d(Player var1, Player var2, Block var3) {
      return this.cNn.d(var1, var2, var3);
   }

   public boolean a(Player var1, Block var2, double var3) {
      return this.cNn.a(var1, var2, var3);
   }

   public boolean h(Player var1, Block var2) {
      return this.cNn.h(var1, var2);
   }

   public boolean a(Player var1, sb var2) {
      return this.cNn.a(var1, var2);
   }

   public boolean a(Player var1, Block var2, Block var3) {
      return this.cNn.a(var1, var2, var3);
   }

   public boolean b(Player var1, Block var2, double var3) {
      return this.cNn.b(var1, var2, var3);
   }

   public boolean a(Location var1, Block var2, double var3) {
      return this.cNn.a(var1, var2, var3);
   }

   public boolean b(Location var1, Location var2, Block var3) {
      return this.cNn.b(var1, var2, var3);
   }

   public int a(Block var1, int var2, int var3) {
      if (var1 != null && var1.getWorld() != null) {
         re var4 = this.Ie();
         rf var5 = new rf(var1.getWorld().getUID(), var1.getX(), var1.getY(), var1.getZ(), Math.max(0, var2), Math.max(0, var3));
         Integer var6 = var4.cNs.get(var5);
         if (var6 != null) {
            return var6;
         } else {
            int var7 = this.cNn.a(var1, var2, var3);
            var4.cNs.put(var5, var7);
            return var7;
         }
      } else {
         return 0;
      }
   }

   public void Ic() {
      this.cNp.incrementAndGet();
   }

   public long Id() {
      return this.cNp.get();
   }

   List<Block> s1(Player var1) {
      rg var2 = this.t0(var1);
      return var2 == null ? List.of() : var2.cNA;
   }

   int a(Player var1, Block var2, int var3, int var4) {
      if (var1 != null && var2 != null && var2.getWorld() != null && var1.getWorld() != null && var1.getWorld().equals(var2.getWorld())) {
         rg var5 = this.t0(var1);
         if (var5 == null) {
            return this.a(var2, var3, var4);
         } else {
            this.a(var1.getWorld(), var5);
            int var6 = Math.max(0, var3);
            int var7 = Math.max(0, var4);
            int var8 = 0;

            for (Block var10 : var5.cNB) {
               if (Math.abs(var10.getX() - var2.getX()) <= var6 && Math.abs(var10.getY() - var2.getY()) <= var7 && Math.abs(var10.getZ() - var2.getZ()) <= var6
                  )
                {
                  var8++;
               }
            }

            return var8;
         }
      } else {
         return 0;
      }
   }

   private rg t0(Player var1) {
      if (var1 != null && var1.getWorld() != null) {
         int var2 = Bukkit.getCurrentTick();
         long var3 = this.cNp.get();
         Location var5 = var1.getLocation();
         ri var6 = new ri(var1.getWorld().getUID(), var5.getBlockX(), (int)Math.floor(var5.getY()), var5.getBlockZ());
         rh var7 = this.cNq.get();
         if (var7.tick != var2 || var7.cNr != var3) {
            var7.tick = var2;
            var7.cNr = var3;
            var7.cNC.clear();
         }

         rg var8 = var7.cNC.get(var6);
         if (var8 != null) {
            return var8;
         } else {
            ArrayList var9 = new ArrayList();
            World var10 = var1.getWorld();

            for (int var11 = -4; var11 <= 4; var11++) {
               for (int var12 = -4; var12 <= 4; var12++) {
                  for (int var13 = -2; var13 <= 4; var13++) {
                     Block var14 = this.cNi.c(var10, var6.Gp() + var11, var6.Gq() + var13, var6.Gr() + var12);
                     if (var14.getType() == Material.RESPAWN_ANCHOR) {
                        var9.add(var14);
                     }
                  }
               }
            }

            rg var15 = new rg(var6, List.copyOf(var9));
            var7.cNC.put(var6, var15);
            return var15;
         }
      } else {
         return null;
      }
   }

   private void a(World var1, rg var2) {
      if (var2.cNB == null) {
         ArrayList var3 = new ArrayList<>(var2.cNA);
         ri var4 = var2.cNz;

         for (int var5 = -6; var5 <= 6; var5++) {
            for (int var6 = -6; var6 <= 6; var6++) {
               for (int var7 = -3; var7 <= 5; var7++) {
                  if (var5 < -4 || var5 > 4 || var6 < -4 || var6 > 4 || var7 < -2 || var7 > 4) {
                     int var8 = var4.Gq() + var7;
                     if (var8 >= var1.getMinHeight() && var8 < var1.getMaxHeight()) {
                        Block var9 = this.cNi.c(var1, var4.Gp() + var5, var8, var4.Gr() + var6);
                        if (var9.getType() == Material.RESPAWN_ANCHOR) {
                           var3.add(var9);
                        }
                     }
                  }
               }
            }
         }

         var2.cNB = List.copyOf(var3);
      }
   }

   public Block e(Player var1, Player var2, Block var3) {
      return this.cNn.e(var1, var2, var3);
   }

   public boolean b(Player var1, Block var2, Block var3) {
      return this.cNn.b(var1, var2, var3);
   }

   public BlockFace m(Location var1, Location var2) {
      return this.cNn.m(var1, var2);
   }

   public boolean u(Block var1) {
      return this.cNn.u(var1);
   }

   public boolean w(Block var1) {
      return this.cNn.w(var1);
   }

   public boolean a(Block var1, Player var2) {
      return this.cNn.a(var1, var2);
   }

   public boolean b(Player var1, Player var2, sb var3) {
      return this.cNn.b(var1, var2, var3);
   }

   public boolean a(Player var1, Player var2, sb var3, boolean var4) {
      return this.cNn.a(var1, var2, var3, var4);
   }

   public boolean w(Player var1, Player var2) {
      return this.cNn.w(var1, var2);
   }

   public boolean a(Player var1, Player var2, sb var3, qQ var4) {
      return this.cNn.a(var1, var2, var3, var4);
   }

   public boolean c(Player var1, sb var2) {
      return this.cNn.c(var1, var2);
   }

   public boolean a(double var1, double var3, double var5, boolean var7) {
      return this.cNm.a(var1, var3, var5, var7);
   }

   public double b(Location var1, Player var2) {
      return this.cNm.b(var1, var2);
   }

   public double b(Player var1, Player var2, qQ var3) {
      return this.cNm.b(var1, var2, var3);
   }

   public boolean q1(Player var1) {
      return this.cNm.q1(var1);
   }

   public boolean r0(Player var1) {
      return this.cNm.r0(var1);
   }

   public boolean t(Player var1, Player var2) {
      return this.cNm.t(var1, var2);
   }

   public int r1(Player var1) {
      return this.cNm.r1(var1);
   }

   public boolean p(Material var1) {
      return this.cNm.p(var1);
   }

   public boolean q(Material var1) {
      return this.cNm.q(var1);
   }

   public boolean u(Player var1, Player var2) {
      return this.cNm.u(var1, var2);
   }

   public boolean g(Player var1, Block var2) {
      return this.cNm.g(var1, var2);
   }

   public boolean a(Player var1, Player var2, Block var3) {
      return this.cNm.a(var1, var2, var3);
   }

   public Block v(Player var1, Player var2) {
      return this.cNm.v(var1, var2);
   }

   public boolean a(Player var1, Player var2, sb var3) {
      return this.cNm.a(var1, var2, var3);
   }

   public void x(Block var1) {
      this.cNn.x(var1);
   }

   public boolean z(Block var1) {
      return this.cNn.z(var1);
   }

   public void a(sR var1, Location var2) {
      this.cNn.a(var1, var2);
   }

   public void e(Player var1, sR var2) {
      this.cNn.e(var1, var2);
   }

   public Location b(Player var1, Player var2, Location var3) {
      return this.cNn.b(var1, var2, var3);
   }

   public void a(ud var1, Player var2, Player var3, qQ var4, sR var5, sb var6) {
      this.cNn.a(var1, var2, var3, var4, var5, var6);
   }

   private re Ie() {
      int var1 = Bukkit.getCurrentTick();
      int var2 = this.cNi.IF();
      long var3 = this.cNp.get();
      re var5 = this.cNo.get();
      if (var5.tick == Integer.MIN_VALUE || var1 - var5.tick >= var2 || var5.cNr != var3) {
         var5.tick = var1;
         var5.cNr = var3;
         var5.cNs.clear();
      }

      return var5;
   }

   private boolean b(Player var1, Player var2, sR var3, long var4, boolean var6) {
      return this.a(var1, var2, var3, var6) && var3.dcl == var4;
   }

   private boolean a(Player var1, Player var2, sR var3, long var4, boolean var6, long var7) {
      return this.a(var1, var2, var3, var6) && var4 - var3.dcl >= 0L && var4 - var3.dcl <= var7;
   }

   private boolean a(Player var1, Player var2, sR var3, boolean var4) {
      return var3.dcu
         && var4 == var3.dct
         && var2.getUniqueId().equals(var3.dcm)
         && var1.getLocation().getBlockX() == var3.dcn
         && var1.getLocation().getBlockY() == var3.dco
         && var1.getLocation().getBlockZ() == var3.dcp
         && var2.getLocation().getBlockX() == var3.dcq
         && var2.getLocation().getBlockY() == var3.dcr
         && var2.getLocation().getBlockZ() == var3.dcs;
   }

   private void a(Player var1, Player var2, sR var3, long var4, boolean var6, sb var7) {
      var3.dck = var7;
      var3.dcl = var4;
      var3.dcm = var2.getUniqueId();
      var3.dcn = var1.getLocation().getBlockX();
      var3.dco = var1.getLocation().getBlockY();
      var3.dcp = var1.getLocation().getBlockZ();
      var3.dcq = var2.getLocation().getBlockX();
      var3.dcr = var2.getLocation().getBlockY();
      var3.dcs = var2.getLocation().getBlockZ();
      var3.dct = var6;
      var3.dcu = true;
   }

   private boolean i(Player var1, Player var2, sR var3, long var4) {
      return var3.dcU == var4
         && var2.getUniqueId().equals(var3.dcV)
         && var1.getLocation().getBlockX() == var3.dcW
         && var1.getLocation().getBlockY() == var3.dcX
         && var1.getLocation().getBlockZ() == var3.dcY
         && var2.getLocation().getBlockX() == var3.dcZ
         && var2.getLocation().getBlockY() == var3.dda
         && var2.getLocation().getBlockZ() == var3.ddb;
   }

   private void a(Player var1, Player var2, sR var3, long var4, double var6) {
      var3.dcT = var6;
      var3.dcU = var4;
      var3.dcV = var2.getUniqueId();
      var3.dcW = var1.getLocation().getBlockX();
      var3.dcX = var1.getLocation().getBlockY();
      var3.dcY = var1.getLocation().getBlockZ();
      var3.dcZ = var2.getLocation().getBlockX();
      var3.dda = var2.getLocation().getBlockY();
      var3.ddb = var2.getLocation().getBlockZ();
   }
}
