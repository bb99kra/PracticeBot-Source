package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import java.util.Collections;
import java.util.Set;
import java.util.function.BiFunction;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.TagPattern;
import org.jetbrains.annotations.NotNull;

public interface TagResolver$Builder {
   @NotNull
   TagResolver$Builder tag(@TagPattern @NotNull String var1, @NotNull Tag var2);

   @NotNull
   default TagResolver$Builder tag(@TagPattern @NotNull String var1, @NotNull BiFunction<ArgumentQueue, Context, Tag> var2) {
      return this.tag(Collections.singleton(var1), var2);
   }

   @NotNull
   default TagResolver$Builder tag(@NotNull Set<String> var1, @NotNull BiFunction<ArgumentQueue, Context, Tag> var2) {
      return this.resolver(TagResolver.resolver(var1, var2));
   }

   @NotNull
   TagResolver$Builder resolver(@NotNull TagResolver var1);

   @NotNull
   TagResolver$Builder resolvers(@NotNull TagResolver... var1);

   @NotNull
   TagResolver$Builder resolvers(@NotNull Iterable<? extends TagResolver> var1);

   @NotNull
   default TagResolver$Builder caching(TagResolver$WithoutArguments var1) {
      return this.resolver(TagResolver.caching(var1));
   }

   @NotNull
   TagResolver build();
}
