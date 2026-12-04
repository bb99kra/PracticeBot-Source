/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.CheckReturnValue
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.event;

import java.time.Duration;
import java.util.function.Consumer;
import java.util.function.Predicate;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.permission.PermissionChecker;
import nexus.libs.kyori.adventure.text.event.ClickCallbackInternals;
import org.jetbrains.annotations.CheckReturnValue;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface ClickCallback<T extends Audience> {
    public static final Duration DEFAULT_LIFETIME = Duration.ofHours(12L);
    public static final int UNLIMITED_USES = -1;

    @CheckReturnValue
    @Contract(pure=true)
    @NotNull
    public static <W extends Audience, N extends W> ClickCallback<W> widen(@NotNull ClickCallback<N> clickCallback, @NotNull Class<N> clazz, @Nullable Consumer<? super Audience> consumer) {
        return audience -> {
            if (clazz.isInstance(audience)) {
                clickCallback.accept((Audience)clazz.cast(audience));
            } else if (consumer != null) {
                consumer.accept(audience);
            }
        };
    }

    @CheckReturnValue
    @Contract(pure=true)
    @NotNull
    public static <W extends Audience, N extends W> ClickCallback<W> widen(@NotNull ClickCallback<N> clickCallback, @NotNull Class<N> clazz) {
        return ClickCallback.widen(clickCallback, clazz, null);
    }

    public void accept(@NotNull T var1);

    @CheckReturnValue
    @Contract(pure=true)
    @NotNull
    default public ClickCallback<T> filter(@NotNull Predicate<T> predicate) {
        return this.filter(predicate, null);
    }

    @CheckReturnValue
    @Contract(pure=true)
    @NotNull
    default public ClickCallback<T> filter(@NotNull Predicate<T> predicate, @Nullable Consumer<? super Audience> consumer) {
        return audience -> {
            if (predicate.test(audience)) {
                this.accept(audience);
            } else if (consumer != null) {
                consumer.accept(audience);
            }
        };
    }

    @CheckReturnValue
    @Contract(pure=true)
    @NotNull
    default public ClickCallback<T> requiringPermission(@NotNull String string) {
        return this.requiringPermission(string, null);
    }

    @CheckReturnValue
    @Contract(pure=true)
    @NotNull
    default public ClickCallback<T> requiringPermission(@NotNull String string, @Nullable Consumer<? super Audience> consumer) {
        return this.filter(audience -> audience.getOrDefault(PermissionChecker.POINTER, ClickCallbackInternals.ALWAYS_FALSE).test(string), consumer);
    }
}

