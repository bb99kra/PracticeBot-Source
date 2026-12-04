package nexus.libs.kyori.adventure.text.minimessage.translation;

import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.VirtualComponentRenderer;
import org.jetbrains.annotations.NotNull;

final class MiniMessageTranslatorTarget implements VirtualComponentRenderer<Void> {
   private final Pointered pointered;

   MiniMessageTranslatorTarget(@NotNull Pointered var1) {
      this.pointered = var1;
   }

   @NotNull
   Pointered pointered() {
      return this.pointered;
   }

   public ComponentLike apply(@NotNull Void var1) {
      return null;
   }
}
