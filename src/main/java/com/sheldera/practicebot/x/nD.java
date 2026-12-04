package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import java.util.Iterator;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.Path;
import org.bukkit.util.Vector;

public class nD implements Iterable<Vector> {
   private final PathNavigation bZV;

   public nD(PathNavigation var1) {
      this.bZV = var1;
   }

   @Override
   public Iterator<Vector> iterator() {
      Path var1 = NMSImpl.a(this.bZV);
      int var2 = var1 == null ? 0 : var1.getNodeCount();
      return new nE(this, var2, var1);
   }
}
