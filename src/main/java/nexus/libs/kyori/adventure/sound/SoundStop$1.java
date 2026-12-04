package nexus.libs.kyori.adventure.sound;

import nexus.libs.kyori.adventure.key.Key;
import org.jetbrains.annotations.NotNull;

class SoundStop$1 extends SoundStopImpl {
   SoundStop$1(Sound$Source var1, Key var2) {
      super(var1);
      this.val$sound = var2;
   }

   @NotNull
   @Override
   public Key sound() {
      return this.val$sound;
   }
}
