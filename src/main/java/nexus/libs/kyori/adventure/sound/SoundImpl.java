/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.sound;

import java.util.OptionalLong;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.Sound$Emitter;
import nexus.libs.kyori.adventure.sound.Sound$Source;
import nexus.libs.kyori.adventure.sound.SoundImpl$1;
import nexus.libs.kyori.adventure.sound.SoundStop;
import nexus.libs.kyori.adventure.util.ShadyPines;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

abstract class SoundImpl
implements Sound {
    static final Sound$Emitter EMITTER_SELF = new SoundImpl$1();
    private final Sound$Source source;
    private final float volume;
    private final float pitch;
    private final OptionalLong seed;
    private SoundStop stop;

    SoundImpl(@NotNull Sound$Source sound$Source, float f2, float f3, OptionalLong optionalLong) {
        this.source = sound$Source;
        this.volume = f2;
        this.pitch = f3;
        this.seed = optionalLong;
    }

    @Override
    @NotNull
    public Sound$Source source() {
        return this.source;
    }

    @Override
    public float volume() {
        return this.volume;
    }

    @Override
    public float pitch() {
        return this.pitch;
    }

    @Override
    @NotNull
    public OptionalLong seed() {
        return this.seed;
    }

    @Override
    @NotNull
    public SoundStop asStop() {
        if (this.stop == null) {
            this.stop = SoundStop.namedOnSource(this.name(), this.source());
        }
        return this.stop;
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof SoundImpl)) {
            return false;
        }
        SoundImpl soundImpl = (SoundImpl)object;
        return this.name().equals(soundImpl.name()) && this.source == soundImpl.source && ShadyPines.equals(this.volume, soundImpl.volume) && ShadyPines.equals(this.pitch, soundImpl.pitch) && this.seed.equals(soundImpl.seed);
    }

    public int hashCode() {
        int n2 = this.name().hashCode();
        n2 = 31 * n2 + this.source.hashCode();
        n2 = 31 * n2 + Float.hashCode(this.volume);
        n2 = 31 * n2 + Float.hashCode(this.pitch);
        n2 = 31 * n2 + this.seed.hashCode();
        return n2;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("name", this.name()), ExaminableProperty.of("source", (Object)this.source), ExaminableProperty.of("volume", this.volume), ExaminableProperty.of("pitch", this.pitch), ExaminableProperty.of("seed", this.seed));
    }

    public String toString() {
        return Internals.toString(this);
    }
}

