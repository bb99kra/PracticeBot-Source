package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import java.util.Map;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

public interface mD {
   Entity getBukkitEntity();

   JumpControl getJumpControl();

   Map<PathType, Float> getMalus();

   MoveControl getMoveControl();

   PathNavigation getNavigation();

   default float getPathfindingMalus(PathType var1) {
      Map var2 = this.getMalus();
      return var2.containsKey(var1) ? (Float)var2.get(var1) : var1.getMalus();
   }

   default void setPathfindingMalus(PathType var1, float var2) {
      this.getMalus().put(var1, var2);
   }

   default void tickAI() {
      this.getJumpControl().tick();
      this.getMoveControl().tick();
      PathNavigation var1 = this.getNavigation();
      if (!var1.isDone()) {
         var1.tick();
      }
   }

   default void updatePathfindingRange(float var1) {
      ((LivingEntity)NMSImpl.getHandle(this.getBukkitEntity())).getAttribute(Attributes.FOLLOW_RANGE).setBaseValue(var1);
   }

   static mD from(net.minecraft.world.entity.Entity var0) {
      if (var0 instanceof Mob var1) {
         return new mE(var1);
      } else {
         return var0 instanceof mD ? (mD)var0 : null;
      }
   }
}
