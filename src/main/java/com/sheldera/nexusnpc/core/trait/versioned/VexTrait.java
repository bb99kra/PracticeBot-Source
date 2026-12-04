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
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Vex;

@TraitName("vextrait")
public class VexTrait extends Trait {
   @Persist("charging")
   private Boolean charging;

   public VexTrait() {
      super($e$0);
   }

   @Override
   public void run() {
      if (this.charging != null && this.npc.getCosmeticEntity() instanceof Vex) {
         ((Vex)this.npc.getCosmeticEntity()).setCharging(this.charging);
      }
   }

   private void setCharging(Boolean var1) {
      this.charging = var1;
   }

   @Command(
      km = {"npc"},
      kv = "vex (--charging [charging])",
      kn = "",
      ks = {"vex"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.vex"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.VEX}
   )
   public static void shulker(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"charging"}) Boolean var3) {
      VexTrait var4 = var2.l(VexTrait.class);
      boolean var5 = false;
      if (var3 != null) {
         var4.setCharging(var3);
         Messaging.b(var1, $e$1, var2.jx(), var3);
         var5 = true;
      }

      if (!var5) {
         throw new CommandUsageException();
      }
   }
}
