package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import java.util.Iterator;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.level.pathfinder.PathEntity;
import org.bukkit.util.Vector;

public class mb implements Iterable<Vector> {
   private final NavigationAbstract bRx;

   public mb(NavigationAbstract var1) {
      this.bRx = var1;
   }

   @Override
   public Iterator<Vector> iterator() {
      PathEntity var1 = NMSImpl.a(this.bRx);
      int var2 = var1 == null ? 0 : var1.e();
      return new mc(this, var2, var1);
   }
}
