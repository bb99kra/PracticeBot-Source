package nexus.libs.megavex.scoreboardlibrary.api.objective;

import nexus.libs.kyori.adventure.text.format.Style;
import org.jetbrains.annotations.NotNull;

public class ScoreFormat$Styled implements ScoreFormat {
   private final Style style;

   public ScoreFormat$Styled(@NotNull Style var1) {
      this.style = var1;
   }

   @NotNull
   public Style style() {
      return this.style;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ScoreFormat$Styled var2 = (ScoreFormat$Styled)var1;
         return this.style.equals(var2.style);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.style.hashCode();
   }

   @Override
   public String toString() {
      return "Styled{style=" + this.style + "}";
   }
}
