/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.object;

import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$Builder;
import nexus.libs.kyori.adventure.util.PlatformAPI;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

public interface PlayerHeadObjectContents$SkinSource {
    @PlatformAPI
    @ApiStatus.Internal
    public void applySkinToPlayerHeadContents(@NotNull PlayerHeadObjectContents$Builder var1);
}

