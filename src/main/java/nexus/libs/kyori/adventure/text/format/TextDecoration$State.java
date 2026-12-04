package nexus.libs.kyori.adventure.text.format;

import java.util.Objects;
import nexus.libs.kyori.adventure.util.TriState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public enum TextDecoration$State {
   NOT_SET("not_set"),
   FALSE("false"),
   TRUE("true");

   private final String name;

   private TextDecoration$State(String var3) {
      this.name = var3;
   }

   @Override
   public String toString() {
      return this.name;
   }

   @NotNull
   public static TextDecoration$State byBoolean(boolean var0) {
      return var0 ? TRUE : FALSE;
   }

   @NotNull
   public static TextDecoration$State byBoolean(@Nullable Boolean var0) {
      return var0 == null ? NOT_SET : byBoolean(var0.booleanValue());
   }

   @NotNull
   public static TextDecoration$State byTriState(@NotNull TriState var0) {
      Objects.requireNonNull(var0);
      switch (var0) {
         case TRUE:
            return TRUE;
         case FALSE:
            return FALSE;
         case NOT_SET:
            return NOT_SET;
         default:
            throw new IllegalArgumentException("Unable to turn TriState: " + var0 + " into a TextDecoration.State");
      }
   }
}
