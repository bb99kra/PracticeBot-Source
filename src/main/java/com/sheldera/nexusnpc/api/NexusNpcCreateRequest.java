/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.nexusnpc.api;

import com.sheldera.nexusnpc.api.NexusNpcCreateRequest$Builder;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;

public final class NexusNpcCreateRequest {
    private final String aos;
    private final EntityType aot;
    private final Location aou;
    private final boolean aov;
    private final String aow;

    NexusNpcCreateRequest(NexusNpcCreateRequest$Builder nexusNpcCreateRequest$Builder) {
        this.aow = nexusNpcCreateRequest$Builder.aoy;
        this.aos = nexusNpcCreateRequest$Builder.abW;
        this.aot = nexusNpcCreateRequest$Builder.aox;
        this.aou = nexusNpcCreateRequest$Builder.location == null ? null : nexusNpcCreateRequest$Builder.location.clone();
        this.aov = nexusNpcCreateRequest$Builder.aov;
    }

    public static NexusNpcCreateRequest$Builder a(String string, EntityType entityType) {
        return new NexusNpcCreateRequest$Builder(string, entityType);
    }

    public String iA() {
        return this.aos;
    }

    public EntityType iB() {
        return this.aot;
    }

    public Location getLocation() {
        return this.aou == null ? null : this.aou.clone();
    }

    public String iC() {
        return this.aow;
    }

    public boolean shouldSpawn() {
        return this.aov;
    }
}

