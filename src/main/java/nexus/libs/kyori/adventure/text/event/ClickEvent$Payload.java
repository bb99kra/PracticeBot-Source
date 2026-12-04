package nexus.libs.kyori.adventure.text.event;

import java.util.Objects;
import nexus.libs.kyori.adventure.dialog.DialogLike;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;

public interface ClickEvent$Payload extends Examinable {
   static ClickEvent$Payload$Text string(@NotNull String var0) {
      Objects.requireNonNull(var0, "value");
      return new PayloadImpl$TextImpl(var0);
   }

   static ClickEvent$Payload$Int integer(int var0) {
      return new PayloadImpl$IntImpl(var0);
   }

   static ClickEvent$Payload$Dialog dialog(@NotNull DialogLike var0) {
      Objects.requireNonNull(var0, "dialog");
      return new PayloadImpl$DialogImpl(var0);
   }

   @Deprecated
   static ClickEvent$Payload$Custom custom(@NotNull Key var0, @NotNull String var1) {
      return custom(var0, BinaryTagHolder.binaryTagHolder(var1));
   }

   static ClickEvent$Payload$Custom custom(@NotNull Key var0, @NotNull BinaryTagHolder var1) {
      Objects.requireNonNull(var0, "key");
      Objects.requireNonNull(var1, "nbt");
      return new PayloadImpl$CustomImpl(var0, var1);
   }
}
