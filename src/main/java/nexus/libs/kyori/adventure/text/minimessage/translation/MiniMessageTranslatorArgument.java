package nexus.libs.kyori.adventure.text.minimessage.translation;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.VirtualComponentRenderer;
import nexus.libs.kyori.adventure.text.minimessage.internal.TagInternals;
import nexus.libs.kyori.adventure.text.minimessage.tag.TagPattern;
import org.jetbrains.annotations.NotNull;

final class MiniMessageTranslatorArgument<T> implements VirtualComponentRenderer<Void> {
   @NotNull
   private final String name;
   @NotNull
   private final T data;

   MiniMessageTranslatorArgument(@TagPattern @NotNull String var1, @NotNull T var2) {
      Objects.requireNonNull(var1, "name");
      Objects.requireNonNull(var2, "data");
      TagInternals.assertValidTagName(var1);
      this.name = var1;
      this.data = (T)var2;
   }

   @NotNull
   public String name() {
      return this.name;
   }

   @NotNull
   public T data() {
      return this.data;
   }

   public ComponentLike apply(@NotNull Void var1) {
      return this.data instanceof ComponentLike ? (ComponentLike)this.data : null;
   }
}
