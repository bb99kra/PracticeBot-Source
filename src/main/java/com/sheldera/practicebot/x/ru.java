package com.sheldera.practicebot.x;

import java.util.UUID;
import org.bukkit.Location;

record ru(UUID cPQ, Location cPR, long cPS) {
   public UUID Da() {
      return this.cPQ;
   }

   public Location DY() {
      return this.cPR;
   }

   public long Jb() {
      return this.cPS;
   }
}
