package nexus.libs.kyori.adventure.text.minimessage.internal.serializer;

import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface Emitable {
   void emit(@NotNull TokenEmitter var1);

   @Nullable
   default Component substitute() {
      return null;
   }
}
