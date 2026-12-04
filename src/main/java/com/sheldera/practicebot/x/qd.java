/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Pose
 *  org.bukkit.util.BoundingBox
 */
package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.entity.Pose;
import org.bukkit.util.BoundingBox;

public final class qd {
    private static final double cGZ = 0.68;
    private static final double cHa = 0.06;

    private qd() {
    }

    public static Location f0(Player player) {
        if (player == null) {
            return null;
        }
        if (!qd.f1(player)) {
            return player.getEyeLocation();
        }
        BoundingBox boundingBox = player.getBoundingBox();
        return new Location(player.getWorld(), (boundingBox.getMinX() + boundingBox.getMaxX()) * 0.5, qd.b(boundingBox), (boundingBox.getMinZ() + boundingBox.getMaxZ()) * 0.5);
    }

    public static boolean f1(Player player) {
        if (player == null) {
            return false;
        }
        Pose pose = player.getPose();
        return pose == Pose.SWIMMING || pose == Pose.FALL_FLYING || pose == Pose.SPIN_ATTACK || player.isSwimming() || player.isGliding();
    }

    static double b(BoundingBox boundingBox) {
        double d2 = boundingBox.getMinY();
        double d3 = boundingBox.getMaxY();
        double d4 = Math.max(0.0, d3 - d2);
        double d5 = Math.min(0.06, d4 * 0.2);
        return qd.d(d2 + d4 * 0.68, d2 + d5, d3 - d5);
    }

    private static double d(double d2, double d3, double d4) {
        return Math.max(d3, Math.min(d4, d2));
    }
}

