package com.sheldera.nexusnpc.api.trait.trait;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.api.event.NPCSeenByPlayerEvent;
import com.sheldera.nexusnpc.api.npc.NPC$NPCUpdate;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitEventHandler;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.nexusnpc.api.util.ItemStorage;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.AbstractHorse;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Enderman;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

@TraitName("equipment")
public class Equipment extends Trait {
   private final ItemStack[] cosmetic = new ItemStack[8];
   private final ItemStack[] equipment = new ItemStack[8];
   private static final Map<EquipmentSlot, ItemStack> EMPTY_EQUIPMENT_MAP = ImmutableMap.of(EquipmentSlot.HAND, new ItemStack(Material.AIR, 1));
   private static boolean SUPPORT_BODY = false;
   private static boolean SUPPORT_OFFHAND = true;
   private static boolean SUPPORT_SADDLE = false;

   public Equipment() {
      super($e$0);
   }

   private ItemStack clone(ItemStack var1) {
      return var1 != null && var1.getType() != Material.AIR ? var1.clone() : null;
   }

   public ItemStack get(Equipment$EquipmentSlot var1) {
      int var2 = var1.getIndex();
      if (this.npc.jw() instanceof Enderman && var2 != 0) {
         throw new IllegalArgumentException($e$1);
      } else {
         return this.equipment[var2] == null ? null : this.equipment[var2].clone();
      }
   }

   public ItemStack getCosmetic(Equipment$EquipmentSlot var1) {
      return this.cosmetic[var1.getIndex()] == null ? null : this.cosmetic[var1.getIndex()].clone();
   }

   public ItemStack[] getCosmeticEquipment() {
      return this.cosmetic;
   }

   public ItemStack[] getEquipment() {
      return this.equipment;
   }

   public Map<Equipment$EquipmentSlot, ItemStack> getEquipmentBySlot() {
      EnumMap var1 = Maps.newEnumMap(Equipment$EquipmentSlot.class);

      for (Equipment$EquipmentSlot var5 : Equipment$EquipmentSlot.values()) {
         var1.put(var5, this.equipment[var5.getIndex()] == null ? null : this.equipment[var5.getIndex()].clone());
      }

      return var1;
   }

   private EntityEquipment getEquipmentFromEntity(Entity var1) {
      if (var1 instanceof LivingEntity) {
         return ((LivingEntity)var1).getEquipment();
      } else {
         throw new IllegalStateException($e$2);
      }
   }

   @Override
   public void load(DataKey var1) {
      for (Equipment$EquipmentSlot var5 : Equipment$EquipmentSlot.values()) {
         String var6 = var5.name().toLowerCase(Locale.ROOT);
         if (var1.A(var6)) {
            this.equipment[var5.getIndex()] = ItemStorage.u(var1.z1(var6));
         }

         if (var1.A($e$3 + var6)) {
            this.cosmetic[var5.getIndex()] = ItemStorage.u(var1.z1($e$3 + var6));
         }
      }
   }

   @Override
   public void onAttach() {
      this.npc.b(NPC$NPCUpdate.PACKET);
      this.run();
   }

   @TraitEventHandler(
      nO = @EventHandler(
         ignoreCancelled = true,
         priority = EventPriority.MONITOR
      )
   )
   private void onSeenByPlayer(NPCSeenByPlayerEvent var1) {
      for (ItemStack var5 : this.equipment) {
         if (var5 != null && var5.getType() != Material.AIR) {
            return;
         }
      }

      boolean var7 = false;

      for (ItemStack var6 : this.cosmetic) {
         if (var6 != null && var6.getType() != Material.AIR) {
            var7 = true;
            break;
         }
      }

      if (var7) {
         var1.le().sendEquipmentChange((LivingEntity)this.npc.jw(), EMPTY_EQUIPMENT_MAP);
      }
   }

   @Override
   public void onSpawn() {
      if (this.npc.jw() instanceof LivingEntity || this.npc.jw() instanceof ArmorStand) {
         if (this.npc.jw() instanceof Enderman) {
            Enderman var1 = (Enderman)this.npc.jw();
            if (this.equipment[0] != null) {
               if (SpigotUtil.oG()) {
                  var1.setCarriedBlock(this.equipment[0].getType().createBlockData());
               } else {
                  var1.setCarriedMaterial(this.equipment[0].getData());
               }
            }
         } else {
            EntityEquipment var2 = this.getEquipmentFromEntity(this.npc.jw());
            if (this.equipment[0] != null) {
               var2.setItemInHand(this.equipment[0]);
            }

            var2.setHelmet(this.equipment[1]);
            var2.setChestplate(this.equipment[2]);
            var2.setLeggings(this.equipment[3]);
            var2.setBoots(this.equipment[4]);
            if (SUPPORT_OFFHAND) {
               var2.setItemInOffHand(this.equipment[5]);
            }

            if (this.supportsBodySlot()) {
               var2.setItem(EquipmentSlot.BODY, this.equipment[6]);
            }
         }

         if (this.npc.jw() instanceof Player) {
            ((Player)this.npc.jw()).updateInventory();
         }
      }
   }

   @Override
   public void run() {
      if (this.npc.jw() instanceof LivingEntity && this.npc.a(NPC$NPCUpdate.PACKET)) {
         if (this.npc.jw() instanceof Enderman) {
            Enderman var1 = (Enderman)this.npc.jw();
            if (this.equipment[0] != null) {
               if (SpigotUtil.oG()) {
                  this.equipment[0] = new ItemStack(var1.getCarriedBlock().getMaterial(), 1);
               } else {
                  this.equipment[0] = var1.getCarriedMaterial().toItemStack(1);
               }
            }
         } else {
            EntityEquipment var2 = this.getEquipmentFromEntity(this.npc.jw());
            this.equipment[0] = this.clone(var2.getItemInHand());
            this.equipment[1] = this.clone(var2.getHelmet());
            this.equipment[2] = this.clone(var2.getChestplate());
            this.equipment[3] = this.clone(var2.getLeggings());
            this.equipment[4] = this.clone(var2.getBoots());
            if (SUPPORT_OFFHAND) {
               this.equipment[5] = this.clone(var2.getItemInOffHand());
            }

            if (SUPPORT_BODY && this.supportsBodySlot()) {
               this.equipment[6] = this.clone(var2.getItem(EquipmentSlot.BODY));
            }

            if (SUPPORT_SADDLE && this.supportsSaddleSlot()) {
               this.equipment[7] = this.clone(var2.getItem(EquipmentSlot.SADDLE));
            }
         }
      }
   }

   @Override
   public void save(DataKey var1) {
      for (Equipment$EquipmentSlot var5 : Equipment$EquipmentSlot.values()) {
         this.saveOrRemove(var1.z1(var5.name().toLowerCase(Locale.ROOT)), this.equipment[var5.getIndex()]);
         this.saveOrRemove(var1.z1($e$3 + var5.name().toLowerCase(Locale.ROOT)), this.cosmetic[var5.getIndex()]);
      }
   }

   private void saveOrRemove(DataKey var1, ItemStack var2) {
      if (var2 != null) {
         ItemStorage.a(var1, var2);
      } else if (var1.A("")) {
         var1.B("");
      }
   }

   public void set(Equipment$EquipmentSlot var1, ItemStack var2) {
      if (Equipment$NPCChangeEquipmentEvent.getHandlerList().getRegisteredListeners().length > 0) {
         Bukkit.getPluginManager().callEvent(new Equipment$NPCChangeEquipmentEvent(this.npc, var1, var2));
      }

      int var3 = var1.getIndex();
      if (var2 != null) {
         var2 = var2.getType() == Material.AIR ? null : var2.clone();
      }

      this.equipment[var3] = var2;
      if (var3 == 0) {
         this.npc.l(Inventory.class).setItemInHand(var2);
      }

      if (this.npc.jw() instanceof LivingEntity || this.npc.jw() instanceof ArmorStand) {
         if (this.npc.jw() instanceof Enderman) {
            if (var3 != 0) {
               throw new UnsupportedOperationException($e$4);
            }

            if (SpigotUtil.oG()) {
               ((Enderman)this.npc.jw()).setCarriedBlock(var2.getType().createBlockData());
            } else {
               ((Enderman)this.npc.jw()).setCarriedMaterial(var2.getData());
            }
         } else {
            EntityEquipment var4 = this.getEquipmentFromEntity(this.npc.jw());
            switch (var3) {
               case 0:
                  var4.setItemInHand(var2);
                  break;
               case 1:
                  var4.setHelmet(var2);
                  break;
               case 2:
                  var4.setChestplate(var2);
                  break;
               case 3:
                  var4.setLeggings(var2);
                  break;
               case 4:
                  var4.setBoots(var2);
                  break;
               case 5:
                  if (SUPPORT_OFFHAND) {
                     var4.setItemInOffHand(var2);
                  }
                  break;
               case 6:
                  if (SUPPORT_BODY && this.supportsBodySlot()) {
                     var4.setItem(EquipmentSlot.BODY, var2);
                  }
                  break;
               case 7:
                  if (SUPPORT_SADDLE && this.supportsSaddleSlot()) {
                     var4.setItem(EquipmentSlot.SADDLE, var2);
                  }
                  break;
               default:
                  throw new IllegalArgumentException($e$5);
            }
         }

         if (this.npc.jw() instanceof Player) {
            ((Player)this.npc.jw()).updateInventory();
         }
      }
   }

   public void setCosmetic(Equipment$EquipmentSlot var1, ItemStack var2) {
      this.cosmetic[var1.getIndex()] = var2 == null ? null : var2.clone();
   }

   private boolean supportsBodySlot() {
      return this.npc.jw().getType().name().equals($e$6) || this.npc.jw().getType() == EntityType.WOLF || this.npc.jw() instanceof AbstractHorse;
   }

   private boolean supportsSaddleSlot() {
      return this.npc.jw().getType().name().equals($e$7) || this.npc.jw().getType() == EntityType.PIG || this.npc.jw() instanceof AbstractHorse;
   }

   static {
      try {
         EntityEquipment.class.getMethod($e$8, ItemStack.class);
      } catch (Exception var4) {
         SUPPORT_OFFHAND = false;
      }

      for (EquipmentSlot var3 : EquipmentSlot.values()) {
         if (var3.name().equals($e$9)) {
            SUPPORT_BODY = true;
         }

         if (var3.name().equals($e$a)) {
            SUPPORT_SADDLE = true;
         }
      }
   }
}
