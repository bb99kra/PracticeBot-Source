package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class ma implements hx {
   private final Entity bRs;
   private final NavigationAbstract bRt;
   private final NavigatorParameters bRu;
   private final Entity bRv;

   public ma(Entity var1, NavigationAbstract var2, Entity var3, NavigatorParameters var4) {
      this.bRs = var1;
      this.bRt = var2;
      this.bRv = var3;
      this.bRu = var4;
   }

   @Override
   public Location getCurrentDestination() {
      return lc.getDestination(this.bRs);
   }

   @Override
   public Iterable<Vector> getPath() {
      return new mb(this.bRt);
   }

   @Override
   public void setPath() {
      Location var1 = this.bRu.iY().apply(this.bRv);
      if (var1 == null) {
         throw new IllegalStateException(bRw);
      } else {
         this.bRt.a(var1.getX(), var1.getY(), var1.getZ(), this.bRu.jh());
      }
   }

   @Override
   public void stop() {
      this.bRt.n();
   }

   @Override
   public void update() {
      this.bRt.d();
   }
}
