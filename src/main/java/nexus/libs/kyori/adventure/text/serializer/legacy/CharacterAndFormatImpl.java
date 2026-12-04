package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.util.Objects;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.text.format.TextFormat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class CharacterAndFormatImpl implements CharacterAndFormat {
   private final char character;
   private final TextFormat format;
   private final boolean caseInsensitive;

   CharacterAndFormatImpl(char var1, @NotNull TextFormat var2, boolean var3) {
      this.character = var1;
      this.format = Objects.requireNonNull(var2, "format");
      this.caseInsensitive = var3;
   }

   @Override
   public char character() {
      return this.character;
   }

   @NotNull
   @Override
   public TextFormat format() {
      return this.format;
   }

   @Override
   public boolean caseInsensitive() {
      return this.caseInsensitive;
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof CharacterAndFormatImpl)) {
         return false;
      } else {
         CharacterAndFormatImpl var2 = (CharacterAndFormatImpl)var1;
         return this.character == var2.character && this.format.equals(var2.format) && this.caseInsensitive == var2.caseInsensitive;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.character;
      var1 = 31 * var1 + this.format.hashCode();
      return 31 * var1 + Boolean.hashCode(this.caseInsensitive);
   }

   @NotNull
   @Override
   public String toString() {
      return Internals.toString(this);
   }
}
