package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import org.jetbrains.annotations.NotNull;

class HoverEvent$Action$2 implements HoverEvent$Action$Renderer<HoverEvent$ShowItem> {
   @NotNull
   public <C> HoverEvent$ShowItem render(@NotNull ComponentRenderer<C> var1, @NotNull C var2, @NotNull HoverEvent$ShowItem var3) {
      return var3;
   }
}
