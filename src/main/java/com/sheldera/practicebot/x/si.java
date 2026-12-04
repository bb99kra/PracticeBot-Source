/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class si {
    private static final int cVw = 3;
    private static final long cVx = 250L;
    private static final double[][] cVy = new double[][]{{0.0, 0.0}, {0.3, 0.0}, {-0.3, 0.0}, {0.0, 0.3}, {0.0, -0.3}, {0.2, 0.2}, {-0.2, 0.2}, {0.2, -0.2}, {-0.2, -0.2}};
    private final rl cVz;

    public si(rl rl2) {
        this.cVz = rl2;
    }

    public void k(Player player, sR sR2) {
        double d2 = player.getHealth();
        sR2.daf = d2 < sR2.cww - 0.5 ? 0 : ++sR2.daf;
        sR2.cww = d2;
    }

    public boolean C(Player player) {
        return this.d(player, this.cVz.z0(player));
    }

    public boolean d(Player player, boolean bl2) {
        Location location = player.getLocation();
        World world = location.getWorld();
        if (world == null) {
            return player.isOnGround();
        }
        if (bl2) {
            return false;
        }
        double d2 = player.getVelocity().getY();
        if (d2 < -0.4) {
            return false;
        }
        double d3 = location.getY();
        int n2 = (int)Math.floor(d3 - 0.05);
        for (double[] dArray : cVy) {
            double d4;
            Block block = this.cVz.c(world, (int)Math.floor(location.getX() + dArray[0]), n2, (int)Math.floor(location.getZ() + dArray[1]));
            if (!block.getType().isSolid() || !(d3 >= (d4 = (double)block.getY() + 1.0) - 0.03) || !(d3 <= d4 + 0.3)) continue;
            return true;
        }
        return player.isOnGround();
    }

    public void a(Player player, sR sR2, Vector vector, long l2, boolean bl2) {
        boolean bl3;
        double d2 = vector.length();
        double d3 = Math.sqrt(vector.getX() * vector.getX() + vector.getZ() * vector.getZ());
        if (sR2.cew) {
            if (bl2 && d3 < 0.4) {
                sR2.cew = false;
                sR2.daa = 0L;
                sR2.dae = false;
                sR2.ddC = false;
                sR2.dab = vector.clone();
                sR2.ddB = d2;
                return;
            }
            if (l2 - sR2.daa > 2500L) {
                sR2.cew = false;
                sR2.daa = 0L;
                sR2.dae = false;
                sR2.ddC = false;
            }
            sR2.dab = vector.clone();
            sR2.ddB = d2;
            return;
        }
        if (bl2 && l2 - sR2.dew < 250L) {
            sR2.dab = vector.clone();
            sR2.ddB = d2;
            return;
        }
        boolean bl4 = false;
        boolean bl5 = bl3 = l2 - sR2.dac < 400L;
        if (sR2.dab != null && !bl3) {
            double d4 = vector.getY() - sR2.dab.getY();
            double d5 = Math.sqrt(sR2.dab.getX() * sR2.dab.getX() + sR2.dab.getZ() * sR2.dab.getZ());
            double d6 = d3 - d5;
            if (d4 > 0.7) {
                bl4 = true;
                sR2.ddC = true;
            }
            if (d6 > 0.7) {
                bl4 = true;
                sR2.ddC = true;
            }
        }
        if ((vector.getY() > 0.9 || d2 > 1.3) && !bl3) {
            bl4 = true;
            sR2.ddC = true;
        }
        if (bl4) {
            sR2.cew = true;
            sR2.daa = l2;
            sR2.cZZ = 0;
            sR2.ceb = 0;
            sR2.ddH = 0;
        }
        sR2.dab = vector.clone();
        sR2.ddB = d2;
    }
}

