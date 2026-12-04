package nexus.libs.kyori.adventure.text.minimessage.internal.parser.node;

import nexus.libs.kyori.adventure.text.minimessage.tree.Node$Root;
import org.jetbrains.annotations.NotNull;

public final class RootNode extends ElementNode implements Node$Root {
   private final String beforePreprocessing;

   public RootNode(@NotNull String var1, @NotNull String var2) {
      super(null, null, var1);
      this.beforePreprocessing = var2;
   }

   @NotNull
   @Override
   public String input() {
      return this.beforePreprocessing;
   }
}
