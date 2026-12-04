/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 */
package com.sheldera.nexusnpc.api.ai;

import com.sheldera.nexusnpc.api.ai.Navigator;
import com.sheldera.nexusnpc.api.ai.StuckAction;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.event.player.PlayerTeleportEvent;

public class TeleportStuckAction
implements StuckAction {
    public static final TeleportStuckAction apo;
    private static final int app = 10;
    private static final /* synthetic */ String apq;

    private TeleportStuckAction() {
    }

    @Override
    public boolean a(NPC nPC, Navigator navigator) {
        if (!nPC.nv()) {
            return false;
        }
        Location location = navigator.getTargetAsLocation();
        if (location == null || location.getWorld() != nPC.jw().getWorld()) {
            return true;
        }
        Block block = location.getBlock().getRelative(BlockFace.DOWN);
        int n2 = 0;
        while (!MinecraftBlockExaminer.b(block)) {
            if (n2++ >= 10) {
                block = location.getBlock().getRelative(BlockFace.DOWN);
                break;
            }
            block = block.getRelative(BlockFace.UP);
        }
        nPC.a(block.getRelative(BlockFace.UP).getLocation(), PlayerTeleportEvent.TeleportCause.PLUGIN);
        return false;
    }

    public String toString() {
        return apq;
    }

    static {
        apq = nL.h("SJsjqZUyoWoTk84crvrlVtG8/g==", -847375024);
        apo = new TeleportStuckAction();
    }
}

