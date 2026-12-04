package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSetEquipmentPacket;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerPlayerConnection;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.item.ItemStack;
import org.bukkit.craftbukkit.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class nx implements kV {
   public nx(NMSImpl var1, Entity var2, ServerEntity var3, Set var4, kW var5, Map var6) {
      this.bZz = var2;
      this.bZA = var3;
      this.bZB = var4;
      this.bZC = var5;
      this.bZD = var6;
   }

   @Override
   public void link(Player var1) {
      ServerPlayer var2 = (ServerPlayer)NMSImpl.b(var1);
      this.bZz.unsetRemoved();
      this.bZA.addPairing(var2);
      this.bZB.add(var2.connection);
      this.bZC.a(var2.getUUID(), var1x -> var2.connection.send((Packet)var1x));
   }

   @Override
   public void run() {
      if (this.bZz instanceof LivingEntity) {
         boolean var1 = false;
         LivingEntity var2 = (LivingEntity)this.bZz;

         for (EquipmentSlot var6 : EquipmentSlot.values()) {
            ItemStack var7 = this.bZD.getOrDefault(var6, ItemStack.EMPTY);
            ItemStack var8 = var2.getItemBySlot(var6);
            if (!var1 && var2.equipmentHasChanged(var7, var8)) {
               var1 = true;
            }

            this.bZD.put(var6, var8);
         }

         if (var1) {
            ArrayList var9 = new ArrayList();

            for (EquipmentSlot var13 : EquipmentSlot.values()) {
               var9.add(Pair.of(var13, (ItemStack)this.bZD.get(var13)));
            }

            this.bZC.ao(new ClientboundSetEquipmentPacket(this.bZz.getId(), var9));
         }
      }

      this.bZA.sendChanges();
   }

   @Override
   public void unlink(Player var1) {
      ServerPlayer var2 = (ServerPlayer)NMSImpl.b(var1);
      this.bZA.removePairing(var2);
      this.bZB.remove(var2.connection);
      this.bZC.q(var2.getUUID());
   }

   @Override
   public void unlinkAll(Consumer<Player> var1) {
      this.bZz.remove(RemovalReason.DISCARDED);

      for (ServerPlayerConnection var3 : Lists.newArrayList(this.bZB)) {
         CraftPlayer var4 = var3.getPlayer().getBukkitEntity();
         this.unlink(var4);
         if (var1 != null) {
            var1.accept(var4);
         }
      }

      this.bZB.clear();
   }
}
