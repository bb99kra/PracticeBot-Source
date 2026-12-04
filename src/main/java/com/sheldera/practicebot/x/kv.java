package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.persistence.PersistenceLoader;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.waypoint.Waypoints;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import org.bukkit.Location;
import org.bukkit.command.CommandSender;

public class kv {
   @Persist(
      required = true
   )
   private Location location;
   @Persist
   private List<kN> triggers;

   public kv() {
   }

   public kv(Location var1) {
      this.location = var1.clone();
   }

   public void a(kN var1) {
      if (this.triggers == null) {
         this.triggers = new ArrayList<>();
      }

      this.triggers.add(var1);
   }

   public void q(CommandSender var1) {
      String var2 = bwR;
      if (this.triggers != null) {
         for (int var3 = 0; var3 < this.triggers.size(); var3++) {
            var2 = var2 + bwS + this.triggers.get(var3).fM() + bwT + var3 + bwU;
         }

         Messaging.b(var1, bwV, var2);
      }
   }

   public double e(kv var1) {
      return this.location.distance(var1.location);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         kv var2 = (kv)var1;
         return Objects.equals(this.location, var2.location) && Objects.equals(this.triggers, var2.triggers);
      } else {
         return false;
      }
   }

   public Location getLocation() {
      return this.location.clone();
   }

   public List<kN> su() {
      return this.triggers == null ? Collections.emptyList() : this.triggers;
   }

   @Override
   public int hashCode() {
      byte var1 = 31;
      int var2 = var1 + (this.location == null ? 0 : this.location.hashCode());
      return var1 * var2 + (this.triggers == null ? 0 : this.triggers.hashCode());
   }

   public void by(NPC var1) {
      if (this.triggers != null) {
         this.b(var1, 0);
      }
   }

   private void b(NPC var1, int var2) {
      kN[] var3 = this.triggers.toArray(new kN[0]);

      for (int var4 = var2; var4 < var3.length; var4++) {
         kN var5 = var3[var4];
         var5.g(var1, this.location.clone());
         if (var5 instanceof kF) {
            int var6 = ((kF)var5).sk();
            if (var6 > 0) {
               kx var7 = var1.l(Waypoints.class).getCurrentProvider();
               var7.q(true);
               int var8 = var4 + 1;
               NexusCoreAPI.in().a(var1.jw(), () -> {
                  var7.q(false);
                  this.b(var1, var8);
               }, (long)var6);
               break;
            }
         }
      }
   }

   @Override
   public String toString() {
      return bwW + this.location + (this.triggers == null ? bwX : bwY + this.triggers.size() + bwZ);
   }

   static {
      PersistenceLoader.a(kN.class, kP.class);
   }
}
