/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPosition
 *  net.minecraft.core.EnumDirection$EnumAxis
 *  net.minecraft.tags.TagsBlock
 *  net.minecraft.util.MathHelper
 *  net.minecraft.world.entity.EntityInsentient
 *  net.minecraft.world.entity.EntityLiving
 *  net.minecraft.world.entity.EntityTypes
 *  net.minecraft.world.entity.ai.attributes.GenericAttributes
 *  net.minecraft.world.entity.ai.control.ControllerMove
 *  net.minecraft.world.entity.monster.EntitySlime
 *  net.minecraft.world.level.IBlockAccess
 *  net.minecraft.world.level.block.state.IBlockData
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.bukkit.entity.Entity
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.lc;
import java.util.Random;
import net.minecraft.core.BlockPosition;
import net.minecraft.core.EnumDirection;
import net.minecraft.tags.TagsBlock;
import net.minecraft.util.MathHelper;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.entity.ai.control.ControllerMove;
import net.minecraft.world.entity.monster.EntitySlime;
import net.minecraft.world.level.IBlockAccess;
import net.minecraft.world.level.block.state.IBlockData;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.bukkit.entity.Entity;

public class lI
extends ControllerMove {
    protected EntityLiving entity;
    private int boj;
    public boolean moving;
    protected double speedMod;
    protected double tx;
    protected double ty;
    protected double tz;

    public lI(EntityLiving entityLiving) {
        super(lI.a(entityLiving));
        this.entity = entityLiving;
        this.tx = entityLiving.dP();
        this.ty = entityLiving.dR();
        this.tz = entityLiving.dV();
    }

    private static EntityInsentient a(EntityLiving entityLiving) {
        if (entityLiving instanceof EntityInsentient) {
            return (EntityInsentient)entityLiving;
        }
        return new EntitySlime(EntityTypes.bp, entityLiving.ao());
    }

    public double c() {
        return this.speedMod;
    }

    public double d() {
        return this.tx;
    }

    public double e() {
        return this.ty;
    }

    public double f() {
        return this.tz;
    }

    public boolean b() {
        return this.moving;
    }

    protected float b(float f2, float f3, float f4) {
        float f5;
        float f6 = MathHelper.f((float)(f3 - f2));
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

    public void a(double d2, double d3, double d4, double d5) {
        this.tx = d2;
        this.ty = d3;
        this.tz = d4;
        this.speedMod = d5;
        this.moving = true;
    }

    public void a() {
        this.entity.bP = 0.0f;
        if (!this.moving) {
            return;
        }
        this.moving = false;
        double d2 = this.tx - this.entity.dP();
        double d3 = this.tz - this.entity.dV();
        double d4 = this.ty - this.entity.dR();
        double d5 = Math.sqrt(d2 * d2 + d4 * d4 + d3 * d3);
        if (d5 < 2.5E-7) {
            return;
        }
        double d6 = Math.sqrt(d2 * d2 + d3 * d3);
        if (d6 > 0.4) {
            float f2 = (float)Math.toDegrees(MathHelper.d((double)d3, (double)d2)) - 90.0f;
            this.entity.v(this.b(this.entity.ec(), f2, 90.0f));
            lc.setHeadYaw((Entity)this.entity.getBukkitEntity(), this.entity.ec());
        }
        this.entity.bP = (float)(this.speedMod * this.entity.h(GenericAttributes.x).b());
        this.entity.C(this.entity.bP);
        if (this.entity instanceof EntitySlime && this.boj-- <= 0) {
            this.boj = new Random().nextInt(20) + 10;
            if (((EntitySlime)this.entity).gI()) {
                this.boj /= 3;
            }
            ((EntitySlime)this.entity).L().a();
            return;
        }
        BlockPosition blockPosition = this.entity.dK();
        IBlockData iBlockData = this.entity.ao().a_(blockPosition);
        VoxelShape voxelShape = iBlockData.g((IBlockAccess)this.entity.ao(), blockPosition);
        if (d4 >= (double)this.entity.eg() && d6 < (double)Math.max(1.0f, this.entity.dF()) || !voxelShape.c() && this.entity.dR() < voxelShape.c(EnumDirection.EnumAxis.b) + (double)blockPosition.v() && !iBlockData.a(TagsBlock.o) && !iBlockData.a(TagsBlock.S)) {
            lc.setShouldJump((Entity)this.entity.getBukkitEntity());
        }
    }
}

