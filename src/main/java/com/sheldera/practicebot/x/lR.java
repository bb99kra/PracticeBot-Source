package com.sheldera.practicebot.x;

import java.util.Map;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.ai.control.ControllerJump;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

class lR implements lQ {
   lR(EntityInsentient var1) {
      this.bPd = var1;
   }

   @Override
   public Entity getBukkitEntity() {
      return this.bPd.getBukkitEntity();
   }

   @Override
   public ControllerJump getJumpControl() {
      return this.bPd.L();
   }

   @Override
   public Map<PathType, Float> getMalus() {
      return null;
   }

   @Override
   public ControllerMove getMoveControl() {
      return this.bPd.K();
   }

   @Override
   public NavigationAbstract getNavigation() {
      return this.bPd.N();
   }

   @Override
   public float getPathfindingMalus(PathType var1) {
      return this.bPd.a(var1);
   }

   @Override
   public void setPathfindingMalus(PathType var1, float var2) {
      this.bPd.a(var1, var2);
   }

   @Override
   public void tickAI() {
      this.bPd.P().a();
      this.bPd.N().d();
      this.bPd.K().a();
      this.bPd.J().a();
      this.bPd.L().b();
   }
}
