/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.sound;

import java.util.Objects;
import java.util.OptionalLong;
import java.util.function.Consumer;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.sound.Sound$Builder;
import nexus.libs.kyori.adventure.sound.Sound$Source;
import nexus.libs.kyori.adventure.sound.Sound$Source$Provider;
import nexus.libs.kyori.adventure.sound.Sound$Type;
import nexus.libs.kyori.adventure.sound.SoundImpl$BuilderImpl;
import nexus.libs.kyori.adventure.sound.SoundStop;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Sound
extends Examinable {
    @NotNull
    public static Sound$Builder sound() {
        return new SoundImpl$BuilderImpl();
    }

    @NotNull
    public static Sound$Builder sound(@NotNull Sound sound) {
        return new SoundImpl$BuilderImpl(sound);
    }

    @NotNull
    public static Sound sound(@NotNull Consumer<Sound$Builder> consumer) {
        return (Sound)AbstractBuilder.configureAndBuild(Sound.sound(), consumer);
    }

    @NotNull
    public static Sound sound(@NotNull Key key, @NotNull Sound$Source sound$Source, float f2, float f3) {
        return (Sound)Sound.sound().type(key).source(sound$Source).volume(f2).pitch(f3).build();
    }

    @NotNull
    public static Sound sound(@NotNull Sound$Type sound$Type, @NotNull Sound$Source sound$Source, float f2, float f3) {
        Objects.requireNonNull(sound$Type, "type");
        return Sound.sound(sound$Type.key(), sound$Source, f2, f3);
    }

    @NotNull
    public static Sound sound(@NotNull Supplier<? extends Sound$Type> supplier, @NotNull Sound$Source sound$Source, float f2, float f3) {
        return (Sound)Sound.sound().type(supplier).source(sound$Source).volume(f2).pitch(f3).build();
    }

    @NotNull
    public static Sound sound(@NotNull Key key, Sound$Source$Provider sound$Source$Provider, float f2, float f3) {
        return Sound.sound(key, sound$Source$Provider.soundSource(), f2, f3);
    }

    @NotNull
    public static Sound sound(@NotNull Sound$Type sound$Type, Sound$Source$Provider sound$Source$Provider, float f2, float f3) {
        return Sound.sound(sound$Type, sound$Source$Provider.soundSource(), f2, f3);
    }

    @NotNull
    public static Sound sound(@NotNull Supplier<? extends Sound$Type> supplier, Sound$Source$Provider sound$Source$Provider, float f2, float f3) {
        return Sound.sound(supplier, sound$Source$Provider.soundSource(), f2, f3);
    }

    @NotNull
    public Key name();

    @NotNull
    public Sound$Source source();

    public float volume();

    public float pitch();

    @NotNull
    public OptionalLong seed();

    @NotNull
    public SoundStop asStop();
}

