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
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Display;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Display.Billboard;
import org.bukkit.entity.Display.Brightness;
import org.bukkit.util.Transformation;
import org.joml.Quaternionf;
import org.joml.Vector3f;

@TraitName("displaytrait")
public class DisplayTrait extends Trait implements Cloneable {
   @Persist
   private Billboard billboard;
   @Persist
   private Integer blockLight;
   @Persist
   private Float height;
   @Persist
   private Integer interpolationDelay;
   @Persist
   private Integer interpolationDuration;
   @Persist
   private Quaternionf leftRotation;
   @Persist
   private Vector3f offset;
   @Persist
   private Quaternionf rightRotation;
   @Persist
   private Vector3f scale;
   @Persist
   private Float shadowRadius;
   @Persist
   private Float shadowStrength;
   @Persist
   private Integer skyLight;
   @Persist
   private Float viewRange;
   @Persist
   private Float width;

   public DisplayTrait() {
      super($e$0);
   }

   public DisplayTrait clone() {
      DisplayTrait var1 = new DisplayTrait();
      var1.billboard = this.billboard;
      var1.blockLight = this.blockLight;
      var1.height = this.height;
      var1.interpolationDelay = this.interpolationDelay;
      var1.interpolationDuration = this.interpolationDuration;
      var1.leftRotation = this.leftRotation == null ? null : new Quaternionf(this.leftRotation);
      var1.rightRotation = this.rightRotation == null ? null : new Quaternionf(this.rightRotation);
      var1.offset = this.offset == null ? null : new Vector3f(this.offset);
      var1.scale = this.scale == null ? null : new Vector3f(this.scale);
      var1.shadowRadius = this.shadowRadius;
      var1.shadowStrength = this.shadowStrength;
      var1.skyLight = this.skyLight;
      var1.viewRange = this.viewRange;
      var1.width = this.width;
      return var1;
   }

   public Billboard getBillboard() {
      return this.billboard;
   }

   @Override
   public void onSpawn() {
      if (this.npc.getCosmeticEntity() instanceof Display) {
         Display var1 = (Display)this.npc.getCosmeticEntity();
         if (this.billboard != null) {
            var1.setBillboard(this.billboard);
         }

         if (this.blockLight != null && this.skyLight != null) {
            var1.setBrightness(new Brightness(this.blockLight, this.skyLight));
         }

         if (this.interpolationDelay != null) {
            var1.setInterpolationDelay(this.interpolationDelay);
         }

         if (this.interpolationDuration != null) {
            var1.setInterpolationDuration(this.interpolationDuration);
         }

         if (this.height != null) {
            var1.setDisplayHeight(this.height);
         }

         if (this.width != null) {
            var1.setDisplayWidth(this.width);
         }

         Transformation var2 = var1.getTransformation();
         if (this.scale != null) {
            var2.getScale().set(this.scale);
         }

         if (this.offset != null) {
            var2.getTranslation().set(this.offset);
         }

         if (this.leftRotation != null) {
            var2.getLeftRotation().set(this.leftRotation);
         }

         if (this.rightRotation != null) {
            var2.getRightRotation().set(this.rightRotation);
         }

         var1.setTransformation(var2);
         if (this.viewRange != null) {
            var1.setViewRange(this.viewRange);
         }

         if (this.shadowRadius != null) {
            var1.setShadowRadius(this.shadowRadius);
         }

         if (this.shadowStrength != null) {
            var1.setShadowStrength(this.shadowStrength);
         }
      }
   }

   public void setBillboard(Billboard var1) {
      this.billboard = var1;
   }

   public void setBrightness(Brightness var1) {
      this.blockLight = var1.getBlockLight();
      this.skyLight = var1.getSkyLight();
   }

   public void setHeight(Float var1) {
      this.height = var1;
   }

   public void setInterpolationDelay(Integer var1) {
      this.interpolationDelay = var1;
   }

   public void setInterpolationDuration(Integer var1) {
      this.interpolationDuration = var1;
   }

   public void setOffset(Vector3f var1) {
      this.offset = var1;
   }

   public void setScale(Vector3f var1) {
      this.scale = var1;
   }

   public void setShadowRadius(Float var1) {
      this.shadowRadius = var1;
   }

   public void setShadowStrength(Float var1) {
      this.shadowStrength = var1;
   }

   public void setViewRange(Float var1) {
      this.viewRange = var1;
   }

   public void setWidth(Float var1) {
      this.width = var1;
   }

   @Command(
      km = {"npc"},
      kv = "display --billboard [billboard] --brightness [blockLight,skyLight] --interpolationdelay [delay] --interpolationduration [duration] --height [height] --width [width] --scale [x,y,z] --viewrange [range] --leftrotation [x,y,z,w] --rightrotation [x,y,z,w] --offset [x,y,z]",
      kn = "",
      ks = {"display"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.display"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.ITEM_DISPLAY, EntityType.TEXT_DISPLAY, EntityType.BLOCK_DISPLAY}
   )
   public static void display(
      CommandContext var0,
      CommandSender var1,
      NPC var2,
      @Flag(kL = {"billboard"}) Billboard var3,
      @Flag(kL = {"left_rotation"}) Quaternionf var4,
      @Flag(kL = {"right_rotation"}) Quaternionf var5,
      @Flag(kL = {"scale"}) Vector3f var6,
      @Flag(kL = {"offset"}) Vector3f var7,
      @Flag(kL = {"view_range"}) Float var8,
      @Flag(kL = {"brightness"}) String var9,
      @Flag(kL = {"interpolation_delay"}) Integer var10,
      @Flag(kL = {"interpolation_duration"}) Integer var11,
      @Flag(kL = {"height"}) Float var12,
      @Flag(kL = {"shadow_radius"}) Float var13,
      @Flag(kL = {"shadow_strength"}) Float var14,
      @Flag(kL = {"width"}) Float var15
   ) {
      DisplayTrait var16 = var2.l(DisplayTrait.class);
      String var17 = "";
      if (var3 != null) {
         var16.setBillboard(var3);
      }

      if (var9 != null) {
         var16.setBrightness(new Brightness(Integer.parseInt(var9.split($e$1)[0]), Integer.parseInt(var9.split($e$1)[1])));
      }

      if (var7 != null) {
         var16.setOffset(var7);
      }

      if (var10 != null) {
         var16.setInterpolationDelay(var10);
      }

      if (var11 != null) {
         var16.setInterpolationDuration(var11);
      }

      if (var14 != null) {
         var16.setShadowStrength(var14);
      }

      if (var13 != null) {
         var16.setShadowRadius(var13);
      }

      if (var15 != null) {
         var16.setWidth(var15);
      }

      if (var12 != null) {
         var16.setHeight(var12);
      }

      if (var8 != null) {
         var16.setViewRange(var8);
      }

      if (var6 != null) {
         var16.setScale(var6);
      }

      if (var2.nv()) {
         var16.onSpawn();
      }

      if (!var17.isEmpty()) {
         Messaging.a(var1, var17.trim());
      }
   }
}
