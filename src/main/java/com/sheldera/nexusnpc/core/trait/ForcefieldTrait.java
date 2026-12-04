package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

@TraitName("forcefieldtrait")
public class ForcefieldTrait extends Trait {
   @Persist
   private Double height;
   @Persist
   private Double strength;
   @Persist
   private Double verticalStrength;
   @Persist
   private Double width;

   public ForcefieldTrait() {
      super($e$0);
   }

   public double getHeight() {
      return this.height == null ? this.npc.jw().getHeight() : this.height;
   }

   public Double getConfiguredHeight() {
      return this.height;
   }

   public Double getConfiguredStrength() {
      return this.strength;
   }

   public Double getConfiguredVerticalStrength() {
      return this.verticalStrength;
   }

   public Double getConfiguredWidth() {
      return this.width;
   }

   public double getStrength() {
      return this.strength == null ? 0.1 : this.strength;
   }

   public double getVerticalStrength() {
      return this.verticalStrength == null ? 0.0 : this.verticalStrength;
   }

   public double getWidth() {
      return this.width == null ? this.npc.jw().getWidth() : this.width;
   }

   @Override
   public void run() {
      if (this.npc.nv()) {
         double var1 = this.getHeight();
         double var3 = this.getWidth();
         double var5 = this.getStrength();
         double var7 = this.getVerticalStrength();
         Location var9 = this.npc.jw().getLocation();

         for (Player var11 : NexusCoreAPI.ii()
            .a(
               this.npc.jw(),
               new double[]{var9.getX() - var3 / 1.9, var9.getY(), var9.getZ() - var3 / 1.9},
               new double[]{var9.getX() + var3 / 1.9, var9.getY() + var1, var9.getZ() + var3 / 1.9}
            )) {
            NexusCoreAPI.in()
               .b(
                  var11,
                  () -> {
                     if (var11.isOnline()) {
                        Location var10 = var11.getLocation();
                        if (var10.getWorld() == var9.getWorld()
                           && !(var10.getX() < var9.getX() - var3 / 1.9)
                           && !(var10.getX() > var9.getX() + var3 / 1.9)
                           && !(var10.getY() < var9.getY())
                           && !(var10.getY() > var9.getY() + var1)
                           && !(var10.getZ() < var9.getZ() - var3 / 1.9)
                           && !(var10.getZ() > var9.getZ() + var3 / 1.9)) {
                           Vector var11x = var10.clone().subtract(var9).toVector();
                           if (!var11x.isZero()) {
                              var11x = var11x.normalize().setY(var7);
                              var11.setVelocity(var11.getVelocity().add(var11x.multiply(var5)));
                           }
                        }
                     }
                  }
               );
         }
      }
   }

   public void setHeight(Double var1) {
      this.height = var1;
   }

   public void setStrength(Double var1) {
      this.strength = var1;
   }

   public void setVerticalStrength(Double var1) {
      this.verticalStrength = var1;
   }

   public void setWidth(Double var1) {
      this.width = var1;
   }
}
