package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPC$NPCUpdate;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.SkinTrait;
import com.sheldera.practicebot.x.ib;
import com.sheldera.practicebot.x.lc;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Mannequin;
import org.bukkit.inventory.MainHand;

@TraitName("mannequintrait")
public class MannequinTrait extends Trait {
   @Persist
   private String description;
   @Persist
   private boolean hideDescription = true;
   @Persist
   private boolean immovable;
   @Persist
   private MainHand mainHand;

   public MannequinTrait() {
      super($e$0);
   }

   @Override
   public void run() {
      if (this.npc.getCosmeticEntity() instanceof Mannequin) {
         Mannequin var1 = (Mannequin)this.npc.getCosmeticEntity();
         if (this.mainHand != null) {
            var1.setMainHand(this.mainHand);
         }

         if (!this.hideDescription && this.npc.a(NPC$NPCUpdate.PACKET)) {
            lc.setMannequinDescription(var1, this.description == null ? null : Messaging.G(this.description));
         }

         var1.setImmovable(this.immovable);
         var1.setHideDescription(this.hideDescription);
      }
   }

   public void setDescription(String var1) {
      this.description = var1;
   }

   public void setHideDescription(boolean var1) {
      this.hideDescription = var1;
   }

   public void setImmovable(boolean var1) {
      this.immovable = var1;
   }

   public void setMainHand(MainHand var1) {
      this.mainHand = var1;
   }

   @Command(
      km = {"npc"},
      kv = "mannequin --hide_description [true|false] --immovable [true|false] --description [description] --main_hand [LEFT|RIGHT] --skin_patch_type [type] --skin_patch_body [location] --skin_patch_cape [location] --skin_patch_elytra [location]",
      kn = "",
      ks = {"mannequin"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.mannequin"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.MANNEQUIN}
   )
   public static void mannequin(
      CommandContext var0,
      CommandSender var1,
      NPC var2,
      @Flag(kL = {"description"}) String var3,
      @Flag(kL = {"immovable"}) Boolean var4,
      @Flag(kL = {"hide_description"}) Boolean var5,
      @Flag(kL = {"main_hand"}) MainHand var6,
      @Flag(kL = {"show_part"}) Object var7,
      @Flag(kL = {"hide_part"}) Object var8,
      @Flag(kL = {"skin_patch_type"}) ib var9,
      @Flag(kL = {"skin_patch_body"}) NamespacedKey var10,
      @Flag(kL = {"skin_patch_cape"}) NamespacedKey var11,
      @Flag(kL = {"skin_patch_elytra"}) NamespacedKey var12
   ) {
      MannequinTrait var13 = var2.l(MannequinTrait.class);
      String var14 = "";
      if (var3 != null) {
         var13.setDescription(var3);
      }

      if (var5 != null) {
         var13.setHideDescription(var5);
      }

      if (var4 != null) {
         var13.setImmovable(var4);
      }

      if (var6 != null) {
         var13.setMainHand(var6);
      }

      if (var10 != null || var11 != null || var9 != null || var12 != null) {
         var2.l(SkinTrait.class).setSkinPatch(var9, var10, var11, var12);
      }

      if (!var14.isEmpty()) {
         Messaging.a(var1, var14);
      }
   }
}
