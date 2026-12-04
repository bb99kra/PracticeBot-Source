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
import com.sheldera.nexusnpc.api.util.OldEnumCompat$CatTypeEnum;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import org.bukkit.DyeColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Cat;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Cat.Type;

@TraitName("cattrait")
public class CatTrait extends Trait {
   @Persist
   private DyeColor collarColor = null;
   @Persist
   private boolean lying = false;
   @Persist
   private boolean sitting = false;
   @Persist
   private Type type = Type.BLACK;

   public CatTrait() {
      super($e$0);
   }

   public boolean isLyingDown() {
      return this.lying;
   }

   @Override
   public void run() {
      if (this.npc.getCosmeticEntity() instanceof Cat) {
         Cat var1 = (Cat)this.npc.getCosmeticEntity();
         var1.setSitting(this.sitting);
         var1.setCatType(this.type);
         if (this.collarColor != null) {
            var1.setCollarColor(this.collarColor);
         }

         lc.setLyingDown(var1, this.lying);
      }
   }

   public void setCollarColor(DyeColor var1) {
      this.collarColor = var1;
   }

   public void setLyingDown(boolean var1) {
      this.lying = var1;
   }

   public void setSitting(boolean var1) {
      this.sitting = var1;
   }

   public void setType(Type var1) {
      if (var1 == null) {
         var1 = Type.BLACK;
      }

      this.type = var1;
   }

   public void setType(org.bukkit.entity.Ocelot.Type var1) {
      if (var1 == null) {
         this.type = Type.BLACK;
      } else {
         switch (var1) {
            case WILD_OCELOT:
               this.type = Type.CALICO;
               break;
            case BLACK_CAT:
               this.type = Type.BLACK;
               break;
            case RED_CAT:
               this.type = Type.RED;
               break;
            case SIAMESE_CAT:
               this.type = Type.SIAMESE;
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "cat (-s/-n/-l) --type type --ccolor collar color",
      kn = "",
      ks = {"cat"},
      kr = 1,
      kq = 1,
      ko = "snl",
      fO = "nexusnpc.npc.cat"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.CAT}
   )
   public static void cat(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"ccolor"}) DyeColor var3, @Flag(kL = {"type"}) Type var4) {
      CatTrait var5 = var2.l(CatTrait.class);
      String var6 = "";
      if (var0.bz($e$1)) {
         if (var4 == null) {
            throw new CommandUsageException($e$2, lp.h(OldEnumCompat$CatTypeEnum.ox()));
         }

         var5.setType(var4);
         var6 = var6 + ' ' + Messaging.c($e$3, var0.bv($e$1));
      }

      if (var0.bz($e$4)) {
         if (var3 == null) {
            throw new CommandUsageException($e$5, lp.h(DyeColor.values()));
         }

         var5.setCollarColor(var3);
         var6 = var6 + ' ' + Messaging.c($e$6, var0.bv($e$4));
      }

      if (var0.a('s')) {
         var5.setSitting(true);
         var6 = var6 + ' ' + Messaging.c($e$7, var2.jx());
      } else if (var0.a('n')) {
         var5.setSitting(false);
         var6 = var6 + ' ' + Messaging.c($e$8, var2.jx());
      }

      if (var0.a('l')) {
         var5.setLyingDown(!var5.isLyingDown());
         var6 = var6 + ' ' + Messaging.c(var5.isLyingDown() ? $e$9 : $e$a, var2.jx());
      }

      if (!var6.isEmpty()) {
         Messaging.a(var1, var6.trim());
      } else {
         throw new CommandUsageException();
      }
   }
}
