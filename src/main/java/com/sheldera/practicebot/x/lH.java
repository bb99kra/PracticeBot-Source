/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EntityInsentient
 *  net.minecraft.world.entity.EntityLiving
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.ai.control.ControllerJump
 *  net.minecraft.world.entity.monster.EntitySlime
 */
package com.sheldera.practicebot.x;

import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.control.ControllerJump;
import net.minecraft.world.entity.monster.EntitySlime;

public class lH
extends ControllerJump {
    private boolean bOH;
    private final EntityLiving bOI;

    public lH(EntityLiving entityLiving) {
        super((EntityInsentient)new EntitySlime(EntityTypes.bp, entityLiving.ao()));
        this.bOI = entityLiving;
    }

    public void a() {
        this.bOH = true;
    }

    public void b() {
        this.bOI.t(this.bOH);
        this.bOH = false;
    }
}

