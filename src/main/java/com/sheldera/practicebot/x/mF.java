/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  net.minecraft.core.Holder
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.attributes.Attribute
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.ai.control.JumpControl
 *  net.minecraft.world.entity.ai.control.MoveControl
 *  net.minecraft.world.entity.ai.navigation.PathNavigation
 *  net.minecraft.world.level.pathfinder.PathType
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.mD;
import com.sheldera.practicebot.x.mu;
import com.sheldera.practicebot.x.mv;
import com.sheldera.practicebot.x.mw;
import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

public class mF
implements mD {
    private final mu bSV;
    private final mv bSW;
    private final LivingEntity bSX;
    private final Map<PathType, Float> bSY;
    private final mw bSZ;

    public mF(LivingEntity livingEntity) {
        this.bSX = livingEntity;
        NMSImpl.setAttribute(livingEntity, (Holder<Attribute>)Attributes.FOLLOW_RANGE, gw.DEFAULT_PATHFINDING_RANGE.asDouble());
        livingEntity.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.3);
        this.bSV = new mu(livingEntity);
        this.bSW = new mv(livingEntity);
        this.bSZ = new mw(livingEntity, livingEntity.level());
        this.bSY = Maps.newEnumMap(PathType.class);
    }

    @Override
    public Entity getBukkitEntity() {
        return this.bSX.getBukkitEntity();
    }

    @Override
    public JumpControl getJumpControl() {
        return this.bSV;
    }

    @Override
    public Map<PathType, Float> getMalus() {
        return this.bSY;
    }

    @Override
    public MoveControl getMoveControl() {
        return this.bSW;
    }

    @Override
    public PathNavigation getNavigation() {
        return this.bSZ;
    }
}

