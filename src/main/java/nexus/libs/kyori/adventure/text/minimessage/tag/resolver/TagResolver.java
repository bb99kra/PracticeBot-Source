/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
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
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.CachingTagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.EmptyTagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.SingleResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver$1;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver$Builder;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver$Single;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver$WithoutArguments;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolverBuilderImpl;
import nexus.libs.kyori.adventure.text.minimessage.tag.standard.StandardTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface TagResolver {
    @NotNull
    public static TagResolver$Builder builder() {
        return new TagResolverBuilderImpl();
    }

    @NotNull
    public static TagResolver standard() {
        return StandardTags.defaults();
    }

    @NotNull
    public static TagResolver empty() {
        return EmptyTagResolver.INSTANCE;
    }

    public static TagResolver$Single resolver(@TagPattern @NotNull String string, @NotNull Tag tag) {
        TagInternals.assertValidTagName(string);
        return new SingleResolver(string, Objects.requireNonNull(tag, "tag"));
    }

    @NotNull
    public static TagResolver resolver(@TagPattern @NotNull String string, @NotNull BiFunction<ArgumentQueue, Context, Tag> biFunction) {
        return TagResolver.resolver(Collections.singleton(string), biFunction);
    }

    @NotNull
    public static TagResolver resolver(@NotNull Set<String> set, @NotNull BiFunction<ArgumentQueue, Context, Tag> biFunction) {
        HashSet<String> hashSet = new HashSet<String>(set);
        for (String string : hashSet) {
            TagInternals.assertValidTagName(string);
        }
        Objects.requireNonNull(biFunction, "handler");
        return new TagResolver$1(set, biFunction);
    }

    @NotNull
    public static TagResolver resolver(TagResolver ... tagResolverArray) {
        if (Objects.requireNonNull(tagResolverArray, "resolvers").length == 1) {
            return Objects.requireNonNull(tagResolverArray[0], "resolvers must not contain null elements");
        }
        return TagResolver.builder().resolvers(tagResolverArray).build();
    }

    @NotNull
    public static TagResolver resolver(@NotNull Iterable<? extends TagResolver> iterable) {
        if (iterable instanceof Collection) {
            int n2 = ((Collection)iterable).size();
            if (n2 == 0) {
                return TagResolver.empty();
            }
            if (n2 == 1) {
                return Objects.requireNonNull(iterable.iterator().next(), "resolvers must not contain null elements");
            }
        }
        return TagResolver.builder().resolvers(iterable).build();
    }

    @NotNull
    public static TagResolver caching(TagResolver$WithoutArguments tagResolver$WithoutArguments) {
        if (tagResolver$WithoutArguments instanceof CachingTagResolver) {
            return tagResolver$WithoutArguments;
        }
        return new CachingTagResolver(Objects.requireNonNull(tagResolver$WithoutArguments, "resolver"));
    }

    @NotNull
    public static Collector<TagResolver, ?, TagResolver> toTagResolver() {
        return TagResolverBuilderImpl.COLLECTOR;
    }

    @Nullable
    public Tag resolve(@TagPattern @NotNull String var1, @NotNull ArgumentQueue var2, @NotNull Context var3);

    public boolean has(@NotNull String var1);
}

