package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.ArmorStandTrait;
import org.bukkit.entity.EntityType;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.joml.Vector3d;

public class iF extends iN {
   @Override
   public iI qr() {
      return new iF();
   }

   @Override
   protected NPC a(NPC var1, String var2, Vector3d var3) {
      NPC var4 = this.qy().a(EntityType.ARMOR_STAND, var2);
      var4.l(ArmorStandTrait.class).setAsHelperEntityWithName(var1);
      return var4;
   }

   @Override
   protected void a(NPC var1, Vector3d var2) {
      SpigotUtil.b(this.boT.jw(), var1.jw().getLocation().clone().add(var2.x, var2.y + lc.p(var1.jw()), var2.z), TeleportCause.PLUGIN);
   }
}
