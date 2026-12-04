package com.sheldera.practicebot.x;

import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.control.ControllerJump;
import net.minecraft.world.entity.monster.EntitySlime;

public class lH extends ControllerJump {
   private boolean bOH;
   private final EntityLiving bOI;

   public lH(EntityLiving var1) {
      super(new EntitySlime(EntityTypes.bp, var1.ao()));
      this.bOI = var1;
   }

   public void a() {
      this.bOH = true;
   }

   public void b() {
      this.bOI.t(this.bOH);
      this.bOH = false;
   }
}
