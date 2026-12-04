package com.sheldera.practicebot.x;

import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import java.util.Map;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.ai.control.ControllerJump;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

public class lS implements lQ {
   private final lH bPe;
   private final lI bPf;
   private final EntityLiving bPg;
   private final Map<PathType, Float> bPh;
   private final lJ bPi;

   public lS(EntityLiving var1) {
      this.bPg = var1;
      NMSImpl.setAttribute(var1, GenericAttributes.o, gw.DEFAULT_PATHFINDING_RANGE.asDouble());
      var1.h(GenericAttributes.x).a(0.3);
      this.bPe = new lH(var1);
      this.bPf = new lI(var1);
      this.bPi = new lJ(var1, var1.ao());
      this.bPh = Maps.newEnumMap(PathType.class);
   }

   @Override
   public Entity getBukkitEntity() {
      return this.bPg.getBukkitEntity();
   }

   @Override
   public ControllerJump getJumpControl() {
      return this.bPe;
   }

   @Override
   public Map<PathType, Float> getMalus() {
      return this.bPh;
   }

   @Override
   public ControllerMove getMoveControl() {
      return this.bPf;
   }

   @Override
   public NavigationAbstract getNavigation() {
      return this.bPi;
   }
}
