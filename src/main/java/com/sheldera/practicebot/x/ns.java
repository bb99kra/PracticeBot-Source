/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.control.JumpControl
 *  net.minecraft.world.entity.ai.control.MoveControl
 *  net.minecraft.world.entity.ai.navigation.PathNavigation
 *  net.minecraft.world.level.pathfinder.PathType
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nr;
import java.util.Map;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

class ns
implements nr {
    final /* synthetic */ Mob bXb;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    ns(Mob mob) {
        this.bXb = mob;
    }

    @Override
    public Entity getBukkitEntity() {
        return this.bXb.getBukkitEntity();
    }

    @Override
    public JumpControl getJumpControl() {
        return this.bXb.getJumpControl();
    }

    @Override
    public Map<PathType, Float> getMalus() {
        return null;
    }

    @Override
    public MoveControl getMoveControl() {
        return this.bXb.getMoveControl();
    }

    @Override
    public PathNavigation getNavigation() {
        return this.bXb.getNavigation();
    }

    @Override
    public float getPathfindingMalus(PathType pathType) {
        return this.bXb.getPathfindingMalus(pathType);
    }

    @Override
    public void setPathfindingMalus(PathType pathType, float f2) {
        this.bXb.setPathfindingMalus(pathType, f2);
    }

    @Override
    public void tickAI() {
        this.bXb.getSensing().tick();
        this.bXb.getNavigation().tick();
        this.bXb.getMoveControl().tick();
        this.bXb.getLookControl().tick();
        this.bXb.getJumpControl().tick();
    }
}

