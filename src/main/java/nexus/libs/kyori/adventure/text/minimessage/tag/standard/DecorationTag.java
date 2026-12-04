package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.StyleClaim;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class DecorationTag {
   private static final String B = "b";
   private static final String I = "i";
   private static final String EM = "em";
   private static final String OBF = "obf";
   private static final String ST = "st";
   private static final String U = "u";
   public static final String REVERT = "!";
   static final Map<TextDecoration, TagResolver> RESOLVERS = Stream.of(
         resolvers(TextDecoration.OBFUSCATED, "obf"),
         resolvers(TextDecoration.BOLD, "b"),
         resolvers(TextDecoration.STRIKETHROUGH, "st"),
         resolvers(TextDecoration.UNDERLINED, "u"),
         resolvers(TextDecoration.ITALIC, "em", "i")
      )
      .collect(
         Collectors.toMap(
            Entry::getKey,
            var0 -> ((Stream)var0.getValue()).collect(TagResolver.toTagResolver()),
            (var0, var1) -> TagResolver.builder().resolver(var0).resolver(var1).build(),
            LinkedHashMap::new
         )
      );
   static final TagResolver RESOLVER = TagResolver.resolver(RESOLVERS.values());

   static Entry<TextDecoration, Stream<TagResolver>> resolvers(TextDecoration var0, @Nullable String var1, @NotNull String... var2) {
      String var3 = TextDecoration.NAMES.key(var0);
      HashSet var4 = new HashSet();
      var4.add(var3);
      if (var1 != null) {
         var4.add(var1);
      }

      Collections.addAll(var4, var2);
      return new SimpleImmutableEntry<>(
         var0,
         Stream.concat(
            Stream.of(
               SerializableResolver.claimingStyle(
                  var4, (var1x, var2x) -> create(var0, var1x, var2x), claim(var0, (var2x, var3x) -> emit(var3, var1 == null ? var3 : var1, var2x, var3x))
               )
            ),
            var4.stream().map(var1x -> TagResolver.resolver("!" + var1x, createNegated(var0)))
         )
      );
   }

   private DecorationTag() {
   }

   static Tag create(TextDecoration var0, ArgumentQueue var1, Context var2) {
      boolean var3 = !var1.hasNext() || !var1.pop().isFalse();
      return Tag.styling(var0.withState(var3));
   }

   static Tag createNegated(TextDecoration var0) {
      return Tag.styling(var0.withState(false));
   }

   @NotNull
   static StyleClaim<TextDecoration$State> claim(@NotNull TextDecoration var0, @NotNull BiConsumer<TextDecoration$State, TokenEmitter> var1) {
      Objects.requireNonNull(var0, "decoration");
      return StyleClaim.claim(
         "decoration_" + TextDecoration.NAMES.key(var0), var1x -> var1x.decoration(var0), var0x -> var0x != TextDecoration$State.NOT_SET, var1
      );
   }

   static void emit(@NotNull String var0, @NotNull String var1, TextDecoration$State var2, @NotNull TokenEmitter var3) {
      if (var2 == TextDecoration$State.FALSE) {
         var3.tag("!" + var0);
      } else {
         var3.tag(var0);
      }
   }
}
