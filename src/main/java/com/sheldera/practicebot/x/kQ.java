package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.npc.BlockBreaker;
import com.sheldera.nexusnpc.api.npc.BlockBreaker$BlockBreakerConfiguration;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public abstract class kQ extends BlockBreaker {
   protected final BlockBreaker$BlockBreakerConfiguration configuration;
   private int byT;
   private int byU;
   protected final Entity entity;
   private boolean byV = true;
   private final Location byW;
   private boolean byX;
   private int byY;
   protected final int x;
   protected final int y;
   protected final int z;

   public kQ(Entity var1, Block var2, BlockBreaker$BlockBreakerConfiguration var3) {
      this.entity = var1;
      this.x = var2.getX();
      this.y = var2.getY();
      this.z = var2.getZ();
      this.byW = var2.getLocation();
      this.byY = (int)(System.currentTimeMillis() / 50L);
      this.configuration = var3;
   }

   private void cancelNavigation() {
      if (this.byX) {
         if (this.entity instanceof hz) {
            NPC var1 = ((hz)this.entity).getNPC();
            if (var1 != null && var1.jn().isNavigating()) {
               var1.jn().cancelNavigation();
            }
         } else {
            lc.cancelMoveDestination(this.entity);
         }
      }

      this.byX = false;
   }

   protected abstract float getDamage(int var1);

   protected ItemStack getItemStack() {
      return this.configuration.nj() != null
         ? this.configuration.nj()
         : (this.entity instanceof LivingEntity ? ((LivingEntity)this.entity).getEquipment().getItemInHand() : null);
   }

   private boolean sy() {
      Location var1 = lp.g(this.byW.getBlock());
      Location var2 = this.entity.getLocation();
      double var3 = Math.sqrt(Math.pow(var1.getX() - var2.getX(), 2.0) + Math.pow(var1.getZ() - var2.getZ(), 2.0));
      return var3 <= this.configuration.nk() && Math.abs(var1.getY() - var2.getY()) <= 3.0;
   }

   @Override
   public void reset() {
      this.cancelNavigation();
      if (this.configuration.ni() != null) {
         this.configuration.ni().run();
      }

      this.byV = false;
      this.setBlockDamage(this.byT = -1);
   }

   @Override
   public BehaviorStatus run() {
      if (!this.entity.isValid()) {
         return BehaviorStatus.FAILURE;
      } else if (!this.byV) {
         return BehaviorStatus.SUCCESS;
      } else {
         this.byU = (int)(System.currentTimeMillis() / 50L);
         if (this.configuration.nk() > 0.0) {
            if (!this.sy()) {
               this.byY = this.byU;
               if (this.entity instanceof hz) {
                  NPC var4 = ((hz)this.entity).getNPC();
                  if (var4 != null && !var4.jn().isNavigating()) {
                     var4.jn().setTarget(this.byW);
                     var4.jn().iK().k(Math.max(1.0, var4.jn().iK().jd()));
                     var4.jn().iK().j(Math.max(this.configuration.nk() - 1.0, 0.75));
                     this.byX = true;
                  }
               } else {
                  lc.setDestination(this.entity, this.x, this.y, this.z, 1.0F);
                  this.byX = true;
               }

               return BehaviorStatus.RUNNING;
            }

            if (this.byX) {
               this.cancelNavigation();
            }
         }

         lp.d(this.entity, this.byW);
         if (this.entity instanceof Player && this.byU % 5 == 0) {
            lh.ARM_SWING.play((Player)this.entity);
         }

         if (this.entity.getWorld().getBlockAt(this.x, this.y, this.z).isEmpty()) {
            return BehaviorStatus.SUCCESS;
         } else {
            int var1 = this.byU - this.byY;
            float var2 = this.getDamage(var1);
            if (var2 >= 1.0F) {
               this.configuration.ng().accept(this.entity.getWorld().getBlockAt(this.x, this.y, this.z), this.getItemStack());
               return BehaviorStatus.SUCCESS;
            } else {
               int var3 = (int)(var2 * 10.0F);
               if (var3 != this.byT) {
                  this.setBlockDamage(var3);
                  this.byT = var3;
               }

               return BehaviorStatus.RUNNING;
            }
         }
      }
   }

   protected abstract void setBlockDamage(int var1);

   @Override
   public boolean shouldExecute() {
      return !this.entity.getWorld().getBlockAt(this.x, this.y, this.z).isEmpty();
   }
}
