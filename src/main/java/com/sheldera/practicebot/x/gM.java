package com.sheldera.practicebot.x;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ListMultimap;
import java.util.List;
import java.util.UUID;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;

public class gM {
   private final ListMultimap<UUID, gN> beV = ArrayListMultimap.create();
   private final hd beW;

   public gM(hd var1) {
      this.beW = var1;
   }

   public void a(CommandSender var1, gN var2) {
      this.beV.put(var1 instanceof Entity ? ((Entity)var1).getUniqueId() : null, var2);
   }

   public boolean m(CommandSender var1) {
      UUID var2 = var1 instanceof Entity ? ((Entity)var1).getUniqueId() : null;
      List var3 = this.beV.get(var2);
      if (var3.size() == 0) {
         return false;
      } else {
         gN var4 = (gN)var3.remove(var3.size() - 1);
         var4.a(var1, this.beW);
         return true;
      }
   }
}
