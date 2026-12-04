package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.npc.BlockBreaker$BlockBreakerConfiguration;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import net.minecraft.core.BlockPosition;
import net.minecraft.server.level.WorldServer;
import net.minecraft.tags.TagsFluid;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityLiving;
import net.minecraft.world.entity.ai.attributes.GenericAttributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.IBlockData;
import org.bukkit.block.Block;
import org.bukkit.craftbukkit.v1_21_R7.inventory.CraftItemStack;
import org.bukkit.entity.Entity;

public class mf extends kQ {
   public mf(Entity var1, Block var2, BlockBreaker$BlockBreakerConfiguration var3) {
      super(var1, var2, var3);
   }

   private ItemStack tk() {
      return this.configuration.nj() != null
         ? CraftItemStack.asNMSCopy(this.configuration.nj())
         : (this.getHandle() instanceof EntityLiving ? ((EntityLiving)this.getHandle()).fx() : null);
   }

   @Override
   protected float getDamage(int var1) {
      return this.getStrength(this.getHandle().ao().a_(new BlockPosition(this.x, this.y, this.z))) * (var1 + 1) * this.configuration.nh();
   }

   private net.minecraft.world.entity.Entity getHandle() {
      return NMSImpl.getHandle(this.entity);
   }

   protected float getStrength(IBlockData var1) {
      float var2 = var1.e(null, BlockPosition.c);
      return var2 < 0.0F ? 0.0F : (!this.b(var1) ? 1.0F / var2 / 100.0F : this.c(var1) / var2 / 30.0F);
   }

   private boolean b(IBlockData var1) {
      if (var1.C()) {
         return true;
      } else {
         ItemStack var2 = this.tk();
         return var2 != null ? var2.b(var1) : false;
      }
   }

   @Override
   protected void setBlockDamage(int var1) {
      ((WorldServer)this.getHandle().ao()).a(this.getHandle().aA(), new BlockPosition(this.x, this.y, this.z), var1);
   }

   private float c(IBlockData var1) {
      ItemStack var2 = this.tk();
      float var3 = var2.a(var1);
      if (this.getHandle() instanceof EntityLiving) {
         EntityLiving var4 = (EntityLiving)this.getHandle();
         if (var3 > 1.0F) {
            var3 += (float)var4.i(GenericAttributes.v);
         }

         if (MobEffectUtil.a(var4)) {
            var3 *= 1.0F + (MobEffectUtil.b(var4) + 1) * 0.2F;
         }

         if (var4.d(MobEffects.d)) {
            var3 *= switch (var4.e(MobEffects.d).e()) {
               case 0 -> 0.3F;
               case 1 -> 0.09F;
               case 2 -> 0.0027F;
               default -> 8.1E-4F;
            };
         }

         var3 *= (float)var4.i(GenericAttributes.g);
         if (var4.a(TagsFluid.a)) {
            var3 *= (float)var4.h(GenericAttributes.E).g();
         }
      }

      if (!this.entity.isOnGround()) {
         var3 /= 5.0F;
      }

      return var3;
   }
}
