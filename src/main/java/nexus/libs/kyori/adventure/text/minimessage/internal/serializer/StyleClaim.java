/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.internal.serializer;

import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.StyleClaimImpl;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface StyleClaim<V> {
    @NotNull
    public static <T> StyleClaim<T> claim(@NotNull String string, @NotNull Function<Style, T> function, @NotNull BiConsumer<T, TokenEmitter> biConsumer) {
        return StyleClaim.claim(string, function, object -> true, biConsumer);
    }

    @NotNull
    public static <T> StyleClaim<T> claim(@NotNull String string, @NotNull Function<Style, T> function, @NotNull Predicate<T> predicate, @NotNull BiConsumer<T, TokenEmitter> biConsumer) {
        return new StyleClaimImpl<T>(Objects.requireNonNull(string, "claimKey"), Objects.requireNonNull(function, "lens"), Objects.requireNonNull(predicate, "filter"), Objects.requireNonNull(biConsumer, "emitable"));
    }

    @NotNull
    public String claimKey();

    @Nullable
    public Emitable apply(@NotNull Style var1);
}

