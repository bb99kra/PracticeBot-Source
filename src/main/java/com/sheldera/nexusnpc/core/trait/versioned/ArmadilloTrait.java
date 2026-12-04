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
import com.sheldera.practicebot.x.jZ;
import com.sheldera.practicebot.x.lc;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Armadillo;
import org.bukkit.entity.EntityType;

@TraitName("armadillotrait")
public class ArmadilloTrait extends Trait {
   @Persist
   private jZ state = jZ.IDLE;

   public ArmadilloTrait() {
      super($e$0);
   }

   public jZ getState() {
      return this.state;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Armadillo) {
         lc.setArmadilloState(this.npc.getCosmeticEntity(), this.state);
      }
   }

   public void setState(jZ var1) {
      this.state = var1;
   }

   @Command(
      km = {"npc"},
      kv = "armadillo --state [state]",
      kn = "",
      ks = {"armadillo"},
      kr = 1,
      kq = 1,
      ko = "",
      fO = "nexusnpc.npc.armadillo"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.ARMADILLO}
   )
   public static void allay(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"state"}) jZ var3) {
      ArmadilloTrait var4 = var2.l(ArmadilloTrait.class);
      String var5 = "";
      if (var3 != null) {
         var4.setState(var3);
         var5 = var5 + Messaging.c($e$1, var3);
      }

      if (!var5.isEmpty()) {
         Messaging.a(var1, var5.trim());
      } else {
         throw new CommandUsageException();
      }
   }
}
