package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.bukkit.Location;

public class kD implements kN {
   @Persist
   private List<String> commands = new ArrayList<>();

   public kD() {
   }

   public kD(Collection<String> var1) {
      this.commands = Lists.newArrayList(var1);
   }

   @Override
   public String fM() {
      return String.format(bxJ, Joiner.on(bxK).join(this.commands));
   }

   @Override
   public void g(NPC var1, Location var2) {
      for (String var4 : this.commands) {
         lp.a(var1, null, var4, false, false);
      }
   }
}
