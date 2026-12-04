/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPosition
 *  net.minecraft.server.level.WorldServer
 *  net.minecraft.tags.TagsFluid
 *  net.minecraft.world.effect.MobEffectUtil
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityLiving
 *  net.minecraft.world.entity.ai.attributes.GenericAttributes
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.state.IBlockData
 *  org.bukkit.block.Block
 *  org.bukkit.craftbukkit.v1_21_R7.inventory.CraftItemStack
 *  org.bukkit.entity.Entity
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.BlockBreaker$BlockBreakerConfiguration;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import com.sheldera.practicebot.x.kQ;
import net.minecraft.core.BlockPosition;
import net.minecraft.server.level.WorldServer;
import net.minecraft.tags.TagsFluid;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.level.block.state.IBlockData;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_21_R7.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;

public class mf
extends kQ {
    public mf(Entity entity, Block block, BlockBreaker$BlockBreakerConfiguration blockBreaker$BlockBreakerConfiguration) {
        super(entity, block, blockBreaker$BlockBreakerConfiguration);
    }

    private net.minecraft.world.item.ItemStack tk() {
        return this.configuration.nj() != null ? CraftItemStack.asNMSCopy((ItemStack)this.configuration.nj()) : (this.getHandle() instanceof EntityLiving ? ((EntityLiving)this.getHandle()).fx() : null);
    }

    @Override
    protected float getDamage(int n2) {
        return this.getStrength(this.getHandle().ao().a_(new BlockPosition(this.x, this.y, this.z))) * (float)(n2 + 1) * this.configuration.nh();
    }

    private net.minecraft.world.entity.Entity getHandle() {
        return NMSImpl.getHandle(this.entity);
    }

    protected float getStrength(IBlockData iBlockData) {
        float f2 = iBlockData.e(null, BlockPosition.c);
        return f2 < 0.0f ? 0.0f : (!this.b(iBlockData) ? 1.0f / f2 / 100.0f : this.c(iBlockData) / f2 / 30.0f);
    }

    private boolean b(IBlockData iBlockData) {
        if (iBlockData.C()) {
            return true;
        }
        net.minecraft.world.item.ItemStack itemStack = this.tk();
        return itemStack != null ? itemStack.b(iBlockData) : false;
    }

    @Override
    protected void setBlockDamage(int n2) {
        ((WorldServer)this.getHandle().ao()).a(this.getHandle().aA(), new BlockPosition(this.x, this.y, this.z), n2);
    }

    private float c(IBlockData iBlockData) {
        net.minecraft.world.item.ItemStack itemStack = this.tk();
        float f2 = itemStack.a(iBlockData);
        if (this.getHandle() instanceof EntityLiving) {
            EntityLiving entityLiving = (EntityLiving)this.getHandle();
            if (f2 > 1.0f) {
                f2 += (float)entityLiving.i(GenericAttributes.v);
            }
            if (MobEffectUtil.a((EntityLiving)entityLiving)) {
                f2 *= 1.0f + (float)(MobEffectUtil.b((EntityLiving)entityLiving) + 1) * 0.2f;
            }
            if (entityLiving.d(MobEffects.d)) {
                f2 *= (switch (entityLiving.e(MobEffects.d).e()) {
                    case 0 -> 0.3f;
                    case 1 -> 0.09f;
                    case 2 -> 0.0027f;
                    default -> 8.1E-4f;
                });
            }
            f2 *= (float)entityLiving.i(GenericAttributes.g);
            if (entityLiving.a(TagsFluid.a)) {
                f2 *= (float)entityLiving.h(GenericAttributes.E).g();
            }
        }
        if (!this.entity.isOnGround()) {
            f2 /= 5.0f;
        }
        return f2;
    }
}

