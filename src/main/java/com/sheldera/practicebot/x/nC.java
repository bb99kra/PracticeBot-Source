package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class nC implements hx {
   private final Entity bZQ;
   private final PathNavigation bZR;
   private final NavigatorParameters bZS;
   private final Entity bZT;

   public nC(Entity var1, PathNavigation var2, Entity var3, NavigatorParameters var4) {
      this.bZQ = var1;
      this.bZR = var2;
      this.bZT = var3;
      this.bZS = var4;
   }

   @Override
   public Location getCurrentDestination() {
      return lc.getDestination(this.bZQ);
   }

   @Override
   public Iterable<Vector> getPath() {
      return new nD(this.bZR);
   }

   @Override
   public void setPath() {
      Location var1 = this.bZS.iY().apply(this.bZT);
      if (var1 == null) {
         throw new IllegalStateException(bZU);
      } else {
         this.bZR.moveTo(var1.getX(), var1.getY(), var1.getZ(), this.bZS.jh());
      }
   }

   @Override
   public void stop() {
      this.bZR.stop();
   }

   @Override
   public void update() {
      this.bZR.tick();
   }
}
