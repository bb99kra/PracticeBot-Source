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
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ItemDisplay;
import org.bukkit.entity.ItemDisplay.ItemDisplayTransform;

@TraitName("itemdisplaytrait")
public class ItemDisplayTrait extends Trait implements Cloneable {
   @Persist
   private ItemDisplayTransform transform;

   public ItemDisplayTrait() {
      super($e$0);
   }

   public ItemDisplayTransform getTransform() {
      return this.transform;
   }

   @Override
   public void onSpawn() {
      if (this.npc.getCosmeticEntity() instanceof ItemDisplay) {
         ItemDisplay var1 = (ItemDisplay)this.npc.getCosmeticEntity();
         if (this.transform != null) {
            var1.setItemDisplayTransform(this.transform);
         }
      }
   }

   public void setTransform(ItemDisplayTransform var1) {
      this.transform = var1;
   }

   @Command(
      km = {"npc"},
      kv = "itemdisplay --transform [transform]",
      kn = "",
      ks = {"itemdisplay"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.itemdisplay"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.ITEM_DISPLAY}
   )
   public static void itemdisplay(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"transform"}) ItemDisplayTransform var3) {
      ItemDisplayTrait var4 = var2.l(ItemDisplayTrait.class);
      String var5 = "";
      if (var3 != null) {
         var4.setTransform(var3);
      }

      if (var2.nv()) {
         var4.onSpawn();
      }

      if (!var5.isEmpty()) {
         Messaging.a(var1, var5.trim());
      }
   }
}
