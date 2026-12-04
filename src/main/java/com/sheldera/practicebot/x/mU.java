package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import java.util.function.Supplier;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.LookControl;

public class mU extends LookControl {
   private final Supplier<Boolean> bWc;

   public mU(Mob var1) {
      super(var1);
      if (var1 instanceof hz) {
         NPC var2 = ((hz)var1).getNPC();
         this.bWc = () -> var2.mU().a(NPC$Metadata.RESET_PITCH_ON_TICK, false);
      } else {
         this.bWc = () -> true;
      }
   }

   public boolean resetXRotOnTick() {
      return this.bWc.get();
   }
}
