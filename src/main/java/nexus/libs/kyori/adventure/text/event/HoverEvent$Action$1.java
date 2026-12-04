package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import org.jetbrains.annotations.NotNull;

class HoverEvent$Action$1 implements HoverEvent$Action$Renderer<Component> {
   @NotNull
   public <C> Component render(@NotNull ComponentRenderer<C> var1, @NotNull C var2, @NotNull Component var3) {
      return var1.render(var3, var2);
   }
}
