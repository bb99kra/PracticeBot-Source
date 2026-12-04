/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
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
    static final Map<TextDecoration, TagResolver> RESOLVERS = Stream.of(DecorationTag.resolvers(TextDecoration.OBFUSCATED, "obf", new String[0]), DecorationTag.resolvers(TextDecoration.BOLD, "b", new String[0]), DecorationTag.resolvers(TextDecoration.STRIKETHROUGH, "st", new String[0]), DecorationTag.resolvers(TextDecoration.UNDERLINED, "u", new String[0]), DecorationTag.resolvers(TextDecoration.ITALIC, "em", "i")).collect(Collectors.toMap(Map.Entry::getKey, entry -> ((Stream)entry.getValue()).collect(TagResolver.toTagResolver()), (tagResolver, tagResolver2) -> TagResolver.builder().resolver((TagResolver)tagResolver).resolver((TagResolver)tagResolver2).build(), LinkedHashMap::new));
    static final TagResolver RESOLVER = TagResolver.resolver(RESOLVERS.values());

    static Map.Entry<TextDecoration, Stream<TagResolver>> resolvers(TextDecoration textDecoration, @Nullable String string2, String ... stringArray) {
        String string3 = TextDecoration.NAMES.key(textDecoration);
        HashSet<String> hashSet = new HashSet<String>();
        hashSet.add(string3);
        if (string2 != null) {
            hashSet.add(string2);
        }
        Collections.addAll(hashSet, stringArray);
        return new AbstractMap.SimpleImmutableEntry<TextDecoration, Stream<TagResolver>>(textDecoration, Stream.concat(Stream.of(SerializableResolver.claimingStyle(hashSet, (argumentQueue, context) -> DecorationTag.create(textDecoration, argumentQueue, context), DecorationTag.claim(textDecoration, (textDecoration$State, tokenEmitter) -> DecorationTag.emit(string3, string2 == null ? string3 : string2, textDecoration$State, tokenEmitter)))), hashSet.stream().map(string -> TagResolver.resolver(REVERT + string, DecorationTag.createNegated(textDecoration)))));
    }

    private DecorationTag() {
    }

    static Tag create(TextDecoration textDecoration, ArgumentQueue argumentQueue, Context context) {
        boolean bl2 = !argumentQueue.hasNext() || !argumentQueue.pop().isFalse();
        return Tag.styling(textDecoration.withState(bl2));
    }

    static Tag createNegated(TextDecoration textDecoration) {
        return Tag.styling(textDecoration.withState(false));
    }

    @NotNull
    static StyleClaim<TextDecoration$State> claim(@NotNull TextDecoration textDecoration, @NotNull BiConsumer<TextDecoration$State, TokenEmitter> biConsumer) {
        Objects.requireNonNull(textDecoration, "decoration");
        return StyleClaim.claim("decoration_" + TextDecoration.NAMES.key(textDecoration), style -> style.decoration(textDecoration), textDecoration$State -> textDecoration$State != TextDecoration$State.NOT_SET, biConsumer);
    }

    static void emit(@NotNull String string, @NotNull String string2, TextDecoration$State textDecoration$State, @NotNull TokenEmitter tokenEmitter) {
        if (textDecoration$State == TextDecoration$State.FALSE) {
            tokenEmitter.tag(REVERT + string);
        } else {
            tokenEmitter.tag(string);
        }
    }
}

