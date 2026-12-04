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
import org.bukkit.entity.Phantom;

@TraitName("phantomtrait")
public class PhantomTrait extends Trait {
   @Persist
   private int size = 1;

   public PhantomTrait() {
      super($e$0);
   }

   public int getSize() {
      return this.size;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Phantom) {
         Phantom var1 = (Phantom)this.npc.getCosmeticEntity();
         var1.setSize(this.size);
      }
   }

   public void setSize(int var1) {
      this.size = var1;
   }

   @Command(
      km = {"npc"},
      kv = "phantom (--size size)",
      kn = "",
      ks = {"phantom"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.phantom"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.PHANTOM}
   )
   public static void phantom(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"size"}) Integer var3) {
      PhantomTrait var4 = var2.l(PhantomTrait.class);
      String var5 = "";
      if (var3 != null) {
         if (var3 <= 0) {
            throw new CommandUsageException();
         }

         var4.setSize(var3);
         var5 = var5 + Messaging.c($e$1, var3);
      }

      if (!var5.isEmpty()) {
         Messaging.a(var1, var5);
      } else {
         throw new CommandUsageException();
      }
   }
}
