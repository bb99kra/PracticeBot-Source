/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.control.ControllerJump
 *  net.minecraft.world.entity.ai.control.ControllerMove
 *  net.minecraft.world.entity.ai.navigation.NavigationAbstract
 *  net.minecraft.world.level.pathfinder.PathType
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.lQ;
import java.util.Map;
import net.minecraft.world.entity.ai.control.ControllerJump;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

public interface lT
extends lQ {
    public lQ getAI();

    @Override
    default public Entity getBukkitEntity() {
        return this.getAI().getBukkitEntity();
    }

    @Override
    default public ControllerJump getJumpControl() {
        return this.getAI().getJumpControl();
    }

    @Override
    default public Map<PathType, Float> getMalus() {
        return this.getAI().getMalus();
    }

    @Override
    default public ControllerMove getMoveControl() {
        return this.getAI().getMoveControl();
    }

    @Override
    default public NavigationAbstract getNavigation() {
        return this.getAI().getNavigation();
    }
}

