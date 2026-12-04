package com.sheldera.practicebot.x;

import io.papermc.paper.threadedregions.scheduler.ScheduledTask;
import io.papermc.paper.threadedregions.scheduler.ScheduledTask.ExecutionState;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.java.JavaPlugin;

public final class uv {
   private static final long doY = 50L;
   private static final boolean doZ = Oi();
   private final JavaPlugin dpa;
   private final Set<ScheduledTask> dpb = ConcurrentHashMap.newKeySet();

   public uv(JavaPlugin var1) {
      this.dpa = var1;
   }

   public boolean Og() {
      return doZ;
   }

   public void m(Runnable var1) {
      this.dpa.getServer().getGlobalRegionScheduler().execute(this.dpa, this.q(var1));
   }

   public ScheduledTask n(Runnable var1) {
      return this.q(this.dpa.getServer().getGlobalRegionScheduler().run(this.dpa, var2 -> {
         try {
            var1.run();
         } finally {
            this.dpb.remove(var2);
         }
      }));
   }

   public ScheduledTask c(Runnable var1, long var2) {
      return this.q(this.dpa.getServer().getGlobalRegionScheduler().runDelayed(this.dpa, var2x -> {
         try {
            var1.run();
         } finally {
            this.dpb.remove(var2x);
         }
      }, by(var2)));
   }

   public ScheduledTask c(Runnable var1, long var2, long var4) {
      return this.q(this.dpa.getServer().getGlobalRegionScheduler().runAtFixedRate(this.dpa, this.p(var1), by(var2), by(var4)));
   }

   public ScheduledTask c(Location var1, Runnable var2) {
      return this.q(this.dpa.getServer().getRegionScheduler().run(this.dpa, var1, var2x -> {
         try {
            var2.run();
         } finally {
            this.dpb.remove(var2x);
         }
      }));
   }

   public ScheduledTask b(Location var1, Runnable var2, long var3) {
      return this.q(this.dpa.getServer().getRegionScheduler().runDelayed(this.dpa, var1, var2x -> {
         try {
            var2.run();
         } finally {
            this.dpb.remove(var2x);
         }
      }, by(var3)));
   }

   public ScheduledTask b(Location var1, Runnable var2, long var3, long var5) {
      return this.q(this.dpa.getServer().getRegionScheduler().runAtFixedRate(this.dpa, var1, this.p(var2), by(var3), by(var5)));
   }

   public ScheduledTask c(Entity var1, Runnable var2) {
      return this.b(var1, var2, () -> {});
   }

   public ScheduledTask b(Entity var1, Runnable var2, Runnable var3) {
      return this.q(var1.getScheduler().run(this.dpa, var2x -> {
         try {
            var2.run();
         } finally {
            this.dpb.remove(var2x);
         }
      }, this.q(var3)));
   }

   public ScheduledTask b(Entity var1, Runnable var2, long var3) {
      return this.a(var1, var2, () -> {}, var3);
   }

   public ScheduledTask a(Entity var1, Runnable var2, Runnable var3, long var4) {
      return this.q(var1.getScheduler().runDelayed(this.dpa, var2x -> {
         try {
            var2.run();
         } finally {
            this.dpb.remove(var2x);
         }
      }, this.q(var3), by(var4)));
   }

   public ScheduledTask b(Entity var1, Runnable var2, Runnable var3, long var4, long var6) {
      return this.q(var1.getScheduler().runAtFixedRate(this.dpa, this.p(var2), this.q(var3), by(var4), by(var6)));
   }

   public ScheduledTask o(Runnable var1) {
      return this.q(this.dpa.getServer().getAsyncScheduler().runNow(this.dpa, var2 -> {
         try {
            var1.run();
         } finally {
            this.dpb.remove(var2);
         }
      }));
   }

   public ScheduledTask d(Runnable var1, long var2) {
      return this.q(this.dpa.getServer().getAsyncScheduler().runDelayed(this.dpa, var2x -> {
         try {
            var1.run();
         } finally {
            this.dpb.remove(var2x);
         }
      }, ab(var2), TimeUnit.MILLISECONDS));
   }

   public void Oh() {
      for (ScheduledTask var4 : this.dpb.toArray(ScheduledTask[]::new)) {
         var4.cancel();
      }

      this.dpb.clear();
      this.dpa.getServer().getGlobalRegionScheduler().cancelTasks(this.dpa);
      this.dpa.getServer().getAsyncScheduler().cancelTasks(this.dpa);
   }

   private Consumer<ScheduledTask> p(Runnable var1) {
      return var2 -> {
         if (!this.dpa.isEnabled()) {
            var2.cancel();
            this.dpb.remove(var2);
         } else {
            var1.run();
         }
      };
   }

   private Runnable q(Runnable var1) {
      return () -> {
         if (this.dpa.isEnabled()) {
            var1.run();
         }
      };
   }

   private ScheduledTask q(ScheduledTask var1) {
      if (var1 != null) {
         this.dpb.add(var1);
         ExecutionState var2 = var1.getExecutionState();
         if (var2 == ExecutionState.FINISHED || var2 == ExecutionState.CANCELLED || var2 == ExecutionState.CANCELLED_RUNNING) {
            this.dpb.remove(var1);
         }
      }

      return var1;
   }

   private static long by(long var0) {
      return Math.max(1L, var0);
   }

   private static long ab(long var0) {
      long var2 = Math.max(0L, var0);
      return var2 > 184467440737095516L ? Long.MAX_VALUE : var2 * 50L;
   }

   private static boolean Oi() {
      try {
         Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
         return true;
      } catch (ClassNotFoundException var1) {
         return false;
      }
   }
}
