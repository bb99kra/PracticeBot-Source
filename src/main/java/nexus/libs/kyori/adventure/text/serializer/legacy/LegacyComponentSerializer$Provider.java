/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.util.function.Consumer;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer$Builder;
import nexus.libs.kyori.adventure.util.PlatformAPI;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@PlatformAPI
@ApiStatus.Internal
public interface LegacyComponentSerializer$Provider {
    @PlatformAPI
    @ApiStatus.Internal
    @NotNull
    public LegacyComponentSerializer legacyAmpersand();

    @PlatformAPI
    @ApiStatus.Internal
    @NotNull
    public LegacyComponentSerializer legacySection();

    @PlatformAPI
    @ApiStatus.Internal
    @NotNull
    public Consumer<LegacyComponentSerializer$Builder> legacy();
}

