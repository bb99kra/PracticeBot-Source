package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import java.util.Iterator;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.Path;
import org.bukkit.util.Vector;

public class mP implements Iterable<Vector> {
   private final PathNavigation bVJ;

   public mP(PathNavigation var1) {
      this.bVJ = var1;
   }

   @Override
   public Iterator<Vector> iterator() {
      Path var1 = NMSImpl.a(this.bVJ);
      int var2 = var1 == null ? 0 : var1.getNodeCount();
      return new mQ(this, var2, var1);
   }
}
