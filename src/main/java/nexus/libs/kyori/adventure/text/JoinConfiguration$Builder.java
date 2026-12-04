/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.function.Function;
import java.util.function.Predicate;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.JoinConfiguration;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface JoinConfiguration$Builder
extends AbstractBuilder<JoinConfiguration>,
Buildable$Builder<JoinConfiguration> {
    @Contract(value="_ -> this")
    @NotNull
    public JoinConfiguration$Builder prefix(@Nullable ComponentLike var1);

    @Contract(value="_ -> this")
    @NotNull
    public JoinConfiguration$Builder suffix(@Nullable ComponentLike var1);

    @Contract(value="_ -> this")
    @NotNull
    public JoinConfiguration$Builder separator(@Nullable ComponentLike var1);

    @Contract(value="_ -> this")
    @NotNull
    public JoinConfiguration$Builder lastSeparator(@Nullable ComponentLike var1);

    @Contract(value="_ -> this")
    @NotNull
    public JoinConfiguration$Builder lastSeparatorIfSerial(@Nullable ComponentLike var1);

    @Contract(value="_ -> this")
    @NotNull
    public JoinConfiguration$Builder convertor(@NotNull Function<ComponentLike, Component> var1);

    @Contract(value="_ -> this")
    @NotNull
    public JoinConfiguration$Builder predicate(@NotNull Predicate<ComponentLike> var1);

    @Contract(value="_ -> this")
    @NotNull
    public JoinConfiguration$Builder parentStyle(@NotNull Style var1);
}

