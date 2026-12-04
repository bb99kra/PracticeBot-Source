package com.sheldera.practicebot.x;

import java.util.UUID;
import org.bukkit.Location;

record rv(UUID cPT, UUID cPU, Location cPV, long cPW) {
   public UUID Jc() {
      return this.cPT;
   }

   public UUID Da() {
      return this.cPU;
   }

   public Location DY() {
      return this.cPV;
   }

   public long Jb() {
      return this.cPW;
   }
}
