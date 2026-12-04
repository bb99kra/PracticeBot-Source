/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.npc;

import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.npc.NPCDataStore;
import com.sheldera.nexusnpc.api.npc.NPCRegistry;

public class MemoryNPCDataStore
implements NPCDataStore {
    private int aFf;

    @Override
    public void ah(NPC nPC) {
    }

    @Override
    public void c(Iterable<String> iterable) {
    }

    @Override
    public int a(NPCRegistry nPCRegistry) {
        return this.aFf++;
    }

    @Override
    public void b(NPCRegistry nPCRegistry) {
    }

    @Override
    public void nl() {
    }

    @Override
    public void nm() {
    }

    @Override
    public void nn() {
    }

    @Override
    public void ai(NPC nPC) {
    }

    @Override
    public void c(NPCRegistry nPCRegistry) {
    }
}

