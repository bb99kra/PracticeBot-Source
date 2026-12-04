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
import com.sheldera.practicebot.x.lp;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Fox;
import org.bukkit.entity.Fox.Type;

@TraitName("foxtrait")
public class FoxTrait extends Trait {
   @Persist
   private boolean crouching = false;
   @Persist
   private boolean faceplanted;
   @Persist
   private boolean interested;
   @Persist
   private boolean pouncing;
   @Persist
   private boolean sitting = false;
   @Persist
   private boolean sleeping = false;
   @Persist
   private Type type = Type.RED;

   public FoxTrait() {
      super($e$0);
   }

   public Type getType() {
      return this.type;
   }

   public boolean isCrouching() {
      return this.crouching;
   }

   public boolean isFaceplanted() {
      return this.faceplanted;
   }

   public boolean isInterested() {
      return this.interested;
   }

   public boolean isPouncing() {
      return this.pouncing;
   }

   public boolean isSitting() {
      return this.sitting;
   }

   public boolean isSleeping() {
      return this.sleeping;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Fox) {
         Fox var1 = (Fox)this.npc.getCosmeticEntity();
         var1.setSitting(this.sitting);
         var1.setCrouching(this.crouching);
         var1.setSleeping(this.sleeping);
         var1.setFoxType(this.type);
      }
   }

   public void setCrouching(boolean var1) {
      this.crouching = var1;
   }

   public void setFaceplanted(boolean var1) {
      this.faceplanted = var1;
   }

   public void setInterested(boolean var1) {
      this.interested = var1;
   }

   public void setPouncing(boolean var1) {
      this.pouncing = var1;
   }

   public void setSitting(boolean var1) {
      this.sitting = var1;
   }

   public void setSleeping(boolean var1) {
      this.sleeping = var1;
   }

   public void setType(Type var1) {
      this.type = var1;
   }

   @Command(
      km = {"npc"},
      kv = "fox --type type --sleeping [true|false] --sitting [true|false] --crouching [true|false] --interested [true|false] --pouncing [true|false] --faceplanted [true|false]",
      kn = "",
      ks = {"fox"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.fox"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.FOX}
   )
   public static void fox(
      CommandContext var0,
      CommandSender var1,
      NPC var2,
      @Flag(kL = {"sleeping"}) Boolean var3,
      @Flag(kL = {"sitting"}) Boolean var4,
      @Flag(kL = {"crouching"}) Boolean var5,
      @Flag(kL = {"type"},ki = {"RED", "SNOW"}) String var6,
      @Flag(kL = {"pouncing"}) Boolean var7,
      @Flag(kL = {"interested"}) Boolean var8,
      @Flag(kL = {"faceplanted"}) Boolean var9
   ) {
      FoxTrait var10 = var2.l(FoxTrait.class);
      String var11 = "";
      if (var6 != null) {
         Type var12 = lp.a(Type.values(), var0.bv($e$1));
         if (var12 == null) {
            throw new CommandUsageException(Messaging.c($e$2, lp.h(Type.values())), null);
         }

         var10.setType(var12);
         var11 = var11 + ' ' + Messaging.c($e$3, var0.bv($e$1), var2.jx());
      }

      if (var3 != null) {
         var10.setSleeping(var3);
         var11 = var11 + ' ' + Messaging.c(var3 ? $e$4 : $e$5, var2.jx());
      }

      if (var4 != null) {
         var10.setSitting(var4);
         var11 = var11 + ' ' + Messaging.c(var4 ? $e$6 : $e$7, var2.jx());
      }

      if (var5 != null) {
         var10.setCrouching(var5);
         var11 = var11 + ' ' + Messaging.c(var5 ? $e$8 : $e$9, var2.jx());
      }

      if (var8 != null) {
         var10.setInterested(var8);
         var11 = var11 + ' ' + Messaging.c(var8 ? $e$a : $e$b, var2.jx());
      }

      if (var7 != null) {
         var10.setPouncing(var7);
         var11 = var11 + ' ' + Messaging.c(var7 ? $e$c : $e$d, var2.jx());
      }

      if (var9 != null) {
         var10.setFaceplanted(var9);
         var11 = var11 + ' ' + Messaging.c(var9 ? $e$e : $e$f, var2.jx());
      }

      if (!var11.isEmpty()) {
         Messaging.a(var1, var11.trim());
      } else {
         throw new CommandUsageException();
      }
   }
}
