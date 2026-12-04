/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.HashBiMap
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.Lifecycle
 *  net.minecraft.core.DefaultedMappedRegistry
 *  net.minecraft.core.Holder
 *  net.minecraft.core.Holder$c
 *  net.minecraft.core.HolderGetter
 *  net.minecraft.core.HolderOwner
 *  net.minecraft.core.HolderSet$Named
 *  net.minecraft.core.IRegistry
 *  net.minecraft.core.IRegistry$a
 *  net.minecraft.core.RegistrationInfo
 *  net.minecraft.core.Registry
 *  net.minecraft.core.RegistryBlocks
 *  net.minecraft.core.RegistryMaterials
 *  net.minecraft.resources.MinecraftKey
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.tags.TagDataPack$c
 *  net.minecraft.tags.TagKey
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.entity.EntityTypes
 */
package com.sheldera.nexusnpc.nms.v1_21_R7.util;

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
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderOwner;
import net.minecraft.core.HolderSet;
import net.minecraft.core.IRegistry;
import net.minecraft.core.RegistrationInfo;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryBlocks;
import net.minecraft.core.RegistryMaterials;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagDataPack;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityTypes;

public class CustomEntityRegistry
extends DefaultedMappedRegistry<EntityTypes<?>>
implements Supplier<RegistryMaterials<EntityTypes<?>>> {
    private final Holder.c<EntityTypes<?>> bOv;
    private final BiMap<MinecraftKey, Holder.c<EntityTypes<?>>> bOw = HashBiMap.create();
    private final BiMap<Holder.c<EntityTypes<?>>, MinecraftKey> bOx = this.bOw.inverse();
    private final Map<EntityTypes, Integer> bOy = new HashMap<EntityTypes, Integer>();
    private final RegistryMaterials<EntityTypes<?>> bOz;
    private static final MethodHandle bOA = lc.d(RegistryMaterials.class, Lifecycle.class);
    private static final MethodHandle bOB = lc.d(RegistryMaterials.class, ResourceKey.class);

    public CustomEntityRegistry(RegistryBlocks<EntityTypes<?>> registryBlocks) {
        super(registryBlocks.b().b(), bOB.invoke(registryBlocks), bOA.invoke(registryBlocks), true);
        this.bOv = EntityTypes.aY.r();
        this.bOz = (RegistryMaterials)registryBlocks;
    }

    public Registry<Holder<EntityTypes<?>>> t() {
        return this.bOz.t();
    }

    public void o() {
        this.bOz.o();
    }

    public void a(TagKey<EntityTypes<?>> tagKey, List<Holder<EntityTypes<?>>> list) {
        this.bOz.a(tagKey, list);
    }

    public EntityTypes byId(int n2) {
        return (EntityTypes)this.bOz.a(n2);
    }

    public EntityTypes byIdOrThrow(int n2) {
        return (EntityTypes)this.bOz.b(n2);
    }

    public boolean a(HolderOwner<EntityTypes<?>> holderOwner) {
        return this.bOz.a(holderOwner);
    }

    public boolean d(MinecraftKey minecraftKey) {
        return this.bOz.d(minecraftKey);
    }

    public boolean e(ResourceKey<EntityTypes<?>> resourceKey) {
        return this.bOz.e(resourceKey);
    }

    public Holder.c<EntityTypes<?>> createIntrusiveHolder(EntityTypes<?> entityTypes) {
        return this.bOz.f(entityTypes);
    }

    public HolderGetter<EntityTypes<?>> p() {
        return this.bOz.p();
    }

    public Set<Map.Entry<ResourceKey<EntityTypes<?>>, EntityTypes<?>>> k() {
        return this.bOz.k();
    }

    public IRegistry<EntityTypes<?>> n() {
        return this.bOz.n();
    }

    @Override
    public RegistryMaterials<EntityTypes<?>> get() {
        return this.bOz;
    }

    public Optional<Holder.c<EntityTypes<?>>> c(MinecraftKey minecraftKey) {
        if (this.bOw.containsKey((Object)minecraftKey)) {
            return Optional.ofNullable((Holder.c)this.bOw.get((Object)minecraftKey));
        }
        return this.bOz.c(minecraftKey);
    }

    public Optional<Holder.c<EntityTypes<?>>> a(ResourceKey<EntityTypes<?>> resourceKey) {
        return this.bOz.a(resourceKey);
    }

    public Optional<HolderSet.Named<EntityTypes<?>>> a(TagKey<EntityTypes<?>> tagKey) {
        return this.bOz.a(tagKey);
    }

    public Optional<Holder.c<EntityTypes<?>>> a() {
        return this.bOz.a();
    }

    public int getId(EntityTypes<?> entityTypes) {
        if (this.bOy.containsKey(entityTypes)) {
            return this.bOy.get(entityTypes);
        }
        return this.bOz.a(entityTypes);
    }

    public MinecraftKey getKey(EntityTypes<?> entityTypes) {
        return this.bOz.b(entityTypes);
    }

    public Optional<EntityTypes<?>> b(MinecraftKey minecraftKey) {
        if (this.bOw.containsKey((Object)minecraftKey)) {
            return Optional.ofNullable(this.getValue(minecraftKey));
        }
        return this.bOz.b(minecraftKey);
    }

    public Optional<EntityTypes<?>> f(ResourceKey<EntityTypes<?>> resourceKey) {
        return this.bOz.f(resourceKey);
    }

    public Optional<Holder.c<EntityTypes<?>>> a(RandomSource randomSource) {
        return this.bOz.a(randomSource);
    }

    public Optional<ResourceKey<EntityTypes<?>>> getResourceKey(EntityTypes<?> entityTypes) {
        return this.bOz.d(entityTypes);
    }

    public Stream<HolderSet.Named<EntityTypes<?>>> l() {
        return this.bOz.l();
    }

    public EntityTypes<?> getValue(MinecraftKey minecraftKey) {
        if (this.bOw.containsKey((Object)minecraftKey)) {
            return (EntityTypes)((Holder.c)this.bOw.getOrDefault((Object)minecraftKey, this.bOv)).a();
        }
        return (EntityTypes)this.bOz.a(minecraftKey);
    }

    public EntityTypes<?> getValue(ResourceKey<EntityTypes<?>> resourceKey) {
        return (EntityTypes)this.bOz.c(resourceKey);
    }

    public Codec<Holder<EntityTypes<?>>> r() {
        return this.bOz.r();
    }

    public boolean m() {
        return this.bOz.m();
    }

    public Iterator<EntityTypes<?>> iterator() {
        return this.bOz.iterator();
    }

    public ResourceKey<? extends IRegistry<EntityTypes<?>>> g() {
        return this.bOz.g();
    }

    public Set<MinecraftKey> i() {
        return this.bOz.i();
    }

    public Stream<Holder.c<EntityTypes<?>>> c() {
        return this.bOz.c();
    }

    public Stream<HolderSet.Named<EntityTypes<?>>> e() {
        return this.bOz.e();
    }

    public IRegistry.a<EntityTypes<?>> a(TagDataPack.c<EntityTypes<?>> c2) {
        return this.bOz.a(c2);
    }

    public void put(int n2, MinecraftKey minecraftKey, EntityTypes entityTypes) {
        this.bOw.put((Object)minecraftKey, (Object)entityTypes.r());
        this.bOy.put(entityTypes, n2);
    }

    public Optional<RegistrationInfo> d(ResourceKey<EntityTypes<?>> resourceKey) {
        return this.bOz.d(resourceKey);
    }

    public Set<ResourceKey<EntityTypes<?>>> j() {
        return this.bOz.j();
    }

    public Lifecycle h() {
        return this.bOz.h();
    }

    public int d() {
        return this.bOz.d();
    }

    public String toString() {
        return this.bOz.toString();
    }

    public Holder<EntityTypes<?>> wrapAsHolder(EntityTypes<?> entityTypes) {
        return this.bOz.e(entityTypes);
    }

    public /* synthetic */ Object a(int n2) {
        return this.byId(n2);
    }

    public /* synthetic */ Object a(MinecraftKey minecraftKey) {
        return this.getValue(minecraftKey);
    }

    public /* synthetic */ MinecraftKey b(Object object) {
        return this.getKey((EntityTypes)object);
    }

    public /* synthetic */ int a(Object object) {
        return this.getId((EntityTypes)object);
    }

    public /* synthetic */ Holder e(Object object) {
        return this.wrapAsHolder((EntityTypes)object);
    }

    public /* synthetic */ Holder.c f(Object object) {
        return this.createIntrusiveHolder((EntityTypes)object);
    }

    public /* synthetic */ Object c(ResourceKey resourceKey) {
        return this.getValue(resourceKey);
    }

    public /* synthetic */ Optional d(Object object) {
        return this.getResourceKey((EntityTypes)object);
    }

    public /* synthetic */ Object b(int n2) {
        return this.byIdOrThrow(n2);
    }
}

