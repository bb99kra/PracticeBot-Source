/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.FluidCollisionMode
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.util.RayTraceResult
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sA;
import com.sheldera.practicebot.x.sB;
import com.sheldera.practicebot.x.sC;
import com.sheldera.practicebot.x.sD;
import com.sheldera.practicebot.x.sE;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.se;
import com.sheldera.practicebot.x.sf;
import com.sheldera.practicebot.x.sx;
import com.sheldera.practicebot.x.sy;
import com.sheldera.practicebot.x.sz;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Optional;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public final class sw {
    private static final int cXh = 3;
    private static final double cXi = 0.31;
    private static final double cXj = 0.08;
    private static final double cXk = 0.98;
    private static final double cXl = 0.91;
    private static final double cXm = 0.03;
    private static final double cXn = 0.99;
    private static final double cXo = 1.5;
    private static final double cXp = 0.65;
    private static final int cXq = 120;
    private static final int cXr = 6;
    private static final int cXs = Integer.MIN_VALUE;
    final rl cXt;
    private final ThreadLocal<sA> cXu = ThreadLocal.withInitial(sA::new);

    public sw(rl rl2) {
        this.cXt = rl2;
    }

    private sA Lj() {
        int n2;
        sA sA2 = this.cXu.get();
        int n3 = n2 = Bukkit.getServer() == null ? 0 : Bukkit.getCurrentTick();
        if (sA2.tick != n2) {
            sA2.tick = n2;
            sA2.cXU.clear();
            sA2.cXV.clear();
            sA2.cXW.clear();
            sA2.cXX.clear();
            sA2.cXY.clear();
        }
        return sA2;
    }

    public Location a(Player player, sR sR2, int n2) {
        Vector vector;
        if (player == null) {
            return null;
        }
        Location location = player.getLocation().clone();
        Vector vector2 = player.getVelocity() != null ? player.getVelocity().clone() : new Vector();
        Vector vector3 = vector = sR2 != null && sR2.dca != null ? sR2.dca.clone() : null;
        if (vector != null && vector.lengthSquared() > 0.001) {
            vector.setY(0.0).normalize();
            double d2 = Math.sqrt(vector2.getX() * vector2.getX() + vector2.getZ() * vector2.getZ());
            if (d2 < 0.12) {
                vector2.setX(vector2.getX() + vector.getX() * 0.32);
                vector2.setZ(vector2.getZ() + vector.getZ() * 0.32);
            }
        }
        if (sR2 != null && sR2.dbW > 0L && vector2.getY() < 0.24) {
            vector2.setY(0.36);
        }
        int n3 = Math.max(0, Math.min(3, n2));
        for (int i2 = 0; i2 < n3; ++i2) {
            location.add(vector2);
            vector2.setX(vector2.getX() * 0.91);
            vector2.setZ(vector2.getZ() * 0.91);
            vector2.setY((vector2.getY() - 0.08) * 0.98);
        }
        return location;
    }

    public int y(Player player, Player player2) {
        int n2;
        if (player2 == null || player2.getWorld() == null) {
            return Integer.MIN_VALUE;
        }
        Location location = player2.getLocation();
        int n3 = (int)Math.floor(location.getY());
        Integer n4 = this.o(player2, 5);
        if (n4 == null && player != null && player.getWorld().equals((Object)player2.getWorld()) && Math.abs((n2 = (int)Math.floor(player.getLocation().getY())) - n3) <= 1 && this.cXt.Im().h(player.getLocation(), player2.getLocation()) <= 3.6) {
            n4 = n2;
        }
        if (n4 != null && n4 <= n3) {
            return n4;
        }
        return n3;
    }

    public Integer o(Player player, int n2) {
        if (player == null || player.getWorld() == null) {
            return null;
        }
        Location location = player.getLocation();
        World world = location.getWorld();
        int n3 = (int)Math.floor(location.getY());
        sA sA2 = this.Lj();
        sC sC2 = new sC(world.getUID(), player.getUniqueId(), this.av(location.getX()), n3, this.av(location.getZ()), Math.max(1, n2));
        Integer n4 = sA2.cXX.get(sC2);
        if (n4 != null) {
            return n4 == Integer.MIN_VALUE ? null : n4;
        }
        int n5 = Math.max(world.getMinHeight() + 1, n3 - Math.max(1, n2));
        int n6 = (int)Math.floor(location.getX() - 0.31);
        int n7 = (int)Math.floor(location.getX() + 0.31);
        int n8 = (int)Math.floor(location.getZ() - 0.31);
        int n9 = (int)Math.floor(location.getZ() + 0.31);
        for (int i2 = n3; i2 >= n5; --i2) {
            for (int i3 = n6; i3 <= n7; ++i3) {
                for (int i4 = n8; i4 <= n9; ++i4) {
                    Block block = this.cXt.c(world, i3, i2, i4);
                    Block block2 = this.cXt.c(world, i3, i2 - 1, i4);
                    if (block.getType().isSolid() || this.cXt.Il().ab(block) || !block2.getType().isSolid() || this.cXt.Il().ab(block2)) continue;
                    this.a(sA2, sC2, i2);
                    return i2;
                }
            }
        }
        this.a(sA2, sC2, Integer.MIN_VALUE);
        return null;
    }

    private void a(sA sA2, sC sC2, int n2) {
        if (sC2 != null && sA2.cXX.size() < 512) {
            sA2.cXX.put(sC2, n2);
        }
    }

    public Location p(Player player, int n2) {
        Location location;
        sD sD2 = this.s(player, n2);
        sA sA2 = this.Lj();
        if (sD2 != null && (location = sA2.cXV.get(sD2)) != null) {
            return location.clone();
        }
        location = player.getLocation().clone().add(0.0, 1.0, 0.0);
        Vector vector = player.getVelocity().clone();
        boolean bl2 = player.isOnGround();
        for (int i2 = 0; i2 < n2; ++i2) {
            Block block;
            location.add(vector);
            if (!bl2) {
                vector.setY(vector.getY() - 0.08);
                vector.setY(vector.getY() * 0.98);
            } else {
                vector.setY(0);
            }
            vector.setX(vector.getX() * 0.91);
            vector.setZ(vector.getZ() * 0.91);
            if (location.getWorld() == null || !(block = this.cXt.c(location.getWorld(), location.getBlockX(), (int)Math.floor(location.getY() - 1.5), location.getBlockZ())).getType().isSolid() || !(vector.getY() < 0.0)) continue;
            bl2 = true;
            vector.setY(0);
            location.setY((double)block.getY() + 1.0 + 1.0);
        }
        if (sD2 != null && sA2.cXV.size() < 4096) {
            sA2.cXV.put(sD2, location.clone());
        }
        return location;
    }

    public Location q(Player player, int n2) {
        Optional<Location> optional;
        if (player == null) {
            return null;
        }
        World world = player.getWorld();
        if (world == null) {
            return null;
        }
        Location location = player.getLocation().clone();
        if (location == null) {
            return null;
        }
        Vector vector = player.getVelocity().clone();
        if (player.isOnGround()) {
            return null;
        }
        sy sy2 = this.a(player, n2, location, vector);
        sA sA2 = this.Lj();
        if (sy2 != null && (optional = sA2.cXW.get(sy2)) != null) {
            return optional.map(Location::clone).orElse(null);
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            Block block;
            Block block2;
            Location location2 = location.clone();
            location.add(vector);
            vector.setY(vector.getY() - 0.08);
            vector.setX(vector.getX() * 0.91);
            vector.setZ(vector.getZ() * 0.91);
            vector.setY(vector.getY() * 0.98);
            Block block3 = this.cXt.c(world, location.getBlockX(), location.getBlockY(), location.getBlockZ());
            if (block3.getType().isSolid()) {
                location.setX(location2.getX());
                location.setZ(location2.getZ());
                vector.setX(0);
                vector.setZ(0);
            }
            if ((block2 = this.cXt.c(world, location.getBlockX(), (int)Math.floor(location.getY() - 0.1), location.getBlockZ())).getType().isSolid() && vector.getY() <= 0.0) {
                block = new Location(world, location.getX(), (double)block2.getY() + 1.0, location.getZ());
                Block block4 = this.cXt.c(world, block.getBlockX(), block.getBlockY(), block.getBlockZ());
                Block block5 = this.cXt.c(world, block.getBlockX(), block.getBlockY() + 1, block.getBlockZ());
                if (!block4.getType().isSolid() && !block5.getType().isSolid()) {
                    return this.a(sy2, (Location)block);
                }
                Location location3 = this.a(world, (Location)block, block.getY());
                if (location3 != null) {
                    return this.a(sy2, location3);
                }
                return this.a(sy2, (Location)block);
            }
            block = this.cXt.c(world, location.getBlockX(), (int)Math.floor(location.getY() + 1.8), location.getBlockZ());
            if (block.getType().isSolid() && vector.getY() > 0.0) {
                vector.setY(0);
            }
            if (!(location.getY() < (double)world.getMinHeight())) continue;
            return this.a(sy2, null);
        }
        return this.a(sy2, null);
    }

    public sf a(Location location, Vector vector, Player player, int n2) {
        sf sf2 = new sf();
        if (location == null || vector == null) {
            return sf2;
        }
        World world = location.getWorld();
        if (world == null) {
            return sf2;
        }
        double d2 = location.getX();
        double d3 = location.getY();
        double d4 = location.getZ();
        double d5 = vector.getX();
        double d6 = vector.getY();
        double d7 = vector.getZ();
        Location location2 = location.clone();
        Vector vector2 = new Vector();
        double d8 = d2;
        double d9 = d3;
        double d10 = d4;
        for (int i2 = 0; i2 < n2; ++i2) {
            double d11;
            location2.set(d2, d3, d4);
            double d12 = d5;
            double d13 = d6;
            double d14 = d7;
            d2 += d12;
            d3 += d13;
            d4 += d14;
            d6 = (d6 - 0.03) * 0.99;
            d5 *= 0.99;
            d7 *= 0.99;
            double d15 = d12 * d12 + d13 * d13 + d14 * d14;
            if (d15 > 1.0E-4) {
                d11 = Math.sqrt(d15);
                vector2.setX(d12 / d11);
                vector2.setY(d13 / d11);
                vector2.setZ(d14 / d11);
                RayTraceResult rayTraceResult = world.rayTraceBlocks(location2, vector2, d11 + 0.1, FluidCollisionMode.NEVER, true);
                if (rayTraceResult != null && rayTraceResult.getHitBlock() != null) {
                    sf2.cVi = true;
                    sf2.cVm = i2;
                    sf2.cVo = sf2.cVn = rayTraceResult.getHitPosition().toLocation(world);
                    break;
                }
            }
            if (player != null) {
                double d16;
                double d17;
                Location location3 = this.p(player, i2);
                double d18 = d2 - location3.getX();
                double d19 = Math.sqrt(d18 * d18 + (d17 = d3 - location3.getY()) * d17 + (d16 = d4 - location3.getZ()) * d16);
                if (d19 < sf2.cVk) {
                    sf2.cVk = d19;
                    sf2.cVl = i2;
                }
                if (d19 <= 0.65) {
                    sf2.cVh = true;
                    sf2.cVo = new Location(world, d2, d3, d4);
                    break;
                }
            }
            d11 = d2 - location.getX();
            double d20 = d3 - location.getY();
            double d21 = d4 - location.getZ();
            if (d3 < (double)world.getMinHeight() || d11 * d11 + d20 * d20 + d21 * d21 > 6400.0) {
                sf2.cVo = new Location(world, d2, d3, d4);
                break;
            }
            d8 = d2;
            d9 = d3;
            d10 = d4;
        }
        if (sf2.cVo == null) {
            sf2.cVo = new Location(world, d8, d9, d10);
        }
        return sf2;
    }

    public Vector c(Location location, Location location2, double d2) {
        double d3 = location2.getX() - location.getX();
        double d4 = location2.getZ() - location.getZ();
        double d5 = Math.atan2(-d3, d4);
        double d6 = Math.toRadians(d2);
        Vector vector = new Vector(-Math.sin(d5) * Math.cos(d6), Math.sin(d6), Math.cos(d5) * Math.cos(d6));
        return vector.normalize().multiply(1.5);
    }

    public se d(Location location, Player player) {
        se se2;
        if (location == null || player == null) {
            return null;
        }
        World world = location.getWorld();
        if (world == null) {
            return null;
        }
        Location location2 = player.getLocation();
        double d2 = location.distance(location2);
        if (d2 < 2.0 || d2 > 50.0) {
            return null;
        }
        sA sA2 = this.Lj();
        Vector vector = player.getVelocity();
        sx sx2 = new sx(world.getUID(), this.av(location.getX()), this.av(location.getY()), this.av(location.getZ()), player.getUniqueId(), this.av(location2.getX()), this.av(location2.getY()), this.av(location2.getZ()), this.aw(vector.getX()), this.aw(vector.getY()), this.aw(vector.getZ()), player.isOnGround());
        se se3 = sA2.cXU.get(sx2);
        if (se3 != null) {
            return this.a(se3);
        }
        se se4 = null;
        double d3 = -1.7976931348623157E308;
        int n2 = (int)Math.ceil(d2 / 1.5) + 5;
        n2 = Math.min(n2, 60);
        for (int i2 = 3; i2 <= n2 + 15; i2 += 2) {
            Vector vector2;
            Location location3 = this.r(player, i2);
            if (location3 == null || (vector2 = this.b(location, location3, i2)) == null || !this.p(vector2)) continue;
            sf sf2 = this.b(location, vector2, player, i2 + 20);
            if (sf2.cVj && sf2.cVm < i2 - 2) continue;
            double d4 = sf2.cVh ? (double)(1000 - sf2.cVl) : -sf2.cVk * 100.0;
            if (sf2.cVi && sf2.cVm < sf2.cVl) {
                d4 -= 500.0;
            }
            if (!(d4 > d3)) continue;
            d3 = d4;
            se4 = new se(vector2, sf2.cVk, sf2.cVh, sf2.cVl, sf2.cVm);
        }
        if ((se4 == null || !se4.cVd && se4.cVc > 1.5) && (se2 = this.e(location, player)) != null && (se4 == null || se2.cVc < se4.cVc)) {
            se4 = se2;
        }
        if (se4 != null && sA2.cXU.size() < 2048) {
            sA2.cXU.put(sx2, this.a(se4));
        }
        return se4;
    }

    private int av(double d2) {
        return (int)Math.round(d2 * 16.0);
    }

    private int aw(double d2) {
        return (int)Math.round(d2 * 100.0);
    }

    private sD s(Player player, int n2) {
        if (player == null || player.getWorld() == null) {
            return null;
        }
        Location location = player.getLocation();
        Vector vector = player.getVelocity();
        return new sD(player.getWorld().getUID(), player.getUniqueId(), this.av(location.getX()), this.av(location.getY()), this.av(location.getZ()), this.aw(vector.getX()), this.aw(vector.getY()), this.aw(vector.getZ()), player.isOnGround(), n2);
    }

    private sy a(Player player, int n2, Location location, Vector vector) {
        if (player == null || player.getWorld() == null || location == null || vector == null) {
            return null;
        }
        return new sy(player.getWorld().getUID(), player.getUniqueId(), this.av(location.getX()), this.av(location.getY()), this.av(location.getZ()), this.aw(vector.getX()), this.aw(vector.getY()), this.aw(vector.getZ()), player.isOnGround(), n2);
    }

    private Location a(sy sy2, Location location) {
        sA sA2 = this.Lj();
        if (sy2 != null && sA2.cXW.size() < 1024) {
            sA2.cXW.put(sy2, Optional.ofNullable(location).map(Location::clone));
        }
        return location;
    }

    private se a(se se2) {
        if (se2 == null) {
            return null;
        }
        return new se(se2.cVb == null ? null : se2.cVb.clone(), se2.cVc, se2.cVd, se2.cVe, se2.cVf);
    }

    public Location r(Player player, int n2) {
        if (player == null) {
            return null;
        }
        World world = player.getWorld();
        if (world == null) {
            return null;
        }
        Location location = player.getLocation().clone();
        Vector vector = player.getVelocity().clone();
        boolean bl2 = player.isOnGround();
        for (int i2 = 0; i2 < n2; ++i2) {
            location.add(vector);
            if (!bl2) {
                vector.setY(vector.getY() - 0.08);
                vector.setY(vector.getY() * 0.98);
            }
            vector.setX(vector.getX() * 0.91);
            vector.setZ(vector.getZ() * 0.91);
            Block block = this.cXt.c(world, location.getBlockX(), (int)Math.floor(location.getY() - 0.1), location.getBlockZ());
            if (block.getType().isSolid() && vector.getY() < 0.0) {
                bl2 = true;
                vector.setY(0);
                location.setY((double)block.getY() + 1.0);
            } else if (!block.getType().isSolid()) {
                bl2 = false;
            }
            Block block2 = this.cXt.c(world, location.getBlockX(), (int)Math.floor(location.getY() + 1.8), location.getBlockZ());
            if (block2.getType().isSolid() && vector.getY() > 0.0) {
                vector.setY(0);
            }
            if (!(location.getY() < (double)world.getMinHeight()) && !(location.getY() > (double)world.getMaxHeight())) continue;
            return null;
        }
        return location.add(0.0, 1.0, 0.0);
    }

    public Vector b(Location location, Location location2, int n2) {
        Vector vector;
        double d2;
        double d3;
        if (location == null || location2 == null || n2 <= 0) {
            return null;
        }
        double d4 = location2.getX() - location.getX();
        double d5 = location2.getY() - location.getY();
        double d6 = location2.getZ() - location.getZ();
        double d7 = Math.sqrt(d4 * d4 + d6 * d6);
        if (d7 < 0.1) {
            return null;
        }
        double d8 = Math.pow(0.99, n2);
        double d9 = (1.0 - d8) / 0.010000000000000009;
        if (d9 < 0.1) {
            return null;
        }
        double d10 = d7 / d9;
        double d11 = d10;
        double d12 = this.b(d5, n2);
        double d13 = Math.sqrt(d11 * d11 + d12 * d12);
        if (d13 > 2.25) {
            d3 = 1.7999999999999998 / d13;
            d11 *= d3;
            d12 *= d3;
        }
        if ((d2 = (vector = new Vector(-Math.sin(d3 = Math.atan2(-d4, d6)) * d11, d12, Math.cos(d3) * d11)).length()) > 0.01) {
            vector.normalize().multiply(1.5);
        }
        return vector;
    }

    public double b(double d2, int n2) {
        double d3 = -1.0;
        double d4 = 1.5;
        for (int i2 = 0; i2 < 20; ++i2) {
            double d5 = (d3 + d4) / 2.0;
            double d6 = this.c(d5, n2);
            if (d6 < d2) {
                d3 = d5;
                continue;
            }
            d4 = d5;
        }
        return (d3 + d4) / 2.0;
    }

    public double c(double d2, int n2) {
        double d3 = 0.0;
        double d4 = d2;
        for (int i2 = 0; i2 < n2; ++i2) {
            d3 += d4;
            d4 -= 0.03;
            d4 *= 0.99;
        }
        return d3;
    }

    public sf b(Location location, Vector vector, Player player, int n2) {
        sf sf2 = new sf();
        if (location == null || vector == null) {
            return sf2;
        }
        World world = location.getWorld();
        if (world == null) {
            return sf2;
        }
        Location location2 = location.clone();
        Location location3 = location.clone();
        Vector vector2 = vector.clone();
        Vector vector3 = new Vector();
        sE sE2 = player == null ? null : new sE(this, player);
        double d2 = location2.getX();
        double d3 = location2.getY();
        double d4 = location2.getZ();
        for (int i2 = 0; i2 < n2; ++i2) {
            double d5;
            double d6;
            location3.set(location2.getX(), location2.getY(), location2.getZ());
            double d7 = vector2.getX();
            double d8 = vector2.getY();
            double d9 = vector2.getZ();
            location2.add(vector2);
            vector2.setY(vector2.getY() - 0.03);
            vector2.multiply(0.99);
            double d10 = d7 * d7 + d8 * d8 + d9 * d9;
            if (d10 > 1.0E-4) {
                d6 = Math.sqrt(d10);
                vector3.setX(d7 / d6);
                vector3.setY(d8 / d6);
                vector3.setZ(d9 / d6);
                RayTraceResult rayTraceResult = world.rayTraceBlocks(location3, vector3, d6 + 0.1, FluidCollisionMode.NEVER, true);
                if (rayTraceResult != null && rayTraceResult.getHitBlock() != null) {
                    sf2.cVi = true;
                    sf2.cVm = i2;
                    sf2.cVn = rayTraceResult.getHitPosition().toLocation(world);
                    sf2.cVj = true;
                    if (sf2.cVk == Double.MAX_VALUE) {
                        sf2.cVo = sf2.cVn;
                        break;
                    }
                    sf2.cVo = new Location(world, d2, d3, d4);
                    break;
                }
            }
            if (sE2 != null && sE2.cmR) {
                double d11;
                double d12;
                d6 = sE2.aiK;
                double d13 = sE2.aiL + 1.0;
                d5 = sE2.aiN;
                double d14 = location2.getX() - d6;
                double d15 = d14 * d14 + (d12 = location2.getY() - d13) * d12 + (d11 = location2.getZ() - d5) * d11;
                if (d15 < sf2.cVk * sf2.cVk) {
                    sf2.cVk = Math.sqrt(d15);
                    sf2.cVl = i2;
                }
                if (d14 * d14 + d11 * d11 <= 0.64 && Math.abs(d12) <= 1.2) {
                    sf2.cVh = true;
                    sf2.cVo = location2.clone();
                    break;
                }
                sE2.Lx();
            }
            d6 = location2.getX() - location.getX();
            double d16 = location2.getY() - location.getY();
            d5 = location2.getZ() - location.getZ();
            if (location2.getY() < (double)world.getMinHeight() || d6 * d6 + d16 * d16 + d5 * d5 > 6400.0) {
                sf2.cVo = location2.clone();
                break;
            }
            d2 = location2.getX();
            d3 = location2.getY();
            d4 = location2.getZ();
        }
        if (sf2.cVo == null) {
            sf2.cVo = location2.clone();
        }
        return sf2;
    }

    public se e(Location location, Player player) {
        if (location == null || player == null) {
            return null;
        }
        se se2 = null;
        for (int i2 = 5; i2 <= 30; i2 += 5) {
            Location location2 = this.r(player, i2);
            if (location2 == null) continue;
            for (double d2 = -20.0; d2 <= 60.0; d2 += 2.0) {
                Vector vector = this.c(location, location2, d2);
                if (vector == null || !this.p(vector)) continue;
                sf sf2 = this.b(location, vector, player, 80);
                if (sf2.cVj && sf2.cVm < i2 - 3 || sf2.cVk > 2.0) continue;
                se se3 = new se(vector, sf2.cVk, sf2.cVh, sf2.cVl, sf2.cVm);
                if (se2 == null || se3.cVd && !se2.cVd || !se3.cVd && !se2.cVd && se3.cVc < se2.cVc) {
                    se2 = se3;
                }
                if (se3.cVd) break;
            }
            if (se2 != null && se2.cVd) break;
        }
        return se2;
    }

    public Location a(World world, Location location, double d2) {
        Location location2;
        int n2;
        int n3;
        if (world == null || location == null) {
            return null;
        }
        int n4 = location.getBlockX();
        int n5 = location.getBlockZ();
        for (n3 = n2 = (int)d2; n3 <= n2 + 10 && n3 < world.getMaxHeight() - 2; ++n3) {
            location2 = this.d(world, n4, n3, n5);
            if (location2 == null) continue;
            return location2;
        }
        for (n3 = n2 - 1; n3 >= n2 - 15 && n3 > world.getMinHeight(); --n3) {
            location2 = this.d(world, n4, n3, n5);
            if (location2 == null) continue;
            return location2;
        }
        return null;
    }

    public Location d(World world, int n2, int n3, int n4) {
        Block block = this.cXt.c(world, n2, n3, n4);
        Block block2 = this.cXt.c(world, n2, n3 + 1, n4);
        Block block3 = this.cXt.c(world, n2, n3 + 2, n4);
        if (!block.getType().isSolid()) {
            return null;
        }
        if (this.cXt.Il().ab(block) || this.cXt.Il().ac(block)) {
            return null;
        }
        if (!block2.isPassable() || !block3.isPassable()) {
            return null;
        }
        if (this.cXt.Il().ab(block2) || this.cXt.Il().ab(block3)) {
            return null;
        }
        if (this.cXt.Il().ac(block2) || this.cXt.Il().ac(block3)) {
            return null;
        }
        return new Location(world, (double)n2 + 0.5, (double)(n3 + 1), (double)n4 + 0.5);
    }

    public Vector p(Location location, Location location2) {
        double d2;
        if (location == null || location2 == null || location.getWorld() == null || location2.getWorld() == null || !location.getWorld().equals((Object)location2.getWorld())) {
            return null;
        }
        double d3 = location2.getX() - location.getX();
        double d4 = Math.sqrt(d3 * d3 + (d2 = location2.getZ() - location.getZ()) * d2);
        if (d4 < 1.0) {
            return null;
        }
        sA sA2 = this.Lj();
        sB sB2 = this.s(location, location2);
        Optional<Vector> optional = sA2.cXY.get(sB2);
        if (optional != null) {
            return optional.map(Vector::clone).orElse(null);
        }
        int n2 = Math.min(120, Math.max(40, (int)Math.ceil(d4 / 0.45) + 24));
        ArrayList<sz> arrayList = new ArrayList<sz>(28);
        Vector vector = location.toVector();
        Vector vector2 = location2.toVector();
        for (double d5 = 8.0; d5 <= 62.0; d5 += 2.0) {
            Vector vector3 = this.c(location, location2, d5);
            if (vector3 == null || !this.p(vector3)) continue;
            double d6 = sw.a(vector, vector3, vector2, n2);
            double d7 = Math.max(0.0, d5 - 42.0) * 0.01;
            arrayList.add(new sz(vector3, d6 + d7, d5));
        }
        arrayList.sort(Comparator.comparingDouble(sz::Lt));
        Vector vector4 = null;
        double d8 = Double.MAX_VALUE;
        int n3 = 0;
        for (sz sz2 : arrayList) {
            double d9;
            double d10;
            double d11;
            double d12;
            if (n3++ >= 6) break;
            Vector vector5 = sz2.Ls();
            sf sf2 = this.a(location, vector5, null, n2);
            if (!this.a(sf2, location2, 2.65) || !((d12 = (d11 = sf2.cVn.distance(location2)) + (d10 = (double)Math.max(0, sf2.cVm) * 0.012) + (d9 = Math.max(0.0, sz2.Lu() - 42.0) * 0.01)) < d8)) continue;
            d8 = d12;
            vector4 = vector5.clone();
        }
        if (sA2.cXY.size() < 1024) {
            sA2.cXY.put(sB2, Optional.ofNullable(vector4).map(Vector::clone));
        }
        return vector4 == null ? null : vector4.clone();
    }

    private sB s(Location location, Location location2) {
        return new sB(location.getWorld().getUID(), this.av(location.getX()), this.av(location.getY()), this.av(location.getZ()), this.av(location2.getX()), this.av(location2.getY()), this.av(location2.getZ()));
    }

    static double a(Vector vector, Vector vector2, Vector vector3, int n2) {
        double d2 = vector.getX();
        double d3 = vector.getY();
        double d4 = vector.getZ();
        double d5 = vector2.getX();
        double d6 = vector2.getY();
        double d7 = vector2.getZ();
        double d8 = Double.MAX_VALUE;
        for (int i2 = 0; i2 < n2; ++i2) {
            double d9;
            double d10;
            d2 += d5;
            d3 += d6;
            d4 += d7;
            d6 = (d6 - 0.03) * 0.99;
            d5 *= 0.99;
            d7 *= 0.99;
            double d11 = d2 - vector3.getX();
            double d12 = d11 * d11 + (d10 = d3 - vector3.getY()) * d10 + (d9 = d4 - vector3.getZ()) * d9;
            if (d12 < d8) {
                d8 = d12;
            }
            if (d6 < 0.0 && d3 < vector3.getY() - 3.0) break;
        }
        return Math.sqrt(d8);
    }

    public Vector d(Vector vector, double d2) {
        double d3 = Math.cos(d2);
        double d4 = Math.sin(d2);
        double d5 = vector.getX() * d3 - vector.getZ() * d4;
        double d6 = vector.getX() * d4 + vector.getZ() * d3;
        return new Vector(d5, vector.getY(), d6);
    }

    public Vector q(Location location, Location location2) {
        if (location == null || location2 == null) {
            return null;
        }
        if (location.getWorld() == null || location2.getWorld() == null) {
            return null;
        }
        if (!location.getWorld().equals((Object)location2.getWorld())) {
            return null;
        }
        double d2 = location2.getX() - location.getX();
        double d3 = location2.getY() - location.getY();
        double d4 = location2.getZ() - location.getZ();
        if (!(Double.isFinite(d2) && Double.isFinite(d3) && Double.isFinite(d4))) {
            return null;
        }
        double d5 = Math.sqrt(d2 * d2 + d4 * d4);
        if (d5 < 0.5) {
            return null;
        }
        if (d5 > 100.0) {
            return null;
        }
        double d6 = 1.5;
        double d7 = d5 / d6;
        if (d7 <= 0.0 || !Double.isFinite(d7)) {
            return null;
        }
        double d8 = d3 / d7 + 0.03 * d7 / 2.0;
        d8 = Math.max(-0.3, Math.min(0.8, d8));
        Vector vector = new Vector(d2, 0.0, d4);
        if (vector.lengthSquared() < 0.001) {
            return null;
        }
        vector.normalize();
        vector.multiply(d6 * 0.9);
        vector.setY(d8);
        if (!this.p(vector)) {
            return null;
        }
        sf sf2 = this.a(location.clone(), vector.clone(), null, 120);
        if (!this.a(sf2, location2, 2.65)) {
            return null;
        }
        return vector;
    }

    public boolean b(Location location, Vector vector, Location location2) {
        if (location == null || vector == null || location2 == null || !this.p(vector)) {
            return false;
        }
        if (location.getWorld() == null || location2.getWorld() == null || !location.getWorld().equals((Object)location2.getWorld())) {
            return false;
        }
        sf sf2 = this.a(location.clone(), vector.clone(), null, 120);
        return this.a(sf2, location2, 2.65);
    }

    public boolean a(Location location, Vector vector, Player player) {
        if (location == null || vector == null || player == null || !this.p(vector) || location.getWorld() == null || !location.getWorld().equals((Object)player.getWorld())) {
            return false;
        }
        sf sf2 = this.b(location.clone(), vector.clone(), player, 80);
        return !sf2.cVj && (sf2.cVh || sf2.cVk <= 1.5);
    }

    private boolean a(sf sf2, Location location, double d2) {
        return sf2 != null && sf2.cVi && sf2.cVn != null && sf2.cVn.getWorld() != null && location.getWorld() != null && sf2.cVn.getWorld().equals((Object)location.getWorld()) && sf2.cVn.distanceSquared(location) <= d2 * d2;
    }

    public boolean p(Vector vector) {
        return vector != null && Double.isFinite(vector.getX()) && Double.isFinite(vector.getY()) && Double.isFinite(vector.getZ());
    }
}

