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
import com.sheldera.practicebot.x.lc;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Piglin;

@TraitName("piglintrait")
public class PiglinTrait extends Trait {
   @Persist
   private boolean dancing;

   public PiglinTrait() {
      super($e$0);
   }

   public boolean isDancing() {
      return this.dancing;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Piglin) {
         lc.setPiglinDancing(this.npc.getCosmeticEntity(), this.dancing);
      }
   }

   public void setDancing(boolean var1) {
      this.dancing = var1;
   }

   @Command(
      km = {"npc"},
      kv = "piglin (--dancing [true|false])",
      kn = "",
      ks = {"piglin"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.piglin"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.PIGLIN}
   )
   public static void piglin(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"dancing"}) Boolean var3) {
      PiglinTrait var4 = var2.l(PiglinTrait.class);
      boolean var5 = false;
      if (var3 != null) {
         var4.setDancing(var3);
         Messaging.b(var1, var3 ? $e$1 : $e$2, var2.jx());
         var5 = true;
      }

      if (!var5) {
         throw new CommandUsageException();
      }
   }
}
