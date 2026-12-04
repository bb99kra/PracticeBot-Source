package nexus.libs.kyori.adventure.text.minimessage.internal.serializer;

import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class ComponentClaimingResolverImpl implements SerializableResolver$Single, TagResolver {
   @NotNull
   private final Set<String> names;
   @NotNull
   private final BiFunction<ArgumentQueue, Context, Tag> handler;
   @NotNull
   private final Function<Component, Emitable> componentClaim;

   ComponentClaimingResolverImpl(Set<String> var1, BiFunction<ArgumentQueue, Context, Tag> var2, Function<Component, Emitable> var3) {
      this.names = var1;
      this.handler = var2;
      this.componentClaim = var3;
   }

   @Nullable
   @Override
   public Tag resolve(@NotNull String var1, @NotNull ArgumentQueue var2, @NotNull Context var3) {
      return !this.names.contains(var1) ? null : this.handler.apply(var2, var3);
   }

   @Override
   public boolean has(@NotNull String var1) {
      return this.names.contains(var1);
   }

   @Nullable
   @Override
   public Emitable claimComponent(@NotNull Component var1) {
      return this.componentClaim.apply(var1);
   }
}
