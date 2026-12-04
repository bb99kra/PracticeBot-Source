/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import java.util.function.Consumer;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer$Builder;
import nexus.libs.kyori.adventure.util.PlatformAPI;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@PlatformAPI
@ApiStatus.Internal
public interface GsonComponentSerializer$Provider {
    @PlatformAPI
    @ApiStatus.Internal
    @NotNull
    public GsonComponentSerializer gson();

    @PlatformAPI
    @ApiStatus.Internal
    @NotNull
    public GsonComponentSerializer gsonLegacy();

    @PlatformAPI
    @ApiStatus.Internal
    @NotNull
    public Consumer<GsonComponentSerializer$Builder> builder();
}

