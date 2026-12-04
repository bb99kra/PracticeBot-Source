package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import org.jetbrains.annotations.NotNull;

interface HoverTag$ActionHandler<V> {
   @NotNull
   V parse(@NotNull ArgumentQueue var1, @NotNull Context var2);

   void emit(V var1, TokenEmitter var2);
}
