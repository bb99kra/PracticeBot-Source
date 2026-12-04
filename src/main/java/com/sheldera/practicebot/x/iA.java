package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.Controllable;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.util.Vector;

public class iA implements iz {
   private final NPC bou;
   private boolean apl = false;
   private double bol;

   public iA(NPC var1) {
      this.bou = var1;
   }

   @Override
   public void a(PlayerInteractEvent var1) {
      this.apl = !this.apl;
   }

   @Override
   public void b(PlayerInteractEvent var1) {
      this.bou.jw().setVelocity(this.bou.jw().getVelocity().setY(-0.25F));
   }

   @Override
   public void a(NPCRightClickEvent var1) {
   }

   @Override
   public void a(Player var1, iv var2) {
      if (this.apl) {
         this.bou.jw().setVelocity(this.bou.jw().getVelocity().setY(0.001F));
      } else {
         this.bol = Controllable.updateSpeed(this.bou.jw(), lc.getYaw(var1), var2, this.bol, 1.0F, gw.MAX_CONTROLLABLE_FLIGHT_SPEED.asDouble());
         if (var2.bog) {
            this.bou.jw().setVelocity(this.bou.jw().getVelocity().setY(0.25F));
         }

         this.bou.jw().setVelocity(this.bou.jw().getVelocity().multiply(new Vector(1.0, 0.98, 1.0)));
         Controllable.setMountedYaw(this.bou.jw());
      }
   }
}
