/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  net.minecraft.core.Holder
 *  net.minecraft.world.entity.EntityLiving
 *  net.minecraft.world.entity.ai.attributes.AttributeBase
 *  net.minecraft.world.entity.ai.attributes.GenericAttributes
 *  net.minecraft.world.entity.ai.control.ControllerJump
 *  net.minecraft.world.entity.ai.control.ControllerMove
 *  net.minecraft.world.entity.ai.navigation.NavigationAbstract
 *  net.minecraft.world.level.pathfinder.PathType
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.lH;
import com.sheldera.practicebot.x.lI;
import com.sheldera.practicebot.x.lJ;
import com.sheldera.practicebot.x.lQ;
import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.attributes.AttributeBase;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.ai.control.ControllerJump;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.entity.Entity;

public class lS
implements lQ {
    private final lH bPe;
    private final lI bPf;
    private final EntityLiving bPg;
    private final Map<PathType, Float> bPh;
    private final lJ bPi;

    public lS(EntityLiving entityLiving) {
        this.bPg = entityLiving;
        NMSImpl.setAttribute(entityLiving, (Holder<AttributeBase>)GenericAttributes.o, gw.DEFAULT_PATHFINDING_RANGE.asDouble());
        entityLiving.h(GenericAttributes.x).a(0.3);
        this.bPe = new lH(entityLiving);
        this.bPf = new lI(entityLiving);
        this.bPi = new lJ(entityLiving, entityLiving.ao());
        this.bPh = Maps.newEnumMap(PathType.class);
    }

    @Override
    public Entity getBukkitEntity() {
        return this.bPg.getBukkitEntity();
    }

    @Override
    public ControllerJump getJumpControl() {
        return this.bPe;
    }

    @Override
    public Map<PathType, Float> getMalus() {
        return this.bPh;
    }

    @Override
    public ControllerMove getMoveControl() {
        return this.bPf;
    }

    @Override
    public NavigationAbstract getNavigation() {
        return this.bPi;
    }
}

