package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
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

public class mJ implements kV {
   public mJ(NMSImpl var1, Entity var2, ServerEntity var3, Set var4, kW var5, Map var6) {
      this.bVn = var2;
      this.bVo = var3;
      this.bVp = var4;
      this.bVq = var5;
      this.bVr = var6;
   }

   @Override
   public void link(Player var1) {
      ServerPlayer var2 = (ServerPlayer)NMSImpl.b(var1);
      this.bVn.unsetRemoved();
      this.bVo.addPairing(var2);
      this.bVp.add(var2.connection);
      this.bVq.a(var2.getUUID(), var1x -> var2.connection.send((Packet)var1x));
   }

   @Override
   public void run() {
      if (this.bVn instanceof LivingEntity) {
         boolean var1 = false;
         LivingEntity var2 = (LivingEntity)this.bVn;

         for (EquipmentSlot var6 : EquipmentSlot.values()) {
            ItemStack var7 = this.bVr.getOrDefault(var6, ItemStack.EMPTY);
            ItemStack var8 = var2.getItemBySlot(var6);
            if (!var1 && var2.equipmentHasChanged(var7, var8)) {
               var1 = true;
            }

            this.bVr.put(var6, var8);
         }

         if (var1) {
            ArrayList var9 = new ArrayList();

            for (EquipmentSlot var13 : EquipmentSlot.values()) {
               var9.add(Pair.of(var13, (ItemStack)this.bVr.get(var13)));
            }

            this.bVq.ao(new ClientboundSetEquipmentPacket(this.bVn.getId(), var9));
         }
      }

      this.bVo.sendChanges();
   }

   @Override
   public void unlink(Player var1) {
      ServerPlayer var2 = (ServerPlayer)NMSImpl.b(var1);
      this.bVo.removePairing(var2);
      this.bVp.remove(var2.connection);
      this.bVq.q(var2.getUUID());
   }

   @Override
   public void unlinkAll(Consumer<Player> var1) {
      this.bVn.remove(RemovalReason.DISCARDED);

      for (ServerPlayerConnection var3 : Lists.newArrayList(this.bVp)) {
         CraftPlayer var4 = var3.getPlayer().getBukkitEntity();
         this.unlink(var4);
         if (var1 != null) {
            var1.accept(var4);
         }
      }

      this.bVp.clear();
   }
}
