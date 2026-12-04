package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class mO implements hx {
   private final Entity bVE;
   private final PathNavigation bVF;
   private final NavigatorParameters bVG;
   private final Entity bVH;

   public mO(Entity var1, PathNavigation var2, Entity var3, NavigatorParameters var4) {
      this.bVE = var1;
      this.bVF = var2;
      this.bVH = var3;
      this.bVG = var4;
   }

   @Override
   public Location getCurrentDestination() {
      return lc.getDestination(this.bVE);
   }

   @Override
   public Iterable<Vector> getPath() {
      return new mP(this.bVF);
   }

   @Override
   public void setPath() {
      Location var1 = this.bVG.iY().apply(this.bVH);
      if (var1 == null) {
         throw new IllegalStateException(bVI);
      } else {
         this.bVF.moveTo(var1.getX(), var1.getY(), var1.getZ(), this.bVG.jh());
      }
   }

   @Override
   public void stop() {
      this.bVF.stop();
   }

   @Override
   public void update() {
      this.bVF.tick();
   }
}
