package nexus.libs.kyori.adventure.text.minimessage.internal.parser.match;

import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenType;
import org.jetbrains.annotations.MustBeInvokedByOverriders;
import org.jetbrains.annotations.NotNull;

public abstract class MatchedTokenConsumer<T> {
   protected final String input;
   private int lastIndex = -1;

   public MatchedTokenConsumer(@NotNull String var1) {
      this.input = var1;
   }

   @MustBeInvokedByOverriders
   public void accept(int var1, int var2, @NotNull TokenType var3) {
      this.lastIndex = var2;
   }

   public abstract T result();

   public final int lastEndIndex() {
      return this.lastIndex;
   }
}
