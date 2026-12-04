package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

public class gv {
   private final YamlConfiguration aUc;
   private final File aUd;
   static boolean aUe = true;

   public gv(File var1) {
      File var2 = new File(var1, aUf);
      if (!var2.exists() && !var2.mkdirs()) {
         throw new IllegalStateException(aUg);
      } else {
         this.aUd = new File(var2, aUh);
         this.e(new File(var1, aUi));
         this.aUc = YamlConfiguration.loadConfiguration(this.aUd);
         this.aUc.options().header(aUj);

         for (gw var6 : gw.values()) {
            var6.migrateLegacyPath(this.aUc);
            if (!this.aUc.contains(var6.path)) {
               var6.setAtKey(this.aUc);
            } else {
               var6.loadFromKey(this.aUc);
            }
         }

         b(this.aUc);
         this.pv();
         this.save();
      }
   }

   private void e(File var1) {
      if (!this.aUd.exists() && var1.exists()) {
         try {
            Files.move(var1.toPath(), this.aUd.toPath(), StandardCopyOption.REPLACE_EXISTING);
         } catch (IOException var5) {
            try {
               Files.copy(var1.toPath(), this.aUd.toPath(), StandardCopyOption.REPLACE_EXISTING);
               Files.delete(var1.toPath());
            } catch (IOException var4) {
               var5.addSuppressed(var4);
               throw new IllegalStateException(aUk, var5);
            }
         }
      }
   }

   public void hs() {
      try {
         this.aUc.load(this.aUd);
      } catch (Exception var5) {
         var5.printStackTrace();
      }

      for (gw var4 : gw.values()) {
         var4.migrateLegacyPath(this.aUc);
         if (!this.aUc.contains(var4.path)) {
            var4.setAtKey(this.aUc);
         } else {
            var4.loadFromKey(this.aUc);
         }
      }

      b(this.aUc);
      this.pv();
      this.save();
   }

   private static void b(ConfigurationSection var0) {
      for (String var2 : Lists.newArrayList(var0.getKeys(false))) {
         ConfigurationSection var3 = var0.getConfigurationSection(var2);
         if (var3 != null) {
            b(var3);
            if (var3.getKeys(false).isEmpty()) {
               var0.set(var2, null);
            }
         }
      }
   }

   public void save() {
      try {
         this.aUc.save(this.aUd);
      } catch (IOException var2) {
         var2.printStackTrace();
      }
   }

   private void pv() {
      File var1 = null;
      if (!gw.DEBUG_FILE.asString().isEmpty()) {
         var1 = new File(NexusCoreAPI.im().getDataFolder(), gw.DEBUG_FILE.asString());
      }

      Messaging.a(
         var1,
         gw.DEBUG_MODE.asBoolean(),
         gw.RESET_FORMATTING_ON_COLOR_CHANGE.asBoolean(),
         gw.MESSAGE_COLOUR.asString(),
         gw.HIGHLIGHT_COLOUR.asString(),
         gw.ERROR_COLOUR.asString(),
         lc::sendComponent
      );
   }

   static {
      try {
         ConfigurationSection.class.getMethod(aUl, String.class, List.class);
      } catch (SecurityException | NoSuchMethodException var1) {
         aUe = false;
      }
   }
}
