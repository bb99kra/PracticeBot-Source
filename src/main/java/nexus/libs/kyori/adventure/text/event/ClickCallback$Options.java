/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import java.time.Duration;
import nexus.libs.kyori.adventure.text.event.ClickCallback$Options$Builder;
import nexus.libs.kyori.adventure.text.event.ClickCallbackOptionsImpl$BuilderImpl;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface ClickCallback$Options
extends Examinable {
    @NotNull
    public static ClickCallback$Options$Builder builder() {
        return new ClickCallbackOptionsImpl$BuilderImpl();
    }

    @NotNull
    public static ClickCallback$Options$Builder builder(@NotNull ClickCallback$Options clickCallback$Options) {
        return new ClickCallbackOptionsImpl$BuilderImpl(clickCallback$Options);
    }

    public int uses();

    @NotNull
    public Duration lifetime();
}

