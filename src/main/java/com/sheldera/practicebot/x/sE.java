package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

final class sE {
   private final World cYw;
   double aiK;
   double aiL;
   double aiN;
   private double cFv;
   private double cFw;
   private double cFx;
   private boolean cFy;
   boolean cmR;

   sE(sw var1, Player var2) {
      this.cYx = var1;
      Location var3 = var2.getLocation();
      Vector var4 = var2.getVelocity();
      this.cYw = var2.getWorld();
      this.aiK = var3.getX();
      this.aiL = var3.getY();
      this.aiN = var3.getZ();
      this.cFv = var4.getX();
      this.cFw = var4.getY();
      this.cFx = var4.getZ();
      this.cFy = var2.isOnGround();
      this.cmR = this.cYw != null;
   }

   void Lx() {
      if (this.cmR) {
         this.aiK = this.aiK + this.cFv;
         this.aiL = this.aiL + this.cFw;
         this.aiN = this.aiN + this.cFx;
         if (!this.cFy) {
            this.cFw = (this.cFw - 0.08) * 0.98;
         }

         this.cFv *= 0.91;
         this.cFx *= 0.91;
         Block var1 = this.cYx.cXt.c(this.cYw, (int)Math.floor(this.aiK), (int)Math.floor(this.aiL - 0.1), (int)Math.floor(this.aiN));
         boolean var2 = var1.getType().isSolid();
         if (var2 && this.cFw < 0.0) {
            this.cFy = true;
            this.cFw = 0.0;
            this.aiL = var1.getY() + 1.0;
         } else if (!var2) {
            this.cFy = false;
         }

         Block var3 = this.cYx.cXt.c(this.cYw, (int)Math.floor(this.aiK), (int)Math.floor(this.aiL + 1.8), (int)Math.floor(this.aiN));
         if (var3.getType().isSolid() && this.cFw > 0.0) {
            this.cFw = 0.0;
         }

         this.cmR = this.aiL >= this.cYw.getMinHeight() && this.aiL <= this.cYw.getMaxHeight();
      }
   }
}
