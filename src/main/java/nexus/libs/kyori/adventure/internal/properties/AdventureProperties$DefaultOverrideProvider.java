/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.internal.properties;

import nexus.libs.kyori.adventure.internal.properties.AdventureProperties$Property;
import nexus.libs.kyori.adventure.util.PlatformAPI;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PlatformAPI
@ApiStatus.Internal
public interface AdventureProperties$DefaultOverrideProvider {
    @Nullable
    public <T> T overrideDefault(@NotNull AdventureProperties.Property<T> var1, @Nullable T var2);
}

