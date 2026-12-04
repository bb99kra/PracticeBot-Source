package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.command.exception.CommandException;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import java.lang.invoke.MethodHandle;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Cow;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Cow.Variant;

@TraitName("cowtrait")
public class CowTrait extends Trait {
   @Persist
   private Variant variant;
   private static MethodHandle COW_VARIANT_SETTER;

   public CowTrait() {
      super($e$0);
   }

   public Variant getVariant() {
      return this.variant;
   }

   @Override
   public void run() {
      if (this.variant != null && this.npc.getCosmeticEntity() instanceof Cow) {
         Cow var1 = (Cow)this.npc.getCosmeticEntity();

         try {
            COW_VARIANT_SETTER.invoke((Cow)var1, (Variant)this.variant);
         } catch (Throwable var3) {
            Messaging.f($e$1);
            var3.printStackTrace();
         }
      }
   }

   public void setVariant(Variant var1) {
      this.variant = var1;
   }

   @Command(
      km = {"npc"},
      kv = "cow (--variant variant)",
      kn = "",
      ks = {"cow"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.cow"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.COW}
   )
   public static void cow(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"variant"}) Variant var3) {
      CowTrait var4 = var2.l(CowTrait.class);
      String var5 = "";
      if (var0.bz($e$2)) {
         if (var3 == null) {
            throw new CommandException($e$3, lp.af(Variant.class));
         }

         var4.setVariant(var3);
         var5 = var5 + Messaging.c($e$4, var3.getKey().getKey());
      }

      if (!var5.isEmpty()) {
         Messaging.a(var1, var5);
      }
   }

   static {
      try {
         COW_VARIANT_SETTER = lc.a(Class.forName($e$5), $e$6, true, Variant.class);
      } catch (ClassNotFoundException var1) {
         var1.printStackTrace();
      }
   }
}
