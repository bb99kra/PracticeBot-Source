package com.sheldera.practicebot.x;

import java.util.Map;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

public interface nu extends nr {
   nr getAI();

   @Override
   default Entity getBukkitEntity() {
      return this.getAI().getBukkitEntity();
   }

   @Override
   default JumpControl getJumpControl() {
      return this.getAI().getJumpControl();
   }

   @Override
   default Map<PathType, Float> getMalus() {
      return this.getAI().getMalus();
   }

   @Override
   default MoveControl getMoveControl() {
      return this.getAI().getMoveControl();
   }

   @Override
   default PathNavigation getNavigation() {
      return this.getAI().getNavigation();
   }
}
