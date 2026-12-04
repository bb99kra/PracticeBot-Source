package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.lp;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.MushroomCow;
import org.bukkit.entity.MushroomCow.Variant;

@TraitName("mushroomcowtrait")
public class MushroomCowTrait extends Trait {
   @Persist("variant")
   private Variant variant;

   public MushroomCowTrait() {
      super($e$0);
   }

   public Variant getVariant() {
      return this.variant;
   }

   @Override
   public void onSpawn() {
      this.setVariant(this.variant);
   }

   @Override
   public void run() {
      if (this.variant != null && this.npc.getCosmeticEntity() instanceof MushroomCow) {
         ((MushroomCow)this.npc.getCosmeticEntity()).setVariant(this.variant);
      }
   }

   public void setVariant(Variant var1) {
      this.variant = var1;
   }

   @Command(
      km = {"npc"},
      kv = "mushroomcow (--variant [variant])",
      kn = "",
      ks = {"mushroomcow", "mooshroom"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.mushroomcow"
   )
   @Requirements(
      kQ = true,
      kP = true
   )
   public static void mushroomcow(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"variant"}) Variant var3) {
      if (!var2.nq().name().equals($e$1) && !var2.nq().name().equals($e$2)) {
         throw new CommandUsageException();
      } else {
         MushroomCowTrait var4 = var2.l(MushroomCowTrait.class);
         boolean var5 = false;
         if (var0.bz($e$3)) {
            if (var3 == null) {
               Messaging.a(var1, $e$4, lp.h(Variant.values()));
               return;
            }

            var4.setVariant(var3);
            Messaging.b(var1, $e$5, var2.jx(), var3);
            var5 = true;
         }

         if (!var5) {
            throw new CommandUsageException();
         }
      }
   }
}
