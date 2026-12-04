/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import java.time.Duration;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.text.event.ClickCallback$Options;
import nexus.libs.kyori.adventure.text.event.ClickCallbackOptionsImpl$BuilderImpl;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

final class ClickCallbackOptionsImpl
implements ClickCallback$Options {
    static final ClickCallback$Options DEFAULT = new ClickCallbackOptionsImpl$BuilderImpl().build();
    private final int uses;
    private final Duration lifetime;

    ClickCallbackOptionsImpl(int n2, Duration duration) {
        this.uses = n2;
        this.lifetime = duration;
    }

    @Override
    public int uses() {
        return this.uses;
    }

    @Override
    @NotNull
    public Duration lifetime() {
        return this.lifetime;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("uses", this.uses), ExaminableProperty.of("expiration", this.lifetime));
    }

    public String toString() {
        return Internals.toString(this);
    }
}

