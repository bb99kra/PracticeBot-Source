package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.stream.Collector;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.TagInternals;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.TagPattern;
import nexus.libs.kyori.adventure.text.minimessage.tag.standard.StandardTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface TagResolver {
   @NotNull
   static TagResolver$Builder builder() {
      return new TagResolverBuilderImpl();
   }

   @NotNull
   static TagResolver standard() {
      return StandardTags.defaults();
   }

   @NotNull
   static TagResolver empty() {
      return EmptyTagResolver.INSTANCE;
   }

   static TagResolver$Single resolver(@TagPattern @NotNull String var0, @NotNull Tag var1) {
      TagInternals.assertValidTagName(var0);
      return new SingleResolver(var0, Objects.requireNonNull(var1, "tag"));
   }

   @NotNull
   static TagResolver resolver(@TagPattern @NotNull String var0, @NotNull BiFunction<ArgumentQueue, Context, Tag> var1) {
      return resolver(Collections.singleton(var0), var1);
   }

   @NotNull
   static TagResolver resolver(@NotNull Set<String> var0, @NotNull BiFunction<ArgumentQueue, Context, Tag> var1) {
      for (String var4 : new HashSet(var0)) {
         TagInternals.assertValidTagName(var4);
      }

      Objects.requireNonNull(var1, "handler");
      return new TagResolver$1(var0, var1);
   }

   @NotNull
   static TagResolver resolver(@NotNull TagResolver... var0) {
      return ((TagResolver[])Objects.requireNonNull(var0, "resolvers")).length == 1
         ? Objects.requireNonNull(var0[0], "resolvers must not contain null elements")
         : builder().resolvers(var0).build();
   }

   @NotNull
   static TagResolver resolver(@NotNull Iterable<? extends TagResolver> var0) {
      if (var0 instanceof Collection) {
         int var1 = ((Collection)var0).size();
         if (var1 == 0) {
            return empty();
         }

         if (var1 == 1) {
            return Objects.requireNonNull((TagResolver)var0.iterator().next(), "resolvers must not contain null elements");
         }
      }

      return builder().resolvers(var0).build();
   }

   @NotNull
   static TagResolver caching(TagResolver$WithoutArguments var0) {
      return (TagResolver)(var0 instanceof CachingTagResolver ? var0 : new CachingTagResolver(Objects.requireNonNull(var0, "resolver")));
   }

   @NotNull
   static Collector<TagResolver, ?, TagResolver> toTagResolver() {
      return TagResolverBuilderImpl.COLLECTOR;
   }

   @Nullable
   Tag resolve(@TagPattern @NotNull String var1, @NotNull ArgumentQueue var2, @NotNull Context var3);

   boolean has(@NotNull String var1);
}
