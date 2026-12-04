package com.sheldera.nexusnpc.api.ai.goals;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.List;
import java.util.stream.Collectors;
import org.bukkit.Location;

public class FollowPathGoal implements Behavior {
   private int apO;
   private final NPC apP;
   private final List<MoveToGoal> apQ;

   public FollowPathGoal(NPC var1, List<MoveToGoal> var2) {
      this.apP = var1;
      this.apQ = var2;
   }

   @Override
   public void reset() {
      this.apP.jn().cancelNavigation();
      this.apO = 0;
   }

   @Override
   public BehaviorStatus run() {
      if (this.apO >= this.apQ.size()) {
         return BehaviorStatus.SUCCESS;
      } else {
         if (!this.apP.jn().isNavigating()) {
            this.setPath();
         }

         BehaviorStatus var1 = this.apQ.get(this.apO).run();
         if (var1 == BehaviorStatus.SUCCESS) {
            this.apO++;
            this.setPath();
            return BehaviorStatus.RUNNING;
         } else {
            return var1;
         }
      }
   }

   private void setPath() {
      if (this.apO < this.apQ.size()) {
         this.apQ.get(this.apO).shouldExecute();
      }
   }

   @Override
   public boolean shouldExecute() {
      return !this.apP.jn().isNavigating() && this.apQ != null;
   }

   public static FollowPathGoal b(NPC var0, List<MoveToGoal> var1) {
      return new FollowPathGoal(var0, var1);
   }

   public static FollowPathGoal c(NPC var0, List<Location> var1) {
      return new FollowPathGoal(var0, var1.stream().map(var1x -> new MoveToGoal(var0, var1x)).collect(Collectors.toList()));
   }
}
