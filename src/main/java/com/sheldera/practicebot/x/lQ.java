/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityInsentient
 *  net.minecraft.world.entity.EntityLiving
 *  net.minecraft.world.entity.ai.attributes.GenericAttributes
 *  net.minecraft.world.entity.ai.control.ControllerJump
 *  net.minecraft.world.entity.ai.control.ControllerMove
 *  net.minecraft.world.entity.ai.navigation.NavigationAbstract
 *  net.minecraft.world.level.pathfinder.PathType
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.practicebot.x.lR;
import java.util.Map;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.ai.control.ControllerJump;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

public interface lQ {
    public Entity getBukkitEntity();

    public ControllerJump getJumpControl();

    public Map<PathType, Float> getMalus();

    public ControllerMove getMoveControl();

    public NavigationAbstract getNavigation();

    default public float getPathfindingMalus(PathType pathType) {
        Map<PathType, Float> map = this.getMalus();
        return map.containsKey(pathType) ? map.get(pathType).floatValue() : pathType.a();
    }

    default public void setPathfindingMalus(PathType pathType, float f2) {
        this.getMalus().put(pathType, Float.valueOf(f2));
    }

    default public void tickAI() {
        this.getJumpControl().b();
        this.getMoveControl().a();
        NavigationAbstract navigationAbstract = this.getNavigation();
        if (!navigationAbstract.l()) {
            navigationAbstract.d();
        }
    }

    default public void updatePathfindingRange(float f2) {
        ((EntityLiving)NMSImpl.getHandle(this.getBukkitEntity())).h(GenericAttributes.o).a((double)f2);
    }

    public static lQ from(net.minecraft.world.entity.Entity entity) {
        if (entity instanceof EntityInsentient) {
            EntityInsentient entityInsentient = (EntityInsentient)entity;
            return new lR(entityInsentient);
        }
        if (entity instanceof lQ) {
            return (lQ)entity;
        }
        return null;
    }
}

