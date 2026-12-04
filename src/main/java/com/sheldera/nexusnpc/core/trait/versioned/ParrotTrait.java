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
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Parrot;
import org.bukkit.entity.Parrot.Variant;

@TraitName("parrottrait")
public class ParrotTrait extends Trait {
   @Persist
   private Variant variant = Variant.BLUE;

   public ParrotTrait() {
      super($e$0);
   }

   public Variant getVariant() {
      return this.variant;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Parrot) {
         Parrot var1 = (Parrot)this.npc.getCosmeticEntity();
         var1.setVariant(this.variant);
      }
   }

   public void setVariant(Variant var1) {
      this.variant = var1;
   }

   @Command(
      km = {"npc"},
      kv = "parrot (--variant variant)",
      kn = "",
      ks = {"parrot"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.parrot"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.PARROT}
   )
   public static void parrot(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"variant"}) Variant var3) {
      ParrotTrait var4 = var2.l(ParrotTrait.class);
      String var5 = "";
      if (var0.bz($e$1)) {
         if (var3 == null) {
            throw new CommandException($e$2, lp.h(Variant.values()));
         }

         var4.setVariant(var3);
         var5 = var5 + Messaging.c($e$3, lp.a(var3));
      }

      if (!var5.isEmpty()) {
         Messaging.a(var1, var5);
      }
   }
}
