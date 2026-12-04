/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.tags.BlockTags
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.ai.control.MoveControl
 *  net.minecraft.world.entity.monster.cubemob.Slime
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.lc;
import java.util.Random;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.monster.cubemob.Slime;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.bukkit.entity.Entity;

public class nj
extends MoveControl {
    protected LivingEntity entity;
    private int boj;
    public boolean moving;
    protected double speedMod;
    protected double tx;
    protected double ty;
    protected double tz;

    public nj(LivingEntity livingEntity) {
        super(nj.a(livingEntity));
        this.entity = livingEntity;
        this.tx = livingEntity.getX();
        this.ty = livingEntity.getY();
        this.tz = livingEntity.getZ();
    }

    private static Mob a(LivingEntity livingEntity) {
        if (livingEntity instanceof Mob) {
            return (Mob)livingEntity;
        }
        return new Slime(EntityTypes.SLIME, livingEntity.level());
    }

    public double getSpeedModifier() {
        return this.speedMod;
    }

    public double getWantedX() {
        return this.tx;
    }

    public double getWantedY() {
        return this.ty;
    }

    public double getWantedZ() {
        return this.tz;
    }

    public boolean hasWanted() {
        return this.moving;
    }

    protected float rotlerp(float f2, float f3, float f4) {
        float f5;
        float f6 = Mth.wrapDegrees((float)(f3 - f2));
        if (f6 > f4) {
            f6 = f4;
        }
        if (f6 < -f4) {
            f6 = -f4;
        }
        if ((f5 = f2 + f6) < 0.0f) {
            f5 += 360.0f;
        } else if (f5 > 360.0f) {
            f5 -= 360.0f;
        }
        return f5;
    }

    public void setWantedPosition(double d2, double d3, double d4, double d5) {
        this.tx = d2;
        this.ty = d3;
        this.tz = d4;
        this.speedMod = d5;
        this.moving = true;
    }

    public void tick() {
        this.entity.zza = 0.0f;
        if (!this.moving) {
            return;
        }
        this.moving = false;
        double d2 = this.tx - this.entity.getX();
        double d3 = this.tz - this.entity.getZ();
        double d4 = this.ty - this.entity.getY();
        double d5 = Math.sqrt(d2 * d2 + d4 * d4 + d3 * d3);
        if (d5 < 2.5E-7) {
            return;
        }
        double d6 = Math.sqrt(d2 * d2 + d3 * d3);
        if (d6 > 0.4) {
            float f2 = (float)Math.toDegrees(Mth.atan2((double)d3, (double)d2)) - 90.0f;
            this.entity.setYRot(this.rotlerp(this.entity.getYRot(), f2, 90.0f));
            lc.setHeadYaw((Entity)this.entity.getBukkitEntity(), this.entity.getYRot());
        }
        this.entity.zza = (float)(this.speedMod * this.entity.getAttribute(Attributes.MOVEMENT_SPEED).getBaseValue());
        this.entity.setSpeed(this.entity.zza);
        if (this.entity instanceof Slime && this.boj-- <= 0) {
            this.boj = new Random().nextInt(20) + 10;
            if (((Slime)this.entity).isAggressive()) {
                this.boj /= 3;
            }
            ((Slime)this.entity).getJumpControl().jump();
            return;
        }
        BlockPos blockPos = this.entity.blockPosition();
        BlockState blockState = this.entity.level().getBlockState(blockPos);
        VoxelShape voxelShape = blockState.getCollisionShape((BlockGetter)this.entity.level(), blockPos);
        if (d4 >= (double)this.entity.maxUpStep() && d6 < (double)Math.max(1.0f, this.entity.getBbWidth()) || !voxelShape.isEmpty() && this.entity.getY() < voxelShape.max(Direction.Axis.Y) + (double)blockPos.getY() && !blockState.is(BlockTags.DOORS) && !blockState.is(BlockTags.FENCES)) {
            lc.setShouldJump((Entity)this.entity.getBukkitEntity());
        }
    }
}

