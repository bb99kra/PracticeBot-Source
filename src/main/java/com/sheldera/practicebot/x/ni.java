package com.sheldera.practicebot.x;

import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.monster.cubemob.Slime;

public class ni extends JumpControl {
   private boolean bOH;
   private final LivingEntity bWK;

   public ni(LivingEntity var1) {
      super(new Slime(EntityTypes.SLIME, var1.level()));
      this.bWK = var1;
   }

   public void jump() {
      this.bOH = true;
   }

   public void tick() {
      this.bWK.setJumping(this.bOH);
      this.bOH = false;
   }
}
