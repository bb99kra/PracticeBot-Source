package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Arg;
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.LivingEntity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

@TraitName("potioneffects")
public class PotionEffectsTrait extends Trait {
   @Persist(
      nH = PotionEffect.class
   )
   private final Map<String, PotionEffect> persistent = new HashMap<>();
   private final List<PotionEffect> temporary = new ArrayList<>();

   public PotionEffectsTrait() {
      super($e$0);
   }

   public void addEffect(PotionEffect var1) {
      this.temporary.add(var1);
   }

   public void addPersistentEffect(String var1, PotionEffect var2) {
      this.persistent.put(var1, var2);
      if (this.npc.nv() && this.npc.jw().getType().isAlive()) {
         ((LivingEntity)this.npc.jw()).addPotionEffect(var2);
      }
   }

   public Map<String, PotionEffect> getPersistentEffects() {
      return this.persistent;
   }

   @Override
   public void onSpawn() {
      if (this.npc.jw().getType().isAlive()) {
         LivingEntity var1 = (LivingEntity)this.npc.jw();

         for (PotionEffect var3 : this.persistent.values()) {
            var1.addPotionEffect(var3);
         }
      }
   }

   public void removePersistentEffect(String var1) {
      this.persistent.remove(var1);
   }

   @Override
   public void run() {
      if (this.npc.nv() && this.npc.jw().getType().isAlive()) {
         LivingEntity var1 = (LivingEntity)this.npc.jw();

         for (PotionEffect var3 : this.temporary) {
            var1.addPotionEffect(var3);
         }

         this.temporary.clear();
      }
   }

   @Command(
      km = {"npc"},
      kv = "potioneffect [add|remove|list] (--name [name] or -t for temporary) (--type [type]) (--duration [duration]) (--amplifier [amplifier]) (--icon [icon])",
      kn = "",
      ks = {"potioneffect"},
      ko = "it",
      kr = 2,
      kq = 2,
      fO = "nexusnpc.npc.potioneffect"
   )
   @Requirements(
      kQ = true,
      kP = true,
      kO = true
   )
   public static void potioneffect(
      CommandContext var0,
      CommandSender var1,
      NPC var2,
      @Arg(value = 1,ki = {"add", "list", "remove"}) String var3,
      @Flag(kL = {"duration"},kk = "-1") Integer var4,
      @Flag(kL = {"name"}) String var5,
      @Flag(kL = {"amplifier"},kk = "1") Integer var6,
      @Flag(kL = {"type"}) PotionEffectType var7,
      @Flag(kL = {"icon"},kk = "false") Boolean var8,
      @Flag(kL = {"ambient"},kk = "false") Boolean var9,
      @Flag(kL = {"particles"},kk = "false") Boolean var10
   ) {
      PotionEffectsTrait var11 = var2.l(PotionEffectsTrait.class);
      if (var3.equals($e$1)) {
         if (var7 == null) {
            throw new CommandUsageException();
         }

         if (var5 == null && !var0.a('t')) {
            throw new CommandUsageException();
         }

         if (var0.a('i')) {
            var4 = -1;
         }

         PotionEffect var12 = new PotionEffect(var7, var4, var6, var9, var10, var8);
         if (var0.a('t')) {
            var11.addEffect(var12);
         } else {
            var11.addPersistentEffect(var5, var12);
         }

         Messaging.b(var1, $e$2, var12);
      } else if (var3.equals($e$3)) {
         StringBuilder var15 = new StringBuilder();

         for (Entry var14 : var11.getPersistentEffects().entrySet()) {
            var15.append($e$4 + (String)var14.getKey() + $e$5 + var14.getValue());
         }

         Messaging.a(var1, var15.toString());
      } else {
         if (var5 == null) {
            throw new CommandUsageException();
         }

         var11.removePersistentEffect(var5);
         Messaging.b(var1, $e$6, var5);
      }
   }
}
