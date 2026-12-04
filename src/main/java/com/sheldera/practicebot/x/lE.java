package com.sheldera.practicebot.x;

import com.mojang.serialization.DynamicOps;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.core.IRegistry;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;

class lE implements net.minecraft.core.HolderLookup.a {
   public <V> RegistryOps<V> a(DynamicOps<V> var1) {
      return null;
   }

   public Stream<ResourceKey<? extends IRegistry<?>>> b() {
      return Stream.empty();
   }

   public <T> Optional<? extends net.minecraft.core.HolderLookup.b<T>> a(ResourceKey<? extends IRegistry<? extends T>> var1) {
      return Optional.empty();
   }
}
