package com.sheldera.practicebot.x;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Location;
import org.bukkit.entity.Player;

class hX {
   final Set<hZ> bmB = ConcurrentHashMap.newKeySet();
   boolean bmC;
   Location location = new Location(null, 0.0, 0.0, 0.0);
   float bmD;
   int bmE;
   float bmF;
   float bmG;

   hX(Player var1) {
      this.y(var1);
   }

   synchronized void y(Player var1) {
      this.bmC = false;
      this.bmE = 0;
      this.bmD = this.bmG = this.bmF = 0.0F;
      this.bmB.clear();
      this.z(var1);
   }

   synchronized void z(Player var1) {
      var1.getLocation(this.location);
      if (this.bmE < 3) {
         float var2 = gw.NPC_SKIN_ROTATION_UPDATE_DEGREES.asFloat();
         float var3 = lp.o(this.location.getYaw());
         this.bmF = var3;
         this.bmG = lp.o(var3 + var2);
         this.bmD = lp.o(var3 - var2);
         if (this.bmG == -180.0 && this.bmF > 0.0F) {
            this.bmG = 0.0F;
         }
      }
   }

   synchronized boolean aa(Player var1) {
      if (hT.bml && !this.location.isWorldLoaded()) {
         this.y(var1);
         return true;
      } else {
         Location var2 = var1.getLocation();
         if (!var2.getWorld().equals(this.location.getWorld())) {
            this.y(var1);
            return true;
         } else if (!this.bmC) {
            this.bmC = true;
            return true;
         } else {
            if (this.bmE < 3) {
               float var3 = lp.o(var2.getYaw());
               boolean var4;
               if (!(this.bmF - 90.0F < -180.0F) && !(this.bmF + 90.0F > 180.0F)) {
                  var4 = var3 < this.bmD || var3 > this.bmG;
               } else {
                  var4 = var3 > this.bmD && var3 < this.bmG;
               }

               if (var4) {
                  this.bmE++;
                  this.z(var1);
                  return true;
               }
            }

            if (var2.distance(this.location) > 25.0) {
               this.z(var1);
               return true;
            } else {
               return false;
            }
         }
      }
   }
}
