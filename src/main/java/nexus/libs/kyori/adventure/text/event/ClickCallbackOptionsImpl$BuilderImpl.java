/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import java.time.Duration;
import java.time.temporal.TemporalAmount;
import java.util.Objects;
import nexus.libs.kyori.adventure.text.event.ClickCallback;
import nexus.libs.kyori.adventure.text.event.ClickCallback$Options;
import nexus.libs.kyori.adventure.text.event.ClickCallback$Options$Builder;
import nexus.libs.kyori.adventure.text.event.ClickCallbackOptionsImpl;
import org.jetbrains.annotations.NotNull;

final class ClickCallbackOptionsImpl$BuilderImpl
implements ClickCallback$Options$Builder {
    private static final int DEFAULT_USES = 1;
    private int uses;
    private Duration lifetime;

    ClickCallbackOptionsImpl$BuilderImpl() {
        this.uses = 1;
        this.lifetime = ClickCallback.DEFAULT_LIFETIME;
    }

    ClickCallbackOptionsImpl$BuilderImpl(ClickCallback$Options clickCallback$Options) {
        this.uses = clickCallback$Options.uses();
        this.lifetime = clickCallback$Options.lifetime();
    }

    @Override
    public ClickCallback$Options build() {
        return new ClickCallbackOptionsImpl(this.uses, this.lifetime);
    }

    @Override
    @NotNull
    public ClickCallback$Options$Builder uses(int n2) {
        this.uses = n2;
        return this;
    }

    @Override
    @NotNull
    public ClickCallback$Options$Builder lifetime(@NotNull TemporalAmount temporalAmount) {
        this.lifetime = temporalAmount instanceof Duration ? (Duration)temporalAmount : Duration.from(Objects.requireNonNull(temporalAmount, "lifetime"));
        return this;
    }
}

