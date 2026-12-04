package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.google.common.collect.ImmutableList;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.astar.AStarMachine;
import com.sheldera.nexusnpc.api.hpastar.HPAGraph;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.ChunkSnapshot;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;

public class AsyncChunkCache {
   private final ScheduledExecutorService aty;
   private final Plugin atz;
   private final Map<AsyncChunkCache$ChunkKey, CompletableFuture<ChunkSnapshot>> atA = new ConcurrentHashMap<>();
   private final Map<AsyncChunkCache$ChunkKey, Long> atB = new ConcurrentHashMap<>();
   private final long atC;
   private final ForkJoinPool atD;
   private static MethodHandle atE;
   private static MethodHandle atF;

   public AsyncChunkCache(Plugin var1, int var2, long var3) {
      this.atz = var1;
      this.atD = new ForkJoinPool(Math.min(Runtime.getRuntime().availableProcessors(), var2));
      this.atC = var3;
      if (var3 > 0L) {
         this.aty = Executors.newSingleThreadScheduledExecutor(var0 -> new Thread(var0, atL));
         this.aty.scheduleAtFixedRate(this::jZ, var3, var3, TimeUnit.MILLISECONDS);
      } else {
         this.aty = null;
      }
   }

   private CompletableFuture<Path> a(CompletableFuture<Path> var1) {
      CompletableFuture var2 = new CompletableFuture();
      var1.whenComplete((var1x, var2x) -> {
         Runnable var3 = () -> {
            if (var2x != null) {
               var2.completeExceptionally(var2x);
            } else {
               var2.complete(var1x);
            }
         };
         if (Bukkit.isPrimaryThread()) {
            var3.run();
         } else {
            NexusCoreAPI.in().i(var3);
         }
      });
      return var2;
   }

   private BlockSource a(AsyncChunkCache$SnapshotProvider var1, World var2) {
      return new AsyncChunkCache$1(this, var1, var2);
   }

   private void jZ() {
      long var1 = System.currentTimeMillis();

      for (Entry var4 : this.atA.entrySet()) {
         AsyncChunkCache$ChunkKey var5 = (AsyncChunkCache$ChunkKey)var4.getKey();
         CompletableFuture var6 = (CompletableFuture)var4.getValue();
         if (var6 != null && var6.isDone()) {
            if (var6.isCompletedExceptionally()) {
               this.atA.remove(var5, var6);
               this.atB.remove(var5);
            } else {
               Long var7 = this.atB.get(var5);
               if (var7 == null || var1 > var7) {
                  this.atA.remove(var5, var6);
                  this.atB.remove(var5);
               }
            }
         }
      }
   }

   CompletableFuture<ChunkSnapshot> a(World var1, int var2, int var3) {
      AsyncChunkCache$ChunkKey var4 = new AsyncChunkCache$ChunkKey(var1.getUID(), var2, var3);
      CompletableFuture var5 = this.atA.get(var4);
      if (var5 != null) {
         return var5;
      } else {
         CompletableFuture var6 = new CompletableFuture();
         CompletableFuture var7 = this.atA.putIfAbsent(var4, var6);
         if (var7 != null) {
            return var7;
         } else {
            Messaging.d(atG, var1, var2, var3);
            if (atE != null) {
               CompletableFuture var8;
               try {
                  var8 = (CompletableFuture)atE.invoke((World)var1, (int)var2, (int)var3, (boolean)true, (boolean)false);
               } catch (Throwable var10) {
                  var6.completeExceptionally(var10.getCause() != null ? var10.getCause() : var10);
                  return var6;
               }

               var8.whenComplete((var3x, var4x) -> {
                  if (var4x != null) {
                     var6.completeExceptionally(var4x);
                  } else {
                     try {
                        this.atB.put(var4, System.currentTimeMillis() + this.atC);
                        var6.complete(var3x.getChunkSnapshot());
                     } catch (Throwable var6x) {
                        var6.completeExceptionally(var6x);
                     }
                  }
               });
            } else {
               NexusCoreAPI.in().a(var1, var2, var3, () -> {
                  try {
                     this.atB.put(var4, System.currentTimeMillis() + this.atC);
                     var6.complete(var1.getChunkAt(var2, var3).getChunkSnapshot());
                  } catch (Throwable var7x) {
                     var6.completeExceptionally(var7x);
                  }
               });
            }

            return var6;
         }
      }
   }

   public CompletableFuture<Path> a(AsyncChunkCache$HPAPathRequest var1) {
      CompletableFuture[] var2 = this.a(var1.atX.getWorld(), this.a(var1.atX, var1.aua, var1.atZ));
      CompletableFuture var3 = CompletableFuture.allOf(var2)
         .thenCompose(var2x -> CompletableFuture.supplyAsync(() -> this.a(var1, new AsyncChunkCache$SnapshotProvider(this, var1.atX.getWorld())), this.atD));
      return this.a(var3);
   }

   public CompletableFuture<Path> a(AsyncChunkCache$PathRequest var1) {
      CompletableFuture[] var2 = this.a(var1.aub.getWorld(), this.a(var1.aub, var1.auf, var1.aue));
      CompletableFuture var3 = CompletableFuture.allOf(var2)
         .thenCompose(var2x -> CompletableFuture.supplyAsync(() -> this.a(var1, new AsyncChunkCache$SnapshotProvider(this, var1.aub.getWorld())), this.atD));
      return this.a(var3);
   }

   private List<AsyncChunkCache$Rect> a(Location var1, Location var2, int var3) {
      AsyncChunkCache$Rect var4 = new AsyncChunkCache$Rect(
         (var1.getBlockX() >> 4) - var3, (var1.getBlockZ() >> 4) - var3, (var1.getBlockX() >> 4) + var3, (var1.getBlockZ() >> 4) + var3
      );
      AsyncChunkCache$Rect var5 = new AsyncChunkCache$Rect(
         (var2.getBlockX() >> 4) - var3, (var2.getBlockZ() >> 4) - var3, (var2.getBlockX() >> 4) + var3, (var2.getBlockZ() >> 4) + var3
      );
      if (var4.a(var5)) {
         AsyncChunkCache$Rect var6 = new AsyncChunkCache$Rect(
            Math.min(var4.aug, var5.aug), Math.min(var4.auh, var5.auh), Math.max(var4.aui, var5.aui), Math.max(var4.auj, var5.auj)
         );
         return ImmutableList.of(var6);
      } else {
         return ImmutableList.of(var4, var5);
      }
   }

   private CompletableFuture<Void> a(World var1, AsyncChunkCache$Rect var2) {
      ArrayList var3 = new ArrayList();

      for (int var4 = var2.aug; var4 <= var2.aui; var4++) {
         for (int var5 = var2.auh; var5 <= var2.auj; var5++) {
            AsyncChunkCache$ChunkKey var6 = new AsyncChunkCache$ChunkKey(var1.getUID(), var4, var5);
            CompletableFuture var7 = this.atA.get(var6);
            if (var7 == null || !var7.isDone()) {
               try {
                  CompletableFuture var8 = (CompletableFuture)atE.invoke((World)var1, (int)var4, (int)var5, (boolean)true, (boolean)false);
                  var3.add(new AsyncChunkCache$ChunkFutureRequest(var8, var6));
               } catch (Throwable var9) {
                  if (var7 != null && !var7.isDone()) {
                     var7.completeExceptionally(var9.getCause() != null ? var9.getCause() : var9);
                  }
               }
            }
         }
      }

      if (var3.isEmpty()) {
         return CompletableFuture.completedFuture(null);
      } else {
         Messaging.d(atH, var1, var2);
         CompletableFuture var10 = CompletableFuture.allOf(var3.toArray(new CompletableFuture[0]));
         CompletableFuture var11 = new CompletableFuture();
         var10.whenComplete((var3x, var4x) -> {
            for (AsyncChunkCache$ChunkFutureRequest var6x : var3) {
               CompletableFuture var7x = this.atA.get(var6x.atR);
               if (var7x != null && !var7x.isDone()) {
                  try {
                     Chunk var8x = var6x.atQ.join();
                     this.atB.put(var6x.atR, System.currentTimeMillis() + this.atC);
                     var7x.complete(var8x.getChunkSnapshot());
                  } catch (CompletionException var10x) {
                     Object var9x = var10x.getCause() != null ? var10x.getCause() : var10x;
                     var7x.completeExceptionally((Throwable)var9x);
                  } catch (Throwable var11x) {
                     var7x.completeExceptionally(var11x);
                  }
               }
            }

            var11.complete(null);
         });
         return var11;
      }
   }

   private CompletableFuture<Void> b(World var1, AsyncChunkCache$Rect var2) {
      Messaging.d(atI, var1, var2);
      if (atF != null) {
         CompletableFuture var3 = new CompletableFuture();
         Runnable var4 = () -> {
            for (int var4x = var2.aug; var4x <= var2.aui; var4x++) {
               for (int var5 = var2.auh; var5 <= var2.auj; var5++) {
                  AsyncChunkCache$ChunkKey var6x = new AsyncChunkCache$ChunkKey(var1.getUID(), var4x, var5);
                  CompletableFuture var7x = this.atA.get(var6x);
                  if (var7x != null && !var7x.isDone()) {
                     this.atB.put(var6x, System.currentTimeMillis() + this.atC);
                     var7x.complete(var1.getChunkAt(var4x, var5).getChunkSnapshot());
                  }
               }
            }

            var3.complete(null);
         };

         try {
            atF.invoke((World)var1, (int)var2.aug, (int)var2.auh, (int)var2.aui, (int)var2.auj, (boolean)false, (Runnable)var4);
            return var3;
         } catch (Throwable var7) {
            var7.printStackTrace();
         }
      }

      if (atE != null) {
         CompletableFuture var9 = new CompletableFuture();

         try {
            this.a(var1, var2).whenComplete((var1x, var2x) -> {
               if (var2x != null) {
                  var9.completeExceptionally(var2x);
               } else {
                  var9.complete(null);
               }
            });
         } catch (Throwable var6) {
            var9.completeExceptionally(var6);
         }

         return var9;
      } else {
         CompletableFuture var8 = new CompletableFuture();
         NexusCoreAPI.in().a(var1, var2.aug, var2.auj, () -> {
            try {
               for (int var4x = var2.aug; var4x <= var2.aui; var4x++) {
                  for (int var5 = var2.auh; var5 <= var2.auj; var5++) {
                     AsyncChunkCache$ChunkKey var6x = new AsyncChunkCache$ChunkKey(var1.getUID(), var4x, var5);
                     CompletableFuture var7x = this.atA.get(var6x);
                     if (var7x != null && !var7x.isDone()) {
                        this.atB.put(var6x, System.currentTimeMillis());
                        var7x.complete(var1.getChunkAt(var4x, var5).getChunkSnapshot());
                     }
                  }
               }

               var8.complete(null);
            } catch (Throwable var8x) {
               var8.completeExceptionally(var8x);
            }
         });
         return var8;
      }
   }

   private CompletableFuture<Void>[] a(World var1, List<AsyncChunkCache$Rect> var2) {
      CompletableFuture[] var3 = new CompletableFuture[var2.size()];

      for (int var4 = 0; var4 < var2.size(); var4++) {
         AsyncChunkCache$Rect var5 = (AsyncChunkCache$Rect)var2.get(var4);
         int var6 = 0;

         for (int var7 = var5.aug; var7 <= var5.aui; var7++) {
            for (int var8 = var5.auh; var8 <= var5.auj; var8++) {
               CompletableFuture var9 = this.atA.putIfAbsent(new AsyncChunkCache$ChunkKey(var1.getUID(), var7, var8), new CompletableFuture<>());
               if (var9 == null || !var9.isDone()) {
                  var6++;
               }
            }
         }

         var3[var4] = var6 == 0 ? CompletableFuture.completedFuture(null) : this.b(var1, var5);
      }

      return var3;
   }

   private Path a(AsyncChunkCache$HPAPathRequest var1, AsyncChunkCache$SnapshotProvider var2) {
      HPAGraph var3 = var1.atY != null
         ? var1.atY
         : new HPAGraph(this.a(var2, var1.atX.getWorld()), var1.atX.getBlockX(), var1.atX.getBlockY(), var1.atX.getBlockZ());
      synchronized (var3) {
         var3.mL();
         var3.ab(var1.atX.getBlockX(), var1.atX.getBlockZ());
         var3.ab(var1.aua.getBlockX(), var1.aua.getBlockZ());
         Path var5 = (Path)var3.b(var1.atX, var1.aua);
         Messaging.d(atJ, var1.atX, atK, var1.aua);
         return var5;
      }
   }

   private Path a(AsyncChunkCache$PathRequest var1, AsyncChunkCache$SnapshotProvider var2) {
      VectorGoal var3 = new VectorGoal(var1.auf, (float)var1.aud.jd());
      return (Path)AStarMachine.jQ().a(var3, new VectorNode(var3, var1.aub, this.a(var2, var1.aub.getWorld()), var1.aud), var1.auc);
   }

   public void shutdown() {
      try {
         this.atD.shutdownNow();
      } catch (Throwable var3) {
      }

      try {
         if (this.aty != null) {
            this.aty.shutdownNow();
         }
      } catch (Throwable var2) {
      }

      this.atA.clear();
      this.atB.clear();
   }

   static {
      try {
         atF = MethodHandles.lookup().unreflect(World.class.getMethod(atM, int.class, int.class, int.class, int.class, boolean.class, Runnable.class));
      } catch (Throwable var2) {
      }

      try {
         atE = MethodHandles.lookup().unreflect(World.class.getMethod(atN, int.class, int.class, boolean.class, boolean.class));
      } catch (Throwable var1) {
      }
   }
}
