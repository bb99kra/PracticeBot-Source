package nexus.libs.kyori.adventure.sound;

import java.util.OptionalLong;
import nexus.libs.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;

final class SoundImpl$Eager extends SoundImpl {
   final Key name;

   SoundImpl$Eager(@NotNull Key var1, @NotNull Sound$Source var2, float var3, float var4, OptionalLong var5) {
      super(var2, var3, var4, var5);
      this.name = var1;
   }

   @NotNull
   @Override
   public Key name() {
      return this.name;
   }
}
