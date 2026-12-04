package com.sheldera.practicebot.x;

import java.util.Collection;
import java.util.Collections;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.ServerAdvancementManager;

class ng extends ServerAdvancementManager {
   public ng() {
      super(new nf());
   }

   public AdvancementHolder get(Identifier var1) {
      return null;
   }

   public Collection<AdvancementHolder> getAllAdvancements() {
      return Collections.emptyList();
   }
}
