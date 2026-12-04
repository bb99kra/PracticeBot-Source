package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.joml.Vector3d;

public class iK extends iN {
   private Vector3d boL;

   @Override
   public iI qr() {
      return new iK();
   }

   @Override
   protected NPC a(NPC var1, String var2, Vector3d var3) {
      this.boL = new Vector3d(var3);
      return this.qy().a(EntityType.INTERACTION, var2);
   }

   @Override
   public void e(NPC var1, Player var2) {
      if (this.boL != null && this.boT != null) {
         lc.positionInteractionText(var2, this.boT.jw(), var1.jw(), this.boL.y);
      }
   }

   @Override
   public void a(NPC var1, Vector3d var2) {
      this.boL = new Vector3d(var2);
      if (this.boT.jw().getVehicle() == null) {
         lc.mount(var1.jw(), this.boT.jw());
      }
   }
}
