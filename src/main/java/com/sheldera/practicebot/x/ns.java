package com.sheldera.practicebot.x;

import java.util.Map;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

class ns implements nr {
   ns(Mob var1) {
      this.bXb = var1;
   }

   @Override
   public Entity getBukkitEntity() {
      return this.bXb.getBukkitEntity();
   }

   @Override
   public JumpControl getJumpControl() {
      return this.bXb.getJumpControl();
   }

   @Override
   public Map<PathType, Float> getMalus() {
      return null;
   }

   @Override
   public MoveControl getMoveControl() {
      return this.bXb.getMoveControl();
   }

   @Override
   public PathNavigation getNavigation() {
      return this.bXb.getNavigation();
   }

   @Override
   public float getPathfindingMalus(PathType var1) {
      return this.bXb.getPathfindingMalus(var1);
   }

   @Override
   public void setPathfindingMalus(PathType var1, float var2) {
      this.bXb.setPathfindingMalus(var1, var2);
   }

   @Override
   public void tickAI() {
      this.bXb.getSensing().tick();
      this.bXb.getNavigation().tick();
      this.bXb.getMoveControl().tick();
      this.bXb.getLookControl().tick();
      this.bXb.getJumpControl().tick();
   }
}
