package com.sheldera.practicebot.x;

import java.util.function.Function;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class iU extends iZ {
   protected Entity entity;

   public iU(Entity var1) {
      super(lc.getYaw(var1), lc.getHeadYaw(var1), var1.getLocation().getPitch());
      this.entity = var1;
   }

   @Override
   public void j(Function<Player, Boolean> var1) {
      lc.setBodyYaw(this.entity, this.bodyYaw);
      lc.setHeadYaw(this.entity, this.bpE);
      lc.setPitch(this.entity, this.pitch);
   }
}
