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
import com.sheldera.practicebot.x.lp;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Panda;
import org.bukkit.entity.Panda.Gene;

@TraitName("pandatrait")
public class PandaTrait extends Trait {
   @Persist
   private boolean eating;
   @Persist
   private Gene hiddenGene;
   @Persist
   private Gene mainGene = Gene.NORMAL;
   @Persist
   private boolean rolling;
   @Persist
   private boolean sitting;
   @Persist
   private boolean sneezing;
   private static boolean SUPPORT_ROLLING_SNEEZING = true;

   public PandaTrait() {
      super($e$0);
   }

   public Gene getHiddenGene() {
      return this.hiddenGene;
   }

   public Gene getMainGene() {
      return this.mainGene;
   }

   public boolean isEating() {
      return this.eating;
   }

   public boolean isRolling() {
      return this.rolling;
   }

   public boolean isSitting() {
      return this.sitting;
   }

   public boolean isSneezing() {
      return this.sneezing;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Panda) {
         Panda var1 = (Panda)this.npc.getCosmeticEntity();
         var1.setMainGene(this.mainGene);
         lc.setPandaSitting(var1, this.sitting);
         if (SUPPORT_ROLLING_SNEEZING) {
            try {
               var1.setRolling(this.rolling);
               var1.setSneezing(this.sneezing);
               var1.setEating(this.eating);
            } catch (Throwable var3) {
               SUPPORT_ROLLING_SNEEZING = false;
            }
         }

         if (this.hiddenGene != null) {
            var1.setHiddenGene(this.hiddenGene);
         }
      }
   }

   public void setEating(boolean var1) {
      this.eating = var1;
   }

   public void setHiddenGene(Gene var1) {
      this.hiddenGene = var1;
   }

   public void setMainGene(Gene var1) {
      this.mainGene = var1;
   }

   public void setRolling(boolean var1) {
      this.rolling = var1;
   }

   public void setSitting(boolean var1) {
      this.sitting = var1;
   }

   public void setSneezing(boolean var1) {
      this.sneezing = var1;
   }

   public boolean toggleEating() {
      return this.eating = !this.eating;
   }

   public boolean toggleRolling() {
      return this.rolling = !this.rolling;
   }

   public boolean toggleSitting() {
      return this.sitting = !this.sitting;
   }

   public boolean toggleSneezing() {
      return this.sneezing = !this.sneezing;
   }

   @Command(
      km = {"npc"},
      kv = "panda --gene (main gene) --hiddengene (hidden gene) -e(ating) -s(itting) -n (sneezing) -r(olling)",
      kn = "",
      ks = {"panda"},
      ko = "srne",
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.panda"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.PANDA}
   )
   public static void panda(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"gene"}) Gene var3, @Flag(kL = {"hiddengene"}) Gene var4) {
      PandaTrait var5 = var2.l(PandaTrait.class);
      String var6 = "";
      if (var0.bz($e$1)) {
         if (var3 == null) {
            throw new CommandUsageException($e$2, lp.h(Gene.values()));
         }

         var5.setMainGene(var3);
         var6 = var6 + ' ' + Messaging.c($e$3, var0.bv($e$1));
      }

      if (var0.bz($e$4)) {
         if (var4 == null) {
            throw new CommandUsageException($e$2, lp.h(Gene.values()));
         }

         var5.setHiddenGene(var4);
         var6 = var6 + ' ' + Messaging.c($e$5, var4);
      }

      if (var0.a('e')) {
         boolean var7 = var5.toggleEating();
         var6 = var6 + ' ' + Messaging.c(var7 ? $e$6 : $e$7, var2.jx());
      }

      if (var0.a('s')) {
         boolean var8 = var5.toggleSitting();
         var6 = var6 + ' ' + Messaging.c(var8 ? $e$8 : $e$9, var2.jx());
      }

      if (var0.a('r')) {
         boolean var9 = var5.toggleRolling();
         var6 = var6 + ' ' + Messaging.c(var9 ? $e$a : $e$b, var2.jx());
      }

      if (var0.a('n')) {
         boolean var10 = var5.toggleSneezing();
         var6 = var6 + ' ' + Messaging.c(var10 ? $e$c : $e$d, var2.jx());
      }

      if (!var6.isEmpty()) {
         Messaging.a(var1, var6.trim());
      } else {
         throw new CommandUsageException();
      }
   }
}
