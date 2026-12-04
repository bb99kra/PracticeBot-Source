package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.Controllable;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.util.Vector;

public class iy implements iz {
   private final NPC bos;
   private boolean apl = false;

   public iy(NPC var1) {
      this.bos = var1;
   }

   @Override
   public void a(PlayerInteractEvent var1) {
      this.apl = !this.apl;
   }

   @Override
   public void b(PlayerInteractEvent var1) {
      this.apl = !this.apl;
   }

   @Override
   public void a(NPCRightClickEvent var1) {
   }

   @Override
   public void a(Player var1, iv var2) {
      if (this.apl) {
         this.bos.jw().setVelocity(this.bos.jw().getVelocity().setY(0.001));
      } else {
         Vector var3 = var1.getEyeLocation().getDirection();
         var3.multiply(this.bos.jn().iI().jh());
         this.bos.jw().setVelocity(var3);
         Controllable.setMountedYaw(this.bos.jw());
      }
   }
}
