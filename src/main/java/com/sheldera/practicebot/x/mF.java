package com.sheldera.practicebot.x;

import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import java.util.Map;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

public class mF implements mD {
   private final mu bSV;
   private final mv bSW;
   private final LivingEntity bSX;
   private final Map<PathType, Float> bSY;
   private final mw bSZ;

   public mF(LivingEntity var1) {
      this.bSX = var1;
      NMSImpl.setAttribute(var1, Attributes.FOLLOW_RANGE, gw.DEFAULT_PATHFINDING_RANGE.asDouble());
      var1.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.3);
      this.bSV = new mu(var1);
      this.bSW = new mv(var1);
      this.bSZ = new mw(var1, var1.level());
      this.bSY = Maps.newEnumMap(PathType.class);
   }

   @Override
   public Entity getBukkitEntity() {
      return this.bSX.getBukkitEntity();
   }

   @Override
   public JumpControl getJumpControl() {
      return this.bSV;
   }

   @Override
   public Map<PathType, Float> getMalus() {
      return this.bSY;
   }

   @Override
   public MoveControl getMoveControl() {
      return this.bSW;
   }

   @Override
   public PathNavigation getNavigation() {
      return this.bSZ;
   }
}
