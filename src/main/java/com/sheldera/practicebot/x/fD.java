package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusNpcAPI;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Map.Entry;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.ServicePriority;

final class fD {
   private eD ua;
   private eH uB;
   private eK uF;
   private eV Na;
   private eY uD;
   private eR uE;
   private fd uM;
   private fk alx;
   private fl uG;
   private fn uH;
   private fu uf;
   private fI ue;
   private fx uK;
   private ex aly;
   private fy alz;
   private fA uN;
   private fC alA;
   private fF alB;
   private fH uO;
   private final fw alC;
   private YamlConfiguration adK;

   fD(fw var1) {
      this.alC = var1;
   }

   void fR() {
      File var1 = this.hB();
      this.b(var1);
      if (!var1.exists()) {
         this.alC.saveResource(alD, false);
      }

      this.adK = this.c(var1);
      this.uf = new fu(this.alC);
      lt.setEnabled(this.adK.getBoolean(alE, true));
      this.ue = new fI(this.adK);
      Bukkit.getPluginManager().registerEvents(this.ue, this.alC);
      this.ue.hF();
      this.Na = new eV(this.alC);
      this.uN = new fA(this.alC, this.Na);
      this.uB = new eH(this.alC, this.Na);
      Bukkit.getPluginManager().registerEvents(this.uB, this.alC);
      this.ua = new eD(this.alC, this.uN, this.uB, this.uf);
      Bukkit.getPluginManager().registerEvents(this.ua, this.alC);
      Bukkit.getMessenger().registerOutgoingPluginChannel(this.alC, alF);
      this.uF = new eK(this.alC, this.ua, this.uN, this.uB, this.uf);
      this.ua.a(this.uF);
      Bukkit.getPluginManager().registerEvents(this.uF, this.alC);
      this.uD = new eY(this.uN);
      Bukkit.getPluginManager().registerEvents(this.uD, this.alC);
      this.uG = new fl(this.alC, this.Na, this.ue);
      this.uO = new fH(this.alC, this.adK);
      Bukkit.getPluginManager().registerEvents(this.uO, this.alC);
      this.alx = new fk(this.adK);
      this.uM = new fd(this.alC, this.ue, this.ua, this.uD, this.alx, this.uF, this.uG, this.uO, this.uf);
      Bukkit.getPluginManager().registerEvents(this.uM, this.alC);
      this.alB = new fF(this.uM.gF(), this.uf);
      Bukkit.getPluginManager().registerEvents(this.alB, this.alC);
      this.alB.fR();
      this.uK = new fx();
      Bukkit.getPluginManager().registerEvents(this.uK, this.alC);
      this.alz = new fy(this.alC, this.adK);
      this.alz.fR();
      this.uE = new eR(this.alC);
      this.uE.fR();
      this.uH = new fn(this.alC, this.ue, this.ua, this.uf);
      this.aly = new ex(this.alC, this.ue, this.ua, this.uK, this.uM, this.uD, this.uF, this.uN, this.uG, this.uB, this.uE, this.uO, this.uH, this.uf);
      this.aly.fR();
      this.alA = new fC(this.ue, this.ua, this.uN, this.uB, this.uO, this.uM);
      Bukkit.getServicesManager().register(NexusNpcAPI.class, this.alA, this.alC, ServicePriority.Normal);
      this.alC.getLogger().info(alG);
      this.alC.getLogger().info(alH);
   }

   void fQ() {
      if (this.alA != null) {
         Bukkit.getServicesManager().unregister(NexusNpcAPI.class, this.alA);
         this.alA = null;
      }

      if (this.aly != null) {
         this.aly.fQ();
         this.aly = null;
      }

      if (this.uE != null) {
         this.uE.fQ();
         this.uE = null;
      }

      if (this.uO != null) {
         HandlerList.unregisterAll(this.uO);
         this.uO.fQ();
         this.uO = null;
      }

      if (this.uH != null) {
         this.uH.fQ();
         this.uH = null;
      }

      if (this.alz != null) {
         this.alz.fQ();
         this.alz = null;
      }

      if (this.ua != null) {
         HandlerList.unregisterAll(this.ua);
         this.ua.fQ();
         this.ua = null;
      }

      if (this.uF != null) {
         HandlerList.unregisterAll(this.uF);
         this.uF.fQ();
         this.uF = null;
      }

      if (this.uD != null) {
         HandlerList.unregisterAll(this.uD);
         this.uD.fQ();
         this.uD = null;
      }

      this.uG = null;
      if (this.alB != null) {
         HandlerList.unregisterAll(this.alB);
         this.alB.fQ();
         this.alB = null;
      }

      if (this.uM != null) {
         HandlerList.unregisterAll(this.uM);
         this.uM.fQ();
         this.uM = null;
      }

      this.alx = null;
      if (this.uK != null) {
         HandlerList.unregisterAll(this.uK);
         this.uK.fQ();
         this.uK = null;
      }

      if (this.ue != null) {
         HandlerList.unregisterAll(this.ue);
         this.ue.clear();
         this.ue = null;
      }

      if (this.uB != null) {
         HandlerList.unregisterAll(this.uB);
         this.uB.fQ();
         this.uB = null;
      }

      this.uN = null;
      if (this.Na != null) {
         this.Na.close();
         this.Na = null;
      }

      this.adK = null;
      this.uf = null;
      lt.setEnabled(false);
   }

   Boolean b(CommandSender var1, Command var2, String var3, String[] var4) {
      return this.aly == null ? null : this.aly.a(var1, var2, var3, var4);
   }

   int hz() {
      return this.adK != null && this.adK.getBoolean(alI, false) ? Math.max(0, this.adK.getInt(alJ, 0)) : 0;
   }

   String hA() {
      return alK;
   }

   void hx() {
      File var1 = this.hB();
      this.adK = this.c(var1);
      lt.setEnabled(this.adK.getBoolean(alE, true));
      if (this.uf != null) {
         this.uf.hs();
      }

      if (this.ue != null) {
         this.ue.b(this.adK);
      }

      if (this.alx != null) {
         this.alx.b(this.adK);
      }

      if (this.alz != null) {
         this.alz.b(this.adK);
      }

      if (this.uO != null) {
         this.uO.b(this.adK);
      }
   }

   private void b(File var1) {
      if (!var1.exists()) {
         File var2 = new File(this.alC.getDataFolder(), alL);
         File var3 = new File(this.alC.getDataFolder(), alM);
         File var4 = var2.exists() ? var2 : var3;
         if (var4.exists()) {
            try {
               File var5 = new File(this.alC.getDataFolder(), alN);
               if (!var5.exists() && !var5.mkdirs()) {
                  throw new IOException(alO);
               }

               File var6 = new File(var5, var4 == var2 ? alP : alQ);
               Files.move(var4.toPath(), var6.toPath(), StandardCopyOption.REPLACE_EXISTING);
               this.alC.saveResource(alD, false);
               YamlConfiguration var7 = YamlConfiguration.loadConfiguration(var6);
               YamlConfiguration var8 = YamlConfiguration.loadConfiguration(var1);

               for (Entry var10 : var7.getValues(true).entrySet()) {
                  if (!(var10.getValue() instanceof ConfigurationSection)) {
                     String var11 = (String)var10.getKey();
                     String var12 = var11;
                     if (var4 == var3) {
                        var12 = null;
                        if (var11.startsWith(alR)) {
                           var12 = alS + var11.substring(alR.length());
                        } else if (var11.startsWith(alT)) {
                           var12 = alU + var11.substring(alT.length());
                        } else if (var11.startsWith(alV)) {
                           var12 = alW + var11.substring(alV.length());
                        } else if (var11.equals(alX)) {
                           var12 = alI;
                        } else if (var11.equals(alY)) {
                           var12 = alJ;
                        }
                     }

                     if (var12 != null) {
                        var8.set(var12, var10.getValue());
                     }
                  }
               }

               var8.set(alZ, 2);
               var8.save(var1);
            } catch (IOException var13) {
               this.alC.getLogger().warning(ama + var13.getMessage());
            }
         }
      }
   }

   private File hB() {
      return new File(this.alC.getDataFolder(), alD);
   }

   private YamlConfiguration c(File var1) {
      YamlConfiguration var2 = YamlConfiguration.loadConfiguration(var1);

      try (InputStream var3 = this.alC.getResource(alD)) {
         if (var3 != null) {
            YamlConfiguration var4 = YamlConfiguration.loadConfiguration(new InputStreamReader(var3, StandardCharsets.UTF_8));
            var2.setDefaults(var4);
            var2.options().copyDefaults(true);
            var2.save(var1);
         }
      } catch (IOException var8) {
         this.alC.getLogger().warning(amb + var8.getMessage());
      }

      return var2;
   }
}
