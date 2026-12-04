/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.npc;

import com.sheldera.nexusnpc.api.npc.NPC$Metadata;
import com.sheldera.nexusnpc.api.util.DataKey;

public interface MetadataStore {
    public MetadataStore no();

    default public <T> T a(NPC$Metadata nPC$Metadata) {
        return this.l1(nPC$Metadata.getKey());
    }

    default public <T> T a(NPC$Metadata nPC$Metadata, T t2) {
        return this.b(nPC$Metadata.getKey(), t2);
    }

    public <T> T l1(String var1);

    public <T> T b(String var1, T var2);

    default public boolean b(NPC$Metadata nPC$Metadata) {
        return this.has(nPC$Metadata.getKey());
    }

    public boolean has(String var1);

    public void a(DataKey var1);

    default public void c(NPC$Metadata nPC$Metadata) {
        this.n0(nPC$Metadata.getKey());
    }

    public void n0(String var1);

    public void b(DataKey var1);

    default public void b(NPC$Metadata nPC$Metadata, Object object) {
        this.a(nPC$Metadata.getKey(), object);
    }

    public void a(String var1, Object var2);

    default public void c(NPC$Metadata nPC$Metadata, Object object) {
        this.f(nPC$Metadata.getKey(), object);
    }

    public void f(String var1, Object var2);

    public int size();

    default public long hl() {
        return Long.MIN_VALUE;
    }
}

