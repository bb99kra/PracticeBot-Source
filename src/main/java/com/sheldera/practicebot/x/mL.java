package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.nms.v26_1_R1.util.NMSImpl;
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

public class mL implements ht {
   float bRh;
   CancelReason aps;

   public mL(NMSImpl var1, PathNavigation var2, NavigatorParameters var3, Entity var4, float var5, net.minecraft.world.entity.Entity var6, Function var7) {
      this.bVt = var2;
      this.bVu = var3;
      this.bVv = var4;
      this.bVw = var5;
      this.bVx = var6;
      this.bVy = var7;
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
      return new mP(this.bVt);
   }

   @Override
   public void stop() {
      Path var1 = NMSImpl.a(this.bVt);
      if (this.bVu.iU() && var1 != null) {
         List var2 = this.a(this.bVv, var1);
         lp.a(var2, null);
      }

      if (this.bVw >= 0.0F) {
         if (this.bVx instanceof mD) {
            ((mD)this.bVx).setPathfindingMalus(PathType.WATER, this.bVw);
         } else {
            ((Mob)this.bVx).setPathfindingMalus(PathType.WATER, this.bVw);
         }
      }

      this.bVt.stop();
   }

   @Override
   public boolean update() {
      if (this.bVu.jh() != this.bRh) {
         net.minecraft.world.entity.Entity var1 = NMSImpl.getHandle(this.bVv);
         EntityDimensions var2 = null;

         try {
            var2 = (EntityDimensions)NMSImpl.bUa.invoke((net.minecraft.world.entity.Entity)var1);
            if (var1 instanceof AbstractHorse) {
               NMSImpl.bUb
                  .invoke((net.minecraft.world.entity.Entity)var1, (EntityDimensions)EntityDimensions.fixed(Math.min(0.99F, var2.width()), var2.height()));
            }
         } catch (Throwable var5) {
            var5.printStackTrace();
         }

         if (!(Boolean)this.bVy.apply(this.bVt)) {
            this.aps = CancelReason.STUCK;
         }

         try {
            NMSImpl.bUb.invoke((net.minecraft.world.entity.Entity)var1, (EntityDimensions)var2);
         } catch (Throwable var4) {
            var4.printStackTrace();
         }

         if (this.bVu.iU() && NMSImpl.a(this.bVt) != null) {
            lp.a(this.a(this.bVv, NMSImpl.a(this.bVt)), Material.DANDELION);
         }

         this.bRh = this.bVu.jh();
      }

      this.bVt.setSpeedModifier(this.bVu.jh());
      return this.bVt.isDone();
   }
}
