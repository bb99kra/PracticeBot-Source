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
 */
package com.sheldera.nexusnpc.nms.v26_1_R1.util;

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

public class CustomEntityRegistry
extends DefaultedMappedRegistry<EntityType<?>>
implements Supplier<MappedRegistry<EntityType<?>>> {
    private final Holder.Reference<EntityType<?>> bSp;
    private final BiMap<Identifier, Holder.Reference<EntityType<?>>> bSq = HashBiMap.create();
    private final BiMap<Holder.Reference<EntityType<?>>, Identifier> bSr = this.bSq.inverse();
    private final Map<EntityType, Integer> bSs = new HashMap<EntityType, Integer>();
    private final MappedRegistry<EntityType<?>> bSt;
    private static final MethodHandle bSu = lc.d(MappedRegistry.class, Lifecycle.class);
    private static final MethodHandle bSv = lc.d(MappedRegistry.class, ResourceKey.class);

    public CustomEntityRegistry(DefaultedRegistry<EntityType<?>> defaultedRegistry) {
        super(defaultedRegistry.getDefaultKey().getNamespace(), bSv.invoke(defaultedRegistry), bSu.invoke(defaultedRegistry), true);
        this.bSp = EntityType.PIG.builtInRegistryHolder();
        this.bSt = (MappedRegistry)defaultedRegistry;
    }

    public IdMap<Holder<EntityType<?>>> asHolderIdMap() {
        return this.bSt.asHolderIdMap();
    }

    public void bindAllTagsToEmpty() {
        this.bSt.bindAllTagsToEmpty();
    }

    public void bindTags(Map<TagKey<EntityType<?>>, List<Holder<EntityType<?>>>> map) {
        this.bSt.bindTags(map);
    }

    public EntityType byId(int n2) {
        return (EntityType)this.bSt.byId(n2);
    }

    public EntityType byIdOrThrow(int n2) {
        return (EntityType)this.bSt.byIdOrThrow(n2);
    }

    public boolean canSerializeIn(HolderOwner<EntityType<?>> holderOwner) {
        return this.bSt.canSerializeIn(holderOwner);
    }

    public boolean containsKey(Identifier identifier) {
        return this.bSt.containsKey(identifier);
    }

    public boolean containsKey(ResourceKey<EntityType<?>> resourceKey) {
        return this.bSt.containsKey(resourceKey);
    }

    public Holder.Reference<EntityType<?>> createIntrusiveHolder(EntityType<?> entityType) {
        return this.bSt.createIntrusiveHolder(entityType);
    }

    public HolderGetter<EntityType<?>> createRegistrationLookup() {
        return this.bSt.createRegistrationLookup();
    }

    public Set<Map.Entry<ResourceKey<EntityType<?>>, EntityType<?>>> entrySet() {
        return this.bSt.entrySet();
    }

    public Registry<EntityType<?>> freeze() {
        return this.bSt.freeze();
    }

    @Override
    public MappedRegistry<EntityType<?>> get() {
        return this.bSt;
    }

    public Optional<Holder.Reference<EntityType<?>>> get(Identifier identifier) {
        if (this.bSq.containsKey((Object)identifier)) {
            return Optional.ofNullable((Holder.Reference)this.bSq.get((Object)identifier));
        }
        return this.bSt.get(identifier);
    }

    public Optional<Holder.Reference<EntityType<?>>> get(ResourceKey<EntityType<?>> resourceKey) {
        return this.bSt.get(resourceKey);
    }

    public Optional<HolderSet.Named<EntityType<?>>> get(TagKey<EntityType<?>> tagKey) {
        return this.bSt.get(tagKey);
    }

    public Optional<Holder.Reference<EntityType<?>>> getAny() {
        return this.bSt.getAny();
    }

    public int getId(EntityType<?> entityType) {
        if (this.bSs.containsKey(entityType)) {
            return this.bSs.get(entityType);
        }
        return this.bSt.getId(entityType);
    }

    public Identifier getKey(EntityType<?> entityType) {
        return this.bSt.getKey(entityType);
    }

    public Optional<EntityType<?>> getOptional(Identifier identifier) {
        if (this.bSq.containsKey((Object)identifier)) {
            return Optional.ofNullable(this.getValue(identifier));
        }
        return this.bSt.getOptional(identifier);
    }

    public Optional<EntityType<?>> getOptional(ResourceKey<EntityType<?>> resourceKey) {
        return this.bSt.getOptional(resourceKey);
    }

    public Optional<Holder.Reference<EntityType<?>>> getRandom(RandomSource randomSource) {
        return this.bSt.getRandom(randomSource);
    }

    public Optional<ResourceKey<EntityType<?>>> getResourceKey(EntityType<?> entityType) {
        return this.bSt.getResourceKey(entityType);
    }

    public Stream<HolderSet.Named<EntityType<?>>> getTags() {
        return this.bSt.getTags();
    }

    public EntityType<?> getValue(Identifier identifier) {
        if (this.bSq.containsKey((Object)identifier)) {
            return (EntityType)((Holder.Reference)this.bSq.getOrDefault((Object)identifier, this.bSp)).value();
        }
        return (EntityType)this.bSt.getValue(identifier);
    }

    public EntityType<?> getValue(ResourceKey<EntityType<?>> resourceKey) {
        return (EntityType)this.bSt.getValue(resourceKey);
    }

    public Codec<Holder<EntityType<?>>> holderByNameCodec() {
        return this.bSt.holderByNameCodec();
    }

    public boolean isEmpty() {
        return this.bSt.isEmpty();
    }

    public Iterator<EntityType<?>> iterator() {
        return this.bSt.iterator();
    }

    public ResourceKey<? extends Registry<EntityType<?>>> key() {
        return this.bSt.key();
    }

    public Set<Identifier> keySet() {
        return this.bSt.keySet();
    }

    public Stream<Holder.Reference<EntityType<?>>> listElements() {
        return this.bSt.listElements();
    }

    public Stream<HolderSet.Named<EntityType<?>>> listTags() {
        return this.bSt.listTags();
    }

    public Registry.PendingTags<EntityType<?>> prepareTagReload(TagLoader.LoadResult<EntityType<?>> loadResult) {
        return this.bSt.prepareTagReload(loadResult);
    }

    public void put(int n2, Identifier identifier, EntityType entityType) {
        this.bSq.put((Object)identifier, (Object)entityType.builtInRegistryHolder());
        this.bSs.put(entityType, n2);
    }

    public Optional<RegistrationInfo> registrationInfo(ResourceKey<EntityType<?>> resourceKey) {
        return this.bSt.registrationInfo(resourceKey);
    }

    public Set<ResourceKey<EntityType<?>>> registryKeySet() {
        return this.bSt.registryKeySet();
    }

    public Lifecycle registryLifecycle() {
        return this.bSt.registryLifecycle();
    }

    public int size() {
        return this.bSt.size();
    }

    public String toString() {
        return this.bSt.toString();
    }

    public Holder<EntityType<?>> wrapAsHolder(EntityType<?> entityType) {
        return this.bSt.wrapAsHolder(entityType);
    }
}

