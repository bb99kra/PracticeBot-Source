package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredServiceProvider;

final class eR {
   private final fw Pc;
   private SchedulerTask Pd;

   eR(fw var1) {
      this.Pc = var1;
   }

   void fQ() {
      if (this.Pd != null) {
         this.Pd.cancel();
         this.Pd = null;
      }
   }

   void fR() {
      this.Pd = NexusCoreAPI.in().a(() -> {
         eU var1 = this.gs();
         if (var1.gx() > 0) {
            this.Pc.getLogger().warning(PL + var1.gx() + PM);
         } else if (var1.gz() > 0) {
            this.Pc.getLogger().info(PN + var1.gz() + PO);
         } else {
            this.Pc.getLogger().info(PP);
         }
      }, 40L);
   }

   eU gs() {
      ArrayList var1 = new ArrayList();
      String var2 = this.gt();
      var1.add(new eS(eT.PASS, Pe, var2 + Pf + Bukkit.getVersion()));
      var1.add(new eS(eT.PASS, Pg, SpigotUtil.oF() ? Ph : Pi));
      var1.add(new eS(eT.PASS, Pj, Pk));
      File var3 = this.Pc.getDataFolder();
      File var4 = var3.exists() ? var3 : var3.getParentFile();
      if (var4 != null && var4.canWrite()) {
         var1.add(new eS(eT.PASS, Pl, Pn));
      } else {
         var1.add(new eS(eT.FAIL, Pl, Pm));
      }

      this.a(var1, Po, false, Pp);
      this.a(var1, Pq, false, Pr);
      this.a(var1, Ps, false, Pt);
      this.a(var1, new String[]{Pu}, Pu, false);
      this.a(var1, new String[]{Pv}, Pv, false);
      this.a(var1, new String[]{Pw}, Pw, false);
      Plugin var5 = Bukkit.getPluginManager().getPlugin(Px);
      RegisteredServiceProvider var6 = null;

      try {
         var6 = Bukkit.getServicesManager().getRegistration(Economy.class);
      } catch (Throwable var8) {
      }

      if (var5 == null) {
         var1.add(new eS(eT.WARN, Py, Pz));
      } else if (var6 != null && var6.getProvider() != null) {
         var1.add(new eS(eT.PASS, Py, PB + ((Economy)var6.getProvider()).getName()));
      } else {
         var1.add(new eS(eT.WARN, Py, PA));
      }

      if (Bukkit.getWorlds().isEmpty()) {
         var1.add(new eS(eT.FAIL, PC, PD));
      } else {
         var1.add(new eS(eT.PASS, PC, Bukkit.getWorlds().size() + PE));
      }

      return new eU(var1);
   }

   private void a(List<eS> var1, String[] var2, String var3, boolean var4) {
      for (String var8 : var2) {
         Plugin var9 = Bukkit.getPluginManager().getPlugin(var8);
         if (var9 != null && var9.isEnabled()) {
            var1.add(new eS(eT.PASS, var3, var9.getDescription().getVersion() + PF));
            return;
         }
      }

      var1.add(new eS(var4 ? eT.FAIL : eT.INFO, var3, PG));
   }

   private void a(List<eS> var1, String var2, boolean var3, String var4) {
      Plugin var5 = Bukkit.getPluginManager().getPlugin(var2);
      if (var5 != null && var5.isEnabled()) {
         var1.add(new eS(eT.PASS, var2, var5.getDescription().getVersion() + PF));
      } else {
         var1.add(new eS(var3 ? eT.FAIL : eT.INFO, var2, var4));
      }
   }

   private String gt() {
      String var1 = Bukkit.getName();
      if (!PH.equalsIgnoreCase(var1) && !var1.toLowerCase(Locale.ROOT).contains(PI)) {
         return SpigotUtil.oF() ? PJ : PK;
      } else {
         return PH;
      }
   }
}
