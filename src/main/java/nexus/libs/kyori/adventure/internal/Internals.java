package nexus.libs.kyori.adventure.internal;

import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.string.StringExaminer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public final class Internals {
   private Internals() {
   }

   @NotNull
   public static String toString(@NotNull Examinable var0) {
      return var0.examine(StringExaminer.simpleEscaping());
   }
}
