package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import java.util.Objects;
import org.bukkit.entity.Player;

public class hS {
   private final hZ bmc;
   private boolean bmd;
   private hQ bme;

   public hS(hZ var1) {
      Objects.requireNonNull(var1);
      this.bmc = var1;
      this.bme = hQ.c(var1);
   }

   public hQ ql() {
      return this.bme;
   }

   public void ah(boolean var1) {
      this.bme = hQ.a(this.bmc, var1);
      this.bme.b(this.bmc);
   }

   public void v(Player var1) {
      Objects.requireNonNull(var1);
      if (!this.bmd && !var1.hasMetadata(bmf)) {
         this.bme.a(this.bmc);
         if (this.bmc.getBukkitEntity() instanceof Player && lc.sendTabListAdd(var1, (Player)this.bmc.getBukkitEntity()) && this.bmc.getNPC().nx()) {
            NexusCoreAPI.in().a(var1, () -> lc.a(var1, (Player)this.bmc.getBukkitEntity()), (long)gw.TABLIST_REMOVE_PACKET_DELAY.asTicks());
         }
      }
   }
}
