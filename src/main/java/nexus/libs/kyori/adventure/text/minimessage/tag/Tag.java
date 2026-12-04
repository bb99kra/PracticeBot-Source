package nexus.libs.kyori.adventure.text.minimessage.tag;

import java.util.Arrays;
import java.util.Objects;
import java.util.function.Consumer;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.format.Style$Builder;
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import org.jetbrains.annotations.NotNull;

public interface Tag {
   @NotNull
   static PreProcess preProcessParsed(@NotNull String var0) {
      return new PreProcessTagImpl(Objects.requireNonNull(var0, "content"));
   }

   @NotNull
   static Tag inserting(@NotNull Component var0) {
      return new InsertingImpl(true, Objects.requireNonNull(var0, "content must not be null"));
   }

   @NotNull
   static Tag inserting(@NotNull ComponentLike var0) {
      return inserting(Objects.requireNonNull(var0, "value").asComponent());
   }

   @NotNull
   static Tag selfClosingInserting(@NotNull Component var0) {
      return new InsertingImpl(false, Objects.requireNonNull(var0, "content must not be null"));
   }

   @NotNull
   static Tag selfClosingInserting(@NotNull ComponentLike var0) {
      return selfClosingInserting(Objects.requireNonNull(var0, "value").asComponent());
   }

   @NotNull
   static Tag styling(Consumer<Style$Builder> var0) {
      return new CallbackStylingTagImpl(var0);
   }

   @NotNull
   static Tag styling(@NotNull StyleBuilderApplicable... var0) {
      Objects.requireNonNull(var0, "actions");
      int var1 = 0;

      for (int var2 = var0.length; var1 < var2; var1++) {
         if (var0[var1] == null) {
            throw new NullPointerException("actions[" + var1 + "]");
         }
      }

      return new StylingTagImpl(Arrays.copyOf(var0, var0.length));
   }
}
