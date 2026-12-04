/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.control.JumpControl
 *  net.minecraft.world.entity.ai.control.MoveControl
 *  net.minecraft.world.entity.ai.navigation.PathNavigation
 *  net.minecraft.world.level.pathfinder.PathType
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nr;
import java.util.Map;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

public interface nu
extends nr {
    public nr getAI();

    @Override
    default public Entity getBukkitEntity() {
        return this.getAI().getBukkitEntity();
    }

    @Override
    default public JumpControl getJumpControl() {
        return this.getAI().getJumpControl();
    }

    @Override
    default public Map<PathType, Float> getMalus() {
        return this.getAI().getMalus();
    }

    @Override
    default public MoveControl getMoveControl() {
        return this.getAI().getMoveControl();
    }

    @Override
    default public PathNavigation getNavigation() {
        return this.getAI().getNavigation();
    }
}

