/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.title;

import java.time.Duration;
import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.title.Title$Times;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class TitleImpl$TimesImpl
implements Title$Times {
    private final Duration fadeIn;
    private final Duration stay;
    private final Duration fadeOut;

    TitleImpl$TimesImpl(@NotNull Duration duration, @NotNull Duration duration2, @NotNull Duration duration3) {
        this.fadeIn = Objects.requireNonNull(duration, "fadeIn");
        this.stay = Objects.requireNonNull(duration2, "stay");
        this.fadeOut = Objects.requireNonNull(duration3, "fadeOut");
    }

    @Override
    @NotNull
    public Duration fadeIn() {
        return this.fadeIn;
    }

    @Override
    @NotNull
    public Duration stay() {
        return this.stay;
    }

    @Override
    @NotNull
    public Duration fadeOut() {
        return this.fadeOut;
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof TitleImpl$TimesImpl)) {
            return false;
        }
        TitleImpl$TimesImpl titleImpl$TimesImpl = (TitleImpl$TimesImpl)object;
        return this.fadeIn.equals(titleImpl$TimesImpl.fadeIn) && this.stay.equals(titleImpl$TimesImpl.stay) && this.fadeOut.equals(titleImpl$TimesImpl.fadeOut);
    }

    public int hashCode() {
        int n2 = this.fadeIn.hashCode();
        n2 = 31 * n2 + this.stay.hashCode();
        n2 = 31 * n2 + this.fadeOut.hashCode();
        return n2;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("fadeIn", this.fadeIn), ExaminableProperty.of("stay", this.stay), ExaminableProperty.of("fadeOut", this.fadeOut));
    }

    public String toString() {
        return Internals.toString(this);
    }
}

