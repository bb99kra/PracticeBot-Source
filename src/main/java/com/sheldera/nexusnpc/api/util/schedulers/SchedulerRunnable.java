package com.sheldera.nexusnpc.api.util.schedulers;

import com.sheldera.nexusnpc.api.util.SpigotUtil;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;

public abstract class SchedulerRunnable implements Runnable {
   private SchedulerTask QF;

   public void cancel() {
      this.oM();
      this.QF.cancel();
   }

   private void oM() {
      if (this.QF == null) {
         throw new IllegalStateException(aNY);
      }
   }

   public SchedulerTask oN() {
      this.oM();
      return this.QF;
   }

   public int oO() {
      this.oM();
      return this.QF.oP().hashCode();
   }

   public boolean isCancelled() {
      this.oM();
      return this.QF.isCancelled();
   }

   @Override
   public abstract void run();

   public SchedulerTask a(Plugin var1, Entity var2, Runnable var3) {
      return SpigotUtil.oF()
         ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(var1, var2, var3)
         : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(var1, var2, var3);
   }

   public SchedulerTask a(Plugin var1, Entity var2, Runnable var3, long var4) {
      return SpigotUtil.oF()
         ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(var1, var2, var3, var4)
         : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(var1, var2, var3, var4);
   }

   public SchedulerTask a(Plugin var1, Entity var2, Runnable var3, long var4, long var6) {
      return SpigotUtil.oF()
         ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(var1, var2, var3, var4, var6)
         : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(var1, var2, var3, var4, var6);
   }

   public SchedulerTask a(Plugin var1, Location var2) {
      return SpigotUtil.oF()
         ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(var1, var2)
         : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(var1, var2);
   }

   public SchedulerTask a(Plugin var1, World var2, int var3, int var4) {
      return SpigotUtil.oF()
         ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(var1, var2, var3, var4)
         : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(var1, var2, var3, var4);
   }

   public SchedulerTask a(Plugin var1, Location var2, long var3) {
      return SpigotUtil.oF()
         ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(var1, var2, var3)
         : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(var1, var2, var3);
   }

   public SchedulerTask a(Plugin var1, World var2, int var3, int var4, long var5) {
      return SpigotUtil.oF()
         ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(var1, var2, var3, var4, var5)
         : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(var1, var2, var3, var4, var5);
   }

   public SchedulerTask a(Plugin var1, Location var2, long var3, long var5) {
      return SpigotUtil.oF()
         ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(var1, var2, var3, var5)
         : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(var1, var2, var3, var5);
   }

   public SchedulerTask a(Plugin var1, World var2, int var3, int var4, long var5, long var7) {
      return SpigotUtil.oF()
         ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(var1, var2, var3, var4, var5, var7)
         : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(var1, var2, var3, var4, var5, var7);
   }

   public SchedulerTask b(Plugin var1) {
      return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).b(var1) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).b(var1);
   }

   public SchedulerTask c(Plugin var1) {
      return SpigotUtil.oF() ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).c(var1) : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).c(var1);
   }

   public SchedulerTask a(Plugin var1, long var2) {
      return SpigotUtil.oF()
         ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(var1, var2)
         : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(var1, var2);
   }

   public SchedulerTask b(Plugin var1, long var2) {
      return SpigotUtil.oF()
         ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).b(var1, var2)
         : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).b(var1, var2);
   }

   public SchedulerTask a(Plugin var1, long var2, long var4) {
      return SpigotUtil.oF()
         ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).a(var1, var2, var4)
         : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).a(var1, var2, var4);
   }

   public SchedulerTask b(Plugin var1, long var2, long var4) {
      return SpigotUtil.oF()
         ? new SchedulerRunnable$FoliaSchedulerRunnableImpl(this).b(var1, var2, var4)
         : new SchedulerRunnable$SpigotSchedulerRunnableImpl(this).b(var1, var2, var4);
   }

   protected SchedulerTask a(SchedulerTask var1) {
      this.QF = var1;
      return var1;
   }
}
