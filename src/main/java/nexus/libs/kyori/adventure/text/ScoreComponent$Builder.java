/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import nexus.libs.kyori.adventure.text.ComponentBuilder;
import nexus.libs.kyori.adventure.text.ScoreComponent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ScoreComponent$Builder
extends ComponentBuilder<ScoreComponent, ScoreComponent$Builder> {
    @Contract(value="_ -> this")
    @NotNull
    public ScoreComponent$Builder name(@NotNull String var1);

    @Contract(value="_ -> this")
    @NotNull
    public ScoreComponent$Builder objective(@NotNull String var1);

    @Deprecated
    @Contract(value="_ -> this")
    @NotNull
    public ScoreComponent$Builder value(@Nullable String var1);
}

