package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityExplodeEvent;

public final class tA implements Listener {
   private final PracticeBotPlugin dkT;

   public tA(PracticeBotPlugin var1) {
      this.dkT = var1;
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onEntityExplode(EntityExplodeEvent var1) {
      UUID var2 = var1.getEntity() instanceof EnderCrystal var3 ? var3.getUniqueId() : null;
      this.a(var1.getLocation(), var2, var1::setYield);
      this.dkT.Bv().HY();
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onBlockExplode(BlockExplodeEvent var1) {
      this.a(var1.getBlock().getLocation(), null, var1::setYield);
      this.dkT.Bv().HY();
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onBlockPlace(BlockPlaceEvent var1) {
      Material var2 = var1.getBlockPlaced().getType();
      if (var2 == Material.OBSIDIAN || var2 == Material.RESPAWN_ANCHOR || var2 == Material.BEDROCK) {
         this.dkT.Bv().HY();
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR,
      ignoreCancelled = true
   )
   public void onBlockBreak(BlockBreakEvent var1) {
      Material var2 = var1.getBlock().getType();
      if (var2 == Material.OBSIDIAN || var2 == Material.RESPAWN_ANCHOR || var2 == Material.BEDROCK) {
         this.dkT.Bv().HY();
      }
   }

   private void a(Location var1, UUID var2, Consumer<Float> var3) {
      if (this.dkT.Bs().zt()) {
         if (this.dkT.Bv().a(var1, var2)) {
            var3.accept(0.0F);
         }
      }
   }
}
