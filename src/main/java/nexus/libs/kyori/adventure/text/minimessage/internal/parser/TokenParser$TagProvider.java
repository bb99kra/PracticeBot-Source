package nexus.libs.kyori.adventure.text.minimessage.internal.parser;

import java.util.Collections;
import java.util.List;
import java.util.Locale;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.node.TagNode;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag$Argument;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public interface TokenParser$TagProvider {
   @Nullable
   Tag resolve(@NotNull String var1, @NotNull List<? extends Tag$Argument> var2, @Nullable Token var3);

   @Nullable
   default Tag resolve(@NotNull String var1) {
      return this.resolve(var1, Collections.emptyList(), null);
   }

   @Nullable
   default Tag resolve(@NotNull TagNode var1) {
      return this.resolve(sanitizePlaceholderName(var1.name()), var1.parts().subList(1, var1.parts().size()), var1.token());
   }

   @NotNull
   static String sanitizePlaceholderName(@NotNull String var0) {
      return var0.toLowerCase(Locale.ROOT);
   }
}
