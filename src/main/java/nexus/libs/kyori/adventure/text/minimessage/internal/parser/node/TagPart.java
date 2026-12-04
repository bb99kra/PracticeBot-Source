package nexus.libs.kyori.adventure.text.minimessage.internal.parser.node;

import nexus.libs.kyori.adventure.text.minimessage.internal.parser.Token;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenParser;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenParser$TagProvider;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag$Argument;
import org.jetbrains.annotations.NotNull;

public final class TagPart implements Tag$Argument {
   private final String value;
   private final Token token;

   public TagPart(@NotNull String var1, @NotNull Token var2, TokenParser$TagProvider var3) {
      String var4 = unquoteAndEscape(var1, var2.startIndex(), var2.endIndex());
      var4 = TokenParser.resolvePreProcessTags(var4, var3);
      this.value = var4;
      this.token = var2;
   }

   @NotNull
   @Override
   public String value() {
      return this.value;
   }

   @NotNull
   public Token token() {
      return this.token;
   }

   @NotNull
   public static String unquoteAndEscape(@NotNull String var0, int var1, int var2) {
      if (var1 == var2) {
         return "";
      } else {
         int var4 = var2;
         char var5 = var0.charAt(var1);
         char var6 = var0.charAt(var2 - 1);
         if (var5 != '\'' && var5 != '"') {
            return var0.substring(var1, var2);
         } else {
            int var3 = var1 + 1;
            if (var6 == '\'' || var6 == '"') {
               var4 = var2 - 1;
            }

            return var3 > var4 ? var0.substring(var1, var2) : TokenParser.unescape(var0, var3, var4, var1x -> var1x == var5 || var1x == 92);
         }
      }
   }

   @Override
   public String toString() {
      return this.value;
   }
}
