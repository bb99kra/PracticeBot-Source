package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.PathStrategy;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.util.Vector;

class hv implements hx {
   private int biC;
   private PathStrategy biD;

   hv(hu var1) {
      this.biE = var1;
      this.biC = 0;
   }

   @Override
   public Location getCurrentDestination() {
      return this.biD == null ? null : this.biD.getCurrentDestination();
   }

   @Override
   public Iterable<Vector> getPath() {
      return this.biD.getPath();
   }

   @Override
   public void setPath() {
      this.pN();
      this.biD.update();
      CancelReason var1 = this.biD.getCancelReason();
      if (var1 == CancelReason.STUCK) {
         if (this.biC++ > 10) {
            this.biE.cancelReason = this.biD.getCancelReason();
         }
      } else {
         this.biC = 0;
         this.biE.cancelReason = this.biD.getCancelReason();
      }
   }

   private void pN() {
      Location var1 = this.biE.bix.iY().apply(this.biE.biy);
      if (var1 == null) {
         throw new IllegalStateException(biF);
      } else {
         if (!this.biE.biw.ns()) {
            Block var2 = var1.getBlock();

            while (!MinecraftBlockExaminer.b(var2.getRelative(BlockFace.DOWN))) {
               var2 = var2.getRelative(BlockFace.DOWN);
               if (var2.getY() <= 0) {
                  var2 = var1.getBlock();
                  break;
               }
            }

            var1 = var2.getLocation();
         }

         if (this.biD != null) {
            this.biD.stop();
         }

         this.biD = (PathStrategy)(this.biE.biw.ns() ? new hr(this.biE.biw, var1, this.biE.bix) : new hl(this.biE.biw, var1, this.biE.bix));
      }
   }

   @Override
   public void stop() {
      if (this.biD != null) {
         this.biD.stop();
      }
   }

   @Override
   public void update() {
      this.biD.update();
   }
}
