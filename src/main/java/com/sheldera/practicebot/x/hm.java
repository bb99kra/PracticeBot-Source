package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.astar.AStarMachine$AStarState;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorGoal;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorNode;
import org.bukkit.Location;

public class hm implements hp {
   int bhZ;
   int bia = gw.NEXUS_PATHFINDER_ASTAR_ITERATIONS_PER_TICK.asInt();
   int auc = gw.NEXUS_PATHFINDER_MAXIMUM_ASTAR_ITERATIONS.asInt();
   NavigatorParameters awi;
   Path bhU;
   AStarMachine$AStarState<VectorNode> bib;

   public hm(NavigatorParameters var1, Location var2, Location var3) {
      this.awi = var1;
      var1.a(new hn(this, var1));
      VectorGoal var4 = new VectorGoal(var3, (float)var1.jd());
      this.bib = hl.bhW.b(var4, new VectorNode(var4, var2, new hy(var2, var1.jf()), var1));
   }

   @Override
   public Path pJ() {
      return this.bhU;
   }

   @Override
   public CancelReason pK() {
      this.bhU = hl.bhW.a(this.bib, this.bia);
      if (this.bhU != null) {
         return null;
      } else if (this.bib.isEmpty()) {
         return CancelReason.STUCK;
      } else {
         if (this.bia > 0 && this.auc > 0) {
            this.bhZ = this.bhZ + this.bia;
            if (this.bhZ > this.auc) {
               return CancelReason.STUCK;
            }
         }

         return null;
      }
   }
}
