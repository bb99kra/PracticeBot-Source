package nexus.libs.kyori.adventure.text.serializer.json;

import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

final class DummyJSONComponentSerializer implements JSONComponentSerializer {
   static final JSONComponentSerializer INSTANCE = new DummyJSONComponentSerializer();
   private static final String UNSUPPORTED_MESSAGE = "No JsonComponentSerializer implementation found\n\nAre you missing an implementation artifact like adventure-text-serializer-gson?\nIs your environment configured in a way that causes ServiceLoader to malfunction?";

   @NotNull
   public Component deserialize(@NotNull String var1) {
      throw new UnsupportedOperationException(
         "No JsonComponentSerializer implementation found\n\nAre you missing an implementation artifact like adventure-text-serializer-gson?\nIs your environment configured in a way that causes ServiceLoader to malfunction?"
      );
   }

   @NotNull
   public String serialize(@NotNull Component var1) {
      throw new UnsupportedOperationException(
         "No JsonComponentSerializer implementation found\n\nAre you missing an implementation artifact like adventure-text-serializer-gson?\nIs your environment configured in a way that causes ServiceLoader to malfunction?"
      );
   }
}
