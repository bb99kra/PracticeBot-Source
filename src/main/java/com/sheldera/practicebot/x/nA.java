package com.sheldera.practicebot.x;

import java.util.Set;
import net.minecraft.world.entity.ai.Brain.Visitor;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;

public class nA implements Visitor {
   public nA(Set var1) {
      this.bZL = var1;
   }

   public <U> void accept(MemoryModuleType<U> var1, U var2) {
      this.bZL.add(var1);
   }

   public <U> void accept(MemoryModuleType<U> var1, U var2, long var3) {
      this.bZL.add(var1);
   }

   public <U> void acceptEmpty(MemoryModuleType<U> var1) {
      this.bZL.add(var1);
   }
}
