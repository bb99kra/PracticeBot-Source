package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.function.Consumer;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.VirtualComponentRenderer;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class AbstractColorChangingTag$TagInfoHolder implements VirtualComponentRenderer<Void>, Emitable {
   private final Consumer<TokenEmitter> output;
   private final Component originalComp;

   AbstractColorChangingTag$TagInfoHolder(Consumer<TokenEmitter> var1, Component var2) {
      this.output = var1;
      this.originalComp = var2;
   }

   public ComponentLike apply(@NotNull Void var1) {
      return this.originalComp;
   }

   @NotNull
   @Override
   public String fallbackString() {
      return "";
   }

   @Override
   public void emit(@NotNull TokenEmitter var1) {
      this.output.accept(var1);
   }

   @Nullable
   @Override
   public Component substitute() {
      return this.originalComp;
   }
}
