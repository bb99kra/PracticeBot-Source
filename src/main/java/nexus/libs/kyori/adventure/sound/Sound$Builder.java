/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.sound;

import java.util.OptionalLong;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.Sound$Source;
import nexus.libs.kyori.adventure.sound.Sound$Source$Provider;
import nexus.libs.kyori.adventure.sound.Sound$Type;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Sound$Builder
extends AbstractBuilder<Sound> {
    @NotNull
    public Sound$Builder type(@NotNull Key var1);

    @NotNull
    public Sound$Builder type(@NotNull Sound.Type var1);

    @NotNull
    public Sound$Builder type(@NotNull Supplier<? extends Sound.Type> var1);

    @NotNull
    public Sound$Builder source(@NotNull Sound.Source var1);

    @NotNull
    public Sound$Builder source(Sound.Source.Provider var1);

    @NotNull
    public Sound$Builder volume(float var1);

    @NotNull
    public Sound$Builder pitch(float var1);

    @NotNull
    public Sound$Builder seed(long var1);

    @NotNull
    public Sound$Builder seed(@NotNull OptionalLong var1);
}

