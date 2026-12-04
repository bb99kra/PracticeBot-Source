package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.core.trait.ArmorStandTrait;
import org.bukkit.entity.EntityType;
import org.joml.Vector3d;

public class iG extends iN {
   @Override
   public iI qr() {
      return new iG();
   }

   @Override
   protected NPC a(NPC var1, String var2, Vector3d var3) {
      NPC var4 = this.qy().a(EntityType.ARMOR_STAND, var2);
      var4.l(ArmorStandTrait.class).setAsHelperEntityWithName(var1);
      return var4;
   }

   @Override
   protected void a(NPC var1, Vector3d var2) {
      if (this.boT.jw().getVehicle() == null) {
         lc.mount(var1.jw(), this.boT.jw());
      }
   }
}
