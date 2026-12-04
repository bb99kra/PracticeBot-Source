package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.Controllable;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEvent;

public class iw implements iz {
   private int boj = 0;
   private final NPC bok;
   private double bol = 0.07;
   private static final float bom = 0.5F;
   private static final float bon = 0.5F;
   private static final float boo = 0.5F;

   public iw(NPC var1) {
      this.bok = var1;
   }

   @Override
   public void a(PlayerInteractEvent var1) {
   }

   @Override
   public void b(PlayerInteractEvent var1) {
   }

   @Override
   public void a(NPCRightClickEvent var1) {
   }

   @Override
   public void a(Player var1, iv var2) {
      boolean var3 = lc.isOnGround(this.bok.jw());
      float var4 = this.bok.jn().iI().d(var3 ? 0.5F : 0.5F);
      if (!lp.h(this.bok.jw().getType())) {
         this.bol = Controllable.updateSpeed(this.bok.jw(), lc.getYaw(var1), var2, this.bol, var4, gw.MAX_CONTROLLABLE_GROUND_SPEED.asDouble());
      }

      if (var3 && this.boj <= 0 && var2.bog) {
         this.bok.jw().setVelocity(this.bok.jw().getVelocity().setY(0.5F));
         this.boj = 10;
      }

      this.boj--;
      Controllable.setMountedYaw(this.bok.jw());
   }
}
