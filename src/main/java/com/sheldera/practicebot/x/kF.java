package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import org.bukkit.Location;

public class kF implements kN {
   @Persist
   private int delay = 0;

   public kF() {
   }

   public kF(int var1) {
      this.delay = var1;
   }

   @Override
   public String fM() {
      return String.format(bxT, this.delay);
   }

   public int sk() {
      return this.delay;
   }

   @Override
   public void g(NPC var1, Location var2) {
   }
}
