/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.sound;

import java.util.Objects;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.sound.Sound$Source;
import nexus.libs.kyori.adventure.sound.Sound$Type;
import nexus.libs.kyori.adventure.sound.SoundStop$1;
import nexus.libs.kyori.adventure.sound.SoundStop$2;
import nexus.libs.kyori.adventure.sound.SoundStop$3;
import nexus.libs.kyori.adventure.sound.SoundStop$4;
import nexus.libs.kyori.adventure.sound.SoundStop$5;
import nexus.libs.kyori.adventure.sound.SoundStop$6;
import nexus.libs.kyori.adventure.sound.SoundStopImpl;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface SoundStop
extends Examinable {
    @NotNull
    public static SoundStop all() {
        return SoundStopImpl.ALL;
    }

    @NotNull
    public static SoundStop named(@NotNull Key key) {
        Objects.requireNonNull(key, "sound");
        return new SoundStop$1(null, key);
    }

    @NotNull
    public static SoundStop named(Sound$Type sound$Type) {
        Objects.requireNonNull(sound$Type, "sound");
        return new SoundStop$2(null, sound$Type);
    }

    @NotNull
    public static SoundStop named(@NotNull Supplier<? extends Sound$Type> supplier) {
        Objects.requireNonNull(supplier, "sound");
        return new SoundStop$3(null, supplier);
    }

    @NotNull
    public static SoundStop source(Sound$Source sound$Source) {
        Objects.requireNonNull(sound$Source, "source");
        return new SoundStop$4(sound$Source);
    }

    @NotNull
    public static SoundStop namedOnSource(@NotNull Key key, Sound$Source sound$Source) {
        Objects.requireNonNull(key, "sound");
        Objects.requireNonNull(sound$Source, "source");
        return new SoundStop$5(sound$Source, key);
    }

    @NotNull
    public static SoundStop namedOnSource(Sound$Type sound$Type, Sound$Source sound$Source) {
        Objects.requireNonNull(sound$Type, "sound");
        return SoundStop.namedOnSource(sound$Type.key(), sound$Source);
    }

    @NotNull
    public static SoundStop namedOnSource(@NotNull Supplier<? extends Sound$Type> supplier, Sound$Source sound$Source) {
        Objects.requireNonNull(supplier, "sound");
        Objects.requireNonNull(sound$Source, "source");
        return new SoundStop$6(sound$Source, supplier);
    }

    @Nullable
    public Key sound();

    public Sound$Source source();
}

