package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.audience.Audience;
import org.jetbrains.annotations.NotNull;

final class ClickCallbackInternals$Fallback implements ClickCallback$Provider {
   @NotNull
   @Override
   public ClickEvent create(@NotNull ClickCallback<Audience> var1, ClickCallback$Options var2) {
      return ClickEvent.suggestCommand("Callbacks are not supported on this platform!");
   }
}
