package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import java.util.HashSet;
import org.bukkit.configuration.file.YamlConfiguration;

final class fy {
   private final fw ajW;
   private SchedulerTask ajX;
   private volatile fz ajY;

   fy(fw var1, YamlConfiguration var2) {
      this.ajW = var1;
      this.b(var2);
   }

   void fQ() {
      if (this.ajX != null) {
         this.ajX.cancel();
         this.ajX = null;
      }

      ls.reset();
   }

   void fR() {
      this.refresh();
      this.ajX = NexusCoreAPI.in().a(this::refresh, 20L, 20L);
   }

   void b(YamlConfiguration var1) {
      this.ajY = new fz(
         var1.getBoolean(ajZ, true),
         var1.getInt(aka, 24),
         var1.getInt(akb, 64),
         var1.getInt(akc, 128),
         var1.getInt(akd, 3),
         var1.getInt(ake, 8),
         var1.getInt(akf, 256)
      );
      this.refresh();
   }

   private void refresh() {
      if (this.ajW.isEnabled()) {
         HashSet var1 = new HashSet();

         for (NPC var3 : NexusCoreAPI.il()) {
            var1.add(var3.iE());
         }

         fz var4 = this.ajY;
         ls.a(var4.akg, var4.akm, var4.akk, var4.akh, var4.akl, var4.aki, var4.akj, var1);
      }
   }
}
