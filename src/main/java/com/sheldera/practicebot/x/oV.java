package com.sheldera.practicebot.x;

import java.util.List;
import org.bukkit.entity.AbstractArrow;
import org.bukkit.entity.minecart.ExplosiveMinecart;

record oV(List<ExplosiveMinecart> cCP, List<AbstractArrow> cCQ) {
   public List<ExplosiveMinecart> Ea() {
      return this.cCP;
   }

   public List<AbstractArrow> Eb() {
      return this.cCQ;
   }
}
