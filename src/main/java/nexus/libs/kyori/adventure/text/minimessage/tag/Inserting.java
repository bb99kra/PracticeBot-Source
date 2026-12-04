package nexus.libs.kyori.adventure.text.minimessage.tag;

import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

public interface Inserting extends Tag {
   @NotNull
   Component value();

   default boolean allowsChildren() {
      return true;
   }
}
