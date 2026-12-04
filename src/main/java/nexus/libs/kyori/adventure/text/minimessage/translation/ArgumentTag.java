package nexus.libs.kyori.adventure.text.minimessage.translation;

import java.util.List;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ArgumentTag implements TagResolver {
   private static final String NAME = "argument";
   private static final String NAME_1 = "arg";
   private final List<Tag> arguments;
   private final TagResolver tagResolver;

   ArgumentTag(@NotNull List<Tag> var1, @NotNull TagResolver var2) {
      this.arguments = var1;
      this.tagResolver = var2;
   }

   @Nullable
   @Override
   public Tag resolve(@NotNull String var1, @NotNull ArgumentQueue var2, @NotNull Context var3) {
      if (!var1.equals("argument") && !var1.equals("arg")) {
         return this.tagResolver.resolve(var1, var2, var3);
      } else {
         int var4 = var2.popOr("No argument number provided").asInt().orElseThrow(() -> var3.newException("Invalid argument number", var2));
         if (var4 >= 0 && var4 < this.arguments.size()) {
            return this.arguments.get(var4);
         } else {
            throw var3.newException("Invalid argument number", var2);
         }
      }
   }

   @Override
   public boolean has(@NotNull String var1) {
      return var1.equals("argument") || var1.equals("arg") || this.tagResolver.has(var1);
   }
}
