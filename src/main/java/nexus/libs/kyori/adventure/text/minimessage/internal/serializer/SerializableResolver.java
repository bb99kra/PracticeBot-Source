package nexus.libs.kyori.adventure.text.minimessage.internal.serializer;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.TagInternals;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;

public interface SerializableResolver {
   @NotNull
   static TagResolver claimingComponent(
      @NotNull String var0, @NotNull BiFunction<ArgumentQueue, Context, Tag> var1, @NotNull Function<Component, Emitable> var2
   ) {
      return claimingComponent(Collections.singleton(var0), var1, var2);
   }

   @NotNull
   static TagResolver claimingComponent(
      @NotNull Set<String> var0, @NotNull BiFunction<ArgumentQueue, Context, Tag> var1, @NotNull Function<Component, Emitable> var2
   ) {
      HashSet var3 = new HashSet(var0);

      for (String var5 : var3) {
         TagInternals.assertValidTagName(var5);
      }

      Objects.requireNonNull(var1, "handler");
      return new ComponentClaimingResolverImpl(var3, var1, var2);
   }

   @NotNull
   static TagResolver claimingStyle(@NotNull String var0, @NotNull BiFunction<ArgumentQueue, Context, Tag> var1, @NotNull StyleClaim<?> var2) {
      return claimingStyle(Collections.singleton(var0), var1, var2);
   }

   @NotNull
   static TagResolver claimingStyle(@NotNull Set<String> var0, @NotNull BiFunction<ArgumentQueue, Context, Tag> var1, @NotNull StyleClaim<?> var2) {
      HashSet var3 = new HashSet(var0);

      for (String var5 : var3) {
         TagInternals.assertValidTagName(var5);
      }

      Objects.requireNonNull(var1, "handler");
      return new StyleClaimingResolverImpl(var3, var1, var2);
   }

   void handle(@NotNull Component var1, @NotNull ClaimConsumer var2);
}
