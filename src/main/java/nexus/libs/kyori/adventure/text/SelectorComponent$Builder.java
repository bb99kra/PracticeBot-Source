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
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.SelectorComponent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface SelectorComponent$Builder
extends ComponentBuilder<SelectorComponent, SelectorComponent$Builder> {
    @Contract(value="_ -> this")
    @NotNull
    public SelectorComponent$Builder pattern(@NotNull String var1);

    @Contract(value="_ -> this")
    @NotNull
    public SelectorComponent$Builder separator(@Nullable ComponentLike var1);
}

