package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class so {
   static final double cWa = 4.5;
   static final double cWb = 1.55;
   static final double cWc = 2.55;
   static final double cWd = 2.1;
   static final double cWe = 1.15;
   static final long cWf = 900L;
   static final double cWg = 0.55;
   static final double cWh = 1.35;
   static final long cWi = 700L;
   static final long cWj = 50L;
   static final double cWk = 0.215;
   static final double cWl = 0.18;
   static final double cWm = 0.215;
   static final double cWn = 0.45;
   static final double cWo = 1.15;
   static final double cWp = 0.34;
   static final long cWq = 650L;
   static final long cWr = 1200L;
   static final int cWs = 20;
   static final double cWt = 0.45;
   static final long cWu = 600L;
   static final double cWv = 12.0;
   static final double cWw = 4.0;
   static final double cWx = 10.0;
   static final long cWy = 600L;
   private final rl cWz;
   private final PracticeBotPlugin cWA;
   private final sh cWB;
   private final sg cWC;
   private final sk cWD;
   private final sl cWE;

   public so(rl var1) {
      this.cWz = var1;
      this.cWA = var1.Ia();
      this.cWE = new sl(var1);
      this.cWB = new sh(this);
      this.cWC = new sg(this);
      this.cWD = new sk(this);
   }

   rl HZ() {
      return this.cWz;
   }

   PracticeBotPlugin Ia() {
      return this.cWA;
   }

   sl KT() {
      return this.cWE;
   }

   void a(ud var1, sR var2, sS var3, long var4) {
      if (var1 != null && var2 != null && var3 != null) {
         ub var6 = var1.ah(ub.class);
         boolean var7 = var2.dcR == sS.NATIVE_PATH || var2.dcM != null || var1.NX().isNavigating() || var6 != null && var6.getFollowing() != null;
         if (var7) {
            Vector var8 = var1.nv() && var1.jw() != null ? var1.jw().getVelocity().clone() : null;
            this.cWz.an(var1);
            var1.NX().cancelNavigation();
            if (var8 != null && var1.nv() && var1.jw() != null) {
               var1.jw().setVelocity(var8);
            }
         }

         var2.dcM = null;
         var2.dcN = null;
         var2.dcP = var4;
         if (var2.dcR != var3) {
            var2.dcR = var3;
            var2.dcS = var4;
         }
      }
   }

   void aa(sR var1, long var2) {
      if (var1 != null) {
         if (var1.dcR != sS.NATIVE_PATH) {
            var1.dcR = sS.NATIVE_PATH;
            var1.dcS = var2;
         }
      }
   }

   public Block a(Player var1, Vector var2, World var3, double var4) {
      return this.cWB.a(var1, var2, var3, var4);
   }

   public boolean l(Player var1, Block var2) {
      return this.cWB.l(var1, var2);
   }

   public boolean a(Player var1, Vector var2, World var3) {
      return this.cWB.a(var1, var2, var3);
   }

   public boolean ad(Player var1, Player var2) {
      return this.cWB.ad(var1, var2);
   }

   public boolean am(Player var1, Player var2) {
      return this.cWB.am(var1, var2);
   }

   public boolean b(Player var1, Vector var2, World var3) {
      return this.cWB.b(var1, var2, var3);
   }

   public Vector f(Player var1, Player var2, sR var3) {
      return this.cWD.f(var1, var2, var3);
   }

   public Location e(Player var1, Player var2, sR var3) {
      return this.cWD.e(var1, var2, var3);
   }

   public Vector b(Location var1, Location var2, Vector var3) {
      return this.cWD.b(var1, var2, var3);
   }

   public boolean a(ud var1, Player var2, Player var3, sR var4, Location var5, double var6) {
      return this.cWD.a(var1, var2, var3, var4, var5, var6);
   }

   public Vector a(Location var1, Location var2, sR var3) {
      return this.cWD.a(var1, var2, var3);
   }

   public boolean a(Player var1, Vector var2, double var3) {
      return this.cWC.a(var1, var2, var3);
   }

   public Vector g(Player var1, Vector var2) {
      return this.cWC.a(var1, var2, null);
   }

   Vector a(Player var1, Vector var2, sR var3) {
      return this.cWC.a(var1, var2, var3);
   }

   public Location ae(Block var1) {
      return this.cWB.ae(var1);
   }

   public Location b(Player var1, Block var2, Vector var3) {
      return this.cWB.b(var1, var2, var3);
   }

   public Block a(Player var1, Player var2, Vector var3, World var4) {
      return this.cWB.a(var1, var2, var3, var4);
   }

   public Vector a(Player var1, Block var2, Vector var3) {
      return this.cWB.a(var1, var2, var3);
   }

   public Vector a(Player var1, Vector var2) {
      return this.cWB.a(var1, var2);
   }

   public boolean a(Block var1, sR var2, long var3) {
      return this.cWB.a(var1, var2, var3);
   }

   public boolean c(Player var1, Block var2, Vector var3) {
      return this.cWB.c(var1, var2, var3);
   }

   public void ac(sR var1) {
      this.cWB.ac(var1);
   }

   public void s(sR var1, long var2) {
      this.cWB.s(var1, var2);
   }

   public void f(Player var1, sR var2, long var3) {
      this.cWB.f(var1, var2, var3);
   }

   public void j(Player var1, sR var2) {
      this.cWB.j(var1, var2);
   }

   public boolean e(Player var1, sR var2, long var3) {
      return this.cWB.e(var1, var2, var3);
   }

   public boolean a(ud var1, Player var2, Block var3, Vector var4, sR var5, long var6) {
      return this.cWB.a(var1, var2, var3, var4, var5, var6);
   }

   public boolean a(ud var1, Player var2, Player var3, Vector var4, sR var5, long var6) {
      return this.cWC.a(var1, var2, var3, var4, var5, var6);
   }

   public boolean a(ud var1, Player var2, Player var3, Location var4, sR var5, long var6) {
      return this.cWC.a(var1, var2, var3, var4, var5, var6);
   }

   public boolean c(Player var1, Vector var2) {
      return this.cWC.c(var1, var2);
   }

   public boolean b(Player var1, Vector var2) {
      return this.cWB.b(var1, var2);
   }

   public boolean d(Player var1, Vector var2) {
      return this.cWC.d(var1, var2);
   }

   public boolean a(Player var1, Player var2, sR var3, double var4) {
      return this.cWC.a(var1, var2, var3, var4);
   }

   public boolean q(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cWD.q(var1, var2, var3, var4, var5, var6);
   }

   public boolean r(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cWD.r(var1, var2, var3, var4, var5, var6);
   }

   public boolean b(Player var1, Player var2, Vector var3) {
      return this.cWD.b(var1, var2, var3);
   }

   public boolean S(Player var1) {
      return this.cWC.S(var1);
   }

   public boolean B(Player var1) {
      return this.cWC.B(var1);
   }

   public boolean b(Player var1, Player var2, double var3) {
      return this.cWC.b(var1, var2, var3);
   }

   public Block c(Player var1, Vector var2, World var3) {
      return this.cWB.c(var1, var2, var3);
   }
}
