package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandUsageException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Snowman;

@TraitName("snowmantrait")
public class SnowmanTrait extends Trait {
   @Persist("derp")
   private boolean derp;
   @Persist
   private boolean formSnow;

   public SnowmanTrait() {
      super($e$0);
   }

   public boolean isDerp() {
      return this.derp;
   }

   @Override
   public void run() {
      if (this.npc.getCosmeticEntity() instanceof Snowman) {
         ((Snowman)this.npc.getCosmeticEntity()).setDerp(this.derp);
      }
   }

   public void setDerp(boolean var1) {
      this.derp = var1;
   }

   public void setFormSnow(boolean var1) {
      this.formSnow = var1;
   }

   public boolean shouldFormSnow() {
      return this.formSnow;
   }

   public boolean toggleDerp() {
      return this.derp = !this.derp;
   }

   @Command(
      km = {"npc"},
      kv = "snowman (-d[erp]) (-f[orm snow])",
      kn = "",
      ks = {"snowman", "snowgolem"},
      kr = 1,
      kq = 1,
      ko = "df",
      fO = "nexusnpc.npc.snowman"
   )
   @Requirements(
      kQ = true,
      kP = true
   )
   public static void snowman(CommandContext var0, CommandSender var1, NPC var2) {
      if (!var2.nq().name().equals($e$1) && !var2.nq().name().equals($e$2)) {
         throw new CommandUsageException();
      } else {
         SnowmanTrait var3 = var2.l(SnowmanTrait.class);
         boolean var4 = false;
         if (var0.a('d')) {
            boolean var5 = var3.toggleDerp();
            Messaging.b(var1, var5 ? $e$3 : $e$4, var2.jx());
            var4 = true;
         }

         if (var0.a('f')) {
            var3.setFormSnow(!var3.shouldFormSnow());
            Messaging.b(var1, var3.shouldFormSnow() ? $e$5 : $e$6, var2.jx());
            var4 = true;
         }

         if (!var4) {
            throw new CommandUsageException();
         }
      }
   }
}
