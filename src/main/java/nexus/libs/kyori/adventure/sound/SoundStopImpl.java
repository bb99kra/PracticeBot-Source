/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.sound;

import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.sound.Sound$Source;
import nexus.libs.kyori.adventure.sound.SoundStop;
import nexus.libs.kyori.adventure.sound.SoundStopImpl$1;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

abstract class SoundStopImpl
implements SoundStop {
    static final SoundStop ALL = new SoundStopImpl$1(null);
    private final Sound$Source source;

    SoundStopImpl(Sound$Source sound$Source) {
        this.source = sound$Source;
    }

    @Override
    public Sound$Source source() {
        return this.source;
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof SoundStopImpl)) {
            return false;
        }
        SoundStopImpl soundStopImpl = (SoundStopImpl)object;
        return Objects.equals(this.sound(), soundStopImpl.sound()) && Objects.equals((Object)this.source, (Object)soundStopImpl.source);
    }

    public int hashCode() {
        int n2 = Objects.hashCode(this.sound());
        n2 = 31 * n2 + Objects.hashCode((Object)this.source);
        return n2;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("name", this.sound()), ExaminableProperty.of("source", (Object)this.source));
    }

    public String toString() {
        return Internals.toString(this);
    }
}

