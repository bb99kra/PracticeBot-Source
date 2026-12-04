package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.hZ;
import com.sheldera.practicebot.x.jo;
import java.util.EnumSet;

@TraitName("skinlayers")
public class SkinLayers extends Trait {
   @Persist("cape")
   private boolean cape = true;
   @Persist("hat")
   private boolean hat = true;
   @Persist("jacket")
   private boolean jacket = true;
   @Persist("left-pants")
   private boolean leftPants = true;
   @Persist("left-sleeve")
   private boolean leftSleeve = true;
   @Persist("right-pants")
   private boolean rightPants = true;
   @Persist("right-sleeve")
   private boolean rightSleeve = true;

   public SkinLayers() {
      super($e$0);
   }

   public SkinLayers hide() {
      this.cape = false;
      this.hat = false;
      this.jacket = false;
      this.leftSleeve = false;
      this.rightSleeve = false;
      this.leftPants = false;
      this.rightPants = false;
      this.setFlags();
      return this;
   }

   public SkinLayers hideCape() {
      this.cape = false;
      this.setFlags();
      return this;
   }

   public SkinLayers hideHat() {
      this.hat = false;
      this.setFlags();
      return this;
   }

   public SkinLayers hideJacket() {
      this.jacket = false;
      this.setFlags();
      return this;
   }

   public SkinLayers hideLeftPants() {
      this.leftPants = false;
      this.setFlags();
      return this;
   }

   public SkinLayers hideLeftSleeve() {
      this.leftSleeve = false;
      this.setFlags();
      return this;
   }

   public SkinLayers hidePants() {
      this.leftPants = false;
      this.rightPants = false;
      this.setFlags();
      return this;
   }

   public SkinLayers hideRightPants() {
      this.rightPants = false;
      this.setFlags();
      return this;
   }

   public SkinLayers hideRightSleeve() {
      this.rightSleeve = false;
      this.setFlags();
      return this;
   }

   public SkinLayers hideSleeves() {
      this.leftSleeve = false;
      this.rightSleeve = false;
      this.setFlags();
      return this;
   }

   public boolean isVisible(jo var1) {
      switch (var1) {
         case CAPE:
            return this.cape;
         case HAT:
            return this.hat;
         case JACKET:
            return this.jacket;
         case LEFT_PANTS:
            return this.leftPants;
         case LEFT_SLEEVE:
            return this.leftSleeve;
         case RIGHT_PANTS:
            return this.rightPants;
         case RIGHT_SLEEVE:
            return this.rightSleeve;
         default:
            return false;
      }
   }

   @Override
   public void onAttach() {
      this.setFlags();
   }

   @Override
   public void onSpawn() {
      this.setFlags();
   }

   private void setFlags() {
      if (this.npc.jw() instanceof hZ) {
         hZ var1 = (hZ)this.npc.jw();
         EnumSet var2 = EnumSet.noneOf(jo.class);

         for (jo var6 : jo.values()) {
            if (this.isVisible(var6)) {
               var2.add(var6);
            }
         }

         var1.d(var2);
      }
   }

   public SkinLayers setVisible(jo var1, boolean var2) {
      switch (var1) {
         case CAPE:
            this.cape = var2;
            break;
         case HAT:
            this.hat = var2;
            break;
         case JACKET:
            this.jacket = var2;
            break;
         case LEFT_PANTS:
            this.leftPants = var2;
            break;
         case LEFT_SLEEVE:
            this.leftSleeve = var2;
            break;
         case RIGHT_PANTS:
            this.rightPants = var2;
            break;
         case RIGHT_SLEEVE:
            this.rightSleeve = var2;
      }

      this.setFlags();
      return this;
   }

   public SkinLayers show() {
      this.cape = true;
      this.hat = true;
      this.jacket = true;
      this.leftSleeve = true;
      this.rightSleeve = true;
      this.leftPants = true;
      this.rightPants = true;
      this.setFlags();
      return this;
   }

   public SkinLayers showCape() {
      this.cape = true;
      this.setFlags();
      return this;
   }

   public SkinLayers showHat() {
      this.hat = true;
      this.setFlags();
      return this;
   }

   public SkinLayers showJacket() {
      this.jacket = true;
      this.setFlags();
      return this;
   }

   public SkinLayers showLeftPants() {
      this.leftPants = true;
      this.setFlags();
      return this;
   }

   public SkinLayers showLeftSleeve() {
      this.leftSleeve = true;
      this.setFlags();
      return this;
   }

   public SkinLayers showPants() {
      this.leftPants = true;
      this.rightPants = true;
      this.setFlags();
      return this;
   }

   public SkinLayers showRightPants() {
      this.rightPants = true;
      this.setFlags();
      return this;
   }

   public SkinLayers showRightSleeve() {
      this.rightSleeve = true;
      this.setFlags();
      return this;
   }

   public SkinLayers showSleeves() {
      this.leftSleeve = true;
      this.rightSleeve = true;
      this.setFlags();
      return this;
   }

   @Override
   public String toString() {
      return $e$1
         + this.cape
         + $e$2
         + this.hat
         + $e$3
         + this.jacket
         + $e$4
         + this.leftSleeve
         + $e$5
         + this.rightSleeve
         + $e$6
         + this.leftPants
         + $e$7
         + this.rightPants
         + $e$8;
   }
}
