package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.nms.v26_2_R1.util.NMSImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathType;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.util.Vector;

public class nz implements ht {
   float bRh;
   CancelReason aps;

   public nz(NMSImpl var1, PathNavigation var2, NavigatorParameters var3, Entity var4, float var5, net.minecraft.world.entity.Entity var6, Function var7) {
      this.bZF = var2;
      this.bZG = var3;
      this.bZH = var4;
      this.bZI = var5;
      this.bZJ = var6;
      this.bZK = var7;
   }

   private List<Block> a(Entity var1, Path var2) {
      ArrayList var3 = new ArrayList();

      for (int var4 = 0; var4 < var2.getNodeCount(); var4++) {
         Node var5 = var2.getNode(var4);
         var3.add(var1.getWorld().getBlockAt(var5.x, var5.y, var5.z));
      }

      return var3;
   }

   @Override
   public CancelReason getCancelReason() {
      return this.aps;
   }

   @Override
   public Iterable<Vector> getPath() {
      return new nD(this.bZF);
   }

   @Override
   public void stop() {
      Path var1 = NMSImpl.a(this.bZF);
      if (this.bZG.iU() && var1 != null) {
         List var2 = this.a(this.bZH, var1);
         lp.a(var2, null);
      }

      if (this.bZI >= 0.0F) {
         if (this.bZJ instanceof nr) {
            ((nr)this.bZJ).setPathfindingMalus(PathType.WATER, this.bZI);
         } else {
            ((Mob)this.bZJ).setPathfindingMalus(PathType.WATER, this.bZI);
         }
      }

      this.bZF.stop();
   }

   @Override
   public boolean update() {
      if (this.bZG.jh() != this.bRh) {
         net.minecraft.world.entity.Entity var1 = NMSImpl.getHandle(this.bZH);
         EntityDimensions var2 = null;

         try {
            var2 = (EntityDimensions)NMSImpl.bYj.invoke((net.minecraft.world.entity.Entity)var1);
            if (var1 instanceof AbstractHorse) {
               NMSImpl.bYk
                  .invoke((net.minecraft.world.entity.Entity)var1, (EntityDimensions)EntityDimensions.fixed(Math.min(0.99F, var2.width()), var2.height()));
            }
         } catch (Throwable var5) {
            var5.printStackTrace();
         }

         if (!(Boolean)this.bZK.apply(this.bZF)) {
            this.aps = CancelReason.STUCK;
         }

         try {
            NMSImpl.bYk.invoke((net.minecraft.world.entity.Entity)var1, (EntityDimensions)var2);
         } catch (Throwable var4) {
            var4.printStackTrace();
         }

         if (this.bZG.iU() && NMSImpl.a(this.bZF) != null) {
            lp.a(this.a(this.bZH, NMSImpl.a(this.bZF)), Material.DANDELION);
         }

         this.bRh = this.bZG.jh();
      }

      this.bZF.setSpeedModifier(this.bZG.jh());
      return this.bZF.isDone();
   }
}
