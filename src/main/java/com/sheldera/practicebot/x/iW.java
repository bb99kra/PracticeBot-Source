package com.sheldera.practicebot.x;

import java.util.function.Function;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class iW extends iU {
   private volatile float bpl;
   private volatile float bpm;
   private volatile float bpn;

   public iW(Entity var1) {
      super(var1);
   }

   @Override
   public void j(Function<Player, Boolean> var1) {
      if (Math.abs(this.bpl - this.bodyYaw) + Math.abs(this.bpm - this.bpE) + Math.abs(this.pitch - this.bpn) > 1.0F) {
         lc.a(this.entity, this.bodyYaw, this.pitch, this.bpE, var1);
      }
   }

   public void qD() {
      this.bpl = this.bodyYaw;
      this.bpm = this.bpE;
      this.bpn = this.pitch;
   }
}
