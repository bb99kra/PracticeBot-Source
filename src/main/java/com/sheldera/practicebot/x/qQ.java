package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Map.Entry;
import java.util.logging.Logger;

public class qQ {
   private static final List<String> cLk = Arrays.asList("EASY", "MEDIUM", "HARD", "PRO");
   private qT cLl = qT.MEDIUM;
   private String cLm = null;
   private double aggressionWeight = 1.3;
   private double riskWeight = 1.5;
   private boolean usePearls = true;
   private boolean useMace = false;
   private boolean useGoldenApples = false;
   private boolean placeObsidian = true;
   private boolean breakBlocks = false;
   private boolean strafingEnabled = true;
   private boolean anchoringMode = false;
   private double healThreshold = 0.4;
   private double lowHpCrystalLethalReserve = 0.0;
   private long pearlCooldownMs = 1800L;
   private double cLn = 100.0;
   private long cLo = 500L;
   private long cLp = 450L;
   private long cLq = 500L;
   private long cLr = 500L;
   private long cLs = 450L;
   private long cLt = 450L;
   private long cLu = 800L;
   private int cLv = 0;
   private long cLw = 0L;
   private long cLx = 0L;
   private int cLy = 0;
   private long cLz = 0L;
   private long cLA = 0L;
   private int cLB = 0;
   private static Map<String, qS> cLC = new LinkedHashMap<>();
   private static volatile boolean cLD = false;
   private static final Logger cLE = Logger.getLogger("PracticeBot");

   public static void f(Map<String, qS> var0) {
      if (var0 != null && !var0.isEmpty()) {
         cLC.clear();
         cLC.putAll(var0);
         cLD = true;
         cLE.fine("Loaded " + cLC.size() + " CPVP difficulty levels from config");

         for (Entry var2 : cLC.entrySet()) {
            cLE.fine("  - " + (String)var2.getKey() + ": " + var2.getValue());
         }
      }
   }

   public static boolean Hq() {
      return cLD;
   }

   public static Set<String> Hr() {
      return new LinkedHashSet<>(cLC.keySet());
   }

   public static boolean dN(String var0) {
      return cLC.containsKey(var0.toUpperCase());
   }

   public static qS dO(String var0) {
      return cLC.get(var0.toUpperCase());
   }

   public qQ() {
      this.dQ("MEDIUM");
   }

   public qQ(qQ var1) {
      if (var1 != null) {
         this.cLl = var1.cLl;
         this.cLm = var1.cLm;
         this.aggressionWeight = var1.aggressionWeight;
         this.riskWeight = var1.riskWeight;
         this.usePearls = var1.usePearls;
         this.useMace = var1.useMace;
         this.useGoldenApples = var1.useGoldenApples;
         this.placeObsidian = var1.placeObsidian;
         this.breakBlocks = var1.breakBlocks;
         this.strafingEnabled = var1.strafingEnabled;
         this.anchoringMode = var1.anchoringMode;
         this.healThreshold = var1.healThreshold;
         this.lowHpCrystalLethalReserve = var1.lowHpCrystalLethalReserve;
         this.pearlCooldownMs = var1.pearlCooldownMs;
         this.cLn = var1.cLn;
         this.cLo = var1.cLo;
         this.cLp = var1.cLp;
         this.cLq = var1.cLq;
         this.cLr = var1.cLr;
         this.cLs = var1.cLs;
         this.cLt = var1.cLt;
         this.cLu = var1.cLu;
         this.cLv = var1.cLv;
         this.cLw = var1.cLw;
         this.cLx = var1.cLx;
         this.cLy = var1.cLy;
         this.cLz = var1.cLz;
         this.cLA = var1.cLA;
         this.cLB = var1.cLB;
      }
   }

   public qT Hs() {
      return this.cLl;
   }

   public String Ht() {
      return this.cLl == qT.CUSTOM && this.cLm != null ? this.cLm : this.cLl.name();
   }

   public void a(qT var1) {
      this.cLl = var1;
      this.cLm = null;
      this.dQ(var1.name());
   }

   public void dP(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         String var2 = var1.toUpperCase();

         try {
            qT var3 = qT.valueOf(var2);
            if (var3 != qT.CUSTOM) {
               this.cLl = var3;
               this.cLm = null;
               this.dQ(var2);
               return;
            }
         } catch (IllegalArgumentException var4) {
         }

         if (cLC.containsKey(var2)) {
            this.cLl = qT.CUSTOM;
            this.cLm = var2;
            this.dQ(var2);
         } else {
            this.a(qT.EASY);
         }
      } else {
         this.a(qT.EASY);
      }
   }

   public void Hu() {
      ArrayList var1 = new ArrayList();

      for (String var3 : cLk) {
         if (cLC.containsKey(var3)) {
            var1.add(var3);
         }
      }

      for (String var8 : cLC.keySet()) {
         if (!cLk.contains(var8)) {
            var1.add(var8);
         }
      }

      if (var1.isEmpty()) {
         var1.add("EASY");
      }

      String var7 = this.Ht();
      int var9 = var1.indexOf(var7);
      if (var9 == -1) {
         var9 = 0;
      }

      int var4 = (var9 + 1) % var1.size();
      String var5 = (String)var1.get(var4);
      this.dP(var5);
   }

   public double Hv() {
      return this.aggressionWeight;
   }

   public void ai(double var1) {
      this.aggressionWeight = Math.max(0.5, Math.min(2.5, var1));
   }

   public double Hw() {
      return this.riskWeight;
   }

   public boolean Hx() {
      return this.usePearls;
   }

   public void G(boolean var1) {
      this.usePearls = var1;
   }

   public boolean Hy() {
      return this.useMace;
   }

   public void H(boolean var1) {
      this.useMace = var1;
   }

   public boolean Hz() {
      return this.useGoldenApples;
   }

   public void I(boolean var1) {
      this.useGoldenApples = var1;
   }

   public boolean HA() {
      return this.placeObsidian;
   }

   public void J(boolean var1) {
      this.placeObsidian = var1;
   }

   public boolean HB() {
      return this.breakBlocks;
   }

   public void K(boolean var1) {
      this.breakBlocks = var1;
   }

   public boolean HC() {
      return this.strafingEnabled;
   }

   public void L(boolean var1) {
      this.strafingEnabled = var1;
   }

   public boolean HD() {
      return this.anchoringMode;
   }

   public void M(boolean var1) {
      this.anchoringMode = var1;
   }

   public double HE() {
      return this.healThreshold;
   }

   public void aj(double var1) {
      this.healThreshold = Math.max(0.2, Math.min(0.8, var1));
   }

   public double HF() {
      return 0.0;
   }

   public void ak(double var1) {
      this.lowHpCrystalLethalReserve = 0.0;
   }

   public long HG() {
      return this.pearlCooldownMs;
   }

   public void bn(long var1) {
      this.pearlCooldownMs = Math.max(1000L, Math.min(3000L, var1));
   }

   public double HH() {
      return this.cLn;
   }

   public void al(double var1) {
      this.cLn = Math.max(1.0, Math.min(360.0, var1));
   }

   public long HI() {
      return this.cLr;
   }

   public long HJ() {
      return this.cLq;
   }

   public long HK() {
      return this.cLr;
   }

   public void bo(long var1) {
      this.w(var1, var1);
   }

   public void w(long var1, long var3) {
      long var5 = Math.max(1L, Math.min(var1, var3));
      long var7 = Math.max(1L, Math.max(var1, var3));
      this.cLq = var5;
      this.cLr = var7;
      this.cLo = var7;
   }

   public long HL() {
      return this.cLt;
   }

   public long HM() {
      return this.cLs;
   }

   public long HN() {
      return this.cLt;
   }

   public void bp(long var1) {
      this.x(var1, var1);
   }

   public void x(long var1, long var3) {
      long var5 = Math.max(1L, Math.min(var1, var3));
      long var7 = Math.max(1L, Math.max(var1, var3));
      this.cLs = var5;
      this.cLt = var7;
      this.cLp = var7;
   }

   public long a(Random var1) {
      return this.a(var1, this.cLq, this.cLr);
   }

   public long b(Random var1) {
      return this.a(var1, this.cLs, this.cLt);
   }

   private long a(Random var1, long var2, long var4) {
      long var6 = Math.max(1L, Math.min(var2, var4));
      long var8 = Math.max(1L, Math.max(var2, var4));
      if (var8 <= var6) {
         return var6;
      } else {
         Random var10 = var1 == null ? new Random() : var1;
         long var11 = var8 - var6 + 1L;
         return var6 + Math.floorMod(var10.nextLong(), var11);
      }
   }

   private long b(Random var1, long var2, long var4) {
      long var6 = Math.max(0L, Math.min(var2, var4));
      long var8 = Math.max(0L, Math.max(var2, var4));
      if (var8 <= var6) {
         return var6;
      } else {
         Random var10 = var1 == null ? new Random() : var1;
         long var11 = var8 - var6 + 1L;
         return var6 + Math.floorMod(var10.nextLong(), var11);
      }
   }

   public void cH(int var1) {
      this.cLv = cK(var1);
   }

   public void y(long var1, long var3) {
      this.cLw = aa(var1, var3);
      this.cLx = ab(var1, var3);
   }

   public void cI(int var1) {
      this.cLy = cK(var1);
   }

   public void z(long var1, long var3) {
      this.cLz = aa(var1, var3);
      this.cLA = ab(var1, var3);
   }

   public void cJ(int var1) {
      this.cLB = cK(var1);
   }

   private static int cK(int var0) {
      return Math.max(0, Math.min(100, var0));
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

   public int HO() {
      return this.cLv;
   }

   public long HP() {
      return this.cLw;
   }

   public long HQ() {
      return this.cLx;
   }

   public long c(Random var1) {
      return this.b(var1, this.cLw, this.cLx);
   }

   public int HR() {
      return this.cLy;
   }

   public long HS() {
      return this.cLz;
   }

   public long HT() {
      return this.cLA;
   }

   public long d(Random var1) {
      return this.b(var1, this.cLz, this.cLA);
   }

   public int HU() {
      return this.cLB;
   }

   public boolean HV() {
      return this.cLv > 0 || this.cLy > 0 || this.cLB > 0;
   }

   public long HW() {
      return this.cLu;
   }

   public void bq(long var1) {
      this.cLu = Math.max(100L, var1);
   }

   public void HX() {
      this.cLl = qT.MEDIUM;
      this.cLm = null;
      this.dQ("MEDIUM");
      this.usePearls = true;
      this.useMace = false;
      this.useGoldenApples = false;
      this.placeObsidian = true;
      this.breakBlocks = false;
      this.strafingEnabled = true;
      this.anchoringMode = false;
      this.healThreshold = 0.4;
      this.lowHpCrystalLethalReserve = 0.0;
      this.pearlCooldownMs = 1800L;
      this.cLn = 100.0;
   }

   public void a(qR var1) {
      if (var1 != null) {
         this.dP(var1.skillLevel);
         this.usePearls = var1.usePearls;
         this.useMace = var1.useMace;
         this.useGoldenApples = var1.useGoldenApples;
         this.placeObsidian = var1.placeObsidian;
         this.breakBlocks = var1.breakBlocks;
         this.strafingEnabled = var1.strafingEnabled;
         this.anchoringMode = var1.anchoringMode;
         this.healThreshold = var1.healThreshold;
         this.ak(var1.lowHpCrystalLethalReserve);
         this.bn(var1.pearlCooldownMs);
         this.al(var1.cLn);
      }
   }

   private void dQ(String var1) {
      qS var2 = cLC.get(var1.toUpperCase());
      if (var2 != null) {
         this.aggressionWeight = var2.cLF;
         this.riskWeight = var2.cLG;
         this.cLq = var2.cLJ;
         this.cLr = var2.cLK;
         this.cLs = var2.cLL;
         this.cLt = var2.cLM;
         this.cLo = var2.cLK;
         this.cLp = var2.cLM;
         this.cLu = var2.cLN;
         this.cLv = var2.cLO;
         this.cLw = var2.cLP;
         this.cLx = var2.cLQ;
         this.cLy = var2.cLR;
         this.cLz = var2.cLS;
         this.cLA = var2.cLT;
         this.cLB = var2.cLU;
      } else {
         this.aggressionWeight = 1.3;
         this.riskWeight = 1.0;
         this.w(120L, 190L);
         this.x(80L, 135L);
         this.cLu = 600L;
         this.cLv = 14;
         this.cLw = 70L;
         this.cLx = 160L;
         this.cLy = 7;
         this.cLz = 90L;
         this.cLA = 210L;
         this.cLB = 18;
      }
   }

   static {
      cLC.put("EASY", new qS(0.7, 1.5, 220L, 320L, 130L, 190L, 800L, 35, 180L, 380L, 18, 160L, 360L, 45));
      cLC.put("MEDIUM", new qS(1.3, 1.0, 120L, 190L, 80L, 135L, 600L, 14, 70L, 160L, 7, 90L, 210L, 18));
      cLC.put("HARD", new qS(1.5, 0.8, 15L, 35L, 13L, 45L, 500L, 4, 20L, 55L, 2, 40L, 90L, 5));
      cLC.put("PRO", new qS(2.0, 0.5, 3L, 14L, 2L, 18L, 500L, 0, 0L, 0L, 0, 0L, 0L, 0));
   }
}
