/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.DynamicOps
 *  net.minecraft.core.HolderLookup$Provider
 *  net.minecraft.core.HolderLookup$RegistryLookup
 *  net.minecraft.core.Registry
 *  net.minecraft.resources.RegistryOps
 *  net.minecraft.resources.ResourceKey
 */
package com.sheldera.practicebot.x;

import com.mojang.serialization.DynamicOps;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;

class nf
implements HolderLookup.Provider {
    nf() {
    }

    public <V> RegistryOps<V> createSerializationContext(DynamicOps<V> dynamicOps) {
        return null;
    }

    public Stream<ResourceKey<? extends Registry<?>>> listRegistryKeys() {
        return Stream.empty();
    }

    public <T> Optional<? extends HolderLookup.RegistryLookup<T>> lookup(ResourceKey<? extends Registry<? extends T>> resourceKey) {
        return Optional.empty();
    }
}

