package com.sheldera.nexusnpc.api.util.schedulers.runnables;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerRunnable;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import com.sheldera.nexusnpc.api.util.schedulers.adapter.SpigotSchedulerTask;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;

public abstract class SpigotSchedulerRunnable extends SchedulerRunnable {
   @Override
   public SchedulerTask a(Plugin var1, Entity var2, Runnable var3) {
      return this.b(var1);
   }

   @Override
   public SchedulerTask a(Plugin var1, Entity var2, Runnable var3, long var4) {
      return this.a(var1, var4);
   }

   @Override
   public SchedulerTask a(Plugin var1, Entity var2, Runnable var3, long var4, long var6) {
      return this.a(var1, var4, var6);
   }

   @Override
   public SchedulerTask a(Plugin var1, Location var2) {
      return this.b(var1);
   }

   @Override
   public SchedulerTask a(Plugin var1, World var2, int var3, int var4) {
      return this.b(var1);
   }

   @Override
   public SchedulerTask a(Plugin var1, Location var2, long var3) {
      return this.a(var1, var3);
   }

   @Override
   public SchedulerTask a(Plugin var1, World var2, int var3, int var4, long var5) {
      return this.a(var1, var5);
   }

   @Override
   public SchedulerTask a(Plugin var1, Location var2, long var3, long var5) {
      return this.a(var1, var3, var5);
   }

   @Override
   public SchedulerTask a(Plugin var1, World var2, int var3, int var4, long var5, long var7) {
      return this.a(var1, var5, var7);
   }

   @Override
   public SchedulerTask b(Plugin var1) {
      return this.a(new SpigotSchedulerTask(Bukkit.getScheduler().runTask(var1, this)));
   }

   @Override
   public SchedulerTask c(Plugin var1) {
      return this.a(new SpigotSchedulerTask(Bukkit.getScheduler().runTaskAsynchronously(var1, this)));
   }

   @Override
   public SchedulerTask a(Plugin var1, long var2) {
      return this.a(new SpigotSchedulerTask(Bukkit.getScheduler().runTaskLater(var1, this, var2)));
   }

   @Override
   public SchedulerTask b(Plugin var1, long var2) {
      return this.a(new SpigotSchedulerTask(Bukkit.getScheduler().runTaskLaterAsynchronously(var1, this, var2)));
   }

   @Override
   public SchedulerTask a(Plugin var1, long var2, long var4) {
      return this.a(new SpigotSchedulerTask(Bukkit.getScheduler().runTaskTimer(var1, this, var2, var4)));
   }

   @Override
   public SchedulerTask b(Plugin var1, long var2, long var4) {
      return this.a(new SpigotSchedulerTask(Bukkit.getScheduler().runTaskTimerAsynchronously(var1, this, var2, var4)));
   }
}
