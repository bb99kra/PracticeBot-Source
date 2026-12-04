package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.event.NPCRightClickEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.Controllable;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEvent;

public class ix implements iz {
   private final NPC bop;
   private double bol = 0.07;
   private static final float boq = 0.5F;
   private static final float bor = 0.5F;

   public ix(NPC var1) {
      this.bop = var1;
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
      boolean var3 = lc.isOnGround(this.bop.jw());
      float var4 = this.bop.jn().iI().d(var3 ? 0.5F : 0.5F);
      if (!lp.h(this.bop.jw().getType())) {
         this.bol = Controllable.updateSpeed(this.bop.jw(), lc.getYaw(var1), var2, this.bol, var4, gw.MAX_CONTROLLABLE_GROUND_SPEED.asDouble());
      }

      Controllable.setMountedYaw(this.bop.jw());
   }
}
