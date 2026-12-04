package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import org.jetbrains.annotations.NotNull;

final class HoverTag$ShowText implements HoverTag$ActionHandler<Component> {
   private static final HoverTag$ShowText INSTANCE = new HoverTag$ShowText();

   private HoverTag$ShowText() {
   }

   @NotNull
   public Component parse(@NotNull ArgumentQueue var1, @NotNull Context var2) {
      return var2.deserialize(var1.popOr("show_text action requires a message").value());
   }

   public void emit(Component var1, TokenEmitter var2) {
      var2.argument(var1);
   }
}
