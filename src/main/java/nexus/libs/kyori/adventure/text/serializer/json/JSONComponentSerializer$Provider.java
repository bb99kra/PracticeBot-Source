/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.serializer.json;

import java.util.function.Supplier;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer$Builder;
import nexus.libs.kyori.adventure.util.PlatformAPI;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@PlatformAPI
@ApiStatus.Internal
public interface JSONComponentSerializer$Provider {
    @PlatformAPI
    @ApiStatus.Internal
    @NotNull
    public JSONComponentSerializer instance();

    @PlatformAPI
    @ApiStatus.Internal
    @NotNull
    public Supplier<JSONComponentSerializer$Builder> builder();
}

