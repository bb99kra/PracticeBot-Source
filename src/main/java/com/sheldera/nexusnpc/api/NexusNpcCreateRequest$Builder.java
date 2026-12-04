/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.nexusnpc.api;

import com.sheldera.nexusnpc.api.NexusNpcCreateRequest;
import com.sheldera.practicebot.x.nL;
import java.util.Objects;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;

public final class NexusNpcCreateRequest$Builder {
    String abW;
    final EntityType aox;
    Location location;
    boolean aov = true;
    final String aoy;
    private static final /* synthetic */ String aoz;
    private static final /* synthetic */ String aoA;
    private static final /* synthetic */ String aoB;

    NexusNpcCreateRequest$Builder(String string, EntityType entityType) {
        this.aoy = Objects.requireNonNull(string, aoz);
        this.aox = Objects.requireNonNull(entityType, aoA);
        this.abW = string;
    }

    public NexusNpcCreateRequest iD() {
        return new NexusNpcCreateRequest(this);
    }

    public NexusNpcCreateRequest$Builder bq(String string) {
        this.abW = Objects.requireNonNull(string, aoB);
        return this;
    }

    public NexusNpcCreateRequest$Builder b(Location location) {
        this.location = location == null ? null : location.clone();
        return this;
    }

    public NexusNpcCreateRequest$Builder p(boolean bl2) {
        this.aov = bl2;
        return this;
    }

    static {
        aoz = nL.h("KJh+9SC9uLg=", -393610323);
        aoA = nL.h("JpMZq8kWrhHXeA==", -65253040);
        aoB = nL.h("ePEHQOT8UyFdxtE=", -845098958);
    }
}

