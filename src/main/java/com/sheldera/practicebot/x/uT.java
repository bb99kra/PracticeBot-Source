package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Registry;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class uT {
   private static final Pattern dtF = Pattern.compile(uT.dAM);
   private static final String dtG = nL.h("rBkxJpayOrymOjxFiMJLdno3Q5QwjFUh8A==", -13249484);
   private final PracticeBotPlugin dtH;
   private File Nb;
   private FileConfiguration dhy;
   private final Map<String, uH> dtI = new LinkedHashMap<>();

   public uT(PracticeBotPlugin var1) {
      this.dtH = var1;
   }

   public void rJ() {
      this.Nb = new File(this.dtH.getDataFolder(), dtJ);
      this.dhy = wd.a(this.dtH, this.Nb, dtJ);
      if (this.QA()) {
         this.QD();
      }

      this.dtI.clear();
      ConfigurationSection var1 = this.dhy.getConfigurationSection(dtK);
      if (var1 == null) {
         this.dtH.getLogger().warning(dtL);
      } else {
         for (String var3 : var1.getKeys(false)) {
            ConfigurationSection var4 = var1.getConfigurationSection(var3);
            if (var4 != null) {
               uH var5 = this.b(var3, var4);
               if (var5 != null) {
                  this.dtI.put(var3.toLowerCase(Locale.ROOT), var5);
               }
            }
         }

         this.dtH.cj("Loaded " + this.dtI.size() + " bot template(s).");
      }
   }

   public uH eS(String var1) {
      if (var1 == null) {
         return null;
      } else {
         uH var2 = this.dtI.get(var1.toLowerCase(Locale.ROOT));
         return var2 != null ? var2.OF() : null;
      }
   }

   public Set<String> Qy() {
      return Collections.unmodifiableSet(this.dtI.keySet());
   }

   public synchronized Set<String> Qz() {
      this.QC();
      ConfigurationSection var1 = this.dhy.getConfigurationSection(dtK);
      return var1 == null ? Set.of() : Collections.unmodifiableSet(new LinkedHashSet<>(var1.getKeys(false)));
   }

   public boolean eT(String var1) {
      return var1 != null && this.dtI.containsKey(var1.toLowerCase(Locale.ROOT));
   }

   public String normalizeTemplateKey(String var1) {
      return var1 == null ? "" : var1.trim().toLowerCase(Locale.ROOT);
   }

   public String eU(String var1) {
      if (var1 == null) {
         return "";
      } else {
         String var2 = var1.trim()
            .toLowerCase(Locale.ROOT)
            .replaceAll(dtM, dtN)
            .replaceAll(dtO, dtN)
            .replaceAll(dtP, dtN)
            .replaceAll(dtQ, "")
            .replaceAll(dtR, "");
         return this.normalizeTemplateKey(var2);
      }
   }

   public boolean eV(String var1) {
      String var2 = this.normalizeTemplateKey(var1);
      return !var2.isEmpty() && dtF.matcher(var2).matches();
   }

   public uH eW(String var1) {
      String var2 = this.normalizeTemplateKey(var1);
      nO var3 = this.dtH.Bs();
      qR var4 = var3.xj();
      String var5 = var4 != null ? var4.skillLevel : dtS;
      qS var6 = this.fh(var5);
      return new uH(
         var2,
         var2,
         var2,
         "",
         nN.NORMAL,
         false,
         var3.xK(),
         uR.REQUIRED,
         uN.REMOVE,
         uP.DESPAWN,
         60L,
         0L,
         new uJ(var3.xP(), var3.xQ(), var3.xR(), var3.xS(), var3.xT(), false, false, false, var3.yB(), var3.yC(), var3.yA(), var3.yD(), var3.yE(), true),
         new uL(false, false, false, false, false, false, 1, 1, 2, 0),
         new uO(
            this.d(nN.NORMAL, dtT, dtU),
            this.d(nN.NORMAL, dtV, dtU),
            this.d(nN.NORMAL, dtW, dtU),
            this.d(nN.NORMAL, dtX, dtU),
            this.d(nN.NORMAL, dtY, dtZ),
            this.d(nN.NORMAL, dua, dtZ),
            this.d(nN.NORMAL, dub, dtZ),
            this.d(nN.NORMAL, duc, dtZ),
            this.d(nN.NORMAL, dud, due),
            Math.max(0, this.dtH.a(nN.NORMAL, duf, 99)),
            var3.b(nN.NORMAL),
            var3.c(nN.NORMAL),
            null,
            new uI(this.dtH.b(nN.NORMAL, dug), this.dtH.c(nN.NORMAL, dug)),
            new uI(this.dtH.b(nN.NORMAL, duh), this.dtH.c(nN.NORMAL, duh)),
            new uI(this.dtH.b(nN.NORMAL, dui), this.dtH.c(nN.NORMAL, dui)),
            new uI(this.dtH.b(nN.NORMAL, duj), this.dtH.c(nN.NORMAL, duj))
         ),
         new uM(
            false,
            var4 != null ? var4.skillLevel : dtS,
            var4 != null ? var4.aggressionWeight : 1.3,
            var4 == null || var4.usePearls,
            var4 != null && var4.useMace,
            var4 != null && var4.useGoldenApples,
            var4 == null || var4.placeObsidian,
            var4 != null && var4.breakBlocks,
            var4 != null && var4.strafingEnabled,
            var4 != null && var4.anchoringMode,
            var4 != null ? var4.healThreshold : 0.4,
            var4 != null ? var4.lowHpCrystalLethalReserve : 0.05,
            var4 != null ? var4.pearlCooldownMs : 1800L,
            var4 != null ? var4.cLn : 100.0,
            var6.cLJ,
            var6.cLK,
            var6.cLL,
            var6.cLM,
            var6.cLN,
            var6.cLO,
            var6.cLP,
            var6.cLQ,
            var6.cLR,
            var6.cLS,
            var6.cLT,
            var6.cLU
         ),
         var3.zG(),
         var3.zH(),
         var3.zI()
      );
   }

   public synchronized boolean a(uH var1, String var2) {
      if (!this.dtH.Bk()) {
         return false;
      } else if (var1 == null) {
         return false;
      } else {
         this.QC();
         String var3 = this.normalizeTemplateKey(var1.getKey());
         if (!this.eV(var3)) {
            return false;
         } else {
            ConfigurationSection var4 = this.dhy.getConfigurationSection(dtK);
            if (var4 == null) {
               var4 = this.dhy.createSection(dtK);
            }

            String var5 = this.normalizeTemplateKey(var2);
            if (!var5.isEmpty() && !var5.equals(var3)) {
               this.dhy.set("templates." + var5, null);
               this.fi(var5);
            }

            this.fj(var3);
            this.dhy.set("templates." + var3, null);
            this.a(var4.createSection(var3), var1);
            if (!this.QD()) {
               return false;
            } else {
               this.rJ();
               return true;
            }
         }
      }
   }

   public synchronized boolean eX(String var1) {
      if (!this.dtH.Bk()) {
         return false;
      } else {
         this.QC();
         String var2 = this.normalizeTemplateKey(var1);
         if (!this.dtI.containsKey(var2)) {
            return false;
         } else {
            this.dhy.set("templates." + var2, null);
            this.fi(var2);
            if (!this.QD()) {
               return false;
            } else {
               this.rJ();
               return true;
            }
         }
      }
   }

   public synchronized boolean al(String var1, String var2) {
      String var3 = this.normalizeTemplateKey(var1);
      String var4 = this.normalizeTemplateKey(var2);
      if (this.eV(var4) && !this.eT(var4)) {
         uH var5 = this.eS(var3);
         if (var5 == null) {
            return false;
         } else {
            uH var6 = new uH(
               var4,
               var4,
               var5.iA(),
               var5.getSkinName(),
               var5.tp(),
               var5.OG(),
               var5.OH(),
               var5.OI(),
               var5.OJ(),
               var5.OK(),
               var5.OL(),
               var5.OM(),
               var5.ON(),
               var5.OO(),
               var5.OP(),
               var5.OQ(),
               var5.OR(),
               var5.OS(),
               var5.OT()
            );
            return this.a(var6, null);
         }
      } else {
         return false;
      }
   }

   public synchronized uU eY(String var1) {
      this.QC();
      String var2 = this.normalizeTemplateKey(var1);
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      if (!this.eV(var2)) {
         var3.add(duk);
         return new uU(var2, var3, var4);
      } else {
         ConfigurationSection var5 = this.dhy.getConfigurationSection(dtK);
         ConfigurationSection var6 = var5 == null ? null : var5.getConfigurationSection(var2);
         if (var6 == null && var5 != null) {
            for (String var8 : var5.getKeys(false)) {
               if (var8.equalsIgnoreCase(var2)) {
                  var6 = var5.getConfigurationSection(var8);
                  if (!var8.equals(var2)) {
                     var4.add("Configured key should be lowercase: " + var8);
                  }
                  break;
               }
            }
         }

         if (var6 == null) {
            var3.add(dul);
            return new uU(var2, var3, var4);
         } else {
            a(var6, dum, nN.class, var3);
            a(var6, dun, uR.class, var3);
            a(var6, duo, uN.class, var3);
            a(var6, dup, uP.class, var3);
            a(var6, duq, var3);
            a(var6, dur, var3);
            a(var6, dus, var3);
            a(var6, dut, var3);
            String var9 = var6.getString(duu, "").trim();
            String var10 = var6.getString(duv, "").trim();
            if (var9.isEmpty()) {
               var4.add(duw);
            }

            if (var10.isEmpty()) {
               var4.add(dux);
            }

            if (this.eS(var2) == null) {
               var3.add(duy);
            }

            return new uU(var2, var3, var4);
         }
      }
   }

   private static <E extends Enum<E>> void a(ConfigurationSection var0, String var1, Class<E> var2, List<String> var3) {
      if (var0.contains(var1)) {
         String var4 = var0.getString(var1, "");

         try {
            Enum.valueOf(var2, var4.trim().toUpperCase(Locale.ROOT));
         } catch (IllegalArgumentException var6) {
            var3.add(var1 + " has an unknown value: " + var4);
         }
      }
   }

   private static void a(ConfigurationSection var0, String var1, List<String> var2) {
      if (var0.contains(var1) && var0.getDouble(var1, -1.0) < 0.0) {
         var2.add(var1 + " cannot be negative.");
      }
   }

   private uH b(String var1, ConfigurationSection var2) {
      try {
         nO var3 = this.dtH.Bs();
         qR var4 = var3.xj();
         nN var5 = this.dr(var2.getString(dum, duz));
         boolean var6 = var2.getBoolean(duA, false);
         boolean var7 = var2.getBoolean(duB, var3.xK());
         uR var8 = this.fa(var2.getString(dun, duC));
         uN var9 = this.fb(var2.getString(duo, duD));
         uP var10 = this.fc(var2.getString(dup, duE));
         long var11 = var2.contains(duq) ? Math.max(0L, var2.getLong(duq)) : Math.max(0L, Math.round(var2.getDouble(dur, 3.0) * 20.0));
         long var13 = var2.contains(dus) ? Math.max(0L, var2.getLong(dus)) : Math.max(0L, Math.round(var2.getDouble(dut, 0.0) * 20.0));
         ConfigurationSection var15 = var2.getConfigurationSection(duF);
         boolean var16 = this.c(var15, duG, this.c(var15, duH, var3.xP()));
         boolean var17 = this.c(var15, duI, this.c(var15, duJ, var3.xQ()));
         boolean var18 = this.c(var15, duK, var3.xR());
         boolean var19 = this.c(var15, duL, var3.xS());
         boolean var20 = this.c(var15, duM, var3.xT());
         boolean var21 = this.c(var15, duN, false);
         boolean var22 = this.c(var15, duO, false);
         boolean var23 = this.c(var15, duP, false);
         boolean var24 = this.c(var15, duQ, var5 == nN.NORMAL);
         ConfigurationSection var25 = var15 != null ? var15.getConfigurationSection(duR) : null;
         boolean var26 = this.c(var25, duS, var3.yB());
         long var27 = this.az(this.a(var25, duT, var3.yC() / 1000.0));
         long var29 = this.az(this.a(var25, duU, var3.yA() / 1000.0));
         ConfigurationSection var31 = var15 != null ? var15.getConfigurationSection(duV) : null;
         boolean var32 = this.c(var31, duW, var3.yD());
         boolean var33 = this.c(var31, duX, var3.yE());
         uJ var34 = new uJ(var16, var17, var18, var19, var20, var21, var22, var23, var26, var27, var29, var32, var33, var24);
         ConfigurationSection var35 = var2.getConfigurationSection(duY);
         uL var36 = new uL(
            this.c(var35, duZ, false),
            this.c(var35, dva, false),
            this.c(var35, dvb, false),
            this.c(var35, dvc, false),
            this.c(var35, dvd, false),
            this.c(var35, dve, false),
            this.fd(this.a(var35, dvf, duz)),
            this.fe(this.a(var35, dvg, dtS)),
            this.ff(this.a(var35, dvh, dvi)),
            this.fg(this.a(var35, dvj, dvk)),
            this.c(var35, dvl, true),
            this.a(var35, dvm, 4.5),
            this.b(var35, dvn, 2)
         );
         ConfigurationSection var37 = var2.getConfigurationSection(dvo);
         boolean var38 = var5 == nN.UHC;
         String var39 = this.d(var5, dtT, var38 ? dvp : dtU);
         String var40 = this.a(var37, dvq, var39).toLowerCase(Locale.ROOT);
         if (var38) {
            var40 = vm.fv(var40);
         }

         String var41 = this.d(var5, dtV, var40);
         String var42 = this.d(var5, dtW, var40);
         String var43 = this.d(var5, dtX, var40);
         String var44 = this.d(var5, dtY, var38 ? dvr : dtZ);
         int var45 = Math.max(0, this.b(var37, dvs, this.dtH.a(var5, duf, var38 ? 0 : 99)));
         String var47 = this.a(var37, dvt, this.d(var5, dud, var38 ? dvu : due)).toLowerCase(Locale.ROOT);
         uO var48 = new uO(
            this.a(var37, dvv, var40).toLowerCase(Locale.ROOT),
            this.a(var37, dvw, var41).toLowerCase(Locale.ROOT),
            this.a(var37, dvx, var42).toLowerCase(Locale.ROOT),
            this.a(var37, dvy, var43).toLowerCase(Locale.ROOT),
            this.a(var37, dvz, var44).toLowerCase(Locale.ROOT),
            this.a(var37, dvA, this.d(var5, dua, var38 ? dvr : dtZ)).toLowerCase(Locale.ROOT),
            this.a(var37, dvB, this.d(var5, dub, var38 ? dvr : dtZ)).toLowerCase(Locale.ROOT),
            this.a(var37, dvC, this.d(var5, duc, var38 ? dvr : dtZ)).toLowerCase(Locale.ROOT),
            var47,
            var45,
            this.c(var37, dvD, var3.b(var5)),
            this.c(var37, dvE, var3.c(var5)),
            this.f(var37 != null ? var37.getConfigurationSection(dvF) : null),
            this.a(var37, dug, var5),
            this.a(var37, duh, var5),
            this.a(var37, dui, var5),
            this.a(var37, duj, var5)
         );
         ConfigurationSection var49 = var2.getConfigurationSection(dvG);
         String var50 = this.a(var49, dvH, var4 != null ? var4.skillLevel : dtS).toUpperCase(Locale.ROOT);
         qS var51 = this.fh(var50);
         long var52 = this.a(var49, dvI, dvJ, var51.cLJ);
         long var54 = this.a(var49, dvK, dvJ, var51.cLK);
         long var56 = this.a(var49, dvL, dvM, var51.cLL);
         long var58 = this.a(var49, dvN, dvM, var51.cLM);
         uM var60 = new uM(
            this.c(var49, duS, var5 == nN.CPVP),
            var50,
            this.a(var49, dvO, var4 != null ? var4.aggressionWeight : var51.cLF),
            this.c(var49, dvP, var4 == null || var4.usePearls),
            this.c(var49, dvQ, var4 != null && var4.useMace),
            this.c(var49, dvR, var4 != null && var4.useGoldenApples),
            this.c(var49, dvS, var4 == null || var4.placeObsidian),
            this.c(var49, dvT, var4 != null && var4.breakBlocks),
            this.c(var49, dvU, var4 != null && var4.strafingEnabled),
            this.c(var49, dvV, var4 != null && var4.anchoringMode),
            this.a(var49, dvW, var4 != null ? var4.healThreshold : 0.4),
            this.a(var49, dvX, var4 != null ? var4.lowHpCrystalLethalReserve : 0.05),
            Math.max(1000L, this.a(var49, dvY, var4 != null ? var4.pearlCooldownMs : 1800L)),
            this.a(var49, dvZ, var4 != null ? var4.cLn : 100.0),
            var52,
            var54,
            var56,
            var58,
            Math.max(100L, this.a(var49, dwa, var51.cLN)),
            this.b(var49, dwb, var51.cLO),
            this.a(var49, dwc, var51.cLP),
            this.a(var49, dwd, var51.cLQ),
            this.b(var49, dwe, var51.cLR),
            this.a(var49, dwf, var51.cLS),
            this.a(var49, dwg, var51.cLT),
            this.b(var49, dwh, var51.cLU)
         );
         ConfigurationSection var61 = var2.getConfigurationSection(dwi);
         uQ var62 = var3.zG();
         int var63 = Math.max(0, Math.min(3, this.b(var61, dvH, var62.Pc())));
         boolean var64 = var61 != null && var61.contains(dvH);
         uQ var65 = new uQ(
            var5 == nN.MACE,
            var63,
            this.b(var61, dvg, var62.Pd()),
            this.b(var61, dwj, var64 ? nM.bY(var63) : var62.PX()),
            this.b(var61, dwk, var64 ? nM.bZ(var63) : var62.PY()),
            this.b(var61, dwl, var64 ? nM.ca(var63) : var62.PZ()),
            this.b(var61, dwm, var64 ? nM.cb(var63) : var62.Qa()),
            this.c(var61, dwn, var62.Qb()),
            this.c(var61, dvP, var62.Hx()),
            this.c(var61, dwo, var62.Qc()),
            this.c(var61, dwp, var62.Qd()),
            this.c(var61, dwq, var62.Qe()),
            this.c(var61, dwr, var62.Ph()),
            this.c(var61, dws, var62.Qf()),
            this.c(var61, dwt, var62.Qg()),
            this.c(var61, dwu, var62.Qh()),
            this.c(var61, dwv, var62.Qi()),
            this.b(var61, dww, var62.Qj()),
            this.c(var61, dwx, var62.Qk())
         );
         ConfigurationSection var66 = var2.getConfigurationSection(dwy);
         uK var67 = var3.zH();
         int var68 = Math.max(0, Math.min(3, this.b(var66, dvH, var67.Pc())));
         boolean var69 = var66 != null && var66.contains(dvH);
         boolean var70 = this.c(var66, dvP, var67.Hx());
         boolean var71 = this.c(var66, dwz, this.c(var66, dwA, var67.Ps()));
         boolean var72 = this.c(var66, dwB, this.c(var66, dwC, var67.Pk()));
         uK var73 = new uK(
            true,
            var68,
            this.b(var66, dvg, var67.Pd()),
            this.b(var66, dwD, var69 ? nM.bJ(var68) : var67.Pe()),
            this.b(var66, dwE, var69 ? nM.bK(var68) : var67.Pf()),
            var71,
            var70,
            this.c(var66, dwr, var67.Ph()),
            this.c(var66, dwF, var67.Pi()),
            this.c(var66, dwG, var67.Pj()),
            var72,
            this.c(var66, dwH, var67.Pl()),
            this.c(var66, dwI, var67.Pm()),
            this.c(var66, dwJ, var67.Pn()),
            this.c(var66, dwK, var67.Po()),
            var70 && this.c(var66, dwL, var67.Pp()),
            this.c(var66, dwM, var67.Pq()),
            this.c(var66, dwN, var67.Pr()),
            this.b(var66, dwO, var67.Pt()),
            this.b(var66, dwP, var67.Pu()),
            this.b(var66, dwQ, var67.Pv()),
            this.b(var66, dwR, var67.Pw()),
            this.b(var66, dwS, var67.Px()),
            this.b(var66, dwT, var67.Py()),
            this.b(var66, dwU, var67.Pz()),
            this.b(var66, dwV, var67.PA()),
            this.b(var66, dwW, var67.PB()),
            this.c(var66, dwX, var67.PC()),
            this.c(var66, dwY, var67.PD()),
            this.b(var66, dwZ, var67.PE())
         );
         ConfigurationSection var74 = var2.getConfigurationSection(dxa);
         uS var75 = var3.zI();
         int var76 = Math.max(0, Math.min(3, this.b(var74, dvH, var75.Pc())));
         boolean var77 = var74 != null && var74.contains(dvH);
         uS var78 = new uS(
            var5 == nN.UHC,
            var76,
            this.b(var74, dvg, var75.Pd()),
            this.b(var74, dxb, var77 ? nM.bT(var76) : var75.Qm()),
            this.c(var74, dxc, var75.Qn()),
            this.c(var74, dwK, var75.Po()),
            this.c(var74, dxd, var75.Qo()),
            this.c(var74, dxe, var75.Qp()),
            this.c(var74, dxf, var75.Qq()),
            this.c(var74, dwr, var75.Ph()),
            this.c(var74, dwt, var75.Qg()),
            this.c(var74, dxg, var75.Qr()),
            this.b(var74, dxh, var75.Qs()),
            this.b(var74, dxi, var75.Qt()),
            0,
            this.b(var74, dxj, var77 ? nM.bU(var76) : var75.Qv()),
            this.b(var74, dxk, var75.Qw()),
            this.c(var74, dwY, var75.PD()),
            this.c(var74, dwp, var75.Qd()),
            this.c(var74, dwX, var75.PC()),
            this.c(var74, dxl, var75.Qx())
         );
         String var79 = var2.getString(duu, var1);
         String var80 = var2.getString(duv, var79);
         String var81 = var2.getString(dxm, "");
         return new uH(var1, var79, var80, var81, var5, var6, var7, var8, var9, var10, var11, var13, var34, var36, var48, var60, var65, var73, var78);
      } catch (Exception var82) {
         this.dtH.getLogger().warning("Failed to load bot template '" + var1 + "': " + var82.getMessage());
         return null;
      }
   }

   private uI a(ConfigurationSection var1, String var2, nN var3) {
      ConfigurationSection var4 = var1 != null ? var1.getConfigurationSection(dxn) : null;
      ConfigurationSection var5 = var4 != null ? var4.getConfigurationSection(var2) : null;
      String var6 = var5 != null && var5.contains(dxo) ? var5.getString(dxo, "") : this.dtH.b(var3, var2);
      String var7 = var5 != null && var5.contains(dxp) ? var5.getString(dxp, "") : this.dtH.c(var3, var2);
      return new uI(var6, var7);
   }

   private ItemStack f(ConfigurationSection var1) {
      if (var1 != null && var1.contains(dxp)) {
         Material var2 = Material.matchMaterial(var1.getString(dxp, ""));
         if (var2 != null && !var2.isAir()) {
            ItemStack var3 = new ItemStack(var2, Math.max(1, var1.getInt(dxq, 1)));
            ItemMeta var4 = var3.getItemMeta();
            if (var4 != null) {
               if (var1.contains(duu)) {
                  var4.setDisplayName(wc.cO(var1.getString(duu, "")));
               }

               if (var1.isList(dxr)) {
                  ArrayList var5 = new ArrayList();

                  for (String var7 : var1.getStringList(dxr)) {
                     var5.add(wc.cO(var7));
                  }

                  var4.setLore(var5);
               }

               var4.setUnbreakable(var1.getBoolean(duX, true));
               var4.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE);
               var3.setItemMeta(var4);
            }

            ConfigurationSection var9 = var1.getConfigurationSection(dxs);
            if (var9 != null) {
               for (String var11 : var9.getKeys(false)) {
                  Enchantment var8 = this.eZ(var11);
                  if (var8 == null) {
                     this.dtH.getLogger().warning("Ignoring unknown main-hand enchantment '" + var11 + "' in bot template.");
                  } else {
                     var3.addUnsafeEnchantment(var8, Math.max(1, var9.getInt(var11, 1)));
                  }
               }
            }

            return var3;
         } else {
            this.dtH.getLogger().warning("Ignoring template main-hand item with invalid material: " + var1.getString(dxp, ""));
            return null;
         }
      } else {
         return null;
      }
   }

   private Enchantment eZ(String var1) {
      if (var1 != null && !var1.isBlank()) {
         Enchantment var2 = Registry.ENCHANTMENT.get(NamespacedKey.minecraft(var1.toLowerCase(Locale.ROOT)));
         if (var2 != null) {
            return var2;
         } else {
            String var4 = var1.toLowerCase(Locale.ROOT);

            String var3 = switch (var4) {
               case dxt -> dxB;
               case dxu -> dxC;
               case dxv -> dxD;
               case dxw -> dxE;
               case dxx -> dxF;
               case dxy -> dxG;
               case dxz -> dxH;
               case dxA -> dxI;
               default -> var1.toUpperCase(Locale.ROOT);
            };
            return Enchantment.getByName(var3);
         }
      } else {
         return null;
      }
   }

   private nN dr(String var1) {
      if (var1 == null) {
         return nN.NORMAL;
      } else {
         try {
            return nN.valueOf(var1.trim().toUpperCase(Locale.ROOT));
         } catch (IllegalArgumentException var3) {
            this.dtH.getLogger().warning("Unknown bot type '" + var1 + "' in bot_templates.yml, using NORMAL.");
            return nN.NORMAL;
         }
      }
   }

   private uR fa(String var1) {
      if (var1 == null) {
         return uR.REQUIRED;
      } else {
         try {
            return uR.valueOf(var1.trim().toUpperCase(Locale.ROOT));
         } catch (IllegalArgumentException var3) {
            this.dtH.getLogger().warning("Unknown target-binding mode '" + var1 + "' in bot_templates.yml, using REQUIRED.");
            return uR.REQUIRED;
         }
      }
   }

   private uN fb(String var1) {
      if (var1 == null) {
         return uN.REMOVE;
      } else {
         try {
            return uN.valueOf(var1.trim().toUpperCase(Locale.ROOT));
         } catch (IllegalArgumentException var3) {
            this.dtH.getLogger().warning("Unknown death-mode '" + var1 + "' in bot_templates.yml, using REMOVE.");
            return uN.REMOVE;
         }
      }
   }

   private uP fc(String var1) {
      if (var1 == null) {
         return uP.DESPAWN;
      } else {
         String var2 = var1.trim().toUpperCase(Locale.ROOT);

         return switch (var2) {
            case duE, duD -> uP.DESPAWN;
            case dxJ -> uP.RESPAWN;
            case dxK -> uP.NONE;
            default -> {
               this.dtH.getLogger().warning("Unknown kill-mode '" + var1 + "' in bot_templates.yml, using DESPAWN.");
               yield uP.DESPAWN;
            }
         };
      }
   }

   private int fd(String var1) {
      if (var1 == null) {
         return 1;
      } else {
         String var2 = var1.trim().toUpperCase(Locale.ROOT);

         return switch (var2) {
            case dxL, dxM -> 0;
            case dxN, duz -> 1;
            case dxO, dxP -> 2;
            case dxQ, dxR -> 3;
            default -> 1;
         };
      }
   }

   private int fe(String var1) {
      if (var1 == null) {
         return 1;
      } else {
         String var2 = var1.trim().toUpperCase(Locale.ROOT);

         return switch (var2) {
            case dxL, dxS -> 0;
            case dxN, dtS -> 1;
            case dxO, dxT -> 2;
            default -> 1;
         };
      }
   }

   private int ff(String var1) {
      if (var1 == null) {
         return 2;
      } else {
         String var2 = var1.trim().toUpperCase(Locale.ROOT);

         return switch (var2) {
            case dxL, dxU, dxV, dxS -> 0;
            case dxN, dxW, dxX, dtS -> 1;
            case dxO, dvi, dxY, dxT -> 2;
            case dxQ, dxZ, dya, dyb -> 3;
            default -> 2;
         };
      }
   }

   private int fg(String var1) {
      if (var1 == null) {
         return 0;
      } else {
         String var2 = var1.trim().toUpperCase(Locale.ROOT);

         return switch (var2) {
            case dxL, dvk -> 0;
            case dxN, duz -> 1;
            case dxO, dyc -> 2;
            default -> 0;
         };
      }
   }

   private qS fh(String var1) {
      qS var2 = qQ.dO(var1 == null ? "" : var1.toUpperCase(Locale.ROOT));
      if (var2 != null) {
         return var2;
      } else {
         var2 = qQ.dO(dtS);
         return var2 != null ? var2 : new qS(1.3, 1.0, 120L, 190L, 80L, 135L, 600L, 14, 70L, 160L, 7, 90L, 210L, 18);
      }
   }

   private long a(ConfigurationSection var1, String var2, String var3, long var4) {
      if (var1 == null) {
         return var4;
      } else if (var1.contains(var2)) {
         return var1.getLong(var2, var4);
      } else {
         return var3 != null && var1.contains(var3) ? var1.getLong(var3, var4) : var4;
      }
   }

   private boolean c(ConfigurationSection var1, String var2, boolean var3) {
      return var1 != null ? var1.getBoolean(var2, var3) : var3;
   }

   private String a(ConfigurationSection var1, String var2, String var3) {
      return var1 != null ? var1.getString(var2, var3) : var3;
   }

   private String d(nN var1, String var2, String var3) {
      String var4 = this.dtH.a(var1, var2, var3);
      return var4 == null ? var3 : var4.toLowerCase(Locale.ROOT);
   }

   private int b(ConfigurationSection var1, String var2, int var3) {
      return var1 != null ? var1.getInt(var2, var3) : var3;
   }

   private long a(ConfigurationSection var1, String var2, long var3) {
      return var1 != null ? var1.getLong(var2, var3) : var3;
   }

   private double a(ConfigurationSection var1, String var2, double var3) {
      return var1 != null ? var1.getDouble(var2, var3) : var3;
   }

   private long az(double var1) {
      return Math.max(0L, Math.round(var1 * 1000.0));
   }

   private boolean QA() {
      if (this.dhy == null) {
         return false;
      } else {
         List var1 = this.QB();
         boolean var2 = false;
         ConfigurationSection var3 = this.dhy.getConfigurationSection(dtK);
         if (var3 != null) {
            for (String var5 : var1) {
               if (var3.contains(var5)) {
                  var3.set(var5, null);
                  var2 = true;
               }
            }
         }

         List var6 = this.dhy.getStringList(dyd);
         if (!var6.equals(var1)) {
            this.dhy.set(dyd, var1);
            var2 = true;
         }

         return var2;
      }
   }

   private void fi(String var1) {
      String var2 = this.normalizeTemplateKey(var1);
      if (this.eV(var2)) {
         List var3 = this.QB();
         if (!var3.contains(var2)) {
            var3.add(var2);
            this.dhy.set(dyd, var3);
         }
      }
   }

   private void fj(String var1) {
      String var2 = this.normalizeTemplateKey(var1);
      if (this.eV(var2)) {
         List var3 = this.QB();
         if (var3.remove(var2)) {
            this.dhy.set(dyd, var3);
         }
      }
   }

   private List<String> QB() {
      ArrayList var1 = new ArrayList();
      if (this.dhy == null) {
         return var1;
      } else {
         for (String var3 : this.dhy.getStringList(dyd)) {
            String var4 = this.normalizeTemplateKey(var3);
            if (this.eV(var4) && !var1.contains(var4)) {
               var1.add(var4);
            }
         }

         return var1;
      }
   }

   private void QC() {
      if (this.dhy == null || this.Nb == null) {
         this.rJ();
      }
   }

   private boolean QD() {
      try {
         this.dhy.save(this.Nb);
         return true;
      } catch (IOException var2) {
         this.dtH.getLogger().severe("Failed to save bot_templates.yml: " + var2.getMessage());
         return false;
      }
   }

   private void a(ConfigurationSection var1, uH var2) {
      var1.set(duu, var2.jx());
      var1.set(duv, var2.iA());
      var1.set(dxm, var2.getSkinName());
      var1.set(dum, var2.tp().name());
      var1.set(duA, var2.OG());
      var1.set(duB, var2.OH());
      var1.set(dun, var2.OI().name());
      var1.set(duo, var2.OJ().name());
      var1.set(dup, var2.OK().name());
      var1.set(duq, null);
      var1.set(dur, var2.OL() / 20.0);
      var1.set(dus, null);
      var1.set(dut, var2.OM() / 20.0);
      nN var3 = var2.tp();
      if (var3 != nN.NORMAL && var3 != nN.DUMMY) {
         var1.set(duF, null);
      } else {
         uJ var4 = var2.ON();
         var1.set(dye, var4.OX());
         var1.set(dyf, var4.OY());
         var1.set(dyg, var4.tY());
         var1.set(dyh, var4.tZ());
         var1.set(dyi, var4.ua());
         var1.set(dyj, var4.ub());
         var1.set(dyk, var3 == nN.DUMMY && var4.uc());
         var1.set(dyl, var4.ue());
         var1.set(dym, var4.OZ());
         var1.set(dyn, var4.Pa() / 1000.0);
         var1.set(dyo, var4.uh() / 1000.0);
         var1.set(dyp, var4.ui());
         var1.set(dyq, var4.uj());
         if (var3 == nN.NORMAL) {
            var1.set(dyr, var4.tO());
         } else {
            var1.set(dyr, null);
         }
      }

      if (var3 == nN.NORMAL) {
         uL var8 = var2.OO();
         var1.set(dys, var8.PF());
         var1.set(dyt, var8.PG());
         var1.set(dyu, var8.PH());
         var1.set(dyv, var8.PI());
         var1.set(dyw, var8.PJ());
         var1.set(dyx, var8.PK());
         var1.set(dyy, this.dn(var8.PL()));
         var1.set(dyz, this.doValue(var8.Pd()));
         var1.set(dyA, this.dp(var8.PM()));
         var1.set(dyB, this.dq(var8.PN()));
         var1.set(dyC, var8.PO());
         var1.set(dyD, var8.PP());
         var1.set(dyE, var8.PQ());
      } else if (var3 == nN.CPVP) {
         uL var9 = var2.OO();
         var1.set(duY, null);
         var1.set(dyw, var9.PJ());
      } else {
         var1.set(duY, null);
      }

      uO var10 = var2.OP();
      var1.set(dyF, this.a(var10));
      var1.set(dyG, var10.vZ());
      var1.set(dyH, var10.wa());
      var1.set(dyI, var10.wf());
      var1.set(dyJ, var10.wg());
      boolean var5 = var3 == nN.MACE || var3 == nN.CART;
      var1.set(dyK, var5 ? ob.e(var3, var10.wb()) : var10.wb());
      var1.set(dyL, var5 ? ob.e(var3, var10.wc()) : var10.wc());
      var1.set(dyM, var5 ? ob.e(var3, var10.wd()) : var10.wd());
      var1.set(dyN, var5 ? ob.e(var3, var10.we()) : var10.we());
      int var6 = var10.wj();
      var1.set(dyO, var3 == nN.CART ? (var6 > 0 ? due : dyP) : var10.wi());
      var1.set(dyQ, var6);
      var1.set(dyR, var10.uk());
      var1.set(dyS, var10.ul());
      this.a(var1, var10.wl());
      this.a(var1, dug, var10.PS());
      this.a(var1, duh, var10.PT());
      this.a(var1, dui, var10.PU());
      this.a(var1, duj, var10.PV());
      if (var3 == nN.CPVP) {
         uM var7 = var2.OQ();
         var1.set(dyT, true);
         var1.set(dyU, var7.PR());
         var1.set(dyV, var7.Hv());
         var1.set(dyW, var7.Hx());
         var1.set(dyX, var7.Hy());
         var1.set(dyY, var7.Hz());
         var1.set(dyZ, var7.HA());
         var1.set(dza, var7.HB());
         var1.set(dzb, var7.HC());
         var1.set(dzc, var7.HD());
         var1.set(dzd, var7.HE());
         var1.set(dze, var7.HF());
         var1.set(dzf, var7.HG());
         var1.set(dzg, var7.HH());
         var1.set(dzh, var7.HJ());
         var1.set(dzi, var7.HK());
         var1.set(dzj, var7.HM());
         var1.set(dzk, var7.HN());
         var1.set(dzl, var7.HW());
         var1.set(dzm, var7.HO());
         var1.set(dzn, var7.HP());
         var1.set(dzo, var7.HQ());
         var1.set(dzp, var7.HR());
         var1.set(dzq, var7.HS());
         var1.set(dzr, var7.HT());
         var1.set(dzs, var7.HU());
      } else {
         var1.set(dvG, null);
      }

      if (var3 == nN.MACE) {
         uQ var11 = var2.OR();
         var1.set(dzt, true);
         var1.set(dzu, var11.Pc());
         var1.set(dzv, var11.Pd());
         var1.set(dzw, var11.PX());
         var1.set(dzx, var11.PY());
         var1.set(dzy, var11.PZ());
         var1.set(dzz, var11.Qa());
         var1.set(dzA, var11.Qb());
         var1.set(dzB, var11.Hx());
         var1.set(dzC, var11.Qc());
         var1.set(dzD, var11.Qd());
         var1.set(dzE, var11.Qe());
         var1.set(dzF, var11.Ph());
         var1.set(dzG, var11.Qf());
         var1.set(dzH, var11.Qg());
         var1.set(dzI, var11.Qh());
         var1.set(dzJ, var11.Qi());
         var1.set(dzK, var11.Qj());
         var1.set(dzL, var11.Qk());
      } else {
         var1.set(dwi, null);
      }

      if (var3 == nN.CART) {
         uK var12 = var2.OS();
         var1.set(dzM, true);
         var1.set(dzN, var12.Pc());
         var1.set(dzO, var12.Pd());
         var1.set(dzP, var12.Pe());
         var1.set(dzQ, var12.Pf());
         var1.set(dzR, var12.Ps());
         var1.set(dzS, var12.Hx());
         var1.set(dzT, var12.Ph());
         var1.set(dzU, var12.Pi());
         var1.set(dzV, var12.Pj());
         var1.set(dzW, var12.Pk());
         var1.set(dzX, var12.Pl());
         var1.set(dzY, var12.Pm());
         var1.set(dzZ, var12.Pn());
         var1.set(dAa, var12.Po());
         var1.set(dAb, var12.Pp());
         var1.set(dAc, var12.Pq());
         var1.set(dAd, var12.Pr());
         var1.set(dAe, var12.Pt());
         var1.set(dAf, var12.Pu());
         var1.set(dAg, var12.Pv());
         var1.set(dAh, var12.Pw());
         var1.set(dAi, var12.Px());
         var1.set(dAj, var12.Py());
         var1.set(dAk, var12.Pz());
         var1.set(dAl, var12.PA());
         var1.set(dAm, var12.PB());
         var1.set(dAn, var12.PC());
         var1.set(dAo, var12.PD());
         var1.set(dAp, var12.PE());
      } else {
         var1.set(dwy, null);
      }

      if (var3 == nN.UHC) {
         uS var13 = var2.OT();
         var1.set(dAq, true);
         var1.set(dAr, var13.Pc());
         var1.set(dAs, var13.Pd());
         var1.set(dAt, var13.Qm());
         var1.set(dAu, var13.Qn());
         var1.set(dAv, var13.Po());
         var1.set(dAw, var13.Qo());
         var1.set(dAx, var13.Qp());
         var1.set(dAy, var13.Qq());
         var1.set(dAz, var13.Ph());
         var1.set(dAA, var13.Qg());
         var1.set(dAB, var13.Qr());
         var1.set(dAC, var13.Qs());
         var1.set(dAD, var13.Qt());
         var1.set(dAE, 0);
         var1.set(dAF, var13.Qv());
         var1.set(dAG, var13.Qw());
         var1.set(dAH, var13.PD());
         var1.set(dAI, var13.Qd());
         var1.set(dAJ, var13.PC());
         var1.set(dAK, var13.Qx());
      } else {
         var1.set(dxa, null);
      }
   }

   private String a(uO var1) {
      return var1.vZ().equalsIgnoreCase(var1.wa()) && var1.wa().equalsIgnoreCase(var1.wg()) ? var1.wa() : null;
   }

   private void a(ConfigurationSection var1, String var2, uI var3) {
      String var4 = "inventory.trims." + var2;
      if (var3 == null) {
         var1.set(var4, null);
      } else {
         var1.set(var4 + ".pattern", var3.me());
         var1.set(var4 + ".material", var3.OV());
      }
   }

   private void a(ConfigurationSection var1, ItemStack var2) {
      String var3 = dAL;
      if (var2 != null && !var2.getType().isAir()) {
         var1.set(var3 + ".material", var2.getType().name());
         var1.set(var3 + ".amount", Math.max(1, var2.getAmount()));
         ItemMeta var4 = var2.getItemMeta();
         if (var4 != null) {
            var1.set(var3 + ".name", var4.hasDisplayName() ? wc.eg(var4.getDisplayName()) : null);
            var1.set(var3 + ".lore", this.q(var4.getLore()));
            var1.set(var3 + ".unbreakable", var4.isUnbreakable());
            LinkedHashMap var5 = new LinkedHashMap();

            for (Entry var7 : var4.getEnchants().entrySet()) {
               String var8 = this.a((Enchantment)var7.getKey());
               if (var8 != null) {
                  var5.put(var8, (Integer)var7.getValue());
               }
            }

            var1.set(var3 + ".enchantments", var5.isEmpty() ? null : var5);
         } else {
            var1.set(var3 + ".name", null);
            var1.set(var3 + ".lore", null);
            var1.set(var3 + ".unbreakable", false);
            var1.set(var3 + ".enchantments", null);
         }
      } else {
         var1.set(var3, null);
      }
   }

   private List<String> q(List<String> var1) {
      if (var1 != null && !var1.isEmpty()) {
         ArrayList var2 = new ArrayList();

         for (String var4 : var1) {
            var2.add(wc.eg(var4));
         }

         return var2;
      } else {
         return null;
      }
   }

   private String a(Enchantment var1) {
      if (var1 == null) {
         return null;
      } else {
         NamespacedKey var2 = Registry.ENCHANTMENT.getKey(var1);
         return var2 != null ? var2.getKey() : var1.getKey().getKey();
      }
   }

   private String dn(int var1) {
      return switch (var1) {
         case 0 -> dxM;
         default -> duz;
         case 2 -> dxP;
         case 3 -> dxR;
      };
   }

   private String doValue(int var1) {
      return switch (var1) {
         case 0 -> dxS;
         case 2 -> dxT;
         default -> dtS;
      };
   }

   private String dp(int var1) {
      return switch (var1) {
         case 0 -> dxU;
         case 1 -> dxW;
         default -> dvi;
         case 3 -> dxZ;
      };
   }

   private String dq(int var1) {
      return switch (var1) {
         case 1 -> duz;
         case 2 -> dyc;
         default -> dvk;
      };
   }
}
