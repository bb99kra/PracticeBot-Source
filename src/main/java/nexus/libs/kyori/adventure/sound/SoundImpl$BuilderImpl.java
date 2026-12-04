/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.sound;

import java.util.Objects;
import java.util.OptionalLong;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.Sound$Builder;
import nexus.libs.kyori.adventure.sound.Sound$Source;
import nexus.libs.kyori.adventure.sound.Sound$Source$Provider;
import nexus.libs.kyori.adventure.sound.Sound$Type;
import nexus.libs.kyori.adventure.sound.SoundImpl$Eager;
import nexus.libs.kyori.adventure.sound.SoundImpl$Lazy;
import org.jetbrains.annotations.NotNull;

final class SoundImpl$BuilderImpl
implements Sound$Builder {
    private static final float DEFAULT_VOLUME = 1.0f;
    private static final float DEFAULT_PITCH = 1.0f;
    private Key eagerType;
    private Supplier<? extends Sound$Type> lazyType;
    private Sound$Source source = Sound$Source.MASTER;
    private float volume = 1.0f;
    private float pitch = 1.0f;
    private OptionalLong seed = OptionalLong.empty();

    SoundImpl$BuilderImpl() {
    }

    SoundImpl$BuilderImpl(@NotNull Sound sound) {
        if (sound instanceof SoundImpl$Eager) {
            this.type(((SoundImpl$Eager)sound).name);
        } else if (sound instanceof SoundImpl$Lazy) {
            this.type(((SoundImpl$Lazy)sound).supplier);
        } else {
            throw new IllegalArgumentException("Unknown sound type " + sound + ", must be Eager or Lazy");
        }
        this.source(sound.source()).volume(sound.volume()).pitch(sound.pitch()).seed(sound.seed());
    }

    @Override
    @NotNull
    public Sound$Builder type(@NotNull Key key) {
        this.eagerType = Objects.requireNonNull(key, "type");
        this.lazyType = null;
        return this;
    }

    @Override
    @NotNull
    public Sound$Builder type(@NotNull Sound$Type sound$Type) {
        this.eagerType = Objects.requireNonNull(Objects.requireNonNull(sound$Type, "type").key(), "type.key()");
        this.lazyType = null;
        return this;
    }

    @Override
    @NotNull
    public Sound$Builder type(@NotNull Supplier<? extends Sound$Type> supplier) {
        this.lazyType = Objects.requireNonNull(supplier, "typeSupplier");
        this.eagerType = null;
        return this;
    }

    @Override
    @NotNull
    public Sound$Builder source(@NotNull Sound$Source sound$Source) {
        this.source = Objects.requireNonNull(sound$Source, "source");
        return this;
    }

    @Override
    @NotNull
    public Sound$Builder source(Sound$Source$Provider sound$Source$Provider) {
        return this.source(sound$Source$Provider.soundSource());
    }

    @Override
    @NotNull
    public Sound$Builder volume(float f2) {
        this.volume = f2;
        return this;
    }

    @Override
    @NotNull
    public Sound$Builder pitch(float f2) {
        this.pitch = f2;
        return this;
    }

    @Override
    @NotNull
    public Sound$Builder seed(long l2) {
        this.seed = OptionalLong.of(l2);
        return this;
    }

    @Override
    @NotNull
    public Sound$Builder seed(@NotNull OptionalLong optionalLong) {
        this.seed = Objects.requireNonNull(optionalLong, "seed");
        return this;
    }

    @Override
    @NotNull
    public Sound build() {
        if (this.eagerType != null) {
            return new SoundImpl$Eager(this.eagerType, this.source, this.volume, this.pitch, this.seed);
        }
        if (this.lazyType != null) {
            return new SoundImpl$Lazy(this.lazyType, this.source, this.volume, this.pitch, this.seed);
        }
        throw new IllegalStateException("A sound type must be provided to build a sound");
    }
}

