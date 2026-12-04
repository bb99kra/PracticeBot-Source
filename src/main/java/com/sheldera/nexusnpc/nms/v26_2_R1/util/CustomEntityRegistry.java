/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.HashBiMap
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.Lifecycle
 *  net.minecraft.core.DefaultedMappedRegistry
 *  net.minecraft.core.DefaultedRegistry
 *  net.minecraft.core.Holder
 *  net.minecraft.core.Holder$Reference
 *  net.minecraft.core.HolderGetter
 *  net.minecraft.core.HolderOwner
 *  net.minecraft.core.HolderSet$Named
 *  net.minecraft.core.IdMap
 *  net.minecraft.core.MappedRegistry
 *  net.minecraft.core.RegistrationInfo
 *  net.minecraft.core.Registry
 *  net.minecraft.core.Registry$PendingTags
 *  net.minecraft.resources.Identifier
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.tags.TagKey
 *  net.minecraft.tags.TagLoader$LoadResult
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityTypes
 */
package com.sheldera.nexusnpc.nms.v26_2_R1.util;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Lifecycle;
import com.sheldera.practicebot.x.lc;
import java.lang.invoke.MethodHandle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.core.DefaultedMappedRegistry;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderOwner;
import net.minecraft.core.HolderSet;
import net.minecraft.core.IdMap;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.RegistrationInfo;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.TagLoader;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;

public class CustomEntityRegistry
extends DefaultedMappedRegistry<EntityType<?>>
implements Supplier<MappedRegistry<EntityType<?>>> {
    private final Holder.Reference<EntityType<?>> bWy;
    private final BiMap<Identifier, Holder.Reference<EntityType<?>>> bWz = HashBiMap.create();
    private final BiMap<Holder.Reference<EntityType<?>>, Identifier> bWA = this.bWz.inverse();
    private final Map<EntityType, Integer> bWB = new HashMap<EntityType, Integer>();
    private final MappedRegistry<EntityType<?>> bWC;
    private static final MethodHandle bWD = lc.d(MappedRegistry.class, Lifecycle.class);
    private static final MethodHandle bWE = lc.d(MappedRegistry.class, ResourceKey.class);

    public CustomEntityRegistry(DefaultedRegistry<EntityType<?>> defaultedRegistry) {
        super(defaultedRegistry.getDefaultKey().getNamespace(), bWE.invoke(defaultedRegistry), bWD.invoke(defaultedRegistry), true);
        this.bWy = EntityTypes.PIG.builtInRegistryHolder();
        this.bWC = (MappedRegistry)defaultedRegistry;
    }

    public IdMap<Holder<EntityType<?>>> asHolderIdMap() {
        return this.bWC.asHolderIdMap();
    }

    public void bindAllTagsToEmpty() {
        this.bWC.bindAllTagsToEmpty();
    }

    public void bindTags(Map<TagKey<EntityType<?>>, List<Holder<EntityType<?>>>> map) {
        this.bWC.bindTags(map);
    }

    public EntityType byId(int n2) {
        return (EntityType)this.bWC.byId(n2);
    }

    public EntityType byIdOrThrow(int n2) {
        return (EntityType)this.bWC.byIdOrThrow(n2);
    }

    public boolean canSerializeIn(HolderOwner<EntityType<?>> holderOwner) {
        return this.bWC.canSerializeIn(holderOwner);
    }

    public boolean containsKey(Identifier identifier) {
        return this.bWC.containsKey(identifier);
    }

    public boolean containsKey(ResourceKey<EntityType<?>> resourceKey) {
        return this.bWC.containsKey(resourceKey);
    }

    public Holder.Reference<EntityType<?>> createIntrusiveHolder(EntityType<?> entityType) {
        return this.bWC.createIntrusiveHolder(entityType);
    }

    public HolderGetter<EntityType<?>> createRegistrationLookup() {
        return this.bWC.createRegistrationLookup();
    }

    public Set<Map.Entry<ResourceKey<EntityType<?>>, EntityType<?>>> entrySet() {
        return this.bWC.entrySet();
    }

    public Registry<EntityType<?>> freeze() {
        return this.bWC.freeze();
    }

    @Override
    public MappedRegistry<EntityType<?>> get() {
        return this.bWC;
    }

    public Optional<Holder.Reference<EntityType<?>>> get(Identifier identifier) {
        if (this.bWz.containsKey((Object)identifier)) {
            return Optional.ofNullable((Holder.Reference)this.bWz.get((Object)identifier));
        }
        return this.bWC.get(identifier);
    }

    public Optional<Holder.Reference<EntityType<?>>> get(ResourceKey<EntityType<?>> resourceKey) {
        return this.bWC.get(resourceKey);
    }

    public Optional<HolderSet.Named<EntityType<?>>> get(TagKey<EntityType<?>> tagKey) {
        return this.bWC.get(tagKey);
    }

    public Optional<Holder.Reference<EntityType<?>>> getAny() {
        return this.bWC.getAny();
    }

    public int getId(EntityType<?> entityType) {
        if (this.bWB.containsKey(entityType)) {
            return this.bWB.get(entityType);
        }
        return this.bWC.getId(entityType);
    }

    public Identifier getKey(EntityType<?> entityType) {
        return this.bWC.getKey(entityType);
    }

    public Optional<EntityType<?>> getOptional(Identifier identifier) {
        if (this.bWz.containsKey((Object)identifier)) {
            return Optional.ofNullable(this.getValue(identifier));
        }
        return this.bWC.getOptional(identifier);
    }

    public Optional<EntityType<?>> getOptional(ResourceKey<EntityType<?>> resourceKey) {
        return this.bWC.getOptional(resourceKey);
    }

    public Optional<Holder.Reference<EntityType<?>>> getRandom(RandomSource randomSource) {
        return this.bWC.getRandom(randomSource);
    }

    public Optional<ResourceKey<EntityType<?>>> getResourceKey(EntityType<?> entityType) {
        return this.bWC.getResourceKey(entityType);
    }

    public Stream<HolderSet.Named<EntityType<?>>> getTags() {
        return this.bWC.getTags();
    }

    public EntityType<?> getValue(Identifier identifier) {
        if (this.bWz.containsKey((Object)identifier)) {
            return (EntityType)((Holder.Reference)this.bWz.getOrDefault((Object)identifier, this.bWy)).value();
        }
        return (EntityType)this.bWC.getValue(identifier);
    }

    public EntityType<?> getValue(ResourceKey<EntityType<?>> resourceKey) {
        return (EntityType)this.bWC.getValue(resourceKey);
    }

    public Codec<Holder<EntityType<?>>> holderByNameCodec() {
        return this.bWC.holderByNameCodec();
    }

    public boolean isEmpty() {
        return this.bWC.isEmpty();
    }

    public Iterator<EntityType<?>> iterator() {
        return this.bWC.iterator();
    }

    public ResourceKey<? extends Registry<EntityType<?>>> key() {
        return this.bWC.key();
    }

    public Set<Identifier> keySet() {
        return this.bWC.keySet();
    }

    public Stream<Holder.Reference<EntityType<?>>> listElements() {
        return this.bWC.listElements();
    }

    public Stream<HolderSet.Named<EntityType<?>>> listTags() {
        return this.bWC.listTags();
    }

    public Registry.PendingTags<EntityType<?>> prepareTagReload(TagLoader.LoadResult<EntityType<?>> loadResult) {
        return this.bWC.prepareTagReload(loadResult);
    }

    public void put(int n2, Identifier identifier, EntityType entityType) {
        this.bWz.put((Object)identifier, (Object)entityType.builtInRegistryHolder());
        this.bWB.put(entityType, n2);
    }

    public Optional<RegistrationInfo> registrationInfo(ResourceKey<EntityType<?>> resourceKey) {
        return this.bWC.registrationInfo(resourceKey);
    }

    public Set<ResourceKey<EntityType<?>>> registryKeySet() {
        return this.bWC.registryKeySet();
    }

    public Lifecycle registryLifecycle() {
        return this.bWC.registryLifecycle();
    }

    public int size() {
        return this.bWC.size();
    }

    public String toString() {
        return this.bWC.toString();
    }

    public Holder<EntityType<?>> wrapAsHolder(EntityType<?> entityType) {
        return this.bWC.wrapAsHolder(entityType);
    }
}

