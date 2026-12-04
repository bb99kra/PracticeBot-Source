package com.sheldera.practicebot.x;

import java.util.Set;
import net.minecraft.world.entity.ai.Brain.Visitor;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;

public class mM implements Visitor {
   public mM(Set var1) {
      this.bVz = var1;
   }

   public <U> void accept(MemoryModuleType<U> var1, U var2) {
      this.bVz.add(var1);
   }

   public <U> void accept(MemoryModuleType<U> var1, U var2, long var3) {
      this.bVz.add(var1);
   }

   public <U> void acceptEmpty(MemoryModuleType<U> var1) {
      this.bVz.add(var1);
   }
}
