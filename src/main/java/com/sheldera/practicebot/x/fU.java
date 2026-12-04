package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.UUID;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

public class fU {
   private final gb aPs;
   private final Plugin aPt;

   public fU(JavaPlugin var1, int var2) {
      this.aPt = var1;
      File var3 = new File(var1.getDataFolder().getParentFile(), aPu);
      File var4 = new File(var3, aPv);
      YamlConfiguration var5 = YamlConfiguration.loadConfiguration(var4);
      if (!var5.isSet(aPw)) {
         var5.addDefault(aPx, true);
         var5.addDefault(aPw, UUID.randomUUID().toString());
         var5.addDefault(aPy, false);
         var5.addDefault(aPz, false);
         var5.addDefault(aPA, false);
         var5.options().header(aPB).copyDefaults(true);

         try {
            var5.save(var4);
         } catch (IOException var11) {
         }
      }

      boolean var6 = var5.getBoolean(aPx, true);
      String var7 = var5.getString(aPw);
      boolean var8 = var5.getBoolean(aPy, false);
      boolean var9 = var5.getBoolean(aPz, false);
      boolean var10 = var5.getBoolean(aPA, false);
      this.aPs = new gb(
         aPC,
         var7,
         var2,
         var6,
         this::a,
         this::b,
         NexusCoreAPI.in()::i,
         var1::isEnabled,
         (var1x, var2x) -> this.aPt.getLogger().log(Level.WARNING, var1x, var2x),
         var1x -> this.aPt.getLogger().log(Level.INFO, var1x),
         var8,
         var9,
         var10
      );
   }

   public void a(fX var1) {
      this.aPs.a(var1);
   }

   private void a(fZ var1) {
      var1.g(aPD, this.getPlayerAmount());
      var1.g(aPE, Bukkit.getOnlineMode() ? 1 : 0);
      var1.s(aPF, Bukkit.getVersion());
      var1.s(aPG, Bukkit.getName());
      var1.s(aPH, System.getProperty(aPI));
      var1.s(aPJ, System.getProperty(aPK));
      var1.s(aPL, System.getProperty(aPM));
      var1.s(aPN, System.getProperty(aPO));
      var1.g(aPP, Runtime.getRuntime().availableProcessors());
   }

   private void b(fZ var1) {
      var1.s(aPQ, this.aPt.getDescription().getVersion());
   }

   private int getPlayerAmount() {
      try {
         Method var1 = Class.forName(aPR).getMethod(aPS);
         return var1.getReturnType().equals(Collection.class)
            ? ((Collection)var1.invoke(Bukkit.getServer())).size()
            : ((Player[])var1.invoke(Bukkit.getServer())).length;
      } catch (Exception var2) {
         return Bukkit.getOnlinePlayers().size();
      }
   }
}
