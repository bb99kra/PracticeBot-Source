package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitEventHandler;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.practicebot.x.lc;
import org.bukkit.event.EventHandler;

@TraitName("pausepathfinding")
public class PausePathfindingTrait extends Trait {
   @Persist("lockoutduration")
   private int lockoutDuration = -1;
   @Persist("pauseticks")
   private int pauseTicks;
   @Persist("playerrange")
   private double playerRange = -1.0;
   @Persist("rightclick")
   private boolean rightclick;
   private int t;
   private SchedulerTask unpauseTaskId = null;

   public PausePathfindingTrait() {
      super($e$0);
   }

   public int getLockoutDuration() {
      return this.lockoutDuration;
   }

   public int getPauseDuration() {
      return this.pauseTicks;
   }

   public double getPlayerRangeInBlocks() {
      return this.playerRange;
   }

   @TraitEventHandler(
      nO = @EventHandler(
         ignoreCancelled = true
      )
   )
   public void onInteract(NPCRightClickEvent var1) {
      if (this.lockoutDuration <= this.t && this.rightclick) {
         this.pause();
         var1.y(true);
      }
   }

   private void pause() {
      if (this.unpauseTaskId != null) {
         this.unpauseTaskId.cancel();
      }

      this.npc.jn().cancelNavigation();
      this.npc.jn().q(true);
      this.unpauseTaskId = NexusCoreAPI.in().a(this.npc.jw(), () -> {
         lc.setPitch(this.npc.jw(), 0.0F);
         this.npc.jn().q(false);
      }, this.pauseTicks <= 0 ? 20L : this.pauseTicks);
      this.t = 0;
   }

   public boolean pauseOnRightClick() {
      return this.rightclick;
   }

   @Override
   public void run() {
      if (this.lockoutDuration <= this.t++ && this.playerRange != -1.0 && this.npc.nv() && (this.unpauseTaskId != null || this.npc.jn().isNavigating())) {
         if (NexusCoreAPI.ii().a(this.npc.jw(), this.npc.nr(), this.playerRange).iterator().hasNext()) {
            this.pause();
         }
      }
   }

   public void setLockoutDuration(int var1) {
      this.lockoutDuration = var1;
   }

   public void setPauseDuration(int var1) {
      this.pauseTicks = var1;
   }

   public void setPauseOnRightClick(boolean var1) {
      this.rightclick = var1;
   }

   public void setPlayerRange(double var1) {
      this.playerRange = var1;
   }
}
