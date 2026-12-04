package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.lp;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Axolotl;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Axolotl.Variant;

@TraitName("axolotltrait")
public class AxolotlTrait extends Trait {
   @Persist
   private boolean playingDead = false;
   @Persist
   private Variant variant = null;

   public AxolotlTrait() {
      super($e$0);
   }

   public Variant getVariant() {
      return this.variant;
   }

   public boolean isPlayingDead() {
      return this.playingDead;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Axolotl) {
         Axolotl var1 = (Axolotl)this.npc.getCosmeticEntity();
         if (this.variant != null) {
            var1.setVariant(this.variant);
         }

         var1.setPlayingDead(this.playingDead);
      }
   }

   public void setPlayingDead(boolean var1) {
      this.playingDead = var1;
   }

   public void setVariant(Variant var1) {
      this.variant = var1;
   }

   @Command(
      km = {"npc"},
      kv = "axolotl (-d) (--variant variant)",
      kn = "",
      ks = {"axolotl"},
      kr = 1,
      kq = 1,
      ko = "d",
      fO = "nexusnpc.npc.axolotl"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.AXOLOTL}
   )
   public static void axolotl(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"variant"}) Variant var3) {
      AxolotlTrait var4 = var2.l(AxolotlTrait.class);
      String var5 = "";
      if (var0.bz($e$1)) {
         if (var3 == null) {
            throw new CommandException($e$2, lp.h(Variant.values()));
         }

         var4.setVariant(var3);
         var5 = var5 + ' ' + Messaging.c($e$3, var0.bv($e$1));
      }

      if (var0.a('d')) {
         var4.setPlayingDead(!var4.isPlayingDead());
         var5 = var5 + ' ' + (var4.isPlayingDead() ? Messaging.c($e$4, var2.jx()) : Messaging.c($e$5, var2.jx()));
      }

      if (!var5.isEmpty()) {
         Messaging.a(var1, var5.trim());
      } else {
         throw new CommandUsageException();
      }
   }
}
