/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.event.player.PlayerJoinEvent
 */
package com.sheldera.nexusnpc.api;

import com.sheldera.practicebot.x.nL;
import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.event.player.PlayerJoinEvent;

public class LocationLookup$PerPlayerMetadata<T> {
    final BiConsumer<LocationLookup$PerPlayerMetadata<T>, PlayerJoinEvent> anX;
    final Map<UUID, Map<String, T>> anY = new ConcurrentHashMap<UUID, Map<String, T>>();
    private static final /* synthetic */ String anZ;

    public LocationLookup$PerPlayerMetadata(BiConsumer<LocationLookup$PerPlayerMetadata<T>, PlayerJoinEvent> biConsumer) {
        this.anX = biConsumer;
    }

    public T a(UUID uUID, String string) {
        return (T)this.anY.getOrDefault(uUID, Collections.emptyMap()).get(string);
    }

    public boolean b(UUID uUID, String string) {
        return this.anY.getOrDefault(uUID, Collections.emptyMap()).containsKey(string);
    }

    public boolean c(UUID uUID, String string) {
        return this.anY.getOrDefault(uUID, Collections.emptyMap()).remove(string) != null;
    }

    public void bm(String string) {
        for (Map<String, T> map : this.anY.values()) {
            map.remove(string);
        }
    }

    public void a(UUID uUID2, String string, T t2) {
        if (t2 instanceof Location || t2 instanceof World) {
            throw new IllegalArgumentException(anZ);
        }
        this.anY.computeIfAbsent(uUID2, uUID -> new ConcurrentHashMap()).put(string, t2);
    }

    static {
        anZ = nL.h("SJcovtzjtwuKgREsPhw=", 1865946785);
    }
}

