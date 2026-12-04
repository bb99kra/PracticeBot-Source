package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.lp;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Chicken;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Chicken.Variant;

@TraitName("chickentrait")
public class ChickenTrait extends Trait {
   @Persist
   private Variant variant;

   public ChickenTrait() {
      super($e$0);
   }

   public Variant getVariant() {
      return this.variant;
   }

   @Override
   public void run() {
      if (this.variant != null && this.npc.getCosmeticEntity() instanceof Chicken) {
         Chicken var1 = (Chicken)this.npc.getCosmeticEntity();
         var1.setVariant(this.variant);
      }
   }

   public void setVariant(Variant var1) {
      this.variant = var1;
   }

   @Command(
      km = {"npc"},
      kv = "chicken (--variant variant)",
      kn = "",
      ks = {"chicken"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.chicken"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.CHICKEN}
   )
   public static void chicken(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"variant"}) Variant var3) {
      ChickenTrait var4 = var2.l(ChickenTrait.class);
      String var5 = "";
      if (var0.bz($e$1)) {
         if (var3 == null) {
            throw new CommandException($e$2, lp.af(Variant.class));
         }

         var4.setVariant(var3);
         var5 = var5 + Messaging.c($e$3, var3.getKey().getKey());
      }

      if (!var5.isEmpty()) {
         Messaging.a(var1, var5);
      }
   }
}
