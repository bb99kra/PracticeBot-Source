package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.PacketPlayOutEntityEquipment;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.server.level.EntityTrackerEntry;
import net.minecraft.server.network.ServerPlayerConnection;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EnumItemSlot;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.item.ItemStack;
import org.bukkit.craftbukkit.v1_21_R7.entity.CraftPlayer;
import org.bukkit.entity.Player;

public class lW implements kV {
   public lW(NMSImpl var1, Entity var2, EntityTrackerEntry var3, Set var4, kW var5, Map var6) {
      this.bRb = var2;
      this.bRc = var3;
      this.bRd = var4;
      this.bRe = var5;
      this.bRf = var6;
   }

   @Override
   public void link(Player var1) {
      EntityPlayer var2 = (EntityPlayer)NMSImpl.a(var1);
      this.bRb.ej();
      this.bRc.b(var2);
      this.bRd.add(var2.g);
      this.bRe.a(var2.cY(), var1x -> var2.g.b((Packet)var1x));
   }

   @Override
   public void run() {
      if (this.bRb instanceof EntityLiving) {
         boolean var1 = false;
         EntityLiving var2 = (EntityLiving)this.bRb;

         for (EnumItemSlot var6 : EnumItemSlot.values()) {
            ItemStack var7 = this.bRf.getOrDefault(var6, ItemStack.l);
            ItemStack var8 = var2.a(var6);
            if (!var1 && var2.a(var7, var8)) {
               var1 = true;
            }

            this.bRf.put(var6, var8);
         }

         if (var1) {
            ArrayList var9 = new ArrayList();

            for (EnumItemSlot var13 : EnumItemSlot.values()) {
               var9.add(Pair.of(var13, (ItemStack)this.bRf.get(var13)));
            }

            this.bRe.ao(new PacketPlayOutEntityEquipment(this.bRb.aA(), var9));
         }
      }

      this.bRc.a();
   }

   @Override
   public void unlink(Player var1) {
      EntityPlayer var2 = (EntityPlayer)NMSImpl.a(var1);
      this.bRc.a(var2);
      this.bRd.remove(var2.g);
      this.bRe.q(var2.cY());
   }

   @Override
   public void unlinkAll(Consumer<Player> var1) {
      this.bRb.a(RemovalReason.b);

      for (ServerPlayerConnection var3 : Lists.newArrayList(this.bRd)) {
         CraftPlayer var4 = var3.p().getBukkitEntity();
         this.unlink(var4);
         if (var1 != null) {
            var1.accept(var4);
         }
      }

      this.bRd.clear();
   }
}
