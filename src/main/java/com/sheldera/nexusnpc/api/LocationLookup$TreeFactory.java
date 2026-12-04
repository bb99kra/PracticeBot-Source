/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api;

import com.sheldera.nexusnpc.api.LocationLookup$TreeFactory$Node;
import com.sheldera.practicebot.x.ai;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

final class LocationLookup$TreeFactory<K, V>
implements Callable<Map<K, ai<V>>> {
    private final Map<K, Collection<LocationLookup$TreeFactory$Node<V>>> aod;

    public LocationLookup$TreeFactory(Map<K, Collection<LocationLookup$TreeFactory$Node<V>>> map) {
        this.aod = map;
    }

    public Map<K, ai<V>> hW() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry<K, Collection<LocationLookup$TreeFactory$Node<V>>> entry : this.aod.entrySet()) {
            ai ai2 = ai.g(3);
            for (LocationLookup$TreeFactory$Node<V> locationLookup$TreeFactory$Node : entry.getValue()) {
                ai2.b(locationLookup$TreeFactory$Node.aoe, locationLookup$TreeFactory$Node.aof);
            }
            concurrentHashMap.put(entry.getKey(), ai2);
        }
        return concurrentHashMap;
    }

    @Override
    public /* synthetic */ Object call() {
        return this.hW();
    }
}

