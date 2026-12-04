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
import java.util.Map.Entry;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.core.DefaultedMappedRegistry;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderOwner;
import net.minecraft.core.IRegistry;
import net.minecraft.core.RegistrationInfo;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryBlocks;
import net.minecraft.core.RegistryMaterials;
import net.minecraft.core.Holder.c;
import net.minecraft.core.HolderSet.Named;
import net.minecraft.core.IRegistry.a;
import net.minecraft.resources.MinecraftKey;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityTypes;

public class CustomEntityRegistry extends DefaultedMappedRegistry<EntityTypes<?>> implements Supplier<RegistryMaterials<EntityTypes<?>>> {
   private final c<EntityTypes<?>> bOv;
   private final BiMap<MinecraftKey, c<EntityTypes<?>>> bOw = HashBiMap.create();
   private final BiMap<c<EntityTypes<?>>, MinecraftKey> bOx = this.bOw.inverse();
   private final Map<EntityTypes, Integer> bOy = new HashMap<>();
   private final RegistryMaterials<EntityTypes<?>> bOz;
   private static final MethodHandle bOA = lc.d(RegistryMaterials.class, Lifecycle.class);
   private static final MethodHandle bOB = lc.d(RegistryMaterials.class, ResourceKey.class);

   public CustomEntityRegistry(RegistryBlocks<EntityTypes<?>> var1) {
      super(var1.b().b(), (ResourceKey)bOB.invoke((RegistryBlocks)var1), (Lifecycle)bOA.invoke((RegistryBlocks)var1), true);
      this.bOv = EntityTypes.aY.r();
      this.bOz = (RegistryMaterials<EntityTypes<?>>)var1;
   }

   public Registry<Holder<EntityTypes<?>>> t() {
      return this.bOz.t();
   }

   public void o() {
      this.bOz.o();
   }

   public void a(TagKey<EntityTypes<?>> var1, List<Holder<EntityTypes<?>>> var2) {
      this.bOz.a(var1, var2);
   }

   public EntityTypes byId(int var1) {
      return (EntityTypes)this.bOz.a(var1);
   }

   public EntityTypes byIdOrThrow(int var1) {
      return (EntityTypes)this.bOz.b(var1);
   }

   public boolean a(HolderOwner<EntityTypes<?>> var1) {
      return this.bOz.a(var1);
   }

   public boolean d(MinecraftKey var1) {
      return this.bOz.d(var1);
   }

   public boolean e(ResourceKey<EntityTypes<?>> var1) {
      return this.bOz.e(var1);
   }

   public c<EntityTypes<?>> createIntrusiveHolder(EntityTypes<?> var1) {
      return this.bOz.f(var1);
   }

   public HolderGetter<EntityTypes<?>> p() {
      return this.bOz.p();
   }

   public Set<Entry<ResourceKey<EntityTypes<?>>, EntityTypes<?>>> k() {
      return this.bOz.k();
   }

   public IRegistry<EntityTypes<?>> n() {
      return this.bOz.n();
   }

   public RegistryMaterials<EntityTypes<?>> get() {
      return this.bOz;
   }

   public Optional<c<EntityTypes<?>>> c(MinecraftKey var1) {
      return this.bOw.containsKey(var1) ? Optional.ofNullable((c<EntityTypes<?>>)this.bOw.get(var1)) : this.bOz.c(var1);
   }

   public Optional<c<EntityTypes<?>>> a(ResourceKey<EntityTypes<?>> var1) {
      return this.bOz.a(var1);
   }

   public Optional<Named<EntityTypes<?>>> a(TagKey<EntityTypes<?>> var1) {
      return this.bOz.a(var1);
   }

   public Optional<c<EntityTypes<?>>> a() {
      return this.bOz.a();
   }

   public int getId(EntityTypes<?> var1) {
      return this.bOy.containsKey(var1) ? this.bOy.get(var1) : this.bOz.a(var1);
   }

   public MinecraftKey getKey(EntityTypes<?> var1) {
      return this.bOz.b(var1);
   }

   public Optional<EntityTypes<?>> b(MinecraftKey var1) {
      return this.bOw.containsKey(var1) ? Optional.ofNullable(this.getValue(var1)) : this.bOz.b(var1);
   }

   public Optional<EntityTypes<?>> f(ResourceKey<EntityTypes<?>> var1) {
      return this.bOz.f(var1);
   }

   public Optional<c<EntityTypes<?>>> a(RandomSource var1) {
      return this.bOz.a(var1);
   }

   public Optional<ResourceKey<EntityTypes<?>>> getResourceKey(EntityTypes<?> var1) {
      return this.bOz.d(var1);
   }

   public Stream<Named<EntityTypes<?>>> l() {
      return this.bOz.l();
   }

   public EntityTypes<?> getValue(MinecraftKey var1) {
      return this.bOw.containsKey(var1) ? (EntityTypes)((c)this.bOw.getOrDefault(var1, this.bOv)).a() : (EntityTypes)this.bOz.a(var1);
   }

   public EntityTypes<?> getValue(ResourceKey<EntityTypes<?>> var1) {
      return (EntityTypes<?>)this.bOz.c(var1);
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

   public Stream<c<EntityTypes<?>>> c() {
      return this.bOz.c();
   }

   public Stream<Named<EntityTypes<?>>> e() {
      return this.bOz.e();
   }

   public a<EntityTypes<?>> a(net.minecraft.tags.TagDataPack.c<EntityTypes<?>> var1) {
      return this.bOz.a(var1);
   }

   public void put(int var1, MinecraftKey var2, EntityTypes var3) {
      this.bOw.put(var2, var3.r());
      this.bOy.put(var3, var1);
   }

   public Optional<RegistrationInfo> d(ResourceKey<EntityTypes<?>> var1) {
      return this.bOz.d(var1);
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

   @Override
   public String toString() {
      return this.bOz.toString();
   }

   public Holder<EntityTypes<?>> wrapAsHolder(EntityTypes<?> var1) {
      return this.bOz.e(var1);
   }
}
