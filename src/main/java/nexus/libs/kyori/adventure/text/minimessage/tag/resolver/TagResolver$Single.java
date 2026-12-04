package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.TagPattern;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface TagResolver$Single extends TagResolver$WithoutArguments {
   @NotNull
   String key();

   @NotNull
   Tag tag();

   @Nullable
   @Override
   default Tag resolve(@TagPattern @NotNull String var1) {
      return this.has(var1) ? this.tag() : null;
   }

   @Override
   default boolean has(@NotNull String var1) {
      return var1.equalsIgnoreCase(this.key());
   }
}
