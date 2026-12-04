package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import java.util.function.Supplier;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.ai.control.ControllerLook;

public class mg extends ControllerLook {
   private final Supplier<Boolean> bRR;

   public mg(EntityInsentient var1) {
      super(var1);
      if (var1 instanceof hz) {
         NPC var2 = ((hz)var1).getNPC();
         this.bRR = () -> var2.mU().a(NPC$Metadata.RESET_PITCH_ON_TICK, false);
      } else {
         this.bRR = () -> true;
      }
   }

   public boolean c() {
      return this.bRR.get();
   }
}
