package com.sheldera.nexusnpc.core.trait;

import com.google.common.collect.ImmutableMap;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.event.NPCSeenByPlayerEvent;
import com.sheldera.nexusnpc.api.event.SpawnReason;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitEventHandler;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.trait.trait.Equipment;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import java.util.Map;
import java.util.function.BiFunction;
import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

@TraitName("mirrortrait")
public class MirrorTrait extends Trait {
   @Persist
   private volatile boolean enabled;
   private volatile BiFunction<Player, Equipment$EquipmentSlot, ItemStack> equipmentFunction;
   @Persist
   private volatile boolean mirrorEquipment;
   @Persist
   private volatile boolean mirrorName;
   private static final Map<EquipmentSlot, ItemStack> EMPTY_EQUIPMENT_MAP = ImmutableMap.of(EquipmentSlot.HAND, new ItemStack(Material.AIR, 1));
   private static final BiFunction<Player, Equipment$EquipmentSlot, ItemStack> MIRROR_EQUIPMENT = (var0, var1) -> var0.getInventory().getItem(var1.toBukkit());

   public MirrorTrait() {
      super($e$0);
   }

   public BiFunction<Player, Equipment$EquipmentSlot, ItemStack> getEquipmentFunction() {
      return this.mirrorEquipment && this.equipmentFunction == null ? MIRROR_EQUIPMENT : this.equipmentFunction;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public boolean isMirroring(Player var1) {
      return this.enabled;
   }

   public boolean isMirroringEquipment() {
      return this.mirrorEquipment;
   }

   public boolean mirrorName() {
      return this.mirrorName;
   }

   @TraitEventHandler(
      nO = @EventHandler(
         ignoreCancelled = true,
         priority = EventPriority.MONITOR
      )
   )
   private void onSeenByPlayer(NPCSeenByPlayerEvent var1) {
      if (this.isMirroringEquipment() && this.npc.o(Equipment.class)) {
         for (ItemStack var5 : this.npc.l(Equipment.class).getEquipment()) {
            if (var5 != null && var5.getType() != Material.AIR) {
               return;
            }
         }

         var1.le().sendEquipmentChange((LivingEntity)this.npc.jw(), EMPTY_EQUIPMENT_MAP);
      }
   }

   public void setEnabled(boolean var1) {
      if (this.enabled != var1) {
         this.enabled = var1;
         if (this.npc.nv()) {
            this.npc.a(DespawnReason.PENDING_RESPAWN);
            this.npc.a(this.npc.nr(), SpawnReason.RESPAWN);
         }
      }
   }

   public void setEquipmentFunction(BiFunction<Player, Equipment$EquipmentSlot, ItemStack> var1) {
      this.equipmentFunction = var1;
   }

   public void setMirrorEquipment(boolean var1) {
      this.mirrorEquipment = var1;
   }

   public void setMirrorName(boolean var1) {
      this.mirrorName = var1;
   }
}
