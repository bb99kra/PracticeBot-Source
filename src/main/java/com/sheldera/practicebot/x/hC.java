/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.EntityType
 *  org.bukkit.entity.LivingEntity
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.AbstractPathStrategy;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.astar.pathfinder.MinecraftBlockExaminer;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.lp;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.Vector;

public class hC
extends AbstractPathStrategy {
    private Location bhR;
    private final NPC bjm;
    private final NavigatorParameters bjn;
    private Entity apX;

    public hC(NPC nPC, Entity entity, NavigatorParameters navigatorParameters) {
        super(TargetType.LOCATION);
        this.bjn = navigatorParameters;
        this.apX = entity;
        this.bjm = nPC;
        this.bhR = navigatorParameters.iY().apply(entity);
    }

    public hC(NPC nPC, Location location, NavigatorParameters navigatorParameters) {
        super(TargetType.LOCATION);
        this.bjn = navigatorParameters;
        this.bhR = location;
        this.bjm = nPC;
    }

    @Override
    public Location getCurrentDestination() {
        return this.bhR;
    }

    @Override
    public Iterable<Vector> getPath() {
        return null;
    }

    @Override
    public Location getTargetAsLocation() {
        return this.bhR;
    }

    @Override
    public void stop() {
    }

    @Override
    public boolean update() {
        if (this.getCancelReason() != null || this.bjm.nr().getWorld() != this.bhR.getWorld()) {
            return true;
        }
        Location location = this.bjm.jw().getLocation();
        if (this.bjn.a(location, this.bhR)) {
            if (this.bjm.ns()) {
                this.bjm.jw().setVelocity(new Vector(0, 0, 0));
            }
            return true;
        }
        if (this.apX != null) {
            this.bhR = this.bjn.iY().apply(this.apX);
        }
        Vector vector = location.toVector().add(this.bhR.toVector().subtract(location.toVector()).normalize());
        Location location2 = vector.toLocation(this.bhR.getWorld());
        if (!this.bjm.ns() && vector.getBlockY() > location.getBlockY()) {
            Block block = location2.getBlock();
            while (block.getY() > location.getBlockY() && !MinecraftBlockExaminer.b(block.getRelative(BlockFace.DOWN))) {
                if ((block = block.getRelative(BlockFace.DOWN)).getY() > 0) continue;
                block = location2.getBlock();
                break;
            }
            location2 = block.getLocation();
            vector = location2.toVector();
        }
        double d2 = vector.getX() - location.getX();
        double d3 = vector.getY() - location.getY();
        double d4 = vector.getZ() - location.getZ();
        double d5 = d2 * d2 + d4 * d4;
        double d6 = d5 + d3 * d3;
        if (this.bjm.ns()) {
            float f2;
            Vector vector2 = this.bjm.jw().getVelocity();
            double d7 = vector2.getX();
            double d8 = vector2.getY();
            double d9 = vector2.getZ();
            d7 += (Math.signum(d2) * 0.5 - d7) * 0.1;
            d8 += (Math.signum(d3) - d8) * 0.1;
            d9 += (Math.signum(d4) * 0.5 - d9) * 0.1;
            vector2.setX(d7).setY(d8).setZ(d9).multiply(this.bjn.jg());
            this.bjm.jw().setVelocity(vector2);
            float f3 = (float)(Math.atan2(d9, d7) * 180.0 / Math.PI) - 90.0f;
            for (f2 = f3 - location.getYaw(); f2 >= 180.0f; f2 -= 360.0f) {
            }
            while (f2 < -180.0f) {
                f2 += 360.0f;
            }
            if (this.bjm.jw().getType() != EntityType.ENDER_DRAGON) {
                lc.setVerticalMovement(this.bjm.jw(), 0.5);
                lc.setHeadAndBodyYaw(this.bjm.jw(), location.getYaw() + f2);
            }
        } else if (this.bjm.jw() instanceof LivingEntity) {
            lc.setDestination(this.bjm.jw(), vector.getX(), vector.getY(), vector.getZ(), this.bjn.jh());
        } else {
            Vector vector3 = vector.subtract(location.toVector()).normalize().multiply(0.2);
            Block block = location.getBlock();
            if (d6 > 0.0 && d3 >= 1.0 && d5 <= 2.75 || d3 >= 0.2 && MinecraftBlockExaminer.c(block)) {
                vector3.add(new Vector(0.0, 0.75, 0.0));
            }
            lp.d(this.bjm.jw(), location2);
            this.bjm.jw().setVelocity(vector3);
        }
        return false;
    }
}

