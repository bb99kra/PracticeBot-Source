package nexus.libs.kyori.adventure.text;

import org.jetbrains.annotations.NotNull;

public interface VirtualComponentRenderer<C> {
   ComponentLike apply(@NotNull C var1);

   @NotNull
   default String fallbackString() {
      return "";
   }
}
