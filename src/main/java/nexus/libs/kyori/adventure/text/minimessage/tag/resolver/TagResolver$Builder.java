/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import java.util.Collections;
import java.util.Set;
import java.util.function.BiFunction;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.TagPattern;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver$WithoutArguments;
import org.jetbrains.annotations.NotNull;

public interface TagResolver$Builder {
    @NotNull
    public TagResolver$Builder tag(@TagPattern @NotNull String var1, @NotNull Tag var2);

    @NotNull
    default public TagResolver$Builder tag(@TagPattern @NotNull String string, @NotNull BiFunction<ArgumentQueue, Context, Tag> biFunction) {
        return this.tag(Collections.singleton(string), biFunction);
    }

    @NotNull
    default public TagResolver$Builder tag(@NotNull Set<String> set, @NotNull BiFunction<ArgumentQueue, Context, Tag> biFunction) {
        return this.resolver(TagResolver.resolver(set, biFunction));
    }

    @NotNull
    public TagResolver$Builder resolver(@NotNull TagResolver var1);

    @NotNull
    public TagResolver$Builder resolvers(TagResolver ... var1);

    @NotNull
    public TagResolver$Builder resolvers(@NotNull Iterable<? extends TagResolver> var1);

    @NotNull
    default public TagResolver$Builder caching(TagResolver$WithoutArguments tagResolver$WithoutArguments) {
        return this.resolver(TagResolver.caching(tagResolver$WithoutArguments));
    }

    @NotNull
    public TagResolver build();
}

