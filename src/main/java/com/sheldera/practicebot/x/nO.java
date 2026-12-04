package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public class nO {
   private static final String che = nL.h("rRLm37rP8lKOV1UNzyeipyqCa0XQY96TFUKezGVe1H1hsVUh4QPY+/qYRx3NW2oxV/D92Q/C16k+71uk8A==", 892103552);
   private static final int chf = 10000;
   private static final int chg = 1440;
   private static final int chh = 10;
   private final JavaPlugin chi;
   private FileConfiguration chj;
   private long chk = 0L;
   private qR chl;
   private Map<String, qS> chm;
   private int chn;
   private boolean cho;
   private int chp;
   private int chq;
   private int chr;
   private int chs;
   private int cht;
   private int chu;
   private int chv;
   private int chw;
   private int chx;
   private int chy;

   public nO(JavaPlugin var1) {
      this.chi = var1;
   }

   private void cj(String var1) {
      if (this.chi instanceof PracticeBotPlugin var2) {
         var2.cj(var1);
      }
   }

   public void rJ() {
      this.chi.saveDefaultConfig();
      wd.c(this.chi);
      this.chi.reloadConfig();
      this.chj = this.chi.getConfig();
      this.xg();
      this.xf();
      this.chk++;
      this.xh();
      this.xi();
   }

   private void xf() {
      this.chn = Math.max(1, this.chj.getInt(chz, 1));
      this.cho = this.chj.getBoolean(chA, true);
      this.chp = Math.max(1, this.chj.getInt(chB, 10));
      this.chq = Math.max(this.chp, this.chj.getInt(chC, 20));
      this.chr = Math.max(this.chq, this.chj.getInt(chD, 35));
      this.chs = Math.max(1, this.chj.getInt(chE, 3));
      this.cht = Math.max(1, this.chj.getInt(chF, 4));
      this.chu = Math.max(1, this.chj.getInt(chG, 6));
      this.chv = Math.max(1, Math.min(4, this.chj.getInt(chH, 3)));
      this.chw = Math.max(1, Math.min(4, this.chj.getInt(chI, 2)));
      this.chx = Math.max(50, Math.min(1000, this.chj.getInt(chJ, 250)));
      this.chy = Math.max(this.chx, Math.min(3500, this.chj.getInt(chK, 1200)));
   }

   private void xg() {
      boolean var1 = false;
      String[] var2 = new String[]{chL, chM, chN, chO, chP, chQ};

      for (String var6 : var2) {
         if (this.chj.isSet(var6)) {
            this.chj.set(var6, null);
            var1 = true;
         }
      }

      if (var1) {
         this.chi.saveConfig();
         this.chi.reloadConfig();
         this.chj = this.chi.getConfig();
      }
   }

   private void xh() {
      if (this.xn() <= 0.0) {
         this.chi.getLogger().warning(chR);
      }

      if (this.xV() < 1) {
         this.chi.getLogger().warning(chS);
      }

      if (this.ye() <= 0.0 || this.yf() <= 0.0 || this.yg() <= 0.0 || this.yh() <= 0.0) {
         this.chi.getLogger().warning(chT);
      }
   }

   private void xi() {
      this.cj(chU);
      this.chl = new qR();
      this.chl.skillLevel = this.chj.getString(chV, chW);
      this.chl.aggressionWeight = this.chj.getDouble(chX, 1.3);
      this.chl.usePearls = this.chj.getBoolean(chY, true);
      this.chl.useMace = this.chj.getBoolean(chZ, false);
      this.chl.useGoldenApples = this.chj.getBoolean(cia, false);
      this.chl.placeObsidian = this.chj.getBoolean(cib, true);
      this.chl.breakBlocks = false;
      this.chl.strafingEnabled = this.chj.getBoolean(cic, true);
      this.chl.anchoringMode = this.chj.getBoolean(cid, false);
      this.chl.healThreshold = this.chj.getDouble(cie, 0.4);
      this.chl.lowHpCrystalLethalReserve = this.chj.getDouble(cif, 0.05);
      this.chl.pearlCooldownMs = this.chj.getLong(cig, 1800L);
      this.chl.cLn = Math.max(1.0, Math.min(360.0, this.chj.getDouble(cih, 100.0)));
      this.cj("CPVP defaults: skill=" + this.chl.skillLevel);
      this.chm = new LinkedHashMap<>();
      if (this.chj.isConfigurationSection(cii)) {
         Set var1 = this.chj.getConfigurationSection(cii).getKeys(false);
         this.cj("Found " + var1.size() + " difficulty levels in config");

         for (String var3 : var1) {
            String var4 = "cpvp.difficulty-levels." + var3;
            double var5 = this.chj.getDouble(var4 + ".aggression-weight", 1.0);
            double var7 = this.d(var3, var5);
            long var9 = this.chj.getLong(var4 + ".place-delay-ms", 200L);
            long var11 = this.chj.getLong(var4 + ".break-delay-ms", 160L);
            long var13 = this.chj.getLong(var4 + ".place-delay-min-ms", var9);
            long var15 = this.chj.getLong(var4 + ".place-delay-max-ms", var9);
            long var17 = this.chj.getLong(var4 + ".break-delay-min-ms", var11);
            long var19 = this.chj.getLong(var4 + ".break-delay-max-ms", var11);
            long var21 = this.chj.getLong(var4 + ".sword-delay-ms", 600L);
            int var23 = this.chj.getInt(var4 + ".reaction-hesitation-chance-percent", this.ck(var3));
            long var24 = this.chj.getLong(var4 + ".reaction-hesitation-min-ms", this.cl(var3));
            long var26 = this.chj.getLong(var4 + ".reaction-hesitation-max-ms", this.cm(var3));
            int var28 = this.chj.getInt(var4 + ".crystal-miss-chance-percent", this.cn(var3));
            long var29 = this.chj.getLong(var4 + ".crystal-miss-min-ms", this.co(var3));
            long var31 = this.chj.getLong(var4 + ".crystal-miss-max-ms", this.cp(var3));
            int var33 = this.chj.getInt(var4 + ".non-urgent-pearl-restraint-chance-percent", this.cq(var3));
            qS var34 = new qS(var5, var7, var13, var15, var17, var19, var21, var23, var24, var26, var28, var29, var31, var33);
            this.chm.put(var3.toUpperCase(), var34);
            this.cj(
               "  Loaded level "
                  + var3
                  + ": place="
                  + var34.cLJ
                  + "-"
                  + var34.cLK
                  + "ms, break="
                  + var34.cLL
                  + "-"
                  + var34.cLM
                  + "ms, reaction="
                  + var34.cLO
                  + "%, miss="
                  + var34.cLR
                  + "%, pearl-restraint="
                  + var34.cLU
                  + "%"
            );
         }
      } else {
         this.chi.getLogger().warning(cij);
      }

      if (this.chm.isEmpty()) {
         this.chi.getLogger().warning(cik);
         this.chm.put(cil, new qS(0.7, 1.5, 220L, 320L, 130L, 190L, 800L, 35, 180L, 380L, 18, 160L, 360L, 45));
         this.chm.put(chW, new qS(1.3, 1.0, 120L, 190L, 80L, 135L, 600L, 14, 70L, 160L, 7, 90L, 210L, 18));
         this.chm.put(cim, new qS(1.5, 0.8, 15L, 35L, 13L, 45L, 500L, 4, 20L, 55L, 2, 40L, 90L, 5));
         this.chm.put(cin, new qS(2.0, 0.5, 3L, 14L, 2L, 18L, 500L, 0, 0L, 0L, 0, 0L, 0L, 0));
      }

      qQ.f(this.chm);
      this.cj("CPVP config loaded successfully with " + this.chm.size() + " difficulty levels");
   }

   private int ck(String var1) {
      String var2 = var1 == null ? "" : var1.toUpperCase();

      return switch (var2) {
         case cil -> 35;
         case chW -> 14;
         case cim -> 4;
         default -> 0;
      };
   }

   private long cl(String var1) {
      String var2 = var1 == null ? "" : var1.toUpperCase();

      return switch (var2) {
         case cil -> 180L;
         case chW -> 70L;
         case cim -> 20L;
         default -> 0L;
      };
   }

   private long cm(String var1) {
      String var2 = var1 == null ? "" : var1.toUpperCase();

      return switch (var2) {
         case cil -> 380L;
         case chW -> 160L;
         case cim -> 55L;
         default -> 0L;
      };
   }

   private int cn(String var1) {
      String var2 = var1 == null ? "" : var1.toUpperCase();

      return switch (var2) {
         case cil -> 18;
         case chW -> 7;
         case cim -> 2;
         default -> 0;
      };
   }

   private long co(String var1) {
      String var2 = var1 == null ? "" : var1.toUpperCase();

      return switch (var2) {
         case cil -> 160L;
         case chW -> 90L;
         case cim -> 40L;
         default -> 0L;
      };
   }

   private long cp(String var1) {
      String var2 = var1 == null ? "" : var1.toUpperCase();

      return switch (var2) {
         case cil -> 360L;
         case chW -> 210L;
         case cim -> 90L;
         default -> 0L;
      };
   }

   private int cq(String var1) {
      String var2 = var1 == null ? "" : var1.toUpperCase();

      return switch (var2) {
         case cil -> 45;
         case chW -> 18;
         case cim -> 5;
         default -> 0;
      };
   }

   private double d(String var1, double var2) {
      if (var1 != null) {
         String var4 = var1.toUpperCase();
         switch (var4) {
            case cil:
               return 1.5;
            case chW:
               return 1.0;
            case cim:
               return 0.8;
            case cin:
               return 0.5;
         }
      }

      return Math.max(0.5, Math.min(1.5, 2.0 - var2 * 0.6));
   }

   public qR xj() {
      return this.chl;
   }

   public Map<String, qS> xk() {
      return this.chm;
   }

   public qS cr(String var1) {
      return this.chm == null ? null : this.chm.get(var1.toUpperCase());
   }

   public FileConfiguration xl() {
      return this.chj;
   }

   public long xm() {
      return this.chk;
   }

   public synchronized void h(String var1, Object var2) {
      if (var1 != null && !var1.isBlank()) {
         this.chj.set(var1, var2);
         this.chi.saveConfig();
         this.chk++;
         if (var1.startsWith(cip)) {
            this.xi();
         }
      } else {
         throw new IllegalArgumentException(cio);
      }
   }

   public double xn() {
      return Math.max(1.0, this.chj.getDouble(ciq, 40.0));
   }

   public boolean xo() {
      return this.chj.getBoolean(cir, true);
   }

   public boolean xp() {
      return this.chj.getBoolean(cis, false);
   }

   public boolean xq() {
      return this.chj.getBoolean(cit, false);
   }

   public String xr() {
      return this.chj.getString(ciu, "");
   }

   public boolean xs() {
      return this.chj.getBoolean(civ, true);
   }

   public boolean xt() {
      return this.chj.getBoolean(ciw, true);
   }

   public boolean xu() {
      return this.chj.getBoolean(cix, false);
   }

   public String xv() {
      String var1 = this.chj.getString(ciy, ciz);
      if (var1 == null) {
         return ciz;
      } else {
         String var2 = var1.trim().toUpperCase(Locale.ROOT);

         return switch (var2) {
            case ciA, ciB -> var1.trim().toUpperCase(Locale.ROOT);
            default -> ciz;
         };
      }
   }

   public int xw() {
      String var1 = this.chj.getString(ciC, ciD);
      String var2 = var1 == null ? "" : var1.trim();
      if (var2.startsWith(ciE)) {
         var2 = var2.substring(1);
      }

      if (var2.length() != 6) {
         return 16777215;
      } else {
         try {
            return Integer.parseInt(var2, 16);
         } catch (NumberFormatException var4) {
            return 16777215;
         }
      }
   }

   public int xx() {
      return Math.max(0, Math.min(255, this.chj.getInt(ciF, 255)));
   }

   public String xy() {
      String var1 = this.chj.getString(ciG, ciH);
      if (var1 == null) {
         return ciH;
      } else {
         String var2 = var1.trim().toUpperCase(Locale.ROOT);

         return switch (var2) {
            case ciI, ciJ, ciK -> var1.trim().toUpperCase(Locale.ROOT);
            default -> ciH;
         };
      }
   }

   public float xz() {
      return (float)Math.max(0.25, Math.min(4.0, this.chj.getDouble(ciL, 1.0)));
   }

   public float xA() {
      return (float)Math.max(-2.0, Math.min(8.0, this.chj.getDouble(ciM, 0.25)));
   }

   public float xB() {
      double var1 = Math.max(1.0, Math.min(1024.0, this.chj.getDouble(ciN, 60.0)));
      return (float)(var1 / 64.0);
   }

   public int xC() {
      return Math.max(20, Math.min(1000, this.chj.getInt(ciO, 200)));
   }

   public long xD() {
      return Math.max(1L, Math.min(20L, this.chj.getLong(ciP, 10L)));
   }

   public int z1(boolean var1) {
      String var2 = var1 ? ciQ : ciR;
      return Math.max(0, Math.min(255, this.chj.getInt(var2, var1 ? 70 : 255)));
   }

   public String xE() {
      return this.chj.getString(ciS, ciT);
   }

   public boolean xF() {
      return this.chj.getBoolean(ciU, true);
   }

   public boolean xG() {
      return ciV.equalsIgnoreCase(this.chj.getString(ciW, ciX));
   }

   public int xH() {
      return Math.max(0, Math.min(2, this.chj.getInt(ciY, 0)));
   }

   public String xI() {
      return this.chj.getString(ciZ, cja);
   }

   public boolean xJ() {
      return this.chj.getBoolean(cjb, true);
   }

   public boolean xK() {
      return this.chj.getBoolean(cjc, true);
   }

   public boolean xL() {
      return this.chj.getBoolean(cjd, true);
   }

   public List<String> xM() {
      return this.chj.getStringList(cje);
   }

   public boolean xN() {
      return this.chj.getBoolean(cjf, true);
   }

   public List<String> xO() {
      List var1 = this.chj.getStringList(cjg);
      return var1.isEmpty() ? List.of(cjh, cji, cjj, cjk) : List.copyOf(var1);
   }

   public boolean cs(String var1) {
      if (var1 == null) {
         return false;
      } else {
         for (String var4 : this.xM()) {
            if (var4.equalsIgnoreCase(var1)) {
               return true;
            }
         }

         return false;
      }
   }

   public boolean xP() {
      return this.chj.getBoolean(cjl, true);
   }

   public boolean xQ() {
      return this.chj.getBoolean(cjm, false);
   }

   public boolean xR() {
      return this.chj.getBoolean(cjn, false);
   }

   public boolean xS() {
      return this.chj.getBoolean(cjo, false);
   }

   public boolean xT() {
      return this.chj.getBoolean(cjp, false);
   }

   public boolean xU() {
      return this.chj.getBoolean(cjq, false);
   }

   public int xV() {
      return this.chn;
   }

   public double xW() {
      return Math.max(1.0, this.chj.getDouble(cjr, 6.0));
   }

   public boolean xX() {
      return this.chj.getBoolean(cjs, true);
   }

   public int xY() {
      return Math.max(0, Math.min(30, this.chj.getInt(cjt, 5)));
   }

   public int xZ() {
      return Math.max(0, Math.min(30, this.chj.getInt(cju, 3)));
   }

   public boolean ya() {
      return this.chj.getBoolean(cjv, true);
   }

   public String yb() {
      return this.chj.getString(cjw, cjx);
   }

   public double yc() {
      return Math.max(0.0, Math.min(2.0, this.chj.getDouble(cjy, 0.45)));
   }

   public double yd() {
      return Math.max(0.5, Math.min(2.0, this.chj.getDouble(cjz, 0.92)));
   }

   public double ye() {
      return Math.max(0.5, this.chj.getDouble(cjA, 2.0));
   }

   public double yf() {
      return Math.max(0.5, this.chj.getDouble(cjB, 3.0));
   }

   public double yg() {
      return Math.max(0.5, this.chj.getDouble(cjC, 3.5));
   }

   public double yh() {
      return Math.max(0.5, this.chj.getDouble(cjD, 4.0));
   }

   public float yi() {
      return (float)Math.max(0.1, this.chj.getDouble(cjE, 1.0));
   }

   public float yj() {
      return (float)Math.max(0.1, this.chj.getDouble(cjF, 1.2));
   }

   public float yk() {
      return (float)Math.max(0.1, this.chj.getDouble(cjG, 1.4));
   }

   public double yl() {
      return this.chj.getDouble(cjH, 0.16);
   }

   public double ym() {
      return this.chj.getDouble(cjI, 0.2);
   }

   public double yn() {
      return this.chj.getDouble(cjJ, 0.24);
   }

   public long yo() {
      return this.chj.getLong(cjK, 800L);
   }

   public long yp() {
      return this.chj.getLong(cjL, 550L);
   }

   public long yq() {
      return this.chj.getLong(cjM, 350L);
   }

   public double yr() {
      return this.chj.getDouble(cjN, 0.1);
   }

   public double ys() {
      return this.chj.getDouble(cjO, 0.13);
   }

   public double yt() {
      return this.chj.getDouble(cjP, 0.16);
   }

   public long yu() {
      return this.chj.getLong(cjQ, 700L);
   }

   public long yv() {
      return this.chj.getLong(cjR, 500L);
   }

   public long yw() {
      return this.chj.getLong(cjS, 350L);
   }

   public double yx() {
      return this.chj.getDouble(cjT, 0.16);
   }

   public double yy() {
      return this.chj.getDouble(cjU, 0.2);
   }

   public double yz() {
      return this.chj.getDouble(cjV, 0.24);
   }

   public long yA() {
      return Math.max(0L, this.chj.getLong(cjW, 5000L));
   }

   public boolean yB() {
      return this.chj.getBoolean(cjX, true);
   }

   public long yC() {
      double var1 = this.chj.getDouble(cjY, 5.0);
      return Math.max(0L, Math.round(var1 * 1000.0));
   }

   public boolean yD() {
      return this.chj.getBoolean(cjZ, false);
   }

   public boolean yE() {
      return this.chj.getBoolean(cka, false);
   }

   public boolean b(nN var1) {
      return this.chj.getBoolean(this.d(var1) + ".breakable", true);
   }

   public boolean c(nN var1) {
      boolean var2 = var1 != nN.MACE;
      return this.chj.getBoolean(this.d(var1) + ".unbreaking-3", var2);
   }

   private String d(nN var1) {
      nN var2 = var1 == null ? nN.NORMAL : var1;
      return "armor.durability." + var2.name().toLowerCase(Locale.ROOT);
   }

   public double yF() {
      return Math.min(180.0, Math.max(0.0, this.chj.getDouble(ckb, 180.0)));
   }

   public long yG() {
      return Math.max(0L, this.chj.getLong(ckc, 250L));
   }

   public boolean e(nN var1) {
      return this.chj.getBoolean(this.h(var1) + ".enabled", true);
   }

   public long f(nN var1) {
      return Math.max(0L, this.chj.getLong(this.h(var1) + ".freeze-duration-ms", 1000L));
   }

   public long g(nN var1) {
      return Math.max(0L, this.chj.getLong(this.h(var1) + ".refill-delay-ms", var1 == nN.CPVP ? 500L : 800L));
   }

   public boolean yH() {
      return this.chj.getBoolean(ckd, true);
   }

   public long yI() {
      return Math.max(0L, this.chj.getLong(cke, 200L));
   }

   private String h(nN var1) {
      return var1 == nN.CPVP ? ckf : ckg;
   }

   public String yJ() {
      return this.chj.getString(ckh, cki);
   }

   public String yK() {
      return this.chj.getString(ckj, ckk);
   }

   public String yL() {
      return this.chj.getString(ckl, ckm);
   }

   public String yM() {
      return this.chj.getString(ckn, cko);
   }

   public String yN() {
      return this.chj.getString(ckp, this.chj.getString(ckq, ckr));
   }

   public String yO() {
      return this.chj.getString(cks, ckt);
   }

   public String yP() {
      return this.chj.getString(cku, ckv);
   }

   public String yQ() {
      return this.chj.getString(ckw, ckx);
   }

   public float yR() {
      return this.g(cky, 0.55);
   }

   public float yS() {
      return this.h(ckz, 1.08);
   }

   public float yT() {
      return this.g(ckA, 0.3);
   }

   public float yU() {
      return this.h(ckB, 1.28);
   }

   public String u(String var1, String var2) {
      return this.chj.getString("gui.equipment-sounds." + var1 + ".sound", var2);
   }

   public float e(String var1, double var2) {
      return this.g("gui.equipment-sounds." + var1 + ".volume", var2);
   }

   public float f(String var1, double var2) {
      return this.h("gui.equipment-sounds." + var1 + ".pitch", var2);
   }

   public boolean yV() {
      return this.chj.getBoolean(ckC, true);
   }

   public long yW() {
      return Math.max(1L, Math.min(10L, this.chj.getLong(ckD, 1L)));
   }

   public String yX() {
      return this.chj.getString(ckE, ckF);
   }

   public String yY() {
      return this.chj.getString(ckG, ckH);
   }

   public String yZ() {
      return this.chj.getString(ckI, ckJ);
   }

   public float za() {
      return this.g(ckK, 0.3);
   }

   public float zb() {
      return this.h(ckL, 1.16);
   }

   public String zc() {
      return this.chj.getString(ckM, ckN);
   }

   public float zd() {
      return this.g(ckO, 0.2);
   }

   public float ze() {
      return this.h(ckP, 1.55);
   }

   public boolean zf() {
      return this.chj.getBoolean(ckQ, true);
   }

   public long zg() {
      return Math.max(1L, Math.min(10L, this.chj.getLong(ckR, 1L)));
   }

   public int zh() {
      return Math.max(2, Math.min(9, this.chj.getInt(ckS, 3)));
   }

   public String zi() {
      return this.chj.getString(ckT, ckU);
   }

   public String zj() {
      return this.chj.getString(ckV, ckH);
   }

   public String zk() {
      return this.chj.getString(ckW, ckX);
   }

   public String zl() {
      return this.chj.getString(ckY, ckZ);
   }

   public float zm() {
      return this.g(cla, 0.32);
   }

   public float zn() {
      return this.h(clb, 1.24);
   }

   public String zo() {
      return this.chj.getString(clc, cld);
   }

   public float zp() {
      return this.g(cle, 0.18);
   }

   public float zq() {
      return this.h(clf, 1.38);
   }

   public double zr() {
      return Math.max(0.0, Math.min(1.0, this.chj.getDouble(clg, 0.5)));
   }

   private float g(String var1, double var2) {
      return (float)Math.max(0.0, Math.min(2.0, this.chj.getDouble(var1, var2)));
   }

   private float h(String var1, double var2) {
      return (float)Math.max(0.5, Math.min(2.0, this.chj.getDouble(var1, var2)));
   }

   public boolean zs() {
      return this.cho;
   }

   public boolean zt() {
      return this.chj.getBoolean(clh, false);
   }

   public int zu() {
      return this.chp;
   }

   public int zv() {
      return this.chq;
   }

   public int zw() {
      return this.chr;
   }

   public int zx() {
      return this.chs;
   }

   public int zy() {
      return this.cht;
   }

   public int zz() {
      return this.chu;
   }

   public int zA() {
      return this.chv;
   }

   public int zB() {
      return this.chw;
   }

   public int zC() {
      return this.chx;
   }

   public int zD() {
      return this.chy;
   }

   public boolean zE() {
      return this.chj.getBoolean(cli, true);
   }

   public boolean zF() {
      return this.chj.getBoolean(clj, true);
   }

   public uQ zG() {
      return c(this.chj);
   }

   public uK zH() {
      return d(this.chj);
   }

   public uS zI() {
      return e(this.chj);
   }

   public void a(nM var1) {
      if (var1 != null) {
         uQ var2 = this.zG();
         var1.aO(var2.Pc());
         var1.aP(var2.Pd());
         var1.aQ(var2.PX());
         var1.aR(var2.PY());
         var1.aS(var2.PZ());
         var1.aT(var2.Qa());
         var1.bs(var2.Qb());
         var1.bt(var2.Hx());
         var1.bu(var2.Qc());
         var1.bv(var2.Qd());
         var1.bw(var2.Qe());
         var1.bx(var2.Ph());
         var1.by(var2.Qf());
         var1.bz(var2.Qg());
         var1.c0(var2.Qh());
         var1.c1(var2.Qi());
         var1.aU(var2.Qj());
         var1.br(var2.Qk());
      }
   }

   public void b(nM var1) {
      if (var1 != null) {
         uK var2 = this.zH();
         var1.aV(var2.Pc());
         var1.aW(var2.Pd());
         var1.aX(var2.Pe());
         var1.aY(var2.Pf());
         var1.e0(var2.Pg());
         var1.e1(var2.Hx());
         var1.f0(var2.Ph());
         var1.f1(var2.Pi());
         var1.g0(var2.Pj());
         var1.g1(var2.Pk());
         var1.h0(var2.Pl());
         var1.h1(var2.Pm());
         var1.i0(var2.Pn());
         var1.i1(var2.Po());
         var1.j0(var2.Pp());
         var1.j1(var2.Pq());
         var1.k0(var2.Pr());
         var1.aZ(var2.Pt());
         var1.bA(var2.Pu());
         var1.bB(var2.Pv());
         var1.bC(var2.Pw());
         var1.bD(var2.Px());
         var1.bE(var2.Py());
         var1.bF(var2.Pz());
         var1.bG(var2.PA());
         var1.bH(var2.PB());
         var1.l0(var2.PC());
         var1.l1(var2.PD());
         var1.bI(var2.PE());
         var1.cf(Math.min(2, var2.Pd()));
      }
   }

   public void c(nM var1) {
      if (var1 != null) {
         uS var2 = this.zI();
         var1.bL(var2.Pc());
         var1.bM(var2.Pd());
         var1.bN(var2.Qm());
         var1.m1(var2.Qn());
         var1.n0(var2.Po());
         var1.n1(var2.Qo());
         var1.o0(var2.Qp());
         var1.o1(var2.Qq());
         var1.p0(var2.Ph());
         var1.p1(var2.Qg());
         var1.q0(var2.Qr());
         var1.bO(var2.Qs());
         var1.bP(var2.Qt());
         var1.bQ(0);
         var1.bR(var2.Qv());
         var1.bS(var2.Qw());
         var1.q1(var2.PD());
         var1.r0(var2.Qd());
         var1.r1(var2.PC());
         var1.s0(var2.Qx());
         var1.cf(Math.min(2, var2.Pd()));
      }
   }

   static uQ c(ConfigurationSection var0) {
      int var1 = a(var0, clk, 2);
      return new uQ(
         true,
         var1,
         a(var0, cll, 2),
         a(var0, clm, nM.bY(var1)),
         a(var0, cln, nM.bZ(var1)),
         a(var0, clo, nM.ca(var1)),
         a(var0, clp, nM.cb(var1)),
         b(var0, clq, true),
         b(var0, clr, true),
         b(var0, cls, true),
         b(var0, clt, true),
         b(var0, clu, true),
         b(var0, clv, true),
         b(var0, clw, true),
         b(var0, clx, true),
         b(var0, cly, true),
         b(var0, clz, false),
         a(var0, clA, 15),
         b(var0, clB, false)
      );
   }

   static uK d(ConfigurationSection var0) {
      int var1 = a(var0, clC, 3);
      boolean var2 = b(var0, clD, true);
      boolean var3 = var2 && b(var0, clE, var2);
      return new uK(
         true,
         var1,
         a(var0, clF, 2),
         a(var0, clG, nM.bJ(var1)),
         a(var0, clH, nM.bK(var1)),
         b(var0, clI, true),
         var2,
         b(var0, clJ, true),
         b(var0, clK, true),
         b(var0, clL, true),
         b(var0, clM, true),
         b(var0, clN, true),
         b(var0, clO, true),
         b(var0, clP, true),
         b(var0, clQ, true),
         var3,
         b(var0, clR, true),
         b(var0, clS, true),
         a(var0, clT, 55),
         a(var0, clU, 62),
         a(var0, clV, 82),
         a(var0, clW, 45),
         a(var0, clX, 30),
         a(var0, clY, 45),
         a(var0, clZ, 35),
         a(var0, cma, 40),
         a(var0, cmb, 94),
         b(var0, cmc, true),
         b(var0, cmd, true),
         a(var0, cme, 80)
      );
   }

   static uS e(ConfigurationSection var0) {
      int var1 = a(var0, cmf, 3);
      boolean var2 = b(var0, cmg, true);
      boolean var3 = var2 && b(var0, cmh, var2);
      return new uS(
         true,
         var1,
         a(var0, cmi, 2),
         a(var0, cmj, nM.bT(var1)),
         b(var0, cmk, true),
         b(var0, cml, true),
         b(var0, cmm, true),
         b(var0, cmn, true),
         b(var0, cmo, true),
         b(var0, cmp, true),
         var2,
         var3,
         a(var0, cmq, 85),
         a(var0, cmr, 90),
         0,
         a(var0, cms, nM.bU(var1)),
         a(var0, cmt, 60),
         b(var0, cmu, true),
         b(var0, cmv, true),
         b(var0, cli, true),
         b(var0, clj, true)
      );
   }

   private static int a(ConfigurationSection var0, String var1, int var2) {
      return var0 == null ? var2 : var0.getInt(var1, var2);
   }

   private static boolean b(ConfigurationSection var0, String var1, boolean var2) {
      return var0 == null ? var2 : var0.getBoolean(var1, var2);
   }

   public boolean zJ() {
      return this.chj.getBoolean(cmw, false);
   }

   public boolean zK() {
      return this.chj.getBoolean(cmx, false);
   }

   public String zL() {
      return nP.normalize(this.chj.getString(cmy, ""));
   }

   public void ct(String var1) {
      String var2 = nP.normalize(var1);
      this.chj.set(cmy, var2);
      this.chi.getConfig().set(cmy, var2);
      this.chi.saveConfig();
   }

   public String zM() {
      return cmz;
   }

   public List<String> zN() {
      return List.of();
   }

   public boolean zO() {
      return false;
   }

   public int zP() {
      return 10000;
   }

   public long zQ() {
      return 86400000L;
   }

   public long zR() {
      return 600000L;
   }
}
