package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import org.jetbrains.annotations.NotNull;

class HoverEvent$Action$3 implements HoverEvent$Action$Renderer<HoverEvent$ShowEntity> {
   @NotNull
   public <C> HoverEvent$ShowEntity render(@NotNull ComponentRenderer<C> var1, @NotNull C var2, @NotNull HoverEvent$ShowEntity var3) {
      return HoverEvent$ShowEntity.access$100(var3) == null ? var3 : var3.name(var1.render(HoverEvent$ShowEntity.access$100(var3), var2));
   }
}
