package nexus.libs.kyori.adventure.sound;

import java.util.OptionalLong;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;

final class SoundImpl$Lazy extends SoundImpl {
   final Supplier<? extends Sound$Type> supplier;

   SoundImpl$Lazy(@NotNull Supplier<? extends Sound$Type> var1, @NotNull Sound$Source var2, float var3, float var4, OptionalLong var5) {
      super(var2, var3, var4, var5);
      this.supplier = var1;
   }

   @NotNull
   @Override
   public Key name() {
      return this.supplier.get().key();
   }
}
