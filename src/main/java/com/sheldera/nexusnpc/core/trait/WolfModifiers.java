package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.DyeColor;
import org.bukkit.entity.Wolf;
import org.bukkit.entity.Wolf.Variant;

@TraitName("wolfmodifiers")
public class WolfModifiers extends Trait {
   @Persist
   private boolean angry;
   @Persist("collarColor")
   private DyeColor collarColor = DyeColor.RED;
   @Persist
   private boolean interested;
   @Persist
   private boolean sitting;
   @Persist
   private boolean tamed;
   @Persist
   private String variant;
   private static boolean SUPPORT_SET_INTERESTED = true;
   private static final Map<String, Object> VARIANT_CACHE = new HashMap<>();

   public WolfModifiers() {
      super($e$0);
   }

   public DyeColor getCollarColor() {
      return this.collarColor;
   }

   public String getVariant() {
      return this.variant;
   }

   public boolean isAngry() {
      return this.angry;
   }

   public boolean isInterested() {
      return this.interested;
   }

   public boolean isSitting() {
      return this.sitting;
   }

   public boolean isTamed() {
      return this.tamed;
   }

   @Override
   public void onSpawn() {
      this.updateModifiers();
   }

   public void setAngry(boolean var1) {
      this.angry = var1;
      this.updateModifiers();
   }

   public void setCollarColor(DyeColor var1) {
      this.collarColor = var1;
      this.updateModifiers();
   }

   public void setInterested(boolean var1) {
      this.interested = var1;
      this.updateModifiers();
   }

   public void setSitting(boolean var1) {
      this.sitting = var1;
      this.updateModifiers();
   }

   public void setTamed(boolean var1) {
      this.tamed = var1;
      this.updateModifiers();
   }

   public void setVariant(String var1) {
      this.variant = var1;
      this.updateModifiers();
   }

   private void updateModifiers() {
      if (this.npc.getCosmeticEntity() instanceof Wolf) {
         Wolf var1 = (Wolf)this.npc.getCosmeticEntity();
         var1.setCollarColor(this.collarColor);
         var1.setSitting(this.sitting);
         var1.setAngry(this.angry);
         if (this.angry) {
            var1.setTarget(var1);
         }

         if (this.variant != null) {
            var1.setVariant((Variant)VARIANT_CACHE.computeIfAbsent(this.variant, var1x -> {
               try {
                  return Variant.class.getField(this.variant).get(null);
               } catch (Throwable var3) {
                  var3.printStackTrace();
                  return null;
               }
            }));
         }

         var1.setTamed(this.tamed);
         if (SUPPORT_SET_INTERESTED) {
            var1.setInterested(this.interested);
         }
      }
   }

   static {
      try {
         Wolf.class.getMethod($e$1, boolean.class);
      } catch (Throwable var1) {
         SUPPORT_SET_INTERESTED = false;
      }
   }
}
