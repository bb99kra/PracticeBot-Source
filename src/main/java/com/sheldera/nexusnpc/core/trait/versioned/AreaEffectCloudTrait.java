package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import org.bukkit.Color;
import org.bukkit.Particle;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.AreaEffectCloud;
import org.bukkit.entity.EntityType;
import org.bukkit.potion.PotionType;

@TraitName("areaeffectcloudtrait")
public class AreaEffectCloudTrait extends Trait {
   @Persist
   private Color color;
   @Persist
   private Integer duration;
   @Persist
   private Particle particle;
   @Persist
   private Float radius;
   @Persist
   private Float radiusPerTick;
   @Persist
   private PotionType type;

   public AreaEffectCloudTrait() {
      super($e$0);
   }

   public AreaEffectCloudTrait clone() {
      AreaEffectCloudTrait var1 = new AreaEffectCloudTrait();
      var1.color = this.color;
      var1.duration = this.duration;
      var1.particle = this.particle;
      var1.radius = this.radius;
      var1.type = this.type;
      return var1;
   }

   @Override
   public void onSpawn() {
      if (this.npc.getCosmeticEntity() instanceof AreaEffectCloud) {
         AreaEffectCloud var1 = (AreaEffectCloud)this.npc.getCosmeticEntity();
         if (this.color != null) {
            var1.setColor(this.color);
         }

         if (this.radius != null) {
            var1.setRadius(this.radius);
         }

         if (this.radiusPerTick != null) {
            var1.setRadius(this.radiusPerTick);
         }

         if (this.duration != null) {
            var1.setDuration(this.duration);
         }

         if (this.particle != null) {
            var1.setParticle(this.particle);
         }

         if (this.type != null) {
            var1.setBasePotionType(this.type);
         }
      }
   }

   public void setColor(Color var1) {
      this.color = var1;
   }

   public void setDuration(Integer var1) {
      this.duration = var1;
   }

   public void setParticle(Particle var1) {
      this.particle = var1;
   }

   public void setPotionType(PotionType var1) {
      this.type = var1;
   }

   public void setRadius(Float var1) {
      this.radius = var1;
   }

   public void setRadiusPerTick(Float var1) {
      this.radiusPerTick = var1;
   }

   @Command(
      km = {"npc"},
      kv = "areaeffectcloud --color [color] --duration [duration] --radius [radius] --radius_per_tick [radius] --particle [particle]",
      kn = "",
      ks = {"areaeffectcloud"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.areaeffectcloud"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.AREA_EFFECT_CLOUD}
   )
   public static void areaeffectcloud(
      CommandContext var0,
      CommandSender var1,
      NPC var2,
      @Flag(kL = {"duration"}) Integer var3,
      @Flag(kL = {"radius"}) Float var4,
      @Flag(kL = {"radius_per_tick"}) Float var5,
      @Flag(kL = {"color"}) Color var6,
      @Flag(kL = {"potiontype"}) PotionType var7,
      @Flag(kL = {"particle"}) Particle var8
   ) {
      AreaEffectCloudTrait var9 = var2.l(AreaEffectCloudTrait.class);
      String var10 = "";
      if (var4 != null) {
         var9.setRadius(var4);
      }

      if (var5 != null) {
         var9.setRadiusPerTick(var5);
      }

      if (var3 != null) {
         var9.setDuration(var3);
      }

      if (var6 != null) {
         var9.setColor(var6);
      }

      if (var7 != null) {
         var9.setPotionType(var7);
      }

      if (var8 != null) {
         var9.setParticle(var8);
      }

      var9.onSpawn();
      if (!var10.isEmpty()) {
         Messaging.a(var1, var10.trim());
      }
   }
}
