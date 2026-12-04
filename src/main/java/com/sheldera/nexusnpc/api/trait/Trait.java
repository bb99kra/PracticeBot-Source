/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.event.Listener
 */
package com.sheldera.nexusnpc.api.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.event.DespawnReason;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.RemoveReason;
import com.sheldera.nexusnpc.api.util.DataKey;
import com.sheldera.practicebot.x.nL;
import java.util.Locale;
import org.bukkit.event.Listener;

public abstract class Trait
implements Runnable,
Listener {
    private final String name;
    public NPC npc = null;
    private boolean runImplemented = true;
    private final int traitId;
    private static final /* synthetic */ String $e$0;

    public Trait(String string) {
        this.name = string.toLowerCase(Locale.ROOT);
        this.traitId = NexusCoreAPI.iq().w(this.getClass());
    }

    public final String getName() {
        return this.name;
    }

    public final NPC getNPC() {
        return this.npc;
    }

    public int getTraitId() {
        return this.traitId;
    }

    public boolean isRunImplemented() {
        this.run();
        return this.runImplemented;
    }

    public void linkToNPC(NPC nPC) {
        if (this.npc != null) {
            throw new IllegalArgumentException($e$0);
        }
        this.npc = nPC;
        this.onAttach();
    }

    public void load(DataKey dataKey) {
    }

    public void onAttach() {
    }

    public void onCopy() {
    }

    public void onDespawn() {
    }

    public void onDespawn(DespawnReason despawnReason) {
        this.onDespawn();
    }

    public void onPreSpawn() {
    }

    public void onRemove() {
    }

    public void onRemove(RemoveReason removeReason) {
        this.onRemove();
    }

    public void onSpawn() {
    }

    @Override
    public void run() {
        this.runImplemented = false;
    }

    public void save(DataKey dataKey) {
    }

    static {
        $e$0 = nL.h("9EXLwLzmmfKJL9eVS7fMXD7EHZBkVv1T", -737105304);
    }
}

