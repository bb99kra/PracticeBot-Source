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
import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.ni;
import com.sheldera.practicebot.x.nj;
import com.sheldera.practicebot.x.nk;
import com.sheldera.practicebot.x.nr;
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

public class nt
implements nr {
    private final ni bXc;
    private final nj bXd;
    private final LivingEntity bXe;
    private final Map<PathType, Float> bXf;
    private final nk bXg;

    public nt(LivingEntity livingEntity) {
        this.bXe = livingEntity;
        NMSImpl.setAttribute(livingEntity, (Holder<Attribute>)Attributes.FOLLOW_RANGE, gw.DEFAULT_PATHFINDING_RANGE.asDouble());
        livingEntity.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.3);
        this.bXc = new ni(livingEntity);
        this.bXd = new nj(livingEntity);
        this.bXg = new nk(livingEntity, livingEntity.level());
        this.bXf = Maps.newEnumMap(PathType.class);
    }

    @Override
    public Entity getBukkitEntity() {
        return this.bXe.getBukkitEntity();
    }

    @Override
    public JumpControl getJumpControl() {
        return this.bXc;
    }

    @Override
    public Map<PathType, Float> getMalus() {
        return this.bXf;
    }

    @Override
    public MoveControl getMoveControl() {
        return this.bXd;
    }

    @Override
    public PathNavigation getNavigation() {
        return this.bXg;
    }
}

