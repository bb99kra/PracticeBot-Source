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
import org.bukkit.entity.Spellcaster;
import org.bukkit.entity.Spellcaster.Spell;

@TraitName("spellcastertrait")
public class SpellcasterTrait extends Trait {
   @Persist
   private Spell spell;

   public SpellcasterTrait() {
      super($e$0);
   }

   public Spell getSpell() {
      return this.spell;
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.getCosmeticEntity() instanceof Spellcaster) {
         if (this.spell != null) {
            ((Spellcaster)this.npc.getCosmeticEntity()).setSpell(this.spell);
         }
      }
   }

   public void setSpell(Spell var1) {
      this.spell = var1;
   }

   @Command(
      km = {"npc"},
      kv = "spellcaster (--spell spell)",
      kn = "",
      ks = {"spellcaster"},
      kr = 1,
      kq = 1,
      ko = "d",
      fO = "nexusnpc.npc.spellcaster"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kM = {EntityType.EVOKER, EntityType.ILLUSIONER}
   )
   public static void Spellcaster(CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"spell"}) Spell var3) {
      SpellcasterTrait var4 = var2.l(SpellcasterTrait.class);
      String var5 = "";
      if (var3 != null) {
         var4.setSpell(var3);
         var5 = var5 + Messaging.c($e$1, var3);
      }

      if (!var5.isEmpty()) {
         Messaging.a(var1, var5.trim());
      } else {
         throw new CommandUsageException();
      }
   }
}
