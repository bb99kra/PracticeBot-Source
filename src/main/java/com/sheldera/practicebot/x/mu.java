/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.control.JumpControl
 *  net.minecraft.world.entity.monster.Slime
 */
package com.sheldera.practicebot.x;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.control.JumpControl;
import net.minecraft.world.entity.monster.Slime;

public class mu
extends JumpControl {
    private boolean bOH;
    private final LivingEntity bSB;

    public mu(LivingEntity livingEntity) {
        super((Mob)new Slime(EntityType.SLIME, livingEntity.level()));
        this.bSB = livingEntity;
    }

    public void jump() {
        this.bOH = true;
    }

    public void tick() {
        this.bSB.setJumping(this.bOH);
        this.bOH = false;
    }
}

