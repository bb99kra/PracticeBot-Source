package nexus.libs.kyori.adventure.text.serializer.gson;

import java.util.function.Consumer;
import nexus.libs.kyori.adventure.util.PlatformAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;

@PlatformAPI
@Internal
public interface GsonComponentSerializer$Provider {
   @PlatformAPI
   @Internal
   @NotNull
   GsonComponentSerializer gson();

   @PlatformAPI
   @Internal
   @NotNull
   GsonComponentSerializer gsonLegacy();

   @PlatformAPI
   @Internal
   @NotNull
   Consumer<GsonComponentSerializer$Builder> builder();
}
