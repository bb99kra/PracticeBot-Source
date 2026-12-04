/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.ai.control.JumpControl
 *  net.minecraft.world.entity.ai.control.MoveControl
 *  net.minecraft.world.entity.ai.navigation.PathNavigation
 *  net.minecraft.world.level.pathfinder.PathType
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import com.sheldera.practicebot.x.mE;
import java.util.Map;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

public interface mD {
    public Entity getBukkitEntity();

    public JumpControl getJumpControl();

    public Map<PathType, Float> getMalus();

    public MoveControl getMoveControl();

    public PathNavigation getNavigation();

    default public float getPathfindingMalus(PathType pathType) {
        Map<PathType, Float> map = this.getMalus();
        return map.containsKey(pathType) ? map.get(pathType).floatValue() : pathType.getMalus();
    }

    default public void setPathfindingMalus(PathType pathType, float f2) {
        this.getMalus().put(pathType, Float.valueOf(f2));
    }

    default public void tickAI() {
        this.getJumpControl().tick();
        this.getMoveControl().tick();
        PathNavigation pathNavigation = this.getNavigation();
        if (!pathNavigation.isDone()) {
            pathNavigation.tick();
        }
    }

    default public void updatePathfindingRange(float f2) {
        ((LivingEntity)NMSImpl.getHandle(this.getBukkitEntity())).getAttribute(Attributes.FOLLOW_RANGE).setBaseValue((double)f2);
    }

    public static mD from(net.minecraft.world.entity.Entity entity) {
        if (entity instanceof Mob) {
            Mob mob = (Mob)entity;
            return new mE(mob);
        }
        if (entity instanceof mD) {
            return (mD)entity;
        }
        return null;
    }
}

