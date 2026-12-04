/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.block.Block
 *  org.bukkit.block.data.BlockData
 *  org.bukkit.block.data.Openable
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.event.Event
 *  org.bukkit.material.MaterialData
 *  org.bukkit.material.Openable
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.astar.pathfinder.DoorExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.DoorExaminer$DoorOpener$1;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.astar.pathfinder.PathPoint$PathCallback;
import com.sheldera.nexusnpc.api.event.NPCEvent;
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
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Openable;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.Event;
import org.bukkit.material.MaterialData;

class DoorExaminer$DoorOpener
implements PathPoint$PathCallback {
    boolean auI;
    private static boolean auJ = true;
    private static boolean auK = true;

    DoorExaminer$DoorOpener() {
    }

    void a(NPC nPC, Block block) {
        org.bukkit.material.Openable openable;
        Openable openable2;
        if (SpigotUtil.oG()) {
            openable2 = (Openable)block.getBlockData();
            if (!openable2.isOpen()) {
                return;
            }
            openable2.setOpen(false);
            block.setBlockData((BlockData)openable2);
            block.getState().update();
        } else {
            openable2 = (block = DoorExaminer.a(block)).getState();
            openable = (org.bukkit.material.Openable)openable2.getData();
            if (!openable.isOpen()) {
                return;
            }
            openable.setOpen(false);
            openable2.setData((MaterialData)openable);
            openable2.update();
        }
        if (auJ) {
            openable2 = block.getType();
            try {
                openable = MinecraftBlockExaminer.f((Material)openable2) ? (openable2 == Material.IRON_DOOR ? Sound.BLOCK_IRON_DOOR_CLOSE : Sound.BLOCK_WOODEN_DOOR_CLOSE) : Sound.BLOCK_FENCE_GATE_CLOSE;
                block.getWorld().playSound(block.getLocation(), (Sound)openable, 2.0f, 1.0f);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                auJ = false;
            }
        }
        this.ad(nPC);
    }

    @Override
    public void b(NPC nPC, Block block) {
        Location location = block.getLocation().add(0.5, 0.0, 0.5);
        new DoorExaminer$DoorOpener$1(this, nPC, location, block).a(NexusCoreAPI.im(), location, 3L, 1L);
    }

    private void a(NPC nPC, Block block, Material material) {
        Openable openable;
        if (SpigotUtil.oG()) {
            openable = (Openable)block.getBlockData();
            if (openable.isOpen()) {
                return;
            }
            NPCEvent nPCEvent = MinecraftBlockExaminer.f(material) ? new NPCOpenDoorEvent(nPC, block) : new NPCOpenGateEvent(nPC, block);
            Bukkit.getPluginManager().callEvent((Event)nPCEvent);
            if (nPCEvent.isCancelled()) {
                return;
            }
            openable.setOpen(true);
            block.setBlockData((BlockData)openable);
            block.getState().update();
        } else {
            openable = (block = DoorExaminer.a(block)).getState();
            org.bukkit.material.Openable openable2 = (org.bukkit.material.Openable)openable.getData();
            if (openable2.isOpen()) {
                return;
            }
            NPCEvent nPCEvent = MinecraftBlockExaminer.f(material) ? new NPCOpenDoorEvent(nPC, block) : new NPCOpenGateEvent(nPC, block);
            Bukkit.getPluginManager().callEvent((Event)nPCEvent);
            if (nPCEvent.isCancelled()) {
                return;
            }
            openable2.setOpen(true);
            openable.setData((MaterialData)openable2);
            openable.update();
        }
        if (auJ) {
            try {
                openable = MinecraftBlockExaminer.f(material) ? (material == Material.IRON_DOOR ? Sound.BLOCK_IRON_DOOR_OPEN : Sound.BLOCK_WOODEN_DOOR_OPEN) : Sound.BLOCK_FENCE_GATE_OPEN;
                block.getWorld().playSound(block.getLocation(), (Sound)openable, 2.0f, 1.0f);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                auJ = false;
            }
        }
        this.ad(nPC);
    }

    @Override
    public void a(NPC nPC, Block block, List<Block> list, int n2) {
        Material material = block.getType();
        if (this.auI || !MinecraftBlockExaminer.f(material) && !MinecraftBlockExaminer.g(material) || nPC.nr().distance(block.getLocation().add(0.5, 0.0, 0.5)) > 2.5) {
            return;
        }
        this.a(nPC, block, material);
        this.auI = true;
    }

    private void ad(NPC nPC) {
        if (auK && nPC.jw() instanceof LivingEntity) {
            try {
                ((LivingEntity)nPC.jw()).swingMainHand();
            }
            catch (Exception exception) {
                auK = false;
            }
        }
    }
}

