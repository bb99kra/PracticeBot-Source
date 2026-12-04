package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.NPCOpenDoorEvent;
import com.sheldera.nexusnpc.api.event.NPCOpenGateEvent;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.block.data.Openable;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.Event;
import org.bukkit.material.MaterialData;

class DoorExaminer$DoorOpener implements PathPoint$PathCallback {
   boolean auI;
   private static boolean auJ = true;
   private static boolean auK = true;

   void a(NPC var1, Block var2) {
      if (SpigotUtil.oG()) {
         Openable var3 = (Openable)var2.getBlockData();
         if (!var3.isOpen()) {
            return;
         }

         var3.setOpen(false);
         var2.setBlockData(var3);
         var2.getState().update();
      } else {
         var2 = DoorExaminer.a(var2);
         BlockState var6 = var2.getState();
         var var4 = (MaterialData & org.bukkit.material.Openable)var6.getData();
         if (!var4.isOpen()) {
            return;
         }

         var4.setOpen(false);
         var6.setData(var4);
         var6.update();
      }

      if (auJ) {
         Material var7 = var2.getType();

         try {
            Sound var8 = MinecraftBlockExaminer.f(var7)
               ? (var7 == Material.IRON_DOOR ? Sound.BLOCK_IRON_DOOR_CLOSE : Sound.BLOCK_WOODEN_DOOR_CLOSE)
               : Sound.BLOCK_FENCE_GATE_CLOSE;
            var2.getWorld().playSound(var2.getLocation(), var8, 2.0F, 1.0F);
         } catch (Exception var5) {
            var5.printStackTrace();
            auJ = false;
         }
      }

      this.ad(var1);
   }

   @Override
   public void b(NPC var1, Block var2) {
      Location var3 = var2.getLocation().add(0.5, 0.0, 0.5);
      new DoorExaminer$DoorOpener$1(this, var1, var3, var2).a(NexusCoreAPI.im(), var3, 3L, 1L);
   }

   private void a(NPC var1, Block var2, Material var3) {
      if (SpigotUtil.oG()) {
         Openable var4 = (Openable)var2.getBlockData();
         if (var4.isOpen()) {
            return;
         }

         Object var5 = MinecraftBlockExaminer.f(var3) ? new NPCOpenDoorEvent(var1, var2) : new NPCOpenGateEvent(var1, var2);
         Bukkit.getPluginManager().callEvent((Event)var5);
         if (var5.isCancelled()) {
            return;
         }

         var4.setOpen(true);
         var2.setBlockData(var4);
         var2.getState().update();
      } else {
         var2 = DoorExaminer.a(var2);
         BlockState var8 = var2.getState();
         var var10 = (MaterialData & org.bukkit.material.Openable)var8.getData();
         if (var10.isOpen()) {
            return;
         }

         Object var6 = MinecraftBlockExaminer.f(var3) ? new NPCOpenDoorEvent(var1, var2) : new NPCOpenGateEvent(var1, var2);
         Bukkit.getPluginManager().callEvent((Event)var6);
         if (var6.isCancelled()) {
            return;
         }

         var10.setOpen(true);
         var8.setData(var10);
         var8.update();
      }

      if (auJ) {
         try {
            Sound var9 = MinecraftBlockExaminer.f(var3)
               ? (var3 == Material.IRON_DOOR ? Sound.BLOCK_IRON_DOOR_OPEN : Sound.BLOCK_WOODEN_DOOR_OPEN)
               : Sound.BLOCK_FENCE_GATE_OPEN;
            var2.getWorld().playSound(var2.getLocation(), var9, 2.0F, 1.0F);
         } catch (Exception var7) {
            var7.printStackTrace();
            auJ = false;
         }
      }

      this.ad(var1);
   }

   @Override
   public void a(NPC var1, Block var2, List<Block> var3, int var4) {
      Material var5 = var2.getType();
      if (!this.auI && (MinecraftBlockExaminer.f(var5) || MinecraftBlockExaminer.g(var5)) && !(var1.nr().distance(var2.getLocation().add(0.5, 0.0, 0.5)) > 2.5)
         )
       {
         this.a(var1, var2, var5);
         this.auI = true;
      }
   }

   private void ad(NPC var1) {
      if (auK && var1.jw() instanceof LivingEntity) {
         try {
            ((LivingEntity)var1.jw()).swingMainHand();
         } catch (Exception var3) {
            auK = false;
         }
      }
   }
}
