package nexus.libs.kyori.adventure.text.serializer.json;

import java.util.function.Supplier;
import nexus.libs.kyori.adventure.util.PlatformAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;

@PlatformAPI
@Internal
public interface JSONComponentSerializer$Provider {
   @PlatformAPI
   @Internal
   @NotNull
   JSONComponentSerializer instance();

   @PlatformAPI
   @Internal
   @NotNull
   Supplier<JSONComponentSerializer$Builder> builder();
}
