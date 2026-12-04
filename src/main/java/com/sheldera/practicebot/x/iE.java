package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.nexusnpc.core.trait.versioned.AreaEffectCloudTrait;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.entity.AreaEffectCloud;
import org.bukkit.entity.EntityType;
import org.bukkit.event.player.PlayerTeleportEvent.TeleportCause;
import org.joml.Vector3d;

public class iE extends iN {
   private boolean boD;
   @Persist(
      value = "",
      nG = true
   )
   AreaEffectCloudTrait trait = new AreaEffectCloudTrait();

   @Override
   public iI qr() {
      iE var1 = new iE();
      var1.trait = this.trait.clone();
      return var1;
   }

   @Override
   protected NPC a(NPC var1, String var2, Vector3d var3) {
      NPC var4 = this.qy().a(EntityType.AREA_EFFECT_CLOUD, var2);
      var4.a(this.trait.clone());
      this.boD = false;
      return var4;
   }

   @Override
   protected void a(NPC var1, Vector3d var2) {
      AreaEffectCloud var3 = (AreaEffectCloud)this.boT.jw();
      if (!this.boD) {
         var3.setRadius(0.0F);
         var3.setParticle(Particle.BLOCK_MARKER, Bukkit.createBlockData(Material.AIR));
         this.boD = true;
      }

      SpigotUtil.b(this.boT.jw(), var1.jw().getLocation().clone().add(var2.x, var2.y + lc.p(var1.jw()) - 0.5, var2.z), TeleportCause.PLUGIN);
   }
}
