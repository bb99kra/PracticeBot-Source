package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.PathStrategy;
import org.bukkit.Location;
import org.bukkit.util.Vector;

class hw implements hx {
   private PathStrategy biG;
   private final hx biH;

   public hw(hu var1, hx var2) {
      this.biI = var1;
      this.biH = var2;
   }

   @Override
   public Location getCurrentDestination() {
      return this.biG == null ? null : this.biG.getCurrentDestination();
   }

   @Override
   public Iterable<Vector> getPath() {
      return this.biG != null ? this.biG.getPath() : this.biH.getPath();
   }

   @Override
   public void setPath() {
      Location var1 = this.biI.bix.iY().apply(this.biI.biy);
      if (var1 == null) {
         throw new IllegalStateException(biJ);
      } else if (this.biI.bix.jj() > 0.0F && this.biI.biw.nr().distance(var1) <= this.biI.bix.jj()) {
         this.biG = new hC(this.biI.biw, this.biI.biy, this.biI.bix);
      } else {
         this.biG = null;
         this.biH.setPath();
      }
   }

   @Override
   public void stop() {
      if (this.biG != null) {
         this.biG.stop();
      }

      this.biH.stop();
   }

   @Override
   public void update() {
      if (this.biG != null) {
         this.biG.update();
      } else {
         this.biH.update();
      }
   }
}
