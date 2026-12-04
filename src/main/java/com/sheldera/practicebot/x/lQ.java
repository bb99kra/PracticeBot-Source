package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import java.util.Map;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.ai.control.ControllerJump;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

public interface lQ {
   Entity getBukkitEntity();

   ControllerJump getJumpControl();

   Map<PathType, Float> getMalus();

   ControllerMove getMoveControl();

   NavigationAbstract getNavigation();

   default float getPathfindingMalus(PathType var1) {
      Map var2 = this.getMalus();
      return var2.containsKey(var1) ? (Float)var2.get(var1) : var1.a();
   }

   default void setPathfindingMalus(PathType var1, float var2) {
      this.getMalus().put(var1, var2);
   }

   default void tickAI() {
      this.getJumpControl().b();
      this.getMoveControl().a();
      NavigationAbstract var1 = this.getNavigation();
      if (!var1.l()) {
         var1.d();
      }
   }

   default void updatePathfindingRange(float var1) {
      ((EntityLiving)NMSImpl.getHandle(this.getBukkitEntity())).h(GenericAttributes.o).a(var1);
   }

   static lQ from(net.minecraft.world.entity.Entity var0) {
      if (var0 instanceof EntityInsentient var1) {
         return new lR(var1);
      } else {
         return var0 instanceof lQ ? (lQ)var0 : null;
      }
   }
}
