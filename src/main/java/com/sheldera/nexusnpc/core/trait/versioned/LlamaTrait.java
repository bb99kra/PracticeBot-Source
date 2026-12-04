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
import com.sheldera.nexusnpc.core.trait.HorseModifiers;
import com.sheldera.practicebot.x.lp;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Llama;
import org.bukkit.entity.Llama.Color;

@TraitName("llamatrait")
public class LlamaTrait extends Trait {
   @Persist
   private Color color = Color.BROWN;
   @Persist
   private int strength = 3;

   public LlamaTrait() {
      super($e$0);
   }

   public Color getColor() {
      return this.color;
   }

   public int getStrength() {
      return this.strength;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Llama) {
         Llama var1 = (Llama)this.npc.getCosmeticEntity();
         var1.setColor(this.color);
         var1.setStrength(this.strength);
      }
   }

   public void setColor(Color var1) {
      this.color = var1;
   }

   public void setStrength(int var1) {
      this.strength = var1;
   }

   @Command(
      km = {"npc"},
      kv = "llama (--color color) (--strength strength)",
      kn = "",
      ks = {"llama"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.llama"
   )
   @Requirements(
      kQ = true,
      kP = true
   )
   public static void llama(
      CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"color", "colour"}) Color var3, @Flag(kL = {"strength"}) Integer var4
   ) {
      EntityType var5 = var2.nq();
      if (!var5.name().contains($e$1)) {
         throw new CommandException($e$2, lp.a(var5));
      } else {
         LlamaTrait var6 = var2.l(LlamaTrait.class);
         String var7 = "";
         if (var0.c($e$3, $e$4)) {
            if (var3 == null) {
               String var8 = lp.h(Color.values());
               throw new CommandException($e$5, var8);
            }

            var6.setColor(var3);
            var7 = var7 + Messaging.c($e$6, lp.a(var3));
         }

         if (var4 != null) {
            var6.setStrength(Math.max(1, Math.min(5, var4)));
            var7 = var7 + Messaging.c($e$7, var6.getStrength());
         }

         if (var0.a('c')) {
            var2.l(HorseModifiers.class).setCarryingChest(true);
            var7 = var7 + Messaging.c($e$8) + $e$9;
         } else if (var0.a('b')) {
            var2.l(HorseModifiers.class).setCarryingChest(false);
            var7 = var7 + Messaging.c($e$a) + $e$9;
         }

         if (!var7.isEmpty()) {
            Messaging.a(var1, var7);
         }
      }
   }
}
