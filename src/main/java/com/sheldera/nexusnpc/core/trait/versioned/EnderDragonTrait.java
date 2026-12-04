package com.sheldera.nexusnpc.core.trait.versioned;

import com.sheldera.nexusnpc.api.command.Command;
import com.sheldera.nexusnpc.api.command.CommandContext;
import com.sheldera.nexusnpc.api.command.Flag;
import com.sheldera.nexusnpc.api.command.Requirements;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.EnderDragon;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.EnderDragon.Phase;

@TraitName("enderdragontrait")
public class EnderDragonTrait extends Trait {
   @Persist
   private boolean destroyWalls;
   @Persist
   private Phase phase;

   public EnderDragonTrait() {
      super($e$0);
   }

   public Phase getPhase() {
      return this.phase;
   }

   public boolean isDestroyWalls() {
      return this.destroyWalls;
   }

   @Override
   public void onSpawn() {
      this.updateModifiers();
   }

   public void setDestroyWalls(boolean var1) {
      this.destroyWalls = var1;
   }

   public void setPhase(Phase var1) {
      this.phase = var1;
      this.updateModifiers();
   }

   private void updateModifiers() {
      if (this.npc.getCosmeticEntity() instanceof EnderDragon) {
         EnderDragon var1 = (EnderDragon)this.npc.jw();
         if (this.phase != null) {
            var1.setPhase(this.phase);
         }
      }
   }

   @Command(
      km = {"npc"},
      kv = "enderdragon --phase [phase] --destroywalls [true|false]",
      kn = "",
      ks = {"enderdragon"},
      kr = 1,
      kq = 1,
      fO = "nexusnpc.npc.enderdragon"
   )
   @Requirements(
      kP = true,
      kQ = true,
      kM = {EntityType.ENDER_DRAGON}
   )
   public static void enderdragon(
      CommandContext var0, CommandSender var1, NPC var2, @Flag(kL = {"phase"}) Phase var3, @Flag(kL = {"destroywalls"}) Boolean var4
   ) {
      EnderDragonTrait var5 = var2.l(EnderDragonTrait.class);
      if (var3 != null) {
         var5.setPhase(var3);
      }

      if (var4 != null) {
         var5.setDestroyWalls(var4);
      }
   }
}
