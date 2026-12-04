package nexus.libs.kyori.adventure.text.minimessage.internal.parser.node;

import nexus.libs.kyori.adventure.text.minimessage.internal.parser.Token;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenParser;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class TextNode extends ValueNode {
   private static boolean isEscape(int var0) {
      return var0 == 60 || var0 == 92;
   }

   public TextNode(@Nullable ElementNode var1, @NotNull Token var2, @NotNull String var3) {
      super(var1, var2, var3, TokenParser.unescape(var3, var2.startIndex(), var2.endIndex(), TextNode::isEscape));
   }

   @Override
   String valueName() {
      return "TextNode";
   }
}
