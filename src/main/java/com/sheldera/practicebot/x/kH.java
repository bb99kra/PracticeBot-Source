package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import org.bukkit.Location;

public class kH implements kN {
   @Persist
   private float speed = 1.0F;

   public kH() {
   }

   public kH(float var1) {
      this.speed = var1;
   }

   @Override
   public String fM() {
      return String.format(bxX, this.speed);
   }

   public float sw() {
      return this.speed;
   }

   @Override
   public void g(NPC var1, Location var2) {
      var1.jn().iI().g(this.speed);
   }
}
