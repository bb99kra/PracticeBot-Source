package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import org.bukkit.Location;
import org.bukkit.block.Block;

class DoorExaminer$DoorOpener$1 extends SchedulerRunnable {
   DoorExaminer$DoorOpener$1(DoorExaminer$DoorOpener var1, NPC var2, Location var3, Block var4) {
      this.auL = var2;
      this.auM = var3;
      this.auN = var4;
      this.auO = var1;
   }

   @Override
   public void run() {
      if (!this.auL.jn().isNavigating()) {
         if (this.auO.auI && this.auL.nr().distance(this.auM) <= 1.8) {
            this.auO.a(this.auL, this.auN);
         }

         this.cancel();
      } else {
         if (this.auL.nr().distance(this.auM) > 1.8) {
            this.auO.a(this.auL, this.auN);
            this.cancel();
         }
      }
   }
}
