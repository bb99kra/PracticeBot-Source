package com.sheldera.nexusnpc.api.util.schedulers.adapter;

import com.sheldera.nexusnpc.api.util.schedulers.SchedulerAdapter;
import com.sheldera.nexusnpc.api.util.schedulers.SchedulerTask;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

public class SpigotScheduler implements SchedulerAdapter {
   private final Plugin aOg;

   public SpigotScheduler(Plugin var1) {
      this.aOg = var1;
   }

   @Override
   public boolean e(Block var1) {
      return Bukkit.isPrimaryThread();
   }

   @Override
   public boolean i(Entity var1) {
      return Bukkit.isPrimaryThread();
   }

   @Override
   public boolean k(Location var1) {
      return Bukkit.isPrimaryThread();
   }

   @Override
   public boolean b(World var1, int var2, int var3) {
      return Bukkit.isPrimaryThread();
   }

   @Override
   public SchedulerTask b(Entity var1, Runnable var2) {
      return this.i(var2);
   }

   @Override
   public SchedulerTask a(Entity var1, Runnable var2, long var3) {
      return this.a(var2, var3);
   }

   @Override
   public SchedulerTask a(Entity var1, Runnable var2, long var3, long var5) {
      return this.a(var2, var3, var5);
   }

   @Override
   public SchedulerTask b(Location var1, Runnable var2) {
      return this.i(var2);
   }

   @Override
   public SchedulerTask a(World var1, int var2, int var3, Runnable var4) {
      return this.i(var4);
   }

   @Override
   public SchedulerTask a(Location var1, Runnable var2, long var3) {
      return this.a(var2, var3);
   }

   @Override
   public SchedulerTask a(World var1, int var2, int var3, Runnable var4, long var5) {
      return this.a(var4, var5);
   }

   @Override
   public SchedulerTask a(Location var1, Runnable var2, long var3, long var5) {
      return this.a(var2, var3, var5);
   }

   @Override
   public SchedulerTask a(World var1, int var2, int var3, Runnable var4, long var5, long var7) {
      return this.a(var4, var5, var7);
   }

   @Override
   public SchedulerTask i(Runnable var1) {
      return this.a(Bukkit.getScheduler().runTask(this.aOg, var1));
   }

   @Override
   public SchedulerTask j(Runnable var1) {
      return this.a(Bukkit.getScheduler().runTaskAsynchronously(this.aOg, var1));
   }

   @Override
   public SchedulerTask a(Runnable var1, long var2) {
      return this.a(Bukkit.getScheduler().runTaskLater(this.aOg, var1, var2));
   }

   @Override
   public SchedulerTask b(Runnable var1, long var2) {
      return this.a(Bukkit.getScheduler().runTaskLaterAsynchronously(this.aOg, var1, var2));
   }

   @Override
   public SchedulerTask a(Runnable var1, long var2, long var4) {
      return this.a(Bukkit.getScheduler().runTaskTimer(this.aOg, var1, var2, var4));
   }

   @Override
   public SchedulerTask b(Runnable var1, long var2, long var4) {
      return this.a(Bukkit.getScheduler().runTaskTimerAsynchronously(this.aOg, var1, var2, var4));
   }

   private SchedulerTask a(BukkitTask var1) {
      return new SpigotSchedulerTask(var1);
   }
}
