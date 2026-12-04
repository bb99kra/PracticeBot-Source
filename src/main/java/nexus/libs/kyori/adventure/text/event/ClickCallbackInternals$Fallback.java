/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.text.event.ClickCallback;
import nexus.libs.kyori.adventure.text.event.ClickCallback$Options;
import nexus.libs.kyori.adventure.text.event.ClickCallback$Provider;
import nexus.libs.kyori.adventure.text.event.ClickEvent;
import org.jetbrains.annotations.NotNull;

final class ClickCallbackInternals$Fallback
implements ClickCallback$Provider {
    ClickCallbackInternals$Fallback() {
    }

    @Override
    @NotNull
    public ClickEvent create(@NotNull ClickCallback<Audience> clickCallback, ClickCallback$Options clickCallback$Options) {
        return ClickEvent.suggestCommand("Callbacks are not supported on this platform!");
    }
}

