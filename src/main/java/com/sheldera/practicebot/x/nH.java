package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.BlockBreaker$BlockBreakerConfiguration;
import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.inventory.CraftItemStack;
import org.bukkit.entity.Entity;

public class nH extends kQ {
   public nH(Entity var1, Block var2, BlockBreaker$BlockBreakerConfiguration var3) {
      super(var1, var2, var3);
   }

   private ItemStack tk() {
      return this.configuration.nj() != null
         ? CraftItemStack.asNMSCopy(this.configuration.nj())
         : (this.getHandle() instanceof LivingEntity ? ((LivingEntity)this.getHandle()).getMainHandItem() : null);
   }

   @Override
   protected float getDamage(int var1) {
      return this.getStrength(this.getHandle().level().getBlockState(new BlockPos(this.x, this.y, this.z))) * (var1 + 1) * this.configuration.nh();
   }

   private net.minecraft.world.entity.Entity getHandle() {
      return NMSImpl.getHandle(this.entity);
   }

   protected float getStrength(BlockState var1) {
      float var2 = var1.getDestroySpeed(null, BlockPos.ZERO);
      return var2 < 0.0F ? 0.0F : (!this.b(var1) ? 1.0F / var2 / 100.0F : this.c(var1) / var2 / 30.0F);
   }

   private boolean b(BlockState var1) {
      if (var1.requiresCorrectToolForDrops()) {
         return true;
      } else {
         ItemStack var2 = this.tk();
         return var2 != null ? var2.isCorrectToolForDrops(var1) : false;
      }
   }

   @Override
   protected void setBlockDamage(int var1) {
      ((ServerLevel)this.getHandle().level()).destroyBlockProgress(this.getHandle().getId(), new BlockPos(this.x, this.y, this.z), var1);
   }

   private float c(BlockState var1) {
      ItemStack var2 = this.tk();
      float var3 = var2.getDestroySpeed(var1);
      if (this.getHandle() instanceof LivingEntity) {
         LivingEntity var4 = (LivingEntity)this.getHandle();
         if (var3 > 1.0F) {
            var3 += (float)var4.getAttributeValue(Attributes.MINING_EFFICIENCY);
         }

         if (MobEffectUtil.hasDigSpeed(var4)) {
            var3 *= 1.0F + (MobEffectUtil.getDigSpeedAmplification(var4) + 1) * 0.2F;
         }

         if (var4.hasEffect(MobEffects.MINING_FATIGUE)) {
            var3 *= switch (var4.getEffect(MobEffects.MINING_FATIGUE).getAmplifier()) {
               case 0 -> 0.3F;
               case 1 -> 0.09F;
               case 2 -> 0.0027F;
               default -> 8.1E-4F;
            };
         }

         var3 *= (float)var4.getAttributeValue(Attributes.BLOCK_BREAK_SPEED);
         if (var4.isEyeInFluid(FluidTags.WATER)) {
            var3 *= (float)var4.getAttribute(Attributes.SUBMERGED_MINING_SPEED).getValue();
         }
      }

      if (!this.entity.isOnGround()) {
         var3 /= 5.0F;
      }

      return var3;
   }
}
