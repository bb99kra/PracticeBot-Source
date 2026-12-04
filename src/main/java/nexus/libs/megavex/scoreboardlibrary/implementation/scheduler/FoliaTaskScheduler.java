package nexus.libs.megavex.scoreboardlibrary.implementation.scheduler;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import org.bukkit.Server;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

final class FoliaTaskScheduler implements TaskScheduler {
   private static final Class<?> asyncSchedulerClass;
   private static final Class<?> scheduledTaskClass;
   private static final Class<?> cancelledStateClass;
   private static final MethodHandle getAsyncSchedulerMethod;
   private static final MethodHandle cancelScheduledTaskMethod;
   private static final MethodHandle runAtFixedRateMethod;
   private static final MethodHandle runDelayedMethod;
   private final Plugin plugin;
   private final Object asyncScheduler;

   public FoliaTaskScheduler(@NotNull Plugin var1) {
      this.plugin = var1;

      try {
         this.asyncScheduler = (Object)getAsyncSchedulerMethod.invoke((Server)var1.getServer());
      } catch (Throwable var3) {
         throw new RuntimeException("couldn't get async scheduler", var3);
      }
   }

   @NotNull
   @Override
   public RunningTask runEveryTick(@NotNull Runnable var1) {
      Object var2;
      try {
         Consumer var3 = var1x -> var1.run();
         var2 = (Object)runAtFixedRateMethod.invoke(
            (Object)this.asyncScheduler, (Plugin)this.plugin, (Consumer)var3, (long)50L, (long)50L, (TimeUnit)TimeUnit.MILLISECONDS
         );
      } catch (Throwable var4) {
         throw new RuntimeException("couldn't schedule repeating task", var4);
      }

      return () -> {
         try {
            cancelScheduledTaskMethod.invoke((Object)var2);
         } catch (Throwable var2x) {
            throw new RuntimeException("couldn't cancel scheduled task", var2x);
         }
      };
   }

   @Override
   public void runNextTick(@NotNull Runnable var1) {
      Consumer var2 = var1x -> var1.run();

      try {
         runDelayedMethod.invoke((Object)this.asyncScheduler, (Plugin)this.plugin, (Consumer)var2, (long)50L, (TimeUnit)TimeUnit.MILLISECONDS);
      } catch (Throwable var4) {
         throw new RuntimeException("couldn't schedule delayed task", var4);
      }
   }

   static {
      try {
         asyncSchedulerClass = Class.forName("io.papermc.paper.threadedregions.scheduler.AsyncScheduler");
         scheduledTaskClass = Class.forName("io.papermc.paper.threadedregions.scheduler.ScheduledTask");
         cancelledStateClass = Class.forName("io.papermc.paper.threadedregions.scheduler.ScheduledTask$CancelledState");
         Lookup var0 = MethodHandles.lookup();
         getAsyncSchedulerMethod = var0.findVirtual(Server.class, "getAsyncScheduler", MethodType.methodType(asyncSchedulerClass));
         cancelScheduledTaskMethod = var0.findVirtual(scheduledTaskClass, "cancel", MethodType.methodType(cancelledStateClass));
         runAtFixedRateMethod = var0.findVirtual(
            asyncSchedulerClass,
            "runAtFixedRate",
            MethodType.methodType(scheduledTaskClass, Plugin.class, Consumer.class, long.class, long.class, TimeUnit.class)
         );
         runDelayedMethod = var0.findVirtual(
            asyncSchedulerClass, "runDelayed", MethodType.methodType(scheduledTaskClass, Plugin.class, Consumer.class, long.class, TimeUnit.class)
         );
      } catch (NoSuchMethodException | IllegalAccessException | ClassNotFoundException var1) {
         throw new ExceptionInInitializerError(var1);
      }
   }
}
