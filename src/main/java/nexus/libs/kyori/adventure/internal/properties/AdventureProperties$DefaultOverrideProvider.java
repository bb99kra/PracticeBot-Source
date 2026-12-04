package nexus.libs.kyori.adventure.internal.properties;

import nexus.libs.kyori.adventure.util.PlatformAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

@PlatformAPI
@Internal
public interface AdventureProperties$DefaultOverrideProvider {
   @Nullable
   <T> T overrideDefault(@NotNull AdventureProperties$Property<T> var1, @Nullable T var2);
}
