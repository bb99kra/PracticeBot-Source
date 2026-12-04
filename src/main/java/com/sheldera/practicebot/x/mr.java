package com.sheldera.practicebot.x;

import com.mojang.serialization.DynamicOps;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.core.Registry;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.HolderLookup.RegistryLookup;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceKey;

class mr implements Provider {
   public <V> RegistryOps<V> createSerializationContext(DynamicOps<V> var1) {
      return null;
   }

   public Stream<ResourceKey<? extends Registry<?>>> listRegistryKeys() {
      return Stream.empty();
   }

   public <T> Optional<? extends RegistryLookup<T>> lookup(ResourceKey<? extends Registry<? extends T>> var1) {
      return Optional.empty();
   }
}
