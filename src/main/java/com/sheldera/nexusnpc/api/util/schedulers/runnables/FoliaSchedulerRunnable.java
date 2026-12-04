package com.sheldera.nexusnpc.api.util.schedulers.runnables;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.nexusnpc.api.util.schedulers.adapter.FoliaSchedulerTask;
import java.util.concurrent.TimeUnit;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;

public abstract class FoliaSchedulerRunnable extends SchedulerRunnable {
   @Override
   public SchedulerTask a(Plugin var1, Entity var2, Runnable var3) {
      return this.a(new FoliaSchedulerTask(var2.getScheduler().run(var1, var1x -> this.run(), var3)));
   }

   @Override
   public SchedulerTask a(Plugin var1, Entity var2, Runnable var3, long var4) {
      return this.a(new FoliaSchedulerTask(var2.getScheduler().runDelayed(var1, var1x -> this.run(), var3, Math.max(1L, var4))));
   }

   @Override
   public SchedulerTask a(Plugin var1, Entity var2, Runnable var3, long var4, long var6) {
      return this.a(new FoliaSchedulerTask(var2.getScheduler().runAtFixedRate(var1, var1x -> this.run(), var3, Math.max(1L, var4), Math.max(1L, var6))));
   }

   @Override
   public SchedulerTask a(Plugin var1, Location var2) {
      return this.a(new FoliaSchedulerTask(Bukkit.getRegionScheduler().run(var1, var2, var1x -> this.run())));
   }

   @Override
   public SchedulerTask a(Plugin var1, World var2, int var3, int var4) {
      return this.a(new FoliaSchedulerTask(Bukkit.getRegionScheduler().run(var1, var2, var3, var4, var1x -> this.run())));
   }

   @Override
   public SchedulerTask a(Plugin var1, Location var2, long var3) {
      return this.a(new FoliaSchedulerTask(Bukkit.getRegionScheduler().runDelayed(var1, var2, var1x -> this.run(), Math.max(1L, var3))));
   }

   @Override
   public SchedulerTask a(Plugin var1, World var2, int var3, int var4, long var5) {
      return this.a(new FoliaSchedulerTask(Bukkit.getRegionScheduler().runDelayed(var1, var2, var3, var4, var1x -> this.run(), Math.max(1L, var5))));
   }

   @Override
   public SchedulerTask a(Plugin var1, Location var2, long var3, long var5) {
      return this.a(new FoliaSchedulerTask(Bukkit.getRegionScheduler().runAtFixedRate(var1, var2, var1x -> this.run(), Math.max(1L, var3), Math.max(1L, var5))));
   }

   @Override
   public SchedulerTask a(Plugin var1, World var2, int var3, int var4, long var5, long var7) {
      return this.a(
         new FoliaSchedulerTask(Bukkit.getRegionScheduler().runAtFixedRate(var1, var2, var3, var4, var1x -> this.run(), Math.max(1L, var5), Math.max(1L, var7)))
      );
   }

   @Override
   public SchedulerTask b(Plugin var1) {
      return this.a(new FoliaSchedulerTask(Bukkit.getGlobalRegionScheduler().run(var1, var1x -> this.run())));
   }

   @Override
   public SchedulerTask c(Plugin var1) {
      return this.a(new FoliaSchedulerTask(Bukkit.getAsyncScheduler().runNow(var1, var1x -> this.run())));
   }

   @Override
   public SchedulerTask a(Plugin var1, long var2) {
      return this.a(new FoliaSchedulerTask(Bukkit.getGlobalRegionScheduler().runDelayed(var1, var1x -> this.run(), Math.max(1L, var2))));
   }

   @Override
   public SchedulerTask b(Plugin var1, long var2) {
      return this.a(new FoliaSchedulerTask(Bukkit.getAsyncScheduler().runDelayed(var1, var1x -> this.run(), Math.max(1L, var2) * 50L, TimeUnit.MILLISECONDS)));
   }

   @Override
   public SchedulerTask a(Plugin var1, long var2, long var4) {
      return this.a(new FoliaSchedulerTask(Bukkit.getGlobalRegionScheduler().runAtFixedRate(var1, var1x -> this.run(), Math.max(1L, var2), Math.max(1L, var4))));
   }

   @Override
   public SchedulerTask b(Plugin var1, long var2, long var4) {
      return this.a(
         new FoliaSchedulerTask(
            Bukkit.getAsyncScheduler().runAtFixedRate(var1, var1x -> this.run(), Math.max(1L, var2) * 50L, Math.max(1L, var4) * 50L, TimeUnit.MILLISECONDS)
         )
      );
   }
}
