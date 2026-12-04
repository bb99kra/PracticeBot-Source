/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentBuilder;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.translation.Translatable;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface TranslatableComponent$Builder
extends ComponentBuilder<TranslatableComponent, TranslatableComponent$Builder> {
    @Contract(pure=true)
    @NotNull
    default public TranslatableComponent$Builder key(@NotNull Translatable translatable) {
        return this.key(Objects.requireNonNull(translatable, "translatable").translationKey());
    }

    @Contract(value="_ -> this")
    @NotNull
    public TranslatableComponent$Builder key(@NotNull String var1);

    @Deprecated
    @Contract(value="_ -> this")
    @NotNull
    default public TranslatableComponent$Builder args(@NotNull ComponentBuilder<?, ?> componentBuilder) {
        return this.arguments(componentBuilder);
    }

    @Deprecated
    @Contract(value="_ -> this")
    @NotNull
    default public TranslatableComponent$Builder args(ComponentBuilder<?, ?> ... componentBuilderArray) {
        return this.arguments(componentBuilderArray);
    }

    @Deprecated
    @Contract(value="_ -> this")
    @NotNull
    default public TranslatableComponent$Builder args(@NotNull Component component) {
        return this.arguments(component);
    }

    @Deprecated
    @Contract(value="_ -> this")
    @NotNull
    default public TranslatableComponent$Builder args(ComponentLike ... componentLikeArray) {
        return this.arguments(componentLikeArray);
    }

    @Deprecated
    @Contract(value="_ -> this")
    @NotNull
    default public TranslatableComponent$Builder args(@NotNull List<? extends ComponentLike> list) {
        return this.arguments(list);
    }

    @Contract(value="_ -> this")
    @NotNull
    public TranslatableComponent$Builder arguments(ComponentLike ... var1);

    @Contract(value="_ -> this")
    @NotNull
    public TranslatableComponent$Builder arguments(@NotNull List<? extends ComponentLike> var1);

    @Contract(value="_ -> this")
    @NotNull
    public TranslatableComponent$Builder fallback(@Nullable String var1);
}

