package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.AttackStrategy;
import com.sheldera.nexusnpc.api.ai.EntityTarget;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.PathStrategy;
import com.sheldera.nexusnpc.api.ai.PathfinderType;
import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.BoundingBox;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.Vector;

public class hu implements EntityTarget, PathStrategy {
   private final boolean bit;
   private int biu;
   CancelReason cancelReason;
   private final Entity biv;
   final NPC biw;
   final NavigatorParameters bix;
   final Entity biy;
   private hx biz;
   private int bgg = -1;

   public hu(NPC var1, Entity var2, boolean var3, NavigatorParameters var4) {
      this.biw = var1;
      this.bix = var4;
      this.biv = var1.jw();
      this.biy = var2;
      hx var5 = lc.getTargetNavigator(var1.jw(), var2, var4);
      this.biz = (hx)(var5 != null && var4.je() == PathfinderType.MINECRAFT ? var5 : new hv(this));
      this.bit = var3;
   }

   private boolean pM() {
      BoundingBox var1 = lc.getBoundingBox(this.biv);
      BoundingBox var2 = lc.getBoundingBox(this.biy);
      return this.biu <= 0
         && var1.aIp > var2.aIs
         && var1.aIs < var2.aIp
         && this.biv.getLocation().distance(this.biy.getLocation()) <= this.bix.iN()
         && ((LivingEntity)this.biv).hasLineOfSight(this.biy);
   }

   @Override
   public void clearCancelReason() {
      this.cancelReason = null;
   }

   @Override
   public CancelReason getCancelReason() {
      return this.cancelReason;
   }

   @Override
   public Location getCurrentDestination() {
      return this.biz.getCurrentDestination();
   }

   @Override
   public Iterable<Vector> getPath() {
      return this.biz.getPath();
   }

   @Override
   public Entity getTarget() {
      return this.biy;
   }

   @Override
   public Location getTargetAsLocation() {
      return this.getTarget().getLocation();
   }

   @Override
   public TargetType getTargetType() {
      return TargetType.ENTITY;
   }

   @Override
   public boolean isAggressive() {
      return this.bit;
   }

   @Override
   public void stop() {
      this.biz.stop();
   }

   @Override
   public String toString() {
      return biA + this.biy + biB;
   }

   @Override
   public boolean update() {
      if (this.biy != null && this.biy.isValid()) {
         if (this.biy.getWorld() != this.biv.getWorld()) {
            this.cancelReason = CancelReason.TARGET_MOVED_WORLD;
            return true;
         } else if (this.cancelReason != null) {
            return true;
         } else {
            if (this.bix.jj() > 0.0F && !(this.biz instanceof hw)) {
               this.biz = new hw(this, this.biz);
            }

            if (!this.bit && this.bix.a(this.biv.getLocation(), this.biy.getLocation())) {
               this.stop();
               return false;
            } else {
               if (this.bgg == -1 || this.bgg++ > this.bix.jl()) {
                  this.biz.setPath();
                  this.bgg = 0;
               }

               this.biz.update();
               lc.look(this.biv, this.biy);
               if (this.bit && this.pM()) {
                  AttackStrategy var1 = this.bix.iO();
                  if (var1 != null && !var1.handle((LivingEntity)this.biv, (LivingEntity)this.getTarget()) && var1 != this.bix.iV()) {
                     this.bix.iV().handle((LivingEntity)this.biv, (LivingEntity)this.getTarget());
                  }

                  this.biu = this.bix.iM();
               }

               this.biu--;
               return false;
            }
         }
      } else {
         this.cancelReason = CancelReason.TARGET_DIED;
         return true;
      }
   }
}
