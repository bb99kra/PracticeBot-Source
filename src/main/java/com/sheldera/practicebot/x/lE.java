/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.DynamicOps
 *  net.minecraft.core.HolderLookup$a
 *  net.minecraft.core.HolderLookup$b
 *  net.minecraft.core.IRegistry
 *  net.minecraft.resources.RegistryOps
 *  net.minecraft.resources.ResourceKey
 */
package com.sheldera.practicebot.x;

import com.mojang.serialization.DynamicOps;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.IRegistry;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;

class lE
implements HolderLookup.a {
    lE() {
    }

    public <V> RegistryOps<V> a(DynamicOps<V> dynamicOps) {
        return null;
    }

    public Stream<ResourceKey<? extends IRegistry<?>>> b() {
        return Stream.empty();
    }

    public <T> Optional<? extends HolderLookup.b<T>> a(ResourceKey<? extends IRegistry<? extends T>> resourceKey) {
        return Optional.empty();
    }
}

