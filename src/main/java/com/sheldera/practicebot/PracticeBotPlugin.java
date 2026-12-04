package com.sheldera.practicebot;

import com.sheldera.nexusnpc.api.LocationLookup;
import com.sheldera.nexusnpc.api.NMSHelper;
import com.sheldera.nexusnpc.api.NexusPlugin;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache;
import com.sheldera.nexusnpc.api.command.CommandManager;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry;
import com.sheldera.nexusnpc.api.npc.NPCDataStore;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;
import com.sheldera.nexusnpc.api.npc.NPCSelector;
import com.sheldera.nexusnpc.api.npc.templates.TemplateRegistry;
import com.sheldera.nexusnpc.api.trait.TraitFactory;
import com.sheldera.practicebot.libs.bstats.bukkit.Metrics;
import com.sheldera.practicebot.libs.bstats.charts.SimplePie;
import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.nO;
import com.sheldera.practicebot.x.nQ;
import com.sheldera.practicebot.x.nY;
import com.sheldera.practicebot.x.nZ;
import com.sheldera.practicebot.x.oa;
import com.sheldera.practicebot.x.oe;
import com.sheldera.practicebot.x.oi;
import com.sheldera.practicebot.x.ov;
import com.sheldera.practicebot.x.ox;
import com.sheldera.practicebot.x.pB;
import com.sheldera.practicebot.x.pz;
import com.sheldera.practicebot.x.qH;
import com.sheldera.practicebot.x.qK;
import com.sheldera.practicebot.x.qM;
import com.sheldera.practicebot.x.qU;
import com.sheldera.practicebot.x.qW;
import com.sheldera.practicebot.x.sU;
import com.sheldera.practicebot.x.sW;
import com.sheldera.practicebot.x.sX;
import com.sheldera.practicebot.x.tA;
import com.sheldera.practicebot.x.tB;
import com.sheldera.practicebot.x.tC;
import com.sheldera.practicebot.x.tH;
import com.sheldera.practicebot.x.tI;
import com.sheldera.practicebot.x.tJ;
import com.sheldera.practicebot.x.tL;
import com.sheldera.practicebot.x.te;
import com.sheldera.practicebot.x.tt;
import com.sheldera.practicebot.x.tw;
import com.sheldera.practicebot.x.tx;
import com.sheldera.practicebot.x.uD;
import com.sheldera.practicebot.x.uE;
import com.sheldera.practicebot.x.uT;
import com.sheldera.practicebot.x.uV;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import com.sheldera.practicebot.x.us;
import com.sheldera.practicebot.x.uv;
import com.sheldera.practicebot.x.vu;
import com.sheldera.practicebot.x.vw;
import com.sheldera.practicebot.x.wd;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import org.bukkit.Bukkit;
import org.bukkit.command.PluginCommand;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.plugin.java.JavaPlugin;

public class PracticeBotPlugin extends JavaPlugin implements NexusPlugin {
   private static final int cqp = 32912;
   private static PracticeBotPlugin cqq;
   private boolean cqr;
   private uv cqs;
   private us cqt;
   private final CommandManager cqu = new CommandManager();
   private final NMSHelper cqv = new oa(this);
   private boolean cqw = false;
   private int cqx = 0;
   private static final int cqy = 15;
   private nO cmO;
   private sW cqz;
   private sX cqA;
   private qW cqB;
   private qU cqC;
   private tL cqD;
   private tJ cqE;
   private pB cqF;
   private pz cqG;
   private vw cqH;
   private vu cqI;
   private oe cqJ;
   private ov cqK;
   private ox cqL;
   private te cqM;
   private sU cqN;
   private uT cqO;
   private uD cqP;
   private uV cqQ;
   private uE cqR;
   private tt cqS;
   private nQ cqT;
   private Metrics cqU;
   private Object cqV;
   private volatile boolean cqW = false;
   private volatile boolean cqX = false;
   private volatile boolean cqY = false;
   private boolean cqZ = false;
   private File cra;
   private FileConfiguration crb;
   private File crc;
   private FileConfiguration crd;
   private final Map<UUID, Long> cre = new ConcurrentHashMap<>();
   private final Map<UUID, Long> crf = new ConcurrentHashMap<>();
   private final Map<UUID, Long> crg = new ConcurrentHashMap<>();
   private Method crh = null;
   private boolean cri = true;

   public static PracticeBotPlugin Ay() {
      return cqq;
   }

   @Override
   public void onEnable() {
      cqq = this;
      this.cqs = new uv(this);

      try {
         this.AC();
         this.cqT = new nQ(this, this.cmO);
         this.AL();
         this.cqT.zS();
         this.cj(crj);
      } catch (Exception var2) {
         this.getLogger().severe("Failed to enable PracticeBot: " + var2.getMessage());
         var2.printStackTrace();
         Bukkit.getPluginManager().disablePlugin(this);
      }
   }

   @Override
   public void onDisable() {
      if (this.cqU != null) {
         try {
            this.cqU.shutdown();
         } catch (RuntimeException var9) {
            this.getLogger().warning("Could not stop bStats metrics cleanly: " + var9.getMessage());
         } finally {
            this.cqU = null;
         }
      }

      this.AV();
      this.AK();
      if (this.cqP != null) {
         this.cqP.shutdown();
         this.cqP = null;
      }

      if (this.cqR != null) {
         this.cqR.shutdown();
         this.cqR = null;
      }

      if (this.cqT != null) {
         this.cqT.shutdown();
         this.cqT = null;
      }

      boolean var1 = !Bukkit.isStopping();
      if (var1) {
         this.AX();
         this.AW();
         if (this.cqJ != null) {
            this.cqJ.Cx();
         }
      }

      if (var1 && this.cqF != null) {
         try {
            this.cqF.shutdown();
         } catch (RuntimeException var8) {
            this.getLogger().warning("Error restoring temporary Cart PvP world actions on disable: " + var8.getMessage());
         }
      }

      if (var1 && this.cqH != null) {
         try {
            this.cqH.Dh();
         } catch (RuntimeException var7) {
            this.getLogger().warning("Error restoring temporary UHC world actions on disable: " + var7.getMessage());
         }
      }

      if (this.cqS != null) {
         this.cqS.Nh();
         this.cqS = null;
      }

      if (this.cqL != null) {
         this.cqL.clear();
      }

      if (this.cqt != null) {
         this.cqt.fQ();
         this.cqt = null;
      }

      if (this.cqs != null) {
         this.cqs.Oh();
         this.cqs = null;
      }

      this.cqw = false;
      this.cqX = false;
      this.cqW = false;
      uk.reset();
      cqq = null;
      this.cj(crk);
   }

   private void Az() {
      if (!this.cqX && !this.cqY && this.isEnabled()) {
         this.cl(610839777);
         this.AD();
         this.AE();
         this.AF();
         this.AG();
         this.AH();
         this.AI();
         this.AZ();
         this.AO();
         this.AP();
         this.cl(1359893119);
         this.AR();
         this.cl(-1694144372);
         this.AN();
         this.pi();
         this.AM();
         this.Be();
         this.AJ();
         this.AQ();
         this.cl(1779033703);
         this.AA();
         this.cqX = true;
         this.getLogger().info(crl);
      }
   }

   private void AA() {
      try {
         this.cqU = new Metrics(this, 32912);
         this.cqU.addCustomChart(new SimplePie(crm, this::AB));
      } catch (RuntimeException var2) {
         this.cqU = null;
         this.getLogger().warning("Could not initialize anonymous bStats metrics: " + var2.getMessage());
      }
   }

   private String AB() {
      String var1 = (Bukkit.getName() + " " + Bukkit.getVersion() + " " + Bukkit.getServer().getClass().getName()).toLowerCase(Locale.ROOT);
      if (var1.contains(crn)) {
         return cro;
      } else {
         return this.cqs != null && this.cqs.Og() ? crp : crq;
      }
   }

   private void AC() {
      this.cmO = new nO(this);
      this.cmO.rJ();
      nY.b(this);
      if (this.cmO.xk() != null) {
         this.cj("Loaded " + this.cmO.xk().size() + " CPVP difficulty levels");
      }

      this.cj(crr);
   }

   private void AD() {
      this.cqz = new sW(this);
      this.cqz.LM();
      this.cqA = new sX(this, this.cqz);
      Bukkit.getPluginManager().registerEvents(this.cqA, this);
      this.cj(crs);
   }

   private void AE() {
      this.cqJ = new oe(this);
      this.cqR = new uE(this);
      this.cqL = new ox(this);
      this.cqK = new ov(this);
      this.cqM = new te(this);
      this.cqN = new sU(this);
      this.cj(crt);
   }

   private void AF() {
      this.cqB = new qW(this);
      this.cqC = new qU(this);
      Bukkit.getPluginManager().registerEvents(this.cqC, this);
      this.cj(cru);
   }

   private void AG() {
      this.cqD = new tL(this);
      this.cqE = new tJ(this);
      Bukkit.getPluginManager().registerEvents(this.cqE, this);
      this.cj(crv);
   }

   private void AH() {
      this.cqF = new pB(this);
      this.cqG = new pz(this);
      Bukkit.getPluginManager().registerEvents(this.cqG, this);
      this.cj(crw);
   }

   private void AI() {
      this.cqH = new vw(this);
      this.cqI = new vu(this);
      Bukkit.getPluginManager().registerEvents(this.cqI, this);
      this.cj(crx);
   }

   private void AJ() {
      if (Bukkit.getPluginManager().isPluginEnabled(cry)) {
         try {
            ClassLoader var1 = this.getClass().getClassLoader();
            Class.forName(crz, false, var1);
            Class var8 = Class.forName(crA, true, var1);
            Object var3 = var8.getConstructor(PracticeBotPlugin.class).newInstance(this);
            Method var4 = var8.getMethod(crB);
            Object var5 = var4.invoke(var3);
            if (Boolean.TRUE.equals(var5)) {
               this.cqV = var3;
               this.cj(crC);
            }
         } catch (ClassNotFoundException var6) {
            this.cqV = null;
         } catch (Throwable var7) {
            this.cqV = null;
            Throwable var2 = var7.getCause() != null ? var7.getCause() : var7;
            this.getLogger().warning("Could not register PlaceholderAPI expansion: " + var2.getMessage());
         }
      }
   }

   private void AK() {
      Object var1 = this.cqV;
      this.cqV = null;
      if (var1 != null) {
         try {
            Method var2 = var1.getClass().getMethod(crD);
            var2.invoke(var1);
         } catch (Throwable var3) {
         }
      }
   }

   private void pi() {
      PluginCommand var1 = this.getCommand(crE);
      if (var1 != null) {
         qM var2 = new qM(this);
         var1.setExecutor(var2);
         var1.setTabCompleter(var2);
      } else {
         this.getLogger().warning(crF);
      }

      PluginCommand var4 = this.getCommand(crG);
      if (var4 != null) {
         qK var3 = new qK(this);
         var4.setExecutor(var3);
         var4.setTabCompleter(var3);
      } else {
         this.getLogger().warning(crH);
      }

      this.AL();
      this.cj(crI);
   }

   private void AL() {
      if (!this.cqZ) {
         PluginCommand var1 = this.getCommand(crJ);
         if (var1 == null) {
            this.getLogger().warning(crK);
         } else {
            qH var2 = new qH(this);
            var1.setExecutor(var2);
            var1.setTabCompleter(var2);
            Bukkit.getPluginManager().registerEvents(var2, this);
            this.cqZ = true;
            this.cj(crL);
         }
      }
   }

   private void AM() {
      Bukkit.getPluginManager().registerEvents(new tI(this), this);
      Bukkit.getPluginManager().registerEvents(new tx(this), this);
      Bukkit.getPluginManager().registerEvents(new tA(this), this);
      Bukkit.getPluginManager().registerEvents(new tB(this), this);
      Bukkit.getPluginManager().registerEvents(new tC(this), this);
      Bukkit.getPluginManager().registerEvents(new tH(this), this);
      Bukkit.getPluginManager().registerEvents(new tw(), this);
      Bukkit.getPluginManager().registerEvents(this.cqN, this);
      Bukkit.getPluginManager().registerEvents(this.cqQ, this);
      this.cj(crM);
   }

   private void AN() {
      try {
         this.crh = LivingEntity.class.getMethod(crN, EquipmentSlot.class);
         this.cj(crO);
      } catch (NoSuchMethodException var2) {
         this.cri = false;
         this.cj(crP);
      }
   }

   private void AO() {
      this.cqO = new uT(this);
      this.cqO.rJ();
      this.cqP = new uD(this);
      this.cqP.rJ();
      this.cj(crQ);
   }

   private void AP() {
      this.cqQ = new uV(this);
      this.cqQ.De();
      this.cj(crR);
   }

   private void AQ() {
      this.cqt = new us(this);
      this.cqt.fR();
      this.cj(crS);
      this.AS();
   }

   private void AR() {
      this.cqS = new tt(this);
      this.cj(crT);
   }

   private void AS() {
      if (this.isEnabled()) {
         try {
            if (!uk.b(this)) {
               this.cP(crU);
               return;
            }

            this.cqw = true;
            this.getLogger().info("NPC provider initialized: " + uk.Ob() + ".");
            this.cqJ.Cv();
            this.AY();
            this.cqs.c(this::AY, 80L);
            this.AU();
         } catch (Exception var2) {
            this.getLogger().warning("NPC provider init error: " + var2.getMessage());
            this.cP(crV);
         }
      }
   }

   @Override
   public NPCRegistry a(NPCDataStore var1) {
      return this.AT().c(var1);
   }

   @Override
   public NPCRegistry a(String var1, NPCDataStore var2) {
      return this.AT().b(var1, var2);
   }

   @Override
   public AsyncChunkCache ia() {
      return this.AT().ia();
   }

   @Override
   public BehaviorRegistry ib() {
      return null;
   }

   @Override
   public CommandManager ic() {
      return this.cqu;
   }

   @Override
   public NPCSelector npcSelector() {
      return null;
   }

   @Override
   public ExpressionRegistry ig() {
      return null;
   }

   @Override
   public LocationLookup ii() {
      return this.AT().ii();
   }

   @Override
   public NPCRegistry bo(String var1) {
      return this.AT().eI(var1);
   }

   @Override
   public NMSHelper ij() {
      return this.cqv;
   }

   @Override
   public Iterable<NPCRegistry> ik() {
      return this.AT().Oc();
   }

   @Override
   public NPCRegistry il() {
      return this.AT().Od();
   }

   @Override
   public ClassLoader iF() {
      return this.getClassLoader();
   }

   @Override
   public TemplateRegistry io() {
      return null;
   }

   @Override
   public NPCRegistry ip() {
      return this.AT().Oe();
   }

   @Override
   public TraitFactory iq() {
      return this.AT().iq();
   }

   @Override
   public void iG() {
      this.getLogger().warning(crW);
   }

   @Override
   public void bp(String var1) {
      this.AT().eJ(var1);
   }

   @Override
   public void b(NPCDataStore var1) {
      this.AT().d(var1);
   }

   private us AT() {
      us var1 = this.cqt;
      if (var1 == null) {
         throw new IllegalStateException(crX);
      } else {
         return var1;
      }
   }

   private void cP(String var1) {
      if (this.isEnabled()) {
         this.cqx++;
         if (this.cqx <= 15) {
            this.getLogger().warning(var1 + " - retrying... (" + this.cqx + "/15)");
            this.cqs.c(this::AS, 40L);
         } else {
            this.getLogger().severe(crY);
         }
      }
   }

   private void AU() {
      if (!this.Bf()) {
         this.getLogger().warning(crZ);
      } else if (!this.cqr) {
         this.cqr = true;
         this.cqK.De();
      }
   }

   private void AV() {
      this.cqr = false;
      if (this.cqK != null) {
         this.cqK.shutdown();
      }
   }

   private void AW() {
      if (this.cqw) {
         try {
            int var1 = 0;

            for (ud var3 : uk.Oa()) {
               if (this.cqJ.e(var3)) {
                  var1++;
               }
            }

            this.cqJ.a(oi.PLUGIN_DISABLE);
            if (var1 > 0) {
               this.cj("Removed " + var1 + " PracticeBot NPC(s) on shutdown.");
            }
         } catch (Exception var4) {
            this.getLogger().warning("Error removing NPCs on disable: " + var4.getMessage());
         }
      }
   }

   private void AX() {
      if (this.cqQ != null) {
         this.cqQ.shutdown();
      }
   }

   private void AY() {
      if (this.cqw) {
         try {
            int var1 = this.cqJ.Co();
            if (var1 > 0) {
               this.cj("Cleaned up " + var1 + " leftover PracticeBot NPC(s).");
            }
         } catch (Exception var2) {
            this.getLogger().warning("Error cleaning up leftover NPCs: " + var2.getMessage());
         }
      }
   }

   private void AZ() {
      this.crc = new File(this.getDataFolder(), csa);
      this.crd = wd.a(this, this.crc, csa);
      this.cra = new File(this.getDataFolder(), csb);
      this.crb = wd.a(this, this.cra, csb);
      boolean var1 = b(this.crd, this.crd);
      boolean var2 = a(this.crb);
      if (b(this.crb, this.crd)) {
         var1 = true;
         var2 = true;
      }

      if (a(this.crd, this.crb)) {
         var1 = true;
         var2 = true;
      }

      if (var1) {
         this.Ba();
      }

      if (var2) {
         this.Bd();
      }

      try {
         g(this.crc);
      } catch (IOException var4) {
         this.getLogger().warning("Could not clean legacy default_inv.yml comments: " + var4.getMessage());
      }
   }

   static boolean g(File var0) {
      if (var0 != null && var0.isFile()) {
         String var1 = Files.readString(var0.toPath(), StandardCharsets.UTF_8);
         boolean var2 = var1.contains(csc);
         boolean var3 = var1.contains(csd);
         if (!var2 && !var3) {
            return false;
         } else {
            ArrayList var4 = new ArrayList<>(Arrays.asList(var1.split(cse, -1)));
            if (var2) {
               int var5;
               for (var5 = 0; var5 < var4.size(); var5++) {
                  String var6 = ((String)var4.get(var5)).trim();
                  if (!var6.isEmpty() && !var6.startsWith(csf)) {
                     break;
                  }
               }

               var4 = new ArrayList(var4.subList(var5, var4.size()));
            }

            ArrayList var10 = new ArrayList();
            boolean var11 = false;

            for (String var8 : var4) {
               if (!var11 && var8.contains(csd)) {
                  while (!var10.isEmpty()) {
                     String var14 = ((String)var10.get(var10.size() - 1)).trim();
                     if (!var14.isEmpty() && !var14.matches(csg)) {
                        break;
                     }

                     var10.remove(var10.size() - 1);
                  }

                  var11 = true;
               } else {
                  if (var11) {
                     String var9 = var8.trim();
                     if (var9.isEmpty() || var9.startsWith(csf)) {
                        continue;
                     }

                     var11 = false;
                  }

                  var10.add(var8);
               }
            }

            while (!var10.isEmpty() && ((String)var10.get(var10.size() - 1)).isBlank()) {
               var10.remove(var10.size() - 1);
            }

            String var12 = String.join(csh, var10);
            String var13 = csi;
            String var15 = (var2 ? var13 : "") + var12 + "\n";
            if (var15.equals(var1.replace(csj, csh))) {
               return false;
            } else {
               Files.writeString(var0.toPath(), var15, StandardCharsets.UTF_8);
               return true;
            }
         }
      } else {
         return false;
      }
   }

   static boolean a(FileConfiguration var0) {
      return a(var0, var0);
   }

   private static boolean a(FileConfiguration var0, FileConfiguration var1) {
      boolean var2 = false;
      if (var0.contains(csk)) {
         String var3 = var0.getString(csk, "");
         String var4 = var0.getString(csl, "");
         if (!var3.isEmpty() && var0.getString(csm, "").isEmpty()) {
            var0.set(csm, var3);
            var0.set(csn, var4);
         }

         var0.set(csk, null);
         var0.set(csl, null);
         var2 = true;
      }

      if (var0.contains(cso)) {
         String var21 = var0.getString(cso, "");
         String var23 = var0.getString(csp, "");
         if (!var21.isEmpty() && var0.getString(csq, "").isEmpty()) {
            var0.set(csq, var21);
            var0.set(csr, var23);
         }

         var0.set(cso, null);
         var0.set(csp, null);
         var2 = true;
      }

      String[] var22 = new String[]{css, cst, csu, csv};
      nN[] var24 = new nN[]{nN.NORMAL, nN.CPVP, nN.MACE, nN.CART, nN.UHC};

      for (String var8 : var22) {
         String var9 = var8 + "-trim-pattern";
         String var10 = var8 + "-trim-material";
         boolean var11 = var0.contains(var9);
         boolean var12 = var0.contains(var10);
         String var13 = var0.getString(var9, "");
         String var14 = var0.getString(var10, "");

         for (nN var18 : var24) {
            String var19 = c(var18, var8, csw);
            String var20 = c(var18, var8, csx);
            if (!var1.contains(var19) || var11 && var1.getString(var19, "").isBlank()) {
               var1.set(var19, var13);
               var2 = true;
            }

            if (!var1.contains(var20) || var12 && var1.getString(var20, "").isBlank()) {
               var1.set(var20, var14);
               var2 = true;
            }
         }

         if (var11 || var12) {
            var0.set(var9, null);
            var0.set(var10, null);
            var2 = true;
         }
      }

      return var2;
   }

   static boolean b(FileConfiguration var0, FileConfiguration var1) {
      String[] var2 = new String[]{csy, csz, csA, csB, csC, csD, csE, csF};
      boolean var3 = Arrays.stream(var2).anyMatch(var0::contains);
      if (!var3) {
         return false;
      } else {
         String var4 = var0.getString(csy, csG);
         String var5 = var0.getString(csD, var4);
         String var6 = var0.getString(csz, csH);
         String var7 = var0.getString(csA, csH);
         String var8 = var0.getString(csB, csH);
         String var9 = var0.getString(csC, csH);
         String var10 = var0.getString(csE, csI);
         int var11 = Math.max(0, var0.getInt(csF, 99));

         for (String var13 : List.of(csJ, csK)) {
            String var14 = "bots." + var13;
            var1.set(var14 + ".armor.helmet.material", var4);
            var1.set(var14 + ".armor.chestplate.material", var4);
            var1.set(var14 + ".armor.leggings.material", var5);
            var1.set(var14 + ".armor.boots.material", var4);
            var1.set(var14 + ".armor.helmet.enchant", var6);
            var1.set(var14 + ".armor.chestplate.enchant", var7);
            var1.set(var14 + ".armor.leggings.enchant", csK.equals(var13) ? csL : var8);
            var1.set(var14 + ".armor.boots.enchant", var9);
            var1.set(var14 + ".offhand.type", var10);
            var1.set(var14 + ".offhand.amount", var11);
         }

         for (String var15 : var2) {
            var0.set(var15, null);
         }

         return true;
      }
   }

   private static String a(nN var0, String var1) {
      nN var2 = var0 != null && var0 != nN.DUMMY ? var0 : nN.NORMAL;
      if (var1 != null && !var1.isBlank()) {
         return "bots." + var2.name().toLowerCase(Locale.ROOT) + "." + var1;
      } else {
         throw new IllegalArgumentException(csM);
      }
   }

   public String a(nN var1, String var2, String var3) {
      return this.crd.getString(a(var1, var2), var3);
   }

   public int a(nN var1, String var2, int var3) {
      return this.crd.getInt(a(var1, var2), var3);
   }

   public void Ba() {
      try {
         this.crd.save(this.crc);
      } catch (IOException var2) {
         this.getLogger().severe("Error saving default_inv.yml: " + var2.getMessage());
      }
   }

   public void Bb() {
      this.AZ();
   }

   public void Bc() {
      this.AZ();
   }

   public void Bd() {
      try {
         this.crb.save(this.cra);
      } catch (IOException var2) {
         this.getLogger().severe("Error saving bot_trim.yml: " + var2.getMessage());
      }
   }

   public String b(nN var1, String var2) {
      return this.crb.getString(this.b(var1, var2, csw), "");
   }

   public String c(nN var1, String var2) {
      return this.crb.getString(this.b(var1, var2, csx), "");
   }

   public void a(nN var1, String var2, String var3, String var4) {
      this.crb.set(this.b(var1, var2, var3), var4 == null ? "" : var4);
   }

   public String b(nN var1, String var2, String var3) {
      return c(var1, var2, var3);
   }

   private static String c(nN var0, String var1, String var2) {
      nN var3 = var0 != null && var0 != nN.DUMMY ? var0 : nN.NORMAL;
      String var5 = var1 == null ? "" : var1.toLowerCase(Locale.ROOT);
      switch (var5) {
         case css:
         case cst:
         case csu:
         case csv:
            String var4 = var1.toLowerCase(Locale.ROOT);
            String var9 = var2 == null ? "" : var2.toLowerCase(Locale.ROOT);
            switch (var9) {
               case csw:
               case csx:
                  var5 = var2.toLowerCase(Locale.ROOT);
                  return "bots." + var3.name().toLowerCase(Locale.ROOT) + "." + var4 + "." + var5;
               default:
                  throw new IllegalArgumentException("Unknown armor trim property: " + var2);
            }
         default:
            throw new IllegalArgumentException("Unknown armor trim piece: " + var1);
      }
   }

   private void Be() {
      try {
         Class.forName(csN);
         Bukkit.getPluginManager().registerEvents(new nZ(this), this);
         this.cj(csO);
      } catch (ClassNotFoundException var2) {
         this.cj(csP);
      }
   }

   public boolean Bf() {
      return this.ck(324508639);
   }

   public boolean Bg() {
      return this.ck(1779033703);
   }

   public boolean Bh() {
      return this.ck(-1150833019);
   }

   public boolean Bi() {
      return this.ck(1013904242);
   }

   public boolean Bj() {
      return this.ck(-1521486534);
   }

   public boolean Bk() {
      return this.ck(1359893119);
   }

   public boolean Bl() {
      return this.ck(-1694144372);
   }

   private boolean ck(int var1) {
      nQ var2 = this.cqT;
      return this.cqW && var2 != null && var2.cj(var1);
   }

   private void cl(int var1) {
      nQ var2 = this.cqT;
      if (var2 == null || !var2.cj(var1)) {
         throw new IllegalStateException(csQ);
      }
   }

   public nQ Bm() {
      return this.cqT;
   }

   public void a(boolean var1, String var2) {
      if (var1) {
         if (!this.cqY && this.isEnabled()) {
            boolean var3 = !this.cqW;
            this.cqW = true;

            try {
               this.Az();
               if (this.cqS != null) {
                  this.cqS.Ng();
               }

               if (var3) {
                  this.cj(csR);
               }

               if (this.cqw && !this.cqr && this.cqK != null) {
                  this.AU();
               }
            } catch (RuntimeException var5) {
               this.cqW = false;
               this.cqY = true;
               this.getLogger().severe("Licensed startup failed: " + var5.getMessage());
               var5.printStackTrace();
               Bukkit.getPluginManager().disablePlugin(this);
            }
         }
      } else {
         this.cqW = false;
         if (!this.cqX) {
            this.getLogger().warning(csS);
         } else if (!this.cqY) {
            this.cqY = true;
            this.AV();
            if (this.cqS != null) {
               this.cqS.Nh();
            }

            if (this.cqQ != null) {
               this.cqQ.shutdown();
            }

            if (this.cqw && this.cqJ != null) {
               this.cqJ.a(oi.PLUGIN_DISABLE);
            }

            this.getLogger().severe("PracticeBot disabled because its license is not valid: " + (var2 != null && !var2.isBlank() ? var2 : csT));
            Bukkit.getPluginManager().disablePlugin(this);
         }
      }
   }

   public void Bn() {
      if (!this.Bf()) {
         throw new IllegalStateException(csU);
      }
   }

   public String Bo() {
      return nY.cK(csV);
   }

   public File Bp() {
      File var1 = this.getFile();
      File var2 = this.getDataFolder() == null ? null : this.getDataFolder().getParentFile();
      if (var1 != null && var2 != null) {
         File var3 = new File(var2, var1.getName());
         if (var3.isFile()) {
            return var3;
         }
      }

      return var1;
   }

   public boolean Bq() {
      nO var1 = this.cmO;
      return var1 != null && (var1.zJ() || var1.zK());
   }

   public void cj(String var1) {
      if (this.Bq()) {
         this.getLogger().info(var1);
      }
   }

   public void n(Supplier<String> var1) {
      if (this.Bq()) {
         this.getLogger().info((String)var1.get());
      }
   }

   public boolean Br() {
      return this.cqw;
   }

   public nO Bs() {
      return this.cmO;
   }

   public sW Bt() {
      return this.cqz;
   }

   public sX Bu() {
      return this.cqA;
   }

   public qW Bv() {
      return this.cqB;
   }

   public qU Bw() {
      return this.cqC;
   }

   public tL Bx() {
      return this.cqD;
   }

   public tJ By() {
      return this.cqE;
   }

   public pB Bz() {
      return this.cqF;
   }

   public pz BA() {
      return this.cqG;
   }

   public vw BB() {
      return this.cqH;
   }

   public vu BC() {
      return this.cqI;
   }

   public uv BD() {
      return this.cqs;
   }

   public oe BE() {
      return this.cqJ;
   }

   public ov BF() {
      return this.cqK;
   }

   public ox BG() {
      return this.cqL;
   }

   public te BH() {
      return this.cqM;
   }

   public sU BI() {
      return this.cqN;
   }

   public uT BJ() {
      return this.cqO;
   }

   public uD BK() {
      return this.cqP;
   }

   public uV BL() {
      return this.cqQ;
   }

   public uE BM() {
      return this.cqR;
   }

   public tt BN() {
      return this.cqS;
   }

   public FileConfiguration BO() {
      return this.crb;
   }

   public FileConfiguration BP() {
      return this.crd;
   }

   public Map<UUID, Long> BQ() {
      return this.cre;
   }

   public Map<UUID, Long> BR() {
      return this.crf;
   }

   public Map<UUID, Long> BS() {
      return this.crg;
   }

   public Method BT() {
      return this.crh;
   }

   public boolean BU() {
      return this.cri;
   }

   public void ar(Player var1) {
      this.crf.put(var1.getUniqueId(), System.currentTimeMillis());
   }

   public boolean as(Player var1) {
      Long var2 = this.crf.get(var1.getUniqueId());
      if (var2 == null) {
         return false;
      } else if (System.currentTimeMillis() - var2 > 10000L) {
         this.crf.remove(var1.getUniqueId());
         return false;
      } else {
         return true;
      }
   }
}
