/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api;

import com.sheldera.nexusnpc.api.LocationLookup$TreeFactory;
import com.sheldera.nexusnpc.api.LocationLookup$TreeFactory$Node;
import com.sheldera.practicebot.x.ai;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.Future;

public abstract class LocationLookup$AsyncPhTreeLoader<K, V>
implements Runnable {
    private Future<Map<K, ai<V>>> anV;
    protected volatile Map<K, ai<V>> anW = new ConcurrentHashMap<K, ai<V>>();

    protected abstract Map<K, Collection<LocationLookup$TreeFactory.Node<V>>> hV();

    public Iterable<V> a(K k2, double d2, double[] dArray) {
        ai ai2 = this.anW.get(k2);
        if (ai2 == null) {
            return Collections.emptyList();
        }
        return () -> ai2.a(d2, dArray);
    }

    public Iterable<V> a(K k2, double[] dArray, double[] dArray2) {
        ai ai2 = this.anW.get(k2);
        if (ai2 == null) {
            return Collections.emptyList();
        }
        return () -> ai2.a(dArray, dArray2);
    }

    @Override
    public void run() {
        if (this.anV != null && this.anV.isDone()) {
            try {
                this.anW = this.anV.get();
            }
            catch (InterruptedException | ExecutionException exception) {
                exception.printStackTrace();
            }
            this.anV = null;
        }
        if (this.anV == null) {
            this.anV = ForkJoinPool.commonPool().submit(new LocationLookup$TreeFactory<K, V>(this.hV()));
        }
    }
}

