package com.sheldera.practicebot.x;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.monster.Slime;

public class mu extends JumpControl {
   private boolean bOH;
   private final LivingEntity bSB;

   public mu(LivingEntity var1) {
      super(new Slime(EntityType.SLIME, var1.level()));
      this.bSB = var1;
   }

   public void jump() {
      this.bOH = true;
   }

   public void tick() {
      this.bSB.setJumping(this.bOH);
      this.bOH = false;
   }
}
