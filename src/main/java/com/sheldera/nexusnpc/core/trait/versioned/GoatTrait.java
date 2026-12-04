package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Goat;

@TraitName("goattrait")
public class GoatTrait extends Trait {
   @Persist
   private boolean leftHorn = true;
   @Persist
   private boolean rightHorn = true;
   private static boolean SUPPORTS_HORNS = true;

   public GoatTrait() {
      super($e$0);
   }

   public boolean isLeftHorn() {
      return this.leftHorn;
   }

   public boolean isRightHorn() {
      return this.rightHorn;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Goat) {
         Goat var1 = (Goat)this.npc.getCosmeticEntity();
         if (SUPPORTS_HORNS) {
            try {
               var1.setRightHorn(this.rightHorn);
               var1.setLeftHorn(this.leftHorn);
            } catch (Throwable var3) {
               SUPPORTS_HORNS = false;
            }
         }
      }
   }

   public void setLeftHorn(boolean var1) {
      this.leftHorn = var1;
   }

   public void setRightHorn(boolean var1) {
      this.rightHorn = var1;
   }

   @Command(
      km = {"npc"},
      kv = "goat -l(eft) -r(ight) -n(either) -b(oth) horn",
      kn = "",
      ks = {"goat"},
      ko = "lrnb",
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.goat"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.GOAT}
   )
   public static void goat(CommandContext var0, CommandSender var1, NPC var2) {
      GoatTrait var3 = var2.l(GoatTrait.class);
      boolean var4 = var3.isLeftHorn();
      boolean var5 = var3.isRightHorn();
      if (var0.a('l')) {
         var4 = !var4;
      }

      if (var0.a('r')) {
         var5 = !var5;
      }

      if (var0.a('b')) {
         var5 = true;
         var4 = true;
      }

      if (var0.a('n')) {
         var5 = false;
         var4 = false;
      }

      var3.setLeftHorn(var4);
      var3.setRightHorn(var5);
      String var6 = Messaging.c($e$1, var2.jx(), var4, var5);
      if (!var6.isEmpty()) {
         Messaging.a(var1, var6);
      }
   }
}
