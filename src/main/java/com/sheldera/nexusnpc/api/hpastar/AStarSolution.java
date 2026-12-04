package com.sheldera.nexusnpc.api.hpastar;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.bukkit.util.Vector;

public class AStarSolution {
   final float aCP;
   final List<HPAGraphAStarNode> aCQ;

   public AStarSolution(List<HPAGraphAStarNode> var1, float var2) {
      this.aCQ = var1;
      this.aCP = var2;
   }

   public Collection<Vector> mI() {
      if (this.aCQ != null && !this.aCQ.isEmpty()) {
         ArrayList var1 = new ArrayList(this.aCQ.size());

         for (HPAGraphAStarNode var3 : this.aCQ) {
            HPAGraphNode var4 = var3.aEc;
            var1.add(new Vector(var4.aEk, var4.aEl, var4.aEm));
         }

         return var1;
      } else {
         return Collections.emptyList();
      }
   }
}
