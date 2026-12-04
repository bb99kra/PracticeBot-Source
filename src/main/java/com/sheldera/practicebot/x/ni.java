/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.control.JumpControl
 *  net.minecraft.world.entity.monster.cubemob.Slime
 */
package com.sheldera.practicebot.x;

import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.monster.cubemob.Slime;

public class ni
extends JumpControl {
    private boolean bOH;
    private final LivingEntity bWK;

    public ni(LivingEntity livingEntity) {
        super((Mob)new Slime(EntityTypes.SLIME, livingEntity.level()));
        this.bWK = livingEntity;
    }

    public void jump() {
        this.bOH = true;
    }

    public void tick() {
        this.bWK.setJumping(this.bOH);
        this.bOH = false;
    }
}

