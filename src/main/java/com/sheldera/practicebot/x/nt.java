package com.sheldera.practicebot.x;

import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import java.util.Map;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

public class nt implements nr {
   private final ni bXc;
   private final nj bXd;
   private final LivingEntity bXe;
   private final Map<PathType, Float> bXf;
   private final nk bXg;

   public nt(LivingEntity var1) {
      this.bXe = var1;
      NMSImpl.setAttribute(var1, Attributes.FOLLOW_RANGE, gw.DEFAULT_PATHFINDING_RANGE.asDouble());
      var1.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.3);
      this.bXc = new ni(var1);
      this.bXd = new nj(var1);
      this.bXg = new nk(var1, var1.level());
      this.bXf = Maps.newEnumMap(PathType.class);
   }

   @Override
   public Entity getBukkitEntity() {
      return this.bXe.getBukkitEntity();
   }

   @Override
   public JumpControl getJumpControl() {
      return this.bXc;
   }

   @Override
   public Map<PathType, Float> getMalus() {
      return this.bXf;
   }

   @Override
   public MoveControl getMoveControl() {
      return this.bXd;
   }

   @Override
   public PathNavigation getNavigation() {
      return this.bXg;
   }
}
