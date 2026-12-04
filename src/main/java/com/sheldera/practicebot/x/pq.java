/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.FluidCollisionMode
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 *  org.bukkit.util.RayTraceResult
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public final class pq {
    private pq() {
    }

    public static boolean i(Player player, Player player2) {
        if (player == null || player2 == null || player.getWorld() == null || player.getWorld() != player2.getWorld()) {
            return false;
        }
        Location location = player.getEyeLocation();
        Location location2 = player2.getEyeLocation();
        Vector vector = location2.toVector().subtract(location.toVector());
        double d2 = vector.length();
        if (d2 < 0.15) {
            return true;
        }
        RayTraceResult rayTraceResult = location.getWorld().rayTraceBlocks(location, vector.normalize(), Math.max(0.0, d2 - 0.35), FluidCollisionMode.NEVER, true);
        return rayTraceResult == null || rayTraceResult.getHitBlock() == null;
    }
}

