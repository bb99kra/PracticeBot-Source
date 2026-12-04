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
import net.minecraft.world.entity.EntityTypes;

public class CustomEntityRegistry extends DefaultedMappedRegistry<EntityType<?>> implements Supplier<MappedRegistry<EntityType<?>>> {
   private final Reference<EntityType<?>> bWy;
   private final BiMap<Identifier, Reference<EntityType<?>>> bWz = HashBiMap.create();
   private final BiMap<Reference<EntityType<?>>, Identifier> bWA = this.bWz.inverse();
   private final Map<EntityType, Integer> bWB = new HashMap<>();
   private final MappedRegistry<EntityType<?>> bWC;
   private static final MethodHandle bWD = lc.d(MappedRegistry.class, Lifecycle.class);
   private static final MethodHandle bWE = lc.d(MappedRegistry.class, ResourceKey.class);

   public CustomEntityRegistry(DefaultedRegistry<EntityType<?>> var1) {
      super(var1.getDefaultKey().getNamespace(), (ResourceKey)bWE.invoke((DefaultedRegistry)var1), (Lifecycle)bWD.invoke((DefaultedRegistry)var1), true);
      this.bWy = EntityTypes.PIG.builtInRegistryHolder();
      this.bWC = (MappedRegistry<EntityType<?>>)var1;
   }

   public IdMap<Holder<EntityType<?>>> asHolderIdMap() {
      return this.bWC.asHolderIdMap();
   }

   public void bindAllTagsToEmpty() {
      this.bWC.bindAllTagsToEmpty();
   }

   public void bindTags(Map<TagKey<EntityType<?>>, List<Holder<EntityType<?>>>> var1) {
      this.bWC.bindTags(var1);
   }

   public EntityType byId(int var1) {
      return (EntityType)this.bWC.byId(var1);
   }

   public EntityType byIdOrThrow(int var1) {
      return (EntityType)this.bWC.byIdOrThrow(var1);
   }

   public boolean canSerializeIn(HolderOwner<EntityType<?>> var1) {
      return this.bWC.canSerializeIn(var1);
   }

   public boolean containsKey(Identifier var1) {
      return this.bWC.containsKey(var1);
   }

   public boolean containsKey(ResourceKey<EntityType<?>> var1) {
      return this.bWC.containsKey(var1);
   }

   public Reference<EntityType<?>> createIntrusiveHolder(EntityType<?> var1) {
      return this.bWC.createIntrusiveHolder(var1);
   }

   public HolderGetter<EntityType<?>> createRegistrationLookup() {
      return this.bWC.createRegistrationLookup();
   }

   public Set<Entry<ResourceKey<EntityType<?>>, EntityType<?>>> entrySet() {
      return this.bWC.entrySet();
   }

   public Registry<EntityType<?>> freeze() {
      return this.bWC.freeze();
   }

   public MappedRegistry<EntityType<?>> get() {
      return this.bWC;
   }

   public Optional<Reference<EntityType<?>>> get(Identifier var1) {
      return this.bWz.containsKey(var1) ? Optional.ofNullable((Reference<EntityType<?>>)this.bWz.get(var1)) : this.bWC.get(var1);
   }

   public Optional<Reference<EntityType<?>>> get(ResourceKey<EntityType<?>> var1) {
      return this.bWC.get(var1);
   }

   public Optional<Named<EntityType<?>>> get(TagKey<EntityType<?>> var1) {
      return this.bWC.get(var1);
   }

   public Optional<Reference<EntityType<?>>> getAny() {
      return this.bWC.getAny();
   }

   public int getId(EntityType<?> var1) {
      return this.bWB.containsKey(var1) ? this.bWB.get(var1) : this.bWC.getId(var1);
   }

   public Identifier getKey(EntityType<?> var1) {
      return this.bWC.getKey(var1);
   }

   public Optional<EntityType<?>> getOptional(Identifier var1) {
      return this.bWz.containsKey(var1) ? Optional.ofNullable(this.getValue(var1)) : this.bWC.getOptional(var1);
   }

   public Optional<EntityType<?>> getOptional(ResourceKey<EntityType<?>> var1) {
      return this.bWC.getOptional(var1);
   }

   public Optional<Reference<EntityType<?>>> getRandom(RandomSource var1) {
      return this.bWC.getRandom(var1);
   }

   public Optional<ResourceKey<EntityType<?>>> getResourceKey(EntityType<?> var1) {
      return this.bWC.getResourceKey(var1);
   }

   public Stream<Named<EntityType<?>>> getTags() {
      return this.bWC.getTags();
   }

   public EntityType<?> getValue(Identifier var1) {
      return this.bWz.containsKey(var1) ? (EntityType)((Reference)this.bWz.getOrDefault(var1, this.bWy)).value() : (EntityType)this.bWC.getValue(var1);
   }

   public EntityType<?> getValue(ResourceKey<EntityType<?>> var1) {
      return (EntityType<?>)this.bWC.getValue(var1);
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

   public Stream<Reference<EntityType<?>>> listElements() {
      return this.bWC.listElements();
   }

   public Stream<Named<EntityType<?>>> listTags() {
      return this.bWC.listTags();
   }

   public PendingTags<EntityType<?>> prepareTagReload(LoadResult<EntityType<?>> var1) {
      return this.bWC.prepareTagReload(var1);
   }

   public void put(int var1, Identifier var2, EntityType var3) {
      this.bWz.put(var2, var3.builtInRegistryHolder());
      this.bWB.put(var3, var1);
   }

   public Optional<RegistrationInfo> registrationInfo(ResourceKey<EntityType<?>> var1) {
      return this.bWC.registrationInfo(var1);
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

   @Override
   public String toString() {
      return this.bWC.toString();
   }

   public Holder<EntityType<?>> wrapAsHolder(EntityType<?> var1) {
      return this.bWC.wrapAsHolder(var1);
   }
}
