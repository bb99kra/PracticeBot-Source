package com.sheldera.practicebot.x;

import java.util.Map;
import net.minecraft.world.entity.ai.control.ControllerJump;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

public interface lT extends lQ {
   lQ getAI();

   @Override
   default Entity getBukkitEntity() {
      return this.getAI().getBukkitEntity();
   }

   @Override
   default ControllerJump getJumpControl() {
      return this.getAI().getJumpControl();
   }

   @Override
   default Map<PathType, Float> getMalus() {
      return this.getAI().getMalus();
   }

   @Override
   default ControllerMove getMoveControl() {
      return this.getAI().getMoveControl();
   }

   @Override
   default NavigationAbstract getNavigation() {
      return this.getAI().getNavigation();
   }
}
