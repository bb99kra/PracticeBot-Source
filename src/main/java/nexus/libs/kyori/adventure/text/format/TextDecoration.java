package nexus.libs.kyori.adventure.text.format;

import nexus.libs.kyori.adventure.util.Index;
import nexus.libs.kyori.adventure.util.TriState;
import org.jetbrains.annotations.NotNull;

public enum TextDecoration implements StyleBuilderApplicable, TextFormat {
   OBFUSCATED("obfuscated"),
   BOLD("bold"),
   STRIKETHROUGH("strikethrough"),
   UNDERLINED("underlined"),
   ITALIC("italic");

   public static final Index<String, TextDecoration> NAMES = Index.create(TextDecoration.class, var0 -> var0.name);
   private final String name;

   private TextDecoration(String var3) {
      this.name = var3;
   }

   @Deprecated
   @NotNull
   public final TextDecorationAndState as(boolean var1) {
      return this.withState(var1);
   }

   @Deprecated
   @NotNull
   public final TextDecorationAndState as(@NotNull TextDecoration$State var1) {
      return this.withState(var1);
   }

   @NotNull
   public final TextDecorationAndState withState(boolean var1) {
      return new TextDecorationAndStateImpl(this, TextDecoration$State.byBoolean(var1));
   }

   @NotNull
   public final TextDecorationAndState withState(@NotNull TextDecoration$State var1) {
      return new TextDecorationAndStateImpl(this, var1);
   }

   @NotNull
   public final TextDecorationAndState withState(@NotNull TriState var1) {
      return new TextDecorationAndStateImpl(this, TextDecoration$State.byTriState(var1));
   }

   @Override
   public void styleApply(Style$Builder var1) {
      var1.decorate(this);
   }

   @NotNull
   @Override
   public String toString() {
      return this.name;
   }
}
