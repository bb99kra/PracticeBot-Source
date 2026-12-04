/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.tags.FluidTags
 *  net.minecraft.world.effect.MobEffectUtil
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.state.BlockState
 *  org.bukkit.block.Block
 *  org.bukkit.craftbukkit.inventory.CraftItemStack
 *  org.bukkit.entity.Entity
 *  org.bukkit.inventory.ItemStack
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.BlockBreaker$BlockBreakerConfiguration;
import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import com.sheldera.practicebot.x.kQ;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.block.state.BlockState;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.inventory.CraftItemStack;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;

public class nH
extends kQ {
    public nH(Entity entity, Block block, BlockBreaker$BlockBreakerConfiguration blockBreaker$BlockBreakerConfiguration) {
        super(entity, block, blockBreaker$BlockBreakerConfiguration);
    }

    private net.minecraft.world.item.ItemStack tk() {
        return this.configuration.nj() != null ? CraftItemStack.asNMSCopy((ItemStack)this.configuration.nj()) : (this.getHandle() instanceof LivingEntity ? ((LivingEntity)this.getHandle()).getMainHandItem() : null);
    }

    @Override
    protected float getDamage(int n2) {
        return this.getStrength(this.getHandle().level().getBlockState(new BlockPos(this.x, this.y, this.z))) * (float)(n2 + 1) * this.configuration.nh();
    }

    private net.minecraft.world.entity.Entity getHandle() {
        return NMSImpl.getHandle(this.entity);
    }

    protected float getStrength(BlockState blockState) {
        float f2 = blockState.getDestroySpeed(null, BlockPos.ZERO);
        return f2 < 0.0f ? 0.0f : (!this.b(blockState) ? 1.0f / f2 / 100.0f : this.c(blockState) / f2 / 30.0f);
    }

    private boolean b(BlockState blockState) {
        if (blockState.requiresCorrectToolForDrops()) {
            return true;
        }
        net.minecraft.world.item.ItemStack itemStack = this.tk();
        return itemStack != null ? itemStack.isCorrectToolForDrops(blockState) : false;
    }

    @Override
    protected void setBlockDamage(int n2) {
        ((ServerLevel)this.getHandle().level()).destroyBlockProgress(this.getHandle().getId(), new BlockPos(this.x, this.y, this.z), n2);
    }

    private float c(BlockState blockState) {
        net.minecraft.world.item.ItemStack itemStack = this.tk();
        float f2 = itemStack.getDestroySpeed(blockState);
        if (this.getHandle() instanceof LivingEntity) {
            LivingEntity livingEntity = (LivingEntity)this.getHandle();
            if (f2 > 1.0f) {
                f2 += (float)livingEntity.getAttributeValue(Attributes.MINING_EFFICIENCY);
            }
            if (MobEffectUtil.hasDigSpeed((LivingEntity)livingEntity)) {
                f2 *= 1.0f + (float)(MobEffectUtil.getDigSpeedAmplification((LivingEntity)livingEntity) + 1) * 0.2f;
            }
            if (livingEntity.hasEffect(MobEffects.MINING_FATIGUE)) {
                f2 *= (switch (livingEntity.getEffect(MobEffects.MINING_FATIGUE).getAmplifier()) {
                    case 0 -> 0.3f;
                    case 1 -> 0.09f;
                    case 2 -> 0.0027f;
                    default -> 8.1E-4f;
                });
            }
            f2 *= (float)livingEntity.getAttributeValue(Attributes.BLOCK_BREAK_SPEED);
            if (livingEntity.isEyeInFluid(FluidTags.WATER)) {
                f2 *= (float)livingEntity.getAttribute(Attributes.SUBMERGED_MINING_SPEED).getValue();
            }
        }
        if (!this.entity.isOnGround()) {
            f2 /= 5.0f;
        }
        return f2;
    }
}

