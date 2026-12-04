package com.sheldera.practicebot.x;

import com.github.retrooper.packetevents.event.PacketListener;
import com.github.retrooper.packetevents.event.PacketSendEvent;
import com.github.retrooper.packetevents.protocol.packettype.PacketType.Play.Server;
import com.github.retrooper.packetevents.protocol.player.Equipment;
import com.github.retrooper.packetevents.protocol.player.EquipmentSlot;
import com.github.retrooper.packetevents.wrapper.play.server.WrapperPlayServerEntityEquipment;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.trait.trait.Equipment$EquipmentSlot;
import com.sheldera.nexusnpc.core.trait.MirrorTrait;
import io.github.retrooper.packetevents.util.SpigotConversionUtil;
import java.util.ArrayList;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

class go implements PacketListener {
   go(gn var1, gh var2) {
      this.aTL = var2;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private Equipment$EquipmentSlot a(EquipmentSlot var1) {
      if (var1.name().equals(aTM)) {
         return Equipment$EquipmentSlot.BODY;
      } else if (var1.name().equals(aTN)) {
         return Equipment$EquipmentSlot.SADDLE;
      } else {
         switch (var1) {
            case CHEST_PLATE:
               return Equipment$EquipmentSlot.CHESTPLATE;
            case BOOTS:
               return Equipment$EquipmentSlot.BOOTS;
            case HELMET:
               return Equipment$EquipmentSlot.HELMET;
            case LEGGINGS:
               return Equipment$EquipmentSlot.LEGGINGS;
            case MAIN_HAND:
               return Equipment$EquipmentSlot.HAND;
            case OFF_HAND:
               return Equipment$EquipmentSlot.OFF_HAND;
            default:
               return null;
         }
      }
   }

   public void a(PacketSendEvent var1) {
      if (var1.getPacketType() == Server.ENTITY_EQUIPMENT) {
         WrapperPlayServerEntityEquipment var2 = new WrapperPlayServerEntityEquipment(var1);
         Entity var3 = SpigotConversionUtil.getEntityById(((Player)var1.getPlayer()).getWorld(), var2.getEntityId());
         NPC var4 = this.aTL.il().e(var3);
         if (var4 != null) {
            MirrorTrait var5 = var4.n(MirrorTrait.class);
            if (var5 != null && var5.getEquipmentFunction() != null && var5.isMirroring((Player)var1.getPlayer())) {
               ArrayList var12 = new ArrayList();
               var12.add(
                  new Equipment(
                     EquipmentSlot.CHEST_PLATE,
                     SpigotConversionUtil.fromBukkitItemStack(var5.getEquipmentFunction().apply((Player)var1.getPlayer(), Equipment$EquipmentSlot.CHESTPLATE))
                  )
               );
               var12.add(
                  new Equipment(
                     EquipmentSlot.BOOTS,
                     SpigotConversionUtil.fromBukkitItemStack(var5.getEquipmentFunction().apply((Player)var1.getPlayer(), Equipment$EquipmentSlot.BOOTS))
                  )
               );
               var12.add(
                  new Equipment(
                     EquipmentSlot.HELMET,
                     SpigotConversionUtil.fromBukkitItemStack(var5.getEquipmentFunction().apply((Player)var1.getPlayer(), Equipment$EquipmentSlot.HELMET))
                  )
               );
               var12.add(
                  new Equipment(
                     EquipmentSlot.LEGGINGS,
                     SpigotConversionUtil.fromBukkitItemStack(var5.getEquipmentFunction().apply((Player)var1.getPlayer(), Equipment$EquipmentSlot.LEGGINGS))
                  )
               );
               var12.add(
                  new Equipment(
                     EquipmentSlot.MAIN_HAND,
                     SpigotConversionUtil.fromBukkitItemStack(var5.getEquipmentFunction().apply((Player)var1.getPlayer(), Equipment$EquipmentSlot.HAND))
                  )
               );
               var12.add(
                  new Equipment(
                     EquipmentSlot.MAIN_HAND,
                     SpigotConversionUtil.fromBukkitItemStack(var5.getEquipmentFunction().apply((Player)var1.getPlayer(), Equipment$EquipmentSlot.OFF_HAND))
                  )
               );
               var2.setEquipment(var12);
               var2.write();
            } else {
               com.sheldera.nexusnpc.api.trait.trait.Equipment var6 = var4.n(com.sheldera.nexusnpc.api.trait.trait.Equipment.class);
               if (var6 != null) {
                  boolean var7 = false;

                  for (Equipment var9 : var2.getEquipment()) {
                     Equipment$EquipmentSlot var10 = this.a(var9.getSlot());
                     if (var10 != null) {
                        ItemStack var11 = var6.getCosmetic(var10);
                        if (var11 != null) {
                           var9.setItem(SpigotConversionUtil.fromBukkitItemStack(var11));
                           var7 = true;
                        }
                     }
                  }

                  if (var7) {
                     var2.write();
                  }
               }
            }
         }
      }
   }
}
