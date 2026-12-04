package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.Random;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public final class rE {
   static final double cQC = 4.5;
   static final double cQD = 4.5;
   static final double cQE = 3.0;
   static final int cQF = 3;
   static final long cQG = 125L;
   static final long cQH = 300L;
   static final double cQI = 3.0;
   static final long cQJ = 500L;
   static final double cQK = 0.45;
   static final double cQL = 12.0;
   static final double cQM = 13.0;
   private final rl cQN;
   private final PracticeBotPlugin cQO;
   private final Random cQP;
   private final rD cQQ;
   private final ry cQR;
   private final rz cQS;

   public rE(rl var1) {
      this.cQN = var1;
      this.cQO = var1.Ia();
      this.cQP = var1.Ib();
      this.cQQ = new rD(this);
      this.cQR = new ry(this);
      this.cQS = new rz(this);
   }

   rl HZ() {
      return this.cQN;
   }

   PracticeBotPlugin Ia() {
      return this.cQO;
   }

   Random Ib() {
      return this.cQP;
   }

   EnderCrystal ak(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQQ.ak(var1, var2, var3, var4, var5);
   }

   public int c(Location var1, int var2, int var3) {
      return this.cQQ.c(var1, var2, var3);
   }

   public int b(Location var1, int var2, int var3, int var4) {
      return this.cQQ.b(var1, var2, var3, var4);
   }

   public int e(Location var1, double var2) {
      return this.cQQ.e(var1, var2);
   }

   public int a(Location var1, double var2, sR var4, qQ var5, long var6) {
      return this.cQQ.a(var1, var2, var4, var5, var6);
   }

   public int b(Player var1, double var2) {
      return this.cQQ.b(var1, var2);
   }

   public EnderCrystal b(Player var1, qQ var2) {
      return this.cQQ.b(var1, var2);
   }

   public boolean a(ud var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQR.a(var1, var2, var3, var4, var5);
   }

   public boolean y1(Player var1) {
      return this.cQS.y1(var1);
   }

   public boolean aa(Player var1, Player var2) {
      return this.cQS.aa(var1, var2);
   }

   public long a(qQ var1, boolean var2) {
      return this.cQS.a(var1, var2);
   }

   public long b(qQ var1, boolean var2) {
      return this.cQS.b(var1, var2);
   }

   public long e(qQ var1, sR var2) {
      return this.cQS.e(var1, var2);
   }

   public long f(qQ var1, sR var2) {
      return this.cQS.f(var1, var2);
   }

   public void c(qQ var1, sR var2) {
      this.cQS.c(var1, var2);
   }

   public void d(qQ var1, sR var2) {
      this.cQS.d(var1, var2);
   }

   public boolean a(qQ var1, sR var2, long var3, String var5, boolean var6) {
      return this.cQS.a(var1, var2, var3, var5, var6);
   }

   public void s(sR var1) {
      this.cQS.s(var1);
   }

   public boolean a(Entity var1, sR var2, qQ var3, long var4) {
      return this.cQQ.a(var1, var2, var3, var4);
   }

   public boolean b(Player var1, Player var2, qQ var3, sR var4, EnderCrystal var5, long var6) {
      return this.cQQ.b(var1, var2, var3, var4, var5, var6);
   }

   public int a(Location var1, double var2, Player var4, Player var5, sR var6, qQ var7, long var8) {
      return this.cQQ.a(var1, var2, var4, var5, var6, var7, var8);
   }

   public boolean a(Player var1, Player var2, sR var3, qQ var4, long var5) {
      return this.cQQ.a(var1, var2, var3, var4, var5);
   }

   public boolean j(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQQ.j(var1, var2, var3, var4, var5);
   }

   public EnderCrystal y0(Player var1) {
      return this.cQQ.y0(var1);
   }

   public boolean a(ud var1, Player var2, Player var3, EnderCrystal var4, qQ var5, sR var6, long var7) {
      return this.cQR.a(var1, var2, var3, var4, var5, var6, var7);
   }

   public boolean k(Player var1, Block var2) {
      return this.cQS.k(var1, var2);
   }

   public boolean ab(Block var1) {
      return this.cQS.ab(var1);
   }

   public boolean ac(Block var1) {
      return this.cQS.ac(var1);
   }

   public rF h(Player var1, Player var2, Block var3) {
      return this.cQS.h(var1, var2, var3);
   }

   public boolean b(Player var1, Location var2, Block var3) {
      return this.cQS.b(var1, var2, var3);
   }

   public boolean j(Player var1, Block var2) {
      return this.cQS.j(var1, var2);
   }

   public boolean e(Player var1, Location var2) {
      return this.cQS.e(var1, var2);
   }

   public boolean l(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cQR.l(var1, var2, var3, var4, var5, var6);
   }

   public boolean m(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cQR.m(var1, var2, var3, var4, var5, var6);
   }

   public boolean v(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cQR.v(var1, var2, var3, var4, var5, var6);
   }

   public boolean a(ud var1, Player var2, EnderCrystal var3, Player var4, qQ var5, sR var6, long var7) {
      return this.cQR.a(var1, var2, var3, var4, var5, var6, var7);
   }

   public boolean o(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cQR.o(var1, var2, var3, var4, var5, var6);
   }

   public void f(Player var1, Player var2, qQ var3, sR var4, long var5) {
      this.cQS.f(var1, var2, var3, var4, var5);
   }

   public boolean x(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQS.x(var1, var2, var3, var4, var5);
   }

   public boolean g(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQS.g(var1, var2, var3, var4, var5);
   }

   public boolean y(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQS.y(var1, var2, var3, var4, var5);
   }

   public boolean z(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQS.z(var1, var2, var3, var4, var5);
   }

   public boolean h(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQS.h(var1, var2, var3, var4, var5);
   }

   public boolean a(Player var1, Player var2, qQ var3, EnderCrystal var4, sR var5, long var6) {
      return this.cQS.a(var1, var2, var3, var4, var5, var6);
   }

   public boolean i(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQS.i(var1, var2, var3, var4, var5);
   }

   public boolean ao(double var1) {
      return this.cQS.ao(var1);
   }

   public boolean aa(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQS.aa(var1, var2, var3, var4, var5);
   }

   public boolean ab(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQS.ab(var1, var2, var3, var4, var5);
   }

   public boolean ac(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQS.ac(var1, var2, var3, var4, var5);
   }

   public sc n(ud var1, Player var2, Player var3, qQ var4, sR var5, long var6) {
      return this.cQS.n(var1, var2, var3, var4, var5, var6);
   }

   public sc k(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQS.k(var1, var2, var3, var4, var5);
   }

   public boolean m(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQS.m(var1, var2, var3, var4, var5);
   }

   public boolean n(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQS.n(var1, var2, var3, var4, var5);
   }

   public boolean o(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQS.o(var1, var2, var3, var4, var5);
   }

   public boolean q(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQS.q(var1, var2, var3, var4, var5);
   }

   public boolean r(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQS.r(var1, var2, var3, var4, var5);
   }

   public boolean p(Player var1, Player var2, qQ var3, sR var4, long var5) {
      return this.cQS.p(var1, var2, var3, var4, var5);
   }

   public boolean e(Player var1, Player var2, sR var3, long var4, boolean var6) {
      return this.cQS.e(var1, var2, var3, var4, var6);
   }
}
