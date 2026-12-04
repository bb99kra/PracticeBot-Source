package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import org.bukkit.entity.ArmorStand;
import org.bukkit.util.EulerAngle;

@TraitName("armorstandtrait")
public class ArmorStandTrait extends Trait {
   @Persist
   private EulerAngle body;
   @Persist
   private boolean gravity = true;
   @Persist
   private boolean hasarms = true;
   @Persist
   private boolean hasbaseplate = true;
   @Persist
   private EulerAngle head;
   @Persist
   private EulerAngle leftArm;
   @Persist
   private EulerAngle leftLeg;
   @Persist
   private boolean marker;
   @Persist
   private EulerAngle rightArm;
   @Persist
   private EulerAngle rightLeg;
   @Persist
   private boolean small;
   @Persist
   private boolean visible = true;

   public ArmorStandTrait() {
      super($e$0);
   }

   public boolean getGravity() {
      return this.gravity;
   }

   public boolean getHasArms() {
      return this.hasarms;
   }

   public boolean getHasBaseplate() {
      return this.hasbaseplate;
   }

   public boolean isMarker() {
      return this.marker;
   }

   public boolean isSmall() {
      return this.small;
   }

   public boolean isVisible() {
      return this.visible;
   }

   @Override
   public void onPreSpawn() {
      this.onSpawn();
   }

   @Override
   public void onSpawn() {
      if (this.npc.jw() instanceof ArmorStand) {
         ArmorStand var1 = (ArmorStand)this.npc.jw();
         if (this.leftArm != null) {
            var1.setLeftArmPose(this.leftArm);
         }

         if (this.leftLeg != null) {
            var1.setLeftLegPose(this.leftLeg);
         }

         if (this.rightArm != null) {
            var1.setRightArmPose(this.rightArm);
         }

         if (this.rightLeg != null) {
            var1.setRightLegPose(this.rightLeg);
         }

         if (this.body != null) {
            var1.setBodyPose(this.body);
         }

         if (this.head != null) {
            var1.setHeadPose(this.head);
         }

         var1.setVisible(this.visible);
         var1.setGravity(this.gravity);
         var1.setArms(this.hasarms);
         var1.setBasePlate(this.hasbaseplate);
         var1.setSmall(this.small);
         var1.setMarker(this.marker);
      }
   }

   @Override
   public void run() {
      if (this.npc.jw() instanceof ArmorStand) {
         ArmorStand var1 = (ArmorStand)this.npc.jw();
         this.body = var1.getBodyPose();
         this.leftArm = var1.getLeftArmPose();
         this.leftLeg = var1.getLeftLegPose();
         this.rightArm = var1.getRightArmPose();
         this.rightLeg = var1.getRightLegPose();
         this.head = var1.getHeadPose();
         var1.setVisible(this.visible);
         var1.setGravity(this.gravity);
         var1.setArms(this.hasarms);
         var1.setBasePlate(this.hasbaseplate);
         var1.setSmall(this.small);
         var1.setMarker(this.marker);
      }
   }

   public void setAsHelperEntity(NPC var1) {
      this.npc.a(new ClickRedirectTrait(var1));
      this.setAsPointEntity();
   }

   public void setAsHelperEntityWithName(NPC var1) {
      this.npc.a(new ClickRedirectTrait(var1));
      this.setAsPointEntityWithName();
   }

   public void setAsPointEntity() {
      this.setGravity(false);
      this.setHasArms(false);
      this.setHasBaseplate(false);
      this.setSmall(true);
      this.setMarker(true);
      this.setVisible(false);
      this.npc.ac(true);
      this.npc.mU().b(NPC$Metadata.NAMEPLATE_VISIBLE, false);
   }

   public void setAsPointEntityWithName() {
      this.setAsPointEntity();
      this.npc.mU().b(NPC$Metadata.NAMEPLATE_VISIBLE, true);
   }

   public void setGravity(boolean var1) {
      this.gravity = var1;
   }

   public void setHasArms(boolean var1) {
      this.hasarms = var1;
   }

   public void setHasBaseplate(boolean var1) {
      this.hasbaseplate = var1;
   }

   public void setMarker(boolean var1) {
      this.marker = var1;
   }

   public void setSmall(boolean var1) {
      this.small = var1;
   }

   public void setVisible(boolean var1) {
      this.visible = var1;
   }
}
