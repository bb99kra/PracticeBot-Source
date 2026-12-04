package com.sheldera.practicebot.x;

import java.util.Map;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

class mE implements mD {
   mE(Mob var1) {
      this.bSU = var1;
   }

   @Override
   public Entity getBukkitEntity() {
      return this.bSU.getBukkitEntity();
   }

   @Override
   public JumpControl getJumpControl() {
      return this.bSU.getJumpControl();
   }

   @Override
   public Map<PathType, Float> getMalus() {
      return null;
   }

   @Override
   public MoveControl getMoveControl() {
      return this.bSU.getMoveControl();
   }

   @Override
   public PathNavigation getNavigation() {
      return this.bSU.getNavigation();
   }

   @Override
   public float getPathfindingMalus(PathType var1) {
      return this.bSU.getPathfindingMalus(var1);
   }

   @Override
   public void setPathfindingMalus(PathType var1, float var2) {
      this.bSU.setPathfindingMalus(var1, var2);
   }

   @Override
   public void tickAI() {
      this.bSU.getSensing().tick();
      this.bSU.getNavigation().tick();
      this.bSU.getMoveControl().tick();
      this.bSU.getLookControl().tick();
      this.bSU.getJumpControl().tick();
   }
}
