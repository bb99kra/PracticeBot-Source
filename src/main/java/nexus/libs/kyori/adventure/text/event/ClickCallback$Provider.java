/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.text.event.ClickCallback;
import nexus.libs.kyori.adventure.text.event.ClickCallback$Options;
import nexus.libs.kyori.adventure.text.event.ClickEvent;
import nexus.libs.kyori.adventure.util.PlatformAPI;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@PlatformAPI
@ApiStatus.Internal
public interface ClickCallback$Provider {
    @NotNull
    public ClickEvent create(@NotNull ClickCallback<Audience> var1, @NotNull ClickCallback$Options var2);
}

