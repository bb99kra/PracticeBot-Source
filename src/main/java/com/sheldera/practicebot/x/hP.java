package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.InstantBehavior;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;

class hP implements InstantBehavior {
   hP(
      hN var1,
      BehaviorRegistry$BehaviorContext var2,
      ExpressionRegistry$ExpressionValue var3,
      ExpressionRegistry$ExpressionValue var4,
      ExpressionRegistry$ExpressionValue var5,
      ExpressionRegistry$ExpressionValue var6
   ) {
      this.blw = var2;
      this.blx = var3;
      this.bly = var4;
      this.blz = var5;
      this.blA = var6;
   }

   @Override
   public BehaviorStatus run() {
      NPC var1 = this.blw.getNPC();
      double var2 = this.blx.c(this.blw.jF());
      double var4 = this.bly.c(this.blw.jF());
      double var6 = this.blz.c(this.blw.jF());
      Location var8 = new Location(this.blA == null ? var1.nr().getWorld() : Bukkit.getWorld(this.blA.d(this.blw.jF())), var2, var4, var6);
      var1.a(var8, TeleportCause.PLUGIN);
      return BehaviorStatus.SUCCESS;
   }

   @Override
   public boolean shouldExecute() {
      return this.blw.getNPC().nv();
   }
}
