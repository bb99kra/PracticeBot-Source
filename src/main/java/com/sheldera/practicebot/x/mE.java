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

import com.sheldera.practicebot.x.mD;
import java.util.Map;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

class mE
implements mD {
    final /* synthetic */ Mob bSU;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    mE(Mob mob) {
        this.bSU = mob;
    }

    @Override
    public Entity getBukkitEntity() {
        return this.bSU.getBukkitEntity();
    }

    @Override
    public JumpControl getJumpControl() {
        return this.bSU.getJumpControl();
    }

    @Override
    public Map<PathType, Float> getMalus() {
        return null;
    }

    @Override
    public MoveControl getMoveControl() {
        return this.bSU.getMoveControl();
    }

    @Override
    public PathNavigation getNavigation() {
        return this.bSU.getNavigation();
    }

    @Override
    public float getPathfindingMalus(PathType pathType) {
        return this.bSU.getPathfindingMalus(pathType);
    }

    @Override
    public void setPathfindingMalus(PathType pathType, float f2) {
        this.bSU.setPathfindingMalus(pathType, f2);
    }

    @Override
    public void tickAI() {
        this.bSU.getSensing().tick();
        this.bSU.getNavigation().tick();
        this.bSU.getMoveControl().tick();
        this.bSU.getLookControl().tick();
        this.bSU.getJumpControl().tick();
    }
}

