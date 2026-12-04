package nexus.libs.kyori.adventure.text.minimessage.tag.resolver;

import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.TagPattern;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface TagResolver$WithoutArguments extends TagResolver {
   @Nullable
   Tag resolve(@TagPattern @NotNull String var1);

   @Override
   default boolean has(@NotNull String var1) {
      return this.resolve(var1) != null;
   }

   @Nullable
   @Override
   default Tag resolve(@TagPattern @NotNull String var1, @NotNull ArgumentQueue var2, @NotNull Context var3) {
      Tag var4 = this.resolve(var1);
      if (var4 != null && var2.hasNext()) {
         throw var3.newException("Tag '<" + var1 + ">' does not accept any arguments");
      } else {
         return var4;
      }
   }
}
