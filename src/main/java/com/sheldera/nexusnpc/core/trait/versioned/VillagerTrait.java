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
import com.sheldera.nexusnpc.api.util.OldEnumCompat$VillagerProfessionEnum;
import com.sheldera.nexusnpc.api.util.OldEnumCompat$VillagerTypeEnum;
import com.sheldera.nexusnpc.core.trait.VillagerProfession;
import com.sheldera.practicebot.x.lp;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Villager;
import org.bukkit.entity.Villager.Profession;
import org.bukkit.entity.Villager.Type;

@TraitName("villagertrait")
public class VillagerTrait extends Trait {
   @Persist
   private int level = 1;
   @Persist
   private Type type;

   public VillagerTrait() {
      super($e$0);
   }

   public int getLevel() {
      return this.level;
   }

   public Type getType() {
      return this.type;
   }

   @Override
   public void run() {
      if (this.npc.getCosmeticEntity() instanceof Villager) {
         if (this.type != null) {
            ((Villager)this.npc.getCosmeticEntity()).setVillagerType(this.type);
         }

         this.level = Math.min(5, Math.max(1, this.level));
         ((Villager)this.npc.getCosmeticEntity()).setVillagerLevel(this.level);
      }
   }

   public void setLevel(int var1) {
      this.level = var1;
   }

   public void setType(Type var1) {
      this.type = var1;
   }

   @Command(
      km = {"npc"},
      kv = "villager (--level level) (--type type) (--profession profession) -s(hake head)",
      kn = "",
      ks = {"villager"},
      kr = 1,
      kq = 1,
      ko = "s",
      fO = "nexusnpc.npc.villager"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.VILLAGER}
   )
   public static void villager(
      CommandContext var0,
      CommandSender var1,
      NPC var2,
      @Flag(kL = {"profession"}) Profession var3,
      @Flag(kL = {"type"}) Type var4,
      @Flag(kL = {"level"}) Integer var5
   ) {
      VillagerTrait var6 = var2.l(VillagerTrait.class);
      String var7 = "";
      if (var5 != null) {
         if (var5 < 0) {
            throw new CommandUsageException();
         }

         var6.setLevel(var5);
         var7 = var7 + $e$1 + Messaging.c($e$2, var5);
      }

      if (var0.bz($e$3)) {
         if (var4 == null) {
            throw new CommandException($e$4, lp.h(OldEnumCompat$VillagerTypeEnum.oB()));
         }

         var6.setType(var4);
         var7 = var7 + $e$1 + Messaging.c($e$5, var0.bv($e$3));
      }

      if (var0.bz($e$6)) {
         if (var3 == null) {
            throw new CommandException($e$7, var0.bv($e$6), lp.h(OldEnumCompat$VillagerProfessionEnum.oA()));
         }

         var2.l(VillagerProfession.class).setProfession(var3);
         var7 = var7 + $e$1 + Messaging.c($e$8, var2.jx(), var0.bv($e$6));
      }

      if (var0.a('s')) {
         ((Villager)var2.jw()).shakeHead();
      }

      if (!var7.isEmpty()) {
         Messaging.a(var1, var7.trim());
      } else {
         throw new CommandUsageException();
      }
   }
}
