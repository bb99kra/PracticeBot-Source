package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPCSelector;
import java.util.UUID;
import org.bukkit.command.CommandSender;

public class gO implements gN {
   private final UUID beX;

   public gO(NPC var1) {
      this.beX = var1.iE();
   }

   @Override
   public void a(CommandSender var1, NPCSelector var2) {
      NPC var3 = NexusCoreAPI.il().o(this.beX);
      if (var3 != null) {
         var3.mV();
      }
   }
}
