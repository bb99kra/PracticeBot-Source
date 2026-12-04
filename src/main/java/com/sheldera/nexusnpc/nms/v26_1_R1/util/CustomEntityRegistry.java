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
import java.util.Map.Entry;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.core.DefaultedMappedRegistry;
import net.minecraft.core.DefaultedRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderOwner;
import net.minecraft.core.IdMap;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.RegistrationInfo;
import net.minecraft.core.Registry;
import net.minecraft.core.Holder.Reference;
import net.minecraft.core.HolderSet.Named;
import net.minecraft.core.Registry.PendingTags;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.tags.TagLoader.LoadResult;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;

public class CustomEntityRegistry extends DefaultedMappedRegistry<EntityType<?>> implements Supplier<MappedRegistry<EntityType<?>>> {
   private final Reference<EntityType<?>> bSp;
   private final BiMap<Identifier, Reference<EntityType<?>>> bSq = HashBiMap.create();
   private final BiMap<Reference<EntityType<?>>, Identifier> bSr = this.bSq.inverse();
   private final Map<EntityType, Integer> bSs = new HashMap<>();
   private final MappedRegistry<EntityType<?>> bSt;
   private static final MethodHandle bSu = lc.d(MappedRegistry.class, Lifecycle.class);
   private static final MethodHandle bSv = lc.d(MappedRegistry.class, ResourceKey.class);

   public CustomEntityRegistry(DefaultedRegistry<EntityType<?>> var1) {
      super(var1.getDefaultKey().getNamespace(), (ResourceKey)bSv.invoke((DefaultedRegistry)var1), (Lifecycle)bSu.invoke((DefaultedRegistry)var1), true);
      this.bSp = EntityType.PIG.builtInRegistryHolder();
      this.bSt = (MappedRegistry<EntityType<?>>)var1;
   }

   public IdMap<Holder<EntityType<?>>> asHolderIdMap() {
      return this.bSt.asHolderIdMap();
   }

   public void bindAllTagsToEmpty() {
      this.bSt.bindAllTagsToEmpty();
   }

   public void bindTags(Map<TagKey<EntityType<?>>, List<Holder<EntityType<?>>>> var1) {
      this.bSt.bindTags(var1);
   }

   public EntityType byId(int var1) {
      return (EntityType)this.bSt.byId(var1);
   }

   public EntityType byIdOrThrow(int var1) {
      return (EntityType)this.bSt.byIdOrThrow(var1);
   }

   public boolean canSerializeIn(HolderOwner<EntityType<?>> var1) {
      return this.bSt.canSerializeIn(var1);
   }

   public boolean containsKey(Identifier var1) {
      return this.bSt.containsKey(var1);
   }

   public boolean containsKey(ResourceKey<EntityType<?>> var1) {
      return this.bSt.containsKey(var1);
   }

   public Reference<EntityType<?>> createIntrusiveHolder(EntityType<?> var1) {
      return this.bSt.createIntrusiveHolder(var1);
   }

   public HolderGetter<EntityType<?>> createRegistrationLookup() {
      return this.bSt.createRegistrationLookup();
   }

   public Set<Entry<ResourceKey<EntityType<?>>, EntityType<?>>> entrySet() {
      return this.bSt.entrySet();
   }

   public Registry<EntityType<?>> freeze() {
      return this.bSt.freeze();
   }

   public MappedRegistry<EntityType<?>> get() {
      return this.bSt;
   }

   public Optional<Reference<EntityType<?>>> get(Identifier var1) {
      return this.bSq.containsKey(var1) ? Optional.ofNullable((Reference<EntityType<?>>)this.bSq.get(var1)) : this.bSt.get(var1);
   }

   public Optional<Reference<EntityType<?>>> get(ResourceKey<EntityType<?>> var1) {
      return this.bSt.get(var1);
   }

   public Optional<Named<EntityType<?>>> get(TagKey<EntityType<?>> var1) {
      return this.bSt.get(var1);
   }

   public Optional<Reference<EntityType<?>>> getAny() {
      return this.bSt.getAny();
   }

   public int getId(EntityType<?> var1) {
      return this.bSs.containsKey(var1) ? this.bSs.get(var1) : this.bSt.getId(var1);
   }

   public Identifier getKey(EntityType<?> var1) {
      return this.bSt.getKey(var1);
   }

   public Optional<EntityType<?>> getOptional(Identifier var1) {
      return this.bSq.containsKey(var1) ? Optional.ofNullable(this.getValue(var1)) : this.bSt.getOptional(var1);
   }

   public Optional<EntityType<?>> getOptional(ResourceKey<EntityType<?>> var1) {
      return this.bSt.getOptional(var1);
   }

   public Optional<Reference<EntityType<?>>> getRandom(RandomSource var1) {
      return this.bSt.getRandom(var1);
   }

   public Optional<ResourceKey<EntityType<?>>> getResourceKey(EntityType<?> var1) {
      return this.bSt.getResourceKey(var1);
   }

   public Stream<Named<EntityType<?>>> getTags() {
      return this.bSt.getTags();
   }

   public EntityType<?> getValue(Identifier var1) {
      return this.bSq.containsKey(var1) ? (EntityType)((Reference)this.bSq.getOrDefault(var1, this.bSp)).value() : (EntityType)this.bSt.getValue(var1);
   }

   public EntityType<?> getValue(ResourceKey<EntityType<?>> var1) {
      return (EntityType<?>)this.bSt.getValue(var1);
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

   public Stream<Reference<EntityType<?>>> listElements() {
      return this.bSt.listElements();
   }

   public Stream<Named<EntityType<?>>> listTags() {
      return this.bSt.listTags();
   }

   public PendingTags<EntityType<?>> prepareTagReload(LoadResult<EntityType<?>> var1) {
      return this.bSt.prepareTagReload(var1);
   }

   public void put(int var1, Identifier var2, EntityType var3) {
      this.bSq.put(var2, var3.builtInRegistryHolder());
      this.bSs.put(var3, var1);
   }

   public Optional<RegistrationInfo> registrationInfo(ResourceKey<EntityType<?>> var1) {
      return this.bSt.registrationInfo(var1);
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

   @Override
   public String toString() {
      return this.bSt.toString();
   }

   public Holder<EntityType<?>> wrapAsHolder(EntityType<?> var1) {
      return this.bSt.wrapAsHolder(var1);
   }
}
