/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.bukkit.Bukkit
 *  org.bukkit.Chunk
 *  org.bukkit.ChunkSnapshot
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.google.common.collect.ImmutableList;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.astar.AStarMachine;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache$1;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache$ChunkFutureRequest;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache$ChunkKey;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache$HPAPathRequest;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache$PathRequest;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache$Rect;
import com.sheldera.nexusnpc.api.astar.pathfinder.AsyncChunkCache$SnapshotProvider;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorGoal;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorNode;
import com.sheldera.nexusnpc.api.hpastar.HPAGraph;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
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
    private final Map<AsyncChunkCache$ChunkKey, CompletableFuture<ChunkSnapshot>> atA = new ConcurrentHashMap<AsyncChunkCache$ChunkKey, CompletableFuture<ChunkSnapshot>>();
    private final Map<AsyncChunkCache$ChunkKey, Long> atB = new ConcurrentHashMap<AsyncChunkCache$ChunkKey, Long>();
    private final long atC;
    private final ForkJoinPool atD;
    private static MethodHandle atE;
    private static MethodHandle atF;
    private static final /* synthetic */ String atG;
    private static final /* synthetic */ String atH;
    private static final /* synthetic */ String atI;
    private static final /* synthetic */ String atJ;
    private static final /* synthetic */ String atK;
    private static final /* synthetic */ String atL;
    private static final /* synthetic */ String atM;
    private static final /* synthetic */ String atN;

    public AsyncChunkCache(Plugin plugin, int n2, long l2) {
        this.atz = plugin;
        this.atD = new ForkJoinPool(Math.min(Runtime.getRuntime().availableProcessors(), n2));
        this.atC = l2;
        if (l2 > 0L) {
            this.aty = Executors.newSingleThreadScheduledExecutor(runnable -> new Thread(runnable, atL));
            this.aty.scheduleAtFixedRate(this::jZ, l2, l2, TimeUnit.MILLISECONDS);
        } else {
            this.aty = null;
        }
    }

    private CompletableFuture<Path> a(CompletableFuture<Path> completableFuture) {
        CompletableFuture<Path> completableFuture2 = new CompletableFuture<Path>();
        completableFuture.whenComplete((path, throwable) -> {
            Runnable runnable = () -> {
                if (throwable != null) {
                    completableFuture2.completeExceptionally((Throwable)throwable);
                } else {
                    completableFuture2.complete((Path)path);
                }
            };
            if (Bukkit.isPrimaryThread()) {
                runnable.run();
            } else {
                NexusCoreAPI.in().i(runnable);
            }
        });
        return completableFuture2;
    }

    private BlockSource a(AsyncChunkCache$SnapshotProvider asyncChunkCache$SnapshotProvider, World world) {
        return new AsyncChunkCache$1(this, asyncChunkCache$SnapshotProvider, world);
    }

    private void jZ() {
        long l2 = System.currentTimeMillis();
        for (Map.Entry<AsyncChunkCache$ChunkKey, CompletableFuture<ChunkSnapshot>> entry : this.atA.entrySet()) {
            AsyncChunkCache$ChunkKey asyncChunkCache$ChunkKey = entry.getKey();
            CompletableFuture<ChunkSnapshot> completableFuture = entry.getValue();
            if (completableFuture == null || !completableFuture.isDone()) continue;
            if (completableFuture.isCompletedExceptionally()) {
                this.atA.remove(asyncChunkCache$ChunkKey, completableFuture);
                this.atB.remove(asyncChunkCache$ChunkKey);
                continue;
            }
            Long l3 = this.atB.get(asyncChunkCache$ChunkKey);
            if (l3 != null && l2 <= l3) continue;
            this.atA.remove(asyncChunkCache$ChunkKey, completableFuture);
            this.atB.remove(asyncChunkCache$ChunkKey);
        }
    }

    CompletableFuture<ChunkSnapshot> a(World world, int n2, int n3) {
        AsyncChunkCache$ChunkKey asyncChunkCache$ChunkKey = new AsyncChunkCache$ChunkKey(world.getUID(), n2, n3);
        CompletableFuture<ChunkSnapshot> completableFuture = this.atA.get(asyncChunkCache$ChunkKey);
        if (completableFuture != null) {
            return completableFuture;
        }
        CompletableFuture<ChunkSnapshot> completableFuture2 = new CompletableFuture<ChunkSnapshot>();
        CompletableFuture<ChunkSnapshot> completableFuture3 = this.atA.putIfAbsent(asyncChunkCache$ChunkKey, completableFuture2);
        if (completableFuture3 != null) {
            return completableFuture3;
        }
        Messaging.d(atG, world, n2, n3);
        if (atE != null) {
            CompletableFuture completableFuture4;
            try {
                completableFuture4 = atE.invoke(world, n2, n3, true, false);
            }
            catch (Throwable throwable2) {
                completableFuture2.completeExceptionally(throwable2.getCause() != null ? throwable2.getCause() : throwable2);
                return completableFuture2;
            }
            completableFuture4.whenComplete((chunk, throwable) -> {
                if (throwable != null) {
                    completableFuture2.completeExceptionally((Throwable)throwable);
                    return;
                }
                try {
                    this.atB.put(asyncChunkCache$ChunkKey, System.currentTimeMillis() + this.atC);
                    completableFuture2.complete(chunk.getChunkSnapshot());
                }
                catch (Throwable throwable2) {
                    completableFuture2.completeExceptionally(throwable2);
                }
            });
        } else {
            NexusCoreAPI.in().a(world, n2, n3, () -> {
                try {
                    this.atB.put(asyncChunkCache$ChunkKey, System.currentTimeMillis() + this.atC);
                    completableFuture2.complete(world.getChunkAt(n2, n3).getChunkSnapshot());
                }
                catch (Throwable throwable) {
                    completableFuture2.completeExceptionally(throwable);
                }
            });
        }
        return completableFuture2;
    }

    public CompletableFuture<Path> a(AsyncChunkCache$HPAPathRequest asyncChunkCache$HPAPathRequest) {
        CompletableFuture<Void>[] completableFutureArray = this.a(asyncChunkCache$HPAPathRequest.atX.getWorld(), this.a(asyncChunkCache$HPAPathRequest.atX, asyncChunkCache$HPAPathRequest.aua, asyncChunkCache$HPAPathRequest.atZ));
        CompletionStage completionStage = CompletableFuture.allOf(completableFutureArray).thenCompose(void_ -> CompletableFuture.supplyAsync(() -> this.a(asyncChunkCache$HPAPathRequest, new AsyncChunkCache$SnapshotProvider(this, asyncChunkCache$HPAPathRequest.atX.getWorld())), this.atD));
        return this.a((CompletableFuture<Path>)completionStage);
    }

    public CompletableFuture<Path> a(AsyncChunkCache$PathRequest asyncChunkCache$PathRequest) {
        CompletableFuture<Void>[] completableFutureArray = this.a(asyncChunkCache$PathRequest.aub.getWorld(), this.a(asyncChunkCache$PathRequest.aub, asyncChunkCache$PathRequest.auf, asyncChunkCache$PathRequest.aue));
        CompletionStage completionStage = CompletableFuture.allOf(completableFutureArray).thenCompose(void_ -> CompletableFuture.supplyAsync(() -> this.a(asyncChunkCache$PathRequest, new AsyncChunkCache$SnapshotProvider(this, asyncChunkCache$PathRequest.aub.getWorld())), this.atD));
        return this.a((CompletableFuture<Path>)completionStage);
    }

    private List<AsyncChunkCache$Rect> a(Location location, Location location2, int n2) {
        AsyncChunkCache$Rect asyncChunkCache$Rect;
        AsyncChunkCache$Rect asyncChunkCache$Rect2 = new AsyncChunkCache$Rect((location.getBlockX() >> 4) - n2, (location.getBlockZ() >> 4) - n2, (location.getBlockX() >> 4) + n2, (location.getBlockZ() >> 4) + n2);
        if (asyncChunkCache$Rect2.a(asyncChunkCache$Rect = new AsyncChunkCache$Rect((location2.getBlockX() >> 4) - n2, (location2.getBlockZ() >> 4) - n2, (location2.getBlockX() >> 4) + n2, (location2.getBlockZ() >> 4) + n2))) {
            AsyncChunkCache$Rect asyncChunkCache$Rect3 = new AsyncChunkCache$Rect(Math.min(asyncChunkCache$Rect2.aug, asyncChunkCache$Rect.aug), Math.min(asyncChunkCache$Rect2.auh, asyncChunkCache$Rect.auh), Math.max(asyncChunkCache$Rect2.aui, asyncChunkCache$Rect.aui), Math.max(asyncChunkCache$Rect2.auj, asyncChunkCache$Rect.auj));
            return ImmutableList.of((Object)asyncChunkCache$Rect3);
        }
        return ImmutableList.of((Object)asyncChunkCache$Rect2, (Object)asyncChunkCache$Rect);
    }

    private CompletableFuture<Void> a(World world, AsyncChunkCache$Rect asyncChunkCache$Rect) {
        ArrayList<AsyncChunkCache$ChunkFutureRequest> arrayList = new ArrayList<AsyncChunkCache$ChunkFutureRequest>();
        for (int i2 = asyncChunkCache$Rect.aug; i2 <= asyncChunkCache$Rect.aui; ++i2) {
            for (int i3 = asyncChunkCache$Rect.auh; i3 <= asyncChunkCache$Rect.auj; ++i3) {
                AsyncChunkCache$ChunkKey asyncChunkCache$ChunkKey = new AsyncChunkCache$ChunkKey(world.getUID(), i2, i3);
                CompletableFuture<ChunkSnapshot> completableFuture = this.atA.get(asyncChunkCache$ChunkKey);
                if (completableFuture != null && completableFuture.isDone()) continue;
                try {
                    CompletableFuture completableFuture2 = atE.invoke(world, i2, i3, true, false);
                    arrayList.add(new AsyncChunkCache$ChunkFutureRequest(completableFuture2, asyncChunkCache$ChunkKey));
                    continue;
                }
                catch (Throwable throwable2) {
                    if (completableFuture == null || completableFuture.isDone()) continue;
                    completableFuture.completeExceptionally(throwable2.getCause() != null ? throwable2.getCause() : throwable2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return CompletableFuture.completedFuture(null);
        }
        Messaging.d(atH, world, asyncChunkCache$Rect);
        CompletableFuture<Void> completableFuture = CompletableFuture.allOf(arrayList.toArray(new CompletableFuture[0]));
        CompletableFuture<Void> completableFuture3 = new CompletableFuture<Void>();
        completableFuture.whenComplete((void_, throwable) -> {
            for (AsyncChunkCache$ChunkFutureRequest asyncChunkCache$ChunkFutureRequest : arrayList) {
                CompletableFuture<ChunkSnapshot> completableFuture2 = this.atA.get(asyncChunkCache$ChunkFutureRequest.atR);
                if (completableFuture2 == null || completableFuture2.isDone()) continue;
                try {
                    Chunk chunk = asyncChunkCache$ChunkFutureRequest.atQ.join();
                    this.atB.put(asyncChunkCache$ChunkFutureRequest.atR, System.currentTimeMillis() + this.atC);
                    completableFuture2.complete(chunk.getChunkSnapshot());
                }
                catch (CompletionException completionException) {
                    Throwable throwable2 = completionException.getCause() != null ? completionException.getCause() : completionException;
                    completableFuture2.completeExceptionally(throwable2);
                }
                catch (Throwable throwable3) {
                    completableFuture2.completeExceptionally(throwable3);
                }
            }
            completableFuture3.complete(null);
        });
        return completableFuture3;
    }

    private CompletableFuture<Void> b(World world, AsyncChunkCache$Rect asyncChunkCache$Rect) {
        CompletableFuture<Void> completableFuture;
        Messaging.d(atI, world, asyncChunkCache$Rect);
        if (atF != null) {
            completableFuture = new CompletableFuture<Void>();
            Runnable runnable = () -> {
                for (int i2 = asyncChunkCache$Rect.aug; i2 <= asyncChunkCache$Rect.aui; ++i2) {
                    for (int i3 = asyncChunkCache$Rect.auh; i3 <= asyncChunkCache$Rect.auj; ++i3) {
                        AsyncChunkCache$ChunkKey asyncChunkCache$ChunkKey = new AsyncChunkCache$ChunkKey(world.getUID(), i2, i3);
                        CompletableFuture<ChunkSnapshot> completableFuture2 = this.atA.get(asyncChunkCache$ChunkKey);
                        if (completableFuture2 == null || completableFuture2.isDone()) continue;
                        this.atB.put(asyncChunkCache$ChunkKey, System.currentTimeMillis() + this.atC);
                        completableFuture2.complete(world.getChunkAt(i2, i3).getChunkSnapshot());
                    }
                }
                completableFuture.complete(null);
            };
            try {
                atF.invoke(world, asyncChunkCache$Rect.aug, asyncChunkCache$Rect.auh, asyncChunkCache$Rect.aui, asyncChunkCache$Rect.auj, false, runnable);
                return completableFuture;
            }
            catch (Throwable throwable2) {
                throwable2.printStackTrace();
            }
        }
        if (atE != null) {
            completableFuture = new CompletableFuture();
            try {
                this.a(world, asyncChunkCache$Rect).whenComplete((void_, throwable) -> {
                    if (throwable != null) {
                        completableFuture.completeExceptionally((Throwable)throwable);
                    } else {
                        completableFuture.complete(null);
                    }
                });
            }
            catch (Throwable throwable3) {
                completableFuture.completeExceptionally(throwable3);
            }
            return completableFuture;
        }
        completableFuture = new CompletableFuture();
        NexusCoreAPI.in().a(world, asyncChunkCache$Rect.aug, asyncChunkCache$Rect.auj, () -> {
            try {
                for (int i2 = asyncChunkCache$Rect.aug; i2 <= asyncChunkCache$Rect.aui; ++i2) {
                    for (int i3 = asyncChunkCache$Rect.auh; i3 <= asyncChunkCache$Rect.auj; ++i3) {
                        AsyncChunkCache$ChunkKey asyncChunkCache$ChunkKey = new AsyncChunkCache$ChunkKey(world.getUID(), i2, i3);
                        CompletableFuture<ChunkSnapshot> completableFuture2 = this.atA.get(asyncChunkCache$ChunkKey);
                        if (completableFuture2 == null || completableFuture2.isDone()) continue;
                        this.atB.put(asyncChunkCache$ChunkKey, System.currentTimeMillis());
                        completableFuture2.complete(world.getChunkAt(i2, i3).getChunkSnapshot());
                    }
                }
                completableFuture.complete(null);
            }
            catch (Throwable throwable) {
                completableFuture.completeExceptionally(throwable);
            }
        });
        return completableFuture;
    }

    private CompletableFuture<Void>[] a(World world, List<AsyncChunkCache$Rect> list) {
        CompletableFuture[] completableFutureArray = new CompletableFuture[list.size()];
        for (int i2 = 0; i2 < list.size(); ++i2) {
            AsyncChunkCache$Rect asyncChunkCache$Rect = list.get(i2);
            int n2 = 0;
            for (int i3 = asyncChunkCache$Rect.aug; i3 <= asyncChunkCache$Rect.aui; ++i3) {
                for (int i4 = asyncChunkCache$Rect.auh; i4 <= asyncChunkCache$Rect.auj; ++i4) {
                    CompletableFuture completableFuture = this.atA.putIfAbsent(new AsyncChunkCache$ChunkKey(world.getUID(), i3, i4), new CompletableFuture());
                    if (completableFuture != null && completableFuture.isDone()) continue;
                    ++n2;
                }
            }
            completableFutureArray[i2] = n2 == 0 ? CompletableFuture.completedFuture(null) : this.b(world, asyncChunkCache$Rect);
        }
        return completableFutureArray;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private Path a(AsyncChunkCache$HPAPathRequest asyncChunkCache$HPAPathRequest, AsyncChunkCache$SnapshotProvider asyncChunkCache$SnapshotProvider) {
        HPAGraph hPAGraph;
        HPAGraph hPAGraph2 = hPAGraph = asyncChunkCache$HPAPathRequest.atY != null ? asyncChunkCache$HPAPathRequest.atY : new HPAGraph(this.a(asyncChunkCache$SnapshotProvider, asyncChunkCache$HPAPathRequest.atX.getWorld()), asyncChunkCache$HPAPathRequest.atX.getBlockX(), asyncChunkCache$HPAPathRequest.atX.getBlockY(), asyncChunkCache$HPAPathRequest.atX.getBlockZ());
        synchronized (hPAGraph2) {
            hPAGraph.mL();
            hPAGraph.ab(asyncChunkCache$HPAPathRequest.atX.getBlockX(), asyncChunkCache$HPAPathRequest.atX.getBlockZ());
            hPAGraph.ab(asyncChunkCache$HPAPathRequest.aua.getBlockX(), asyncChunkCache$HPAPathRequest.aua.getBlockZ());
            Path path = (Path)hPAGraph.b(asyncChunkCache$HPAPathRequest.atX, asyncChunkCache$HPAPathRequest.aua);
            Messaging.d(atJ, asyncChunkCache$HPAPathRequest.atX, atK, asyncChunkCache$HPAPathRequest.aua);
            return path;
        }
    }

    private Path a(AsyncChunkCache$PathRequest asyncChunkCache$PathRequest, AsyncChunkCache$SnapshotProvider asyncChunkCache$SnapshotProvider) {
        VectorGoal vectorGoal = new VectorGoal(asyncChunkCache$PathRequest.auf, (float)asyncChunkCache$PathRequest.aud.jd());
        return (Path)AStarMachine.jQ().a(vectorGoal, new VectorNode(vectorGoal, asyncChunkCache$PathRequest.aub, this.a(asyncChunkCache$SnapshotProvider, asyncChunkCache$PathRequest.aub.getWorld()), asyncChunkCache$PathRequest.aud), asyncChunkCache$PathRequest.auc);
    }

    public void shutdown() {
        try {
            this.atD.shutdownNow();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            if (this.aty != null) {
                this.aty.shutdownNow();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        this.atA.clear();
        this.atB.clear();
    }

    static {
        atG = nL.h("mLFIsqHrS5LpTUEsSj+Aewz72X986+OdGdTACtLasg==", 1549196317);
        atH = nL.h("/fwDaUW7i0dPU6i28K+16iOqRCiMggXmQzeF7dEuA0w=", -426098255);
        atI = nL.h("ar7BoPTP+pgupic88H3ExPJeJeuewOVD0GnDgU6fP8fLC2f/r4NX7vc=", 1399474949);
        atJ = nL.h("CMEKNb4kGmWMmx1mgJwws6c9Ezi1g3GE", 1359943645);
        atK = nL.h("XbY=", -874548848);
        atL = nL.h("/2fDf+HFomQHlhYmBtTLTAA5Gx6MjY3UBfqm21bnh4hmr6DBKdusUsYt82n9sVg=", 1891907606);
        atM = nL.h("kZzhwdvTkhYlhfxLIef/ig==", -790511377);
        atN = nL.h("p41J/HpLshCXclWMn/AH", -126889798);
        try {
            atF = MethodHandles.lookup().unreflect(World.class.getMethod(atM, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Boolean.TYPE, Runnable.class));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            atE = MethodHandles.lookup().unreflect(World.class.getMethod(atN, Integer.TYPE, Integer.TYPE, Boolean.TYPE, Boolean.TYPE));
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }
}

