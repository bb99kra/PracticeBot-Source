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
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Bee;
import org.bukkit.entity.EntityType;

@TraitName("beetrait")
public class BeeTrait extends Trait {
   @Persist
   private int anger;
   @Persist
   private boolean nectar = false;
   @Persist
   private boolean stung = false;

   public BeeTrait() {
      super($e$0);
   }

   public boolean hasNectar() {
      return this.nectar;
   }

   public boolean hasStung() {
      return this.stung;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Bee) {
         Bee var1 = (Bee)this.npc.getCosmeticEntity();
         var1.setHasStung(this.stung);
         var1.setAnger(this.anger);
         var1.setHasNectar(this.nectar);
      }
   }

   public void setAnger(int var1) {
      this.anger = var1;
   }

   public void setNectar(boolean var1) {
      this.nectar = var1;
   }

   public void setStung(boolean var1) {
      this.stung = var1;
   }

   @Command(
      km = {"npc"},
      kv = "bee (-s/-n) --anger anger",
      kn = "",
      ks = {"bee"},
      kr = 1,
      kq = 1,
      ko = "sn",
      fO = "nexusnpc.npc.bee"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.BEE}
   )
   public static void bee(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"anger"}) Integer var3) {
      BeeTrait var4 = var2.l(BeeTrait.class);
      String var5 = "";
      if (var3 != null) {
         if (var3 < 0) {
            throw new CommandException($e$1);
         }

         var4.setAnger(var3);
         var5 = var5 + ' ' + Messaging.c($e$2, var0.bv($e$3));
      }

      if (var0.a('s')) {
         var4.setStung(!var4.hasStung());
         var5 = var5 + ' ' + (var4.hasStung() ? Messaging.c($e$4, var2.jx()) : Messaging.c($e$5, var2.jx()));
      }

      if (var0.a('n')) {
         var4.setNectar(!var4.hasNectar());
         var5 = var5 + ' ' + (var4.hasNectar() ? Messaging.c($e$6, var2.jx()) : Messaging.c($e$7, var2.jx()));
      }

      if (!var5.isEmpty()) {
         Messaging.a(var1, var5.trim());
      } else {
         throw new CommandUsageException();
      }
   }
}
