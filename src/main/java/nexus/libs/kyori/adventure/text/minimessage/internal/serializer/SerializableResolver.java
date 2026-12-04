/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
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
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.ClaimConsumer;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.ComponentClaimingResolverImpl;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.StyleClaim;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.StyleClaimingResolverImpl;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;

public interface SerializableResolver {
    @NotNull
    public static TagResolver claimingComponent(@NotNull String string, @NotNull BiFunction<ArgumentQueue, Context, Tag> biFunction, @NotNull Function<Component, Emitable> function) {
        return SerializableResolver.claimingComponent(Collections.singleton(string), biFunction, function);
    }

    @NotNull
    public static TagResolver claimingComponent(@NotNull Set<String> set, @NotNull BiFunction<ArgumentQueue, Context, Tag> biFunction, @NotNull Function<Component, Emitable> function) {
        HashSet<String> hashSet = new HashSet<String>(set);
        for (String string : hashSet) {
            TagInternals.assertValidTagName(string);
        }
        Objects.requireNonNull(biFunction, "handler");
        return new ComponentClaimingResolverImpl(hashSet, biFunction, function);
    }

    @NotNull
    public static TagResolver claimingStyle(@NotNull String string, @NotNull BiFunction<ArgumentQueue, Context, Tag> biFunction, @NotNull StyleClaim<?> styleClaim) {
        return SerializableResolver.claimingStyle(Collections.singleton(string), biFunction, styleClaim);
    }

    @NotNull
    public static TagResolver claimingStyle(@NotNull Set<String> set, @NotNull BiFunction<ArgumentQueue, Context, Tag> biFunction, @NotNull StyleClaim<?> styleClaim) {
        HashSet<String> hashSet = new HashSet<String>(set);
        for (String string : hashSet) {
            TagInternals.assertValidTagName(string);
        }
        Objects.requireNonNull(biFunction, "handler");
        return new StyleClaimingResolverImpl(hashSet, biFunction, styleClaim);
    }

    public void handle(@NotNull Component var1, @NotNull ClaimConsumer var2);
}

