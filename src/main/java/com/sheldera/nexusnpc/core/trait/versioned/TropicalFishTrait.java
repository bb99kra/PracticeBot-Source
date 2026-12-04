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
import org.bukkit.DyeColor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.TropicalFish;
import org.bukkit.entity.TropicalFish.Pattern;

@TraitName("tropicalfishtrait")
public class TropicalFishTrait extends Trait {
   @Persist
   private DyeColor bodyColor = DyeColor.BLUE;
   @Persist
   private Pattern pattern = Pattern.BRINELY;
   @Persist
   private DyeColor patternColor = DyeColor.BLUE;

   public TropicalFishTrait() {
      super($e$0);
   }

   public DyeColor getBodyColor() {
      return this.bodyColor;
   }

   public Pattern getPattern() {
      return this.pattern;
   }

   public DyeColor getPatternColor() {
      return this.patternColor;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof TropicalFish) {
         TropicalFish var1 = (TropicalFish)this.npc.getCosmeticEntity();
         var1.setBodyColor(this.bodyColor);
         var1.setPatternColor(this.patternColor);
         var1.setPattern(this.pattern);
      }
   }

   public void setBodyColor(DyeColor var1) {
      this.bodyColor = var1;
   }

   public void setPattern(Pattern var1) {
      this.pattern = var1;
   }

   public void setPatternColor(DyeColor var1) {
      this.patternColor = var1;
   }

   @Command(
      km = {"npc"},
      kv = "tropicalfish (--body color) (--pattern pattern) (--patterncolor color)",
      kn = "",
      ks = {"tropicalfish"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.tropicalfish"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.TROPICAL_FISH}
   )
   public static void tropicalfish(
      CommandContext var0,
      CommandSender var1,
      NPC var2,
      @Flag(kL = {"body"}) DyeColor var3,
      @Flag(kL = {"patterncolor"}) DyeColor var4,
      @Flag(kL = {"pattern"}) Pattern var5
   ) {
      TropicalFishTrait var6 = var2.l(TropicalFishTrait.class);
      String var7 = "";
      if (var0.bz($e$1)) {
         if (var3 == null) {
            throw new CommandException($e$2, lp.h(DyeColor.values()));
         }

         var6.setBodyColor(var3);
         var7 = var7 + Messaging.c($e$3, lp.a(var3));
      }

      if (var0.bz($e$4)) {
         if (var4 == null) {
            throw new CommandException($e$2, lp.h(DyeColor.values()));
         }

         var6.setPatternColor(var4);
         var7 = var7 + Messaging.c($e$5, lp.a(var4));
      }

      if (var0.bz($e$6)) {
         if (var5 == null) {
            throw new CommandException($e$7, lp.h(Pattern.values()));
         }

         var6.setPattern(var5);
         var7 = var7 + Messaging.c($e$8, lp.a(var5));
      }

      if (!var7.isEmpty()) {
         Messaging.a(var1, var7);
      } else {
         throw new CommandUsageException();
      }
   }
}
