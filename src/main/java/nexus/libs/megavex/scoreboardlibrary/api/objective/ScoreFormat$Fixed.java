package nexus.libs.megavex.scoreboardlibrary.api.objective;

import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

public class ScoreFormat$Fixed implements ScoreFormat {
   private final Component content;

   public ScoreFormat$Fixed(@NotNull Component var1) {
      this.content = var1;
   }

   @NotNull
   public Component content() {
      return this.content;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ScoreFormat$Fixed var2 = (ScoreFormat$Fixed)var1;
         return this.content.equals(var2.content);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.content.hashCode();
   }

   @Override
   public String toString() {
      return "Fixed{content=" + this.content + "}";
   }
}
