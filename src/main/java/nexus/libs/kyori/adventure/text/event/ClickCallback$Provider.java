package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.util.PlatformAPI;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;

@PlatformAPI
@Internal
public interface ClickCallback$Provider {
   @NotNull
   ClickEvent create(@NotNull ClickCallback<Audience> var1, @NotNull ClickCallback$Options var2);
}
