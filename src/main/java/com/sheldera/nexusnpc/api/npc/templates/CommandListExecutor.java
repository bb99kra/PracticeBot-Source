package com.sheldera.nexusnpc.api.npc.templates;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Placeholders;
import java.util.List;
import java.util.function.Consumer;
import org.bukkit.Bukkit;

public class CommandListExecutor implements Consumer<NPC> {
   private final List<String> aFJ;

   public CommandListExecutor(List<String> var1) {
      this.aFJ = var1;
   }

   public void ak(NPC var1) {
      for (String var3 : this.aFJ) {
         String var4 = var3;
         if (var3.startsWith(aFK)) {
            var4 = aFL + var3.replaceFirst(aFK, "").trim() + aFM;
         }

         if ((var4.startsWith(aFN) || var4.startsWith(aFO) || var4.startsWith(aFP)) && !var4.contains(aFQ)) {
            var4 = var4 + aFR;
         }

         Bukkit.getServer().dispatchCommand(Bukkit.getConsoleSender(), Placeholders.a(var4, null, var1));
      }
   }
}
