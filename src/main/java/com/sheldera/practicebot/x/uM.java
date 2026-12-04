package com.sheldera.practicebot.x;

public final class uM {
   private final boolean dsa;
   private final String dsb;
   private final double dsc;
   private final boolean dsd;
   private final boolean dse;
   private final boolean dsf;
   private final boolean dsg;
   private final boolean dsh;
   private final boolean dsi;
   private final boolean dsj;
   private final double dsk;
   private final double dsl;
   private final long dsm;
   private final double dsn;
   private final long dso;
   private final long dsp;
   private final long dsq;
   private final long dsr;
   private final long dss;
   private final int dst;
   private final long dsu;
   private final long dsv;
   private final int dsw;
   private final long dsx;
   private final long dsy;
   private final int dsz;

   public uM(
      boolean var1,
      String var2,
      double var3,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      double var12,
      double var14,
      long var16
   ) {
      this(
         var1,
         var2,
         var3,
         var5,
         var6,
         var7,
         var8,
         var9,
         var10,
         var11,
         var12,
         var14,
         var16,
         100.0,
         220L,
         320L,
         130L,
         190L,
         800L,
         35,
         180L,
         380L,
         18,
         160L,
         360L,
         45
      );
   }

   public uM(
      boolean var1,
      String var2,
      double var3,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      double var12,
      double var14,
      long var16,
      long var18,
      long var20,
      long var22,
      long var24,
      long var26,
      int var28,
      long var29,
      long var31,
      int var33,
      long var34,
      long var36,
      int var38
   ) {
      this(
         var1,
         var2,
         var3,
         var5,
         var6,
         var7,
         var8,
         var9,
         var10,
         var11,
         var12,
         var14,
         var16,
         100.0,
         var18,
         var20,
         var22,
         var24,
         var26,
         var28,
         var29,
         var31,
         var33,
         var34,
         var36,
         var38
      );
   }

   public uM(
      boolean var1,
      String var2,
      double var3,
      boolean var5,
      boolean var6,
      boolean var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      double var12,
      double var14,
      long var16,
      double var18,
      long var20,
      long var22,
      long var24,
      long var26,
      long var28,
      int var30,
      long var31,
      long var33,
      int var35,
      long var36,
      long var38,
      int var40
   ) {
      this.dsa = var1;
      this.dsb = var2;
      this.dsc = var3;
      this.dsd = var5;
      this.dse = var6;
      this.dsf = var7;
      this.dsg = var8;
      this.dsh = var9;
      this.dsi = var10;
      this.dsj = var11;
      this.dsk = var12;
      this.dsl = var14;
      this.dsm = var16;
      this.dsn = Math.max(1.0, Math.min(360.0, var18));
      this.dso = ac(var20, var22);
      this.dsp = ad(var20, var22);
      this.dsq = ac(var24, var26);
      this.dsr = ad(var24, var26);
      this.dss = Math.max(100L, var28);
      this.dst = cK(var30);
      this.dsu = aa(var31, var33);
      this.dsv = ab(var31, var33);
      this.dsw = cK(var35);
      this.dsx = aa(var36, var38);
      this.dsy = ab(var36, var38);
      this.dsz = cK(var40);
   }

   public uM(uM var1) {
      this(
         var1.dsa,
         var1.dsb,
         var1.dsc,
         var1.dsd,
         var1.dse,
         var1.dsf,
         var1.dsg,
         var1.dsh,
         var1.dsi,
         var1.dsj,
         var1.dsk,
         var1.dsl,
         var1.dsm,
         var1.dsn,
         var1.dso,
         var1.dsp,
         var1.dsq,
         var1.dsr,
         var1.dss,
         var1.dst,
         var1.dsu,
         var1.dsv,
         var1.dsw,
         var1.dsx,
         var1.dsy,
         var1.dsz
      );
   }

   private static long ac(long var0, long var2) {
      long var4 = Math.max(1L, var0);
      long var6 = Math.max(1L, var2);
      return Math.min(var4, var6);
   }

   private static long ad(long var0, long var2) {
      long var4 = Math.max(1L, var0);
      long var6 = Math.max(1L, var2);
      return Math.max(var4, var6);
   }

   private static long aa(long var0, long var2) {
      long var4 = Math.max(0L, var0);
      long var6 = Math.max(0L, var2);
      return Math.min(var4, var6);
   }

   private static long ab(long var0, long var2) {
      long var4 = Math.max(0L, var0);
      long var6 = Math.max(0L, var2);
      return Math.max(var4, var6);
   }

   private static int cK(int var0) {
      return Math.max(0, Math.min(100, var0));
   }

   public boolean isEnabled() {
      return this.dsa;
   }

   public String PR() {
      return this.dsb;
   }

   public double Hv() {
      return this.dsc;
   }

   public boolean Hx() {
      return this.dsd;
   }

   public boolean Hy() {
      return this.dse;
   }

   public boolean Hz() {
      return this.dsf;
   }

   public boolean HA() {
      return this.dsg;
   }

   public boolean HB() {
      return this.dsh;
   }

   public boolean HC() {
      return this.dsi;
   }

   public boolean HD() {
      return this.dsj;
   }

   public double HE() {
      return this.dsk;
   }

   public double HF() {
      return this.dsl;
   }

   public long HG() {
      return this.dsm;
   }

   public double HH() {
      return this.dsn;
   }

   public long HJ() {
      return this.dso;
   }

   public long HK() {
      return this.dsp;
   }

   public long HM() {
      return this.dsq;
   }

   public long HN() {
      return this.dsr;
   }

   public long HW() {
      return this.dss;
   }

   public int HO() {
      return this.dst;
   }

   public long HP() {
      return this.dsu;
   }

   public long HQ() {
      return this.dsv;
   }

   public int HR() {
      return this.dsw;
   }

   public long HS() {
      return this.dsx;
   }

   public long HT() {
      return this.dsy;
   }

   public int HU() {
      return this.dsz;
   }
}
