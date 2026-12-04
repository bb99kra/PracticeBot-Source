package nexus.libs.kyori.adventure.text.minimessage;

import java.util.function.Consumer;
import nexus.libs.kyori.adventure.util.PlatformAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;

@PlatformAPI
@Internal
public interface MiniMessage$Provider {
   @PlatformAPI
   @Internal
   @NotNull
   MiniMessage miniMessage();

   @PlatformAPI
   @Internal
   @NotNull
   Consumer<MiniMessage$Builder> builder();
}
