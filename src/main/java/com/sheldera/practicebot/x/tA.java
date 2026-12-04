/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.entity.EnderCrystal
 *  org.bukkit.entity.Entity
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.block.BlockBreakEvent
 *  org.bukkit.event.block.BlockExplodeEvent
 *  org.bukkit.event.block.BlockPlaceEvent
 *  org.bukkit.event.entity.EntityExplodeEvent
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityExplodeEvent;

public final class tA
implements Listener {
    private final PracticeBotPlugin dkT;

    public tA(PracticeBotPlugin practiceBotPlugin) {
        this.dkT = practiceBotPlugin;
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onEntityExplode(EntityExplodeEvent entityExplodeEvent) {
        UUID uUID;
        Entity entity = entityExplodeEvent.getEntity();
        if (entity instanceof EnderCrystal) {
            EnderCrystal enderCrystal = (EnderCrystal)entity;
            uUID = enderCrystal.getUniqueId();
        } else {
            uUID = null;
        }
        UUID uUID2 = uUID;
        this.a(entityExplodeEvent.getLocation(), uUID2, arg_0 -> ((EntityExplodeEvent)entityExplodeEvent).setYield(arg_0));
        this.dkT.Bv().HY();
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onBlockExplode(BlockExplodeEvent blockExplodeEvent) {
        this.a(blockExplodeEvent.getBlock().getLocation(), null, arg_0 -> ((BlockExplodeEvent)blockExplodeEvent).setYield(arg_0));
        this.dkT.Bv().HY();
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onBlockPlace(BlockPlaceEvent blockPlaceEvent) {
        Material material = blockPlaceEvent.getBlockPlaced().getType();
        if (material == Material.OBSIDIAN || material == Material.RESPAWN_ANCHOR || material == Material.BEDROCK) {
            this.dkT.Bv().HY();
        }
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onBlockBreak(BlockBreakEvent blockBreakEvent) {
        Material material = blockBreakEvent.getBlock().getType();
        if (material == Material.OBSIDIAN || material == Material.RESPAWN_ANCHOR || material == Material.BEDROCK) {
            this.dkT.Bv().HY();
        }
    }

    private void a(Location location, UUID uUID, Consumer<Float> consumer) {
        if (!this.dkT.Bs().zt()) {
            return;
        }
        if (this.dkT.Bv().a(location, uUID)) {
            consumer.accept(Float.valueOf(0.0f));
        }
    }
}

