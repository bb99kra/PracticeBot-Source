/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EntityInsentient
 *  net.minecraft.world.entity.ai.control.ControllerJump
 *  net.minecraft.world.entity.ai.control.ControllerMove
 *  net.minecraft.world.entity.ai.navigation.NavigationAbstract
 *  net.minecraft.world.level.pathfinder.PathType
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.lQ;
import java.util.Map;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.ai.control.ControllerJump;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

class lR
implements lQ {
    final /* synthetic */ EntityInsentient bPd;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    lR(EntityInsentient entityInsentient) {
        this.bPd = entityInsentient;
    }

    @Override
    public Entity getBukkitEntity() {
        return this.bPd.getBukkitEntity();
    }

    @Override
    public ControllerJump getJumpControl() {
        return this.bPd.L();
    }

    @Override
    public Map<PathType, Float> getMalus() {
        return null;
    }

    @Override
    public ControllerMove getMoveControl() {
        return this.bPd.K();
    }

    @Override
    public NavigationAbstract getNavigation() {
        return this.bPd.N();
    }

    @Override
    public float getPathfindingMalus(PathType pathType) {
        return this.bPd.a(pathType);
    }

    @Override
    public void setPathfindingMalus(PathType pathType, float f2) {
        this.bPd.a(pathType, f2);
    }

    @Override
    public void tickAI() {
        this.bPd.P().a();
        this.bPd.N().d();
        this.bPd.K().a();
        this.bPd.J().a();
        this.bPd.L().b();
    }
}

