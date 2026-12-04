/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage;

import java.util.function.Consumer;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage$Builder;
import nexus.libs.kyori.adventure.util.PlatformAPI;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@PlatformAPI
@ApiStatus.Internal
public interface MiniMessage$Provider {
    @PlatformAPI
    @ApiStatus.Internal
    @NotNull
    public MiniMessage miniMessage();

    @PlatformAPI
    @ApiStatus.Internal
    @NotNull
    public Consumer<MiniMessage$Builder> builder();
}

