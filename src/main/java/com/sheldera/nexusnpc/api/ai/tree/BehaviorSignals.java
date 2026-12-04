/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.HashMultimap
 *  com.google.common.collect.Multimap
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorSignals$SignalListener;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Collection;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class BehaviorSignals {
    private final Map<UUID, Multimap<String, BehaviorSignals$SignalListener>> arX = new ConcurrentHashMap<UUID, Multimap<String, BehaviorSignals$SignalListener>>();

    public void ac(NPC nPC) {
        this.arX.remove(nPC.iE());
    }

    public void j(NPC nPC, String string) {
        this.d(nPC.iE(), string);
    }

    public void bt(String string) {
        for (Multimap<String, BehaviorSignals$SignalListener> multimap : this.arX.values()) {
            Collection collection = multimap.get((Object)string);
            if (collection == null) continue;
            for (BehaviorSignals$SignalListener behaviorSignals$SignalListener : collection) {
                behaviorSignals$SignalListener.signal();
            }
        }
    }

    public void d(UUID uUID, String string) {
        Multimap<String, BehaviorSignals$SignalListener> multimap = this.arX.get(uUID);
        if (multimap == null) {
            return;
        }
        Collection collection = multimap.get((Object)string);
        if (collection != null) {
            for (BehaviorSignals$SignalListener behaviorSignals$SignalListener : collection) {
                behaviorSignals$SignalListener.signal();
            }
        }
    }

    public void a(NPC nPC, String string, BehaviorSignals$SignalListener behaviorSignals$SignalListener) {
        this.arX.computeIfAbsent(nPC.iE(), uUID -> HashMultimap.create()).put((Object)string, (Object)behaviorSignals$SignalListener);
    }

    public void b(NPC nPC, String string, BehaviorSignals$SignalListener behaviorSignals$SignalListener) {
        Multimap<String, BehaviorSignals$SignalListener> multimap = this.arX.get(nPC.iE());
        if (multimap == null) {
            return;
        }
        Collection collection = multimap.get((Object)string);
        if (collection != null) {
            collection.remove(behaviorSignals$SignalListener);
        }
        if (multimap.isEmpty()) {
            this.arX.remove(nPC.iE());
        }
    }
}

