package com.sheldera.nexusnpc.api.ai.goals;

import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Location;

public class MoveToGoal implements Behavior {
   private boolean apR;
   private final NPC apS;
   private CancelReason aps;
   private final Location apT;

   public MoveToGoal(NPC var1, Location var2) {
      this.apS = var1;
      this.apT = var2;
   }

   @Override
   public void reset() {
      this.apS.jn().cancelNavigation();
      this.aps = null;
      this.apR = false;
   }

   @Override
   public BehaviorStatus run() {
      if (this.apR) {
         return this.aps == null ? BehaviorStatus.SUCCESS : BehaviorStatus.FAILURE;
      } else {
         return BehaviorStatus.RUNNING;
      }
   }

   @Override
   public boolean shouldExecute() {
      boolean var1 = !this.apS.jn().isNavigating() && this.apT != null;
      if (var1) {
         this.apS.jn().setTarget(this.apT);
         this.apS.jn().iK().a(var1x -> {
            this.apR = true;
            this.aps = var1x;
         });
      }

      return var1;
   }
}
