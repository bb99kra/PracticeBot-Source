package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.util.function.Consumer;
import nexus.libs.kyori.adventure.util.PlatformAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;

@PlatformAPI
@Internal
public interface LegacyComponentSerializer$Provider {
   @PlatformAPI
   @Internal
   @NotNull
   LegacyComponentSerializer legacyAmpersand();

   @PlatformAPI
   @Internal
   @NotNull
   LegacyComponentSerializer legacySection();

   @PlatformAPI
   @Internal
   @NotNull
   Consumer<LegacyComponentSerializer$Builder> legacy();
}
