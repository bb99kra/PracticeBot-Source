package com.sheldera.practicebot.x;

import java.util.Collection;
import java.util.Collections;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.ServerAdvancementManager;

class ms extends ServerAdvancementManager {
   public ms() {
      super(new mr());
   }

   public AdvancementHolder get(Identifier var1) {
      return null;
   }

   public Collection<AdvancementHolder> getAllAdvancements() {
      return Collections.emptyList();
   }
}
