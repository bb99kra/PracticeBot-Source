package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.nms.v1_21_R7.util.NMSImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import net.minecraft.world.entity.EntityInsentient;
import net.minecraft.world.entity.EntitySize;
import net.minecraft.world.entity.ai.navigation.NavigationAbstract;
import net.minecraft.world.entity.animal.equine.EntityHorseAbstract;
import net.minecraft.world.level.pathfinder.PathEntity;
import net.minecraft.world.level.pathfinder.PathPoint;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class lY implements ht {
   float bRh;
   CancelReason aps;

   public lY(NMSImpl var1, NavigationAbstract var2, NavigatorParameters var3, Entity var4, float var5, net.minecraft.world.entity.Entity var6, Function var7) {
      this.bRi = var2;
      this.bRj = var3;
      this.bRk = var4;
      this.bRl = var5;
      this.bRm = var6;
      this.bRn = var7;
   }

   private List<Block> a(Entity var1, PathEntity var2) {
      ArrayList var3 = new ArrayList();

      for (int var4 = 0; var4 < var2.e(); var4++) {
         PathPoint var5 = var2.a(var4);
         var3.add(var1.getWorld().getBlockAt(var5.a, var5.b, var5.c));
      }

      return var3;
   }

   @Override
   public CancelReason getCancelReason() {
      return this.aps;
   }

   @Override
   public Iterable<Vector> getPath() {
      return new mb(this.bRi);
   }

   @Override
   public void stop() {
      PathEntity var1 = NMSImpl.a(this.bRi);
      if (this.bRj.iU() && var1 != null) {
         List var2 = this.a(this.bRk, var1);
         lp.a(var2, null);
      }

      if (this.bRl >= 0.0F) {
         if (this.bRm instanceof lQ) {
            ((lQ)this.bRm).setPathfindingMalus(PathType.j, this.bRl);
         } else {
            ((EntityInsentient)this.bRm).a(PathType.j, this.bRl);
         }
      }

      this.bRi.n();
   }

   @Override
   public boolean update() {
      if (this.bRj.jh() != this.bRh) {
         net.minecraft.world.entity.Entity var1 = NMSImpl.getHandle(this.bRk);
         EntitySize var2 = null;

         try {
            var2 = (EntitySize)NMSImpl.bQe.invoke((net.minecraft.world.entity.Entity)var1);
            if (var1 instanceof EntityHorseAbstract) {
               NMSImpl.bQf.invoke((net.minecraft.world.entity.Entity)var1, (EntitySize)EntitySize.c(Math.min(0.99F, var2.a()), var2.b()));
            }
         } catch (Throwable var5) {
            var5.printStackTrace();
         }

         if (!(Boolean)this.bRn.apply(this.bRi)) {
            this.aps = CancelReason.STUCK;
         }

         try {
            NMSImpl.bQf.invoke((net.minecraft.world.entity.Entity)var1, (EntitySize)var2);
         } catch (Throwable var4) {
            var4.printStackTrace();
         }

         if (this.bRj.iU() && NMSImpl.a(this.bRi) != null) {
            lp.a(this.a(this.bRk, NMSImpl.a(this.bRi)), Material.DANDELION);
         }

         this.bRh = this.bRj.jh();
      }

      this.bRi.a(this.bRj.jh());
      return this.bRi.l();
   }
}
