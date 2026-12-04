package com.sheldera.nexusnpc.api.util.schedulers.adapter;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerAdapter;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import io.papermc.paper.threadedregions.scheduler.AsyncScheduler;
import io.papermc.paper.threadedregions.scheduler.GlobalRegionScheduler;
import io.papermc.paper.threadedregions.scheduler.RegionScheduler;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import java.util.concurrent.TimeUnit;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;

public class FoliaScheduler implements SchedulerAdapter {
   private final AsyncScheduler aOb;
   private final GlobalRegionScheduler aOc;
   private final Plugin aOd;
   private final RegionScheduler aOe;

   public FoliaScheduler(Plugin var1) {
      this.aOd = var1;
      this.aOc = Bukkit.getGlobalRegionScheduler();
      this.aOb = Bukkit.getAsyncScheduler();
      this.aOe = Bukkit.getRegionScheduler();
   }

   @Override
   public boolean e(Block var1) {
      return Bukkit.isOwnedByCurrentRegion(var1);
   }

   @Override
   public boolean i(Entity var1) {
      return Bukkit.isOwnedByCurrentRegion(var1);
   }

   @Override
   public boolean k(Location var1) {
      return Bukkit.isOwnedByCurrentRegion(var1);
   }

   @Override
   public boolean b(World var1, int var2, int var3) {
      return Bukkit.isOwnedByCurrentRegion(var1, var2, var3);
   }

   @Override
   public SchedulerTask b(Entity var1, Runnable var2) {
      if (!this.aOd.isEnabled()) {
         return null;
      } else {
         ScheduledTask var3 = var1.getScheduler().run(this.aOd, var1x -> var2.run(), null);
         return this.a(var3);
      }
   }

   @Override
   public SchedulerTask a(Entity var1, Runnable var2, Runnable var3) {
      if (!this.aOd.isEnabled()) {
         return null;
      } else {
         ScheduledTask var4 = var1.getScheduler().run(this.aOd, var1x -> var2.run(), var3);
         return var4 == null ? null : this.a(var4);
      }
   }

   @Override
   public SchedulerTask a(Entity var1, Runnable var2, long var3) {
      if (!this.aOd.isEnabled()) {
         return null;
      } else {
         ScheduledTask var5 = var1.getScheduler().runDelayed(this.aOd, var1x -> var2.run(), null, Math.max(1L, var3));
         return this.a(var5);
      }
   }

   @Override
   public SchedulerTask a(Entity var1, Runnable var2, long var3, long var5) {
      return this.a(var1, var2, null, var3, var5);
   }

   @Override
   public SchedulerTask a(Entity var1, Runnable var2, Runnable var3, long var4, long var6) {
      if (!this.aOd.isEnabled()) {
         return null;
      } else {
         ScheduledTask var8 = var1.getScheduler().runAtFixedRate(this.aOd, var1x -> var2.run(), var3, Math.max(1L, var4), Math.max(1L, var6));
         return var8 == null ? null : this.a(var8);
      }
   }

   @Override
   public SchedulerTask b(Location var1, Runnable var2) {
      if (!this.aOd.isEnabled()) {
         return null;
      } else {
         ScheduledTask var3 = this.aOe.run(this.aOd, var1, var1x -> var2.run());
         return this.a(var3);
      }
   }

   @Override
   public SchedulerTask a(World var1, int var2, int var3, Runnable var4) {
      if (!this.aOd.isEnabled()) {
         return null;
      } else {
         ScheduledTask var5 = this.aOe.run(this.aOd, var1, var2, var3, var1x -> var4.run());
         return this.a(var5);
      }
   }

   @Override
   public SchedulerTask a(Location var1, Runnable var2, long var3) {
      if (!this.aOd.isEnabled()) {
         return null;
      } else {
         ScheduledTask var5 = this.aOe.runDelayed(this.aOd, var1, var1x -> var2.run(), Math.max(1L, var3));
         return this.a(var5);
      }
   }

   @Override
   public SchedulerTask a(World var1, int var2, int var3, Runnable var4, long var5) {
      if (!this.aOd.isEnabled()) {
         return null;
      } else {
         ScheduledTask var7 = this.aOe.runDelayed(this.aOd, var1, var2, var3, var1x -> var4.run(), Math.max(1L, var5));
         return this.a(var7);
      }
   }

   @Override
   public SchedulerTask a(Location var1, Runnable var2, long var3, long var5) {
      if (!this.aOd.isEnabled()) {
         return null;
      } else {
         ScheduledTask var7 = this.aOe.runAtFixedRate(this.aOd, var1, var1x -> var2.run(), Math.max(1L, var3), Math.max(1L, var5));
         return this.a(var7);
      }
   }

   @Override
   public SchedulerTask a(World var1, int var2, int var3, Runnable var4, long var5, long var7) {
      if (!this.aOd.isEnabled()) {
         return null;
      } else {
         ScheduledTask var9 = this.aOe.runAtFixedRate(this.aOd, var1, var2, var3, var1x -> var4.run(), Math.max(1L, var5), Math.max(1L, var7));
         return this.a(var9);
      }
   }

   @Override
   public SchedulerTask i(Runnable var1) {
      if (!this.aOd.isEnabled()) {
         return null;
      } else {
         ScheduledTask var2 = this.aOc.run(this.aOd, var1x -> var1.run());
         return this.a(var2);
      }
   }

   @Override
   public SchedulerTask j(Runnable var1) {
      if (!this.aOd.isEnabled()) {
         return null;
      } else {
         ScheduledTask var2 = this.aOb.runNow(this.aOd, var1x -> var1.run());
         return this.a(var2);
      }
   }

   @Override
   public SchedulerTask a(Runnable var1, long var2) {
      if (!this.aOd.isEnabled()) {
         return null;
      } else {
         ScheduledTask var4 = this.aOc.runDelayed(this.aOd, var1x -> var1.run(), Math.max(1L, var2));
         return this.a(var4);
      }
   }

   @Override
   public SchedulerTask b(Runnable var1, long var2) {
      if (!this.aOd.isEnabled()) {
         return null;
      } else {
         ScheduledTask var4 = this.aOb.runDelayed(this.aOd, var1x -> var1.run(), this.ab(Math.max(1L, var2)), TimeUnit.MILLISECONDS);
         return this.a(var4);
      }
   }

   @Override
   public SchedulerTask a(Runnable var1, long var2, long var4) {
      if (!this.aOd.isEnabled()) {
         return null;
      } else {
         ScheduledTask var6 = this.aOc.runAtFixedRate(this.aOd, var1x -> var1.run(), Math.max(1L, var2), Math.max(1L, var4));
         return this.a(var6);
      }
   }

   @Override
   public SchedulerTask b(Runnable var1, long var2, long var4) {
      if (!this.aOd.isEnabled()) {
         return null;
      } else {
         ScheduledTask var6 = this.aOb
            .runAtFixedRate(this.aOd, var1x -> var1.run(), this.ab(Math.max(1L, var2)), this.ab(Math.max(1L, var4)), TimeUnit.MILLISECONDS);
         return this.a(var6);
      }
   }

   private long ab(long var1) {
      return var1 * 50L;
   }

   private SchedulerTask a(ScheduledTask var1) {
      return new FoliaSchedulerTask(var1);
   }
}
