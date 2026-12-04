package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import java.util.Set;
import java.util.function.BiFunction;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class TagResolver$1 implements TagResolver {
   TagResolver$1(Set var1, BiFunction var2) {
      this.val$names = var1;
      this.val$handler = var2;
   }

   @Nullable
   @Override
   public Tag resolve(@NotNull String var1, @NotNull ArgumentQueue var2, @NotNull Context var3) {
      return !this.val$names.contains(var1) ? null : (Tag)this.val$handler.apply(var2, var3);
   }

   @Override
   public boolean has(@NotNull String var1) {
      return this.val$names.contains(var1);
   }
}
