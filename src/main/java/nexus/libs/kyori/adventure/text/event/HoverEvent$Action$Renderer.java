package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import org.jetbrains.annotations.NotNull;

@FunctionalInterface
interface HoverEvent$Action$Renderer<V> {
   @NotNull
   <C> V render(@NotNull ComponentRenderer<C> var1, @NotNull C var2, @NotNull V var3);
}
