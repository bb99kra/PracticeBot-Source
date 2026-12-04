package nexus.libs.kyori.adventure.sound;

import java.util.function.Supplier;
import nexus.libs.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;

class SoundStop$6 extends SoundStopImpl {
   SoundStop$6(Sound$Source var1, Supplier var2) {
      super(var1);
      this.val$sound = var2;
   }

   @NotNull
   @Override
   public Key sound() {
      return ((Sound$Type)this.val$sound.get()).key();
   }
}
