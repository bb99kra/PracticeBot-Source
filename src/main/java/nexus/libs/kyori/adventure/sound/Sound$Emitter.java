package nexus.libs.kyori.adventure.sound;

import org.jetbrains.annotations.NotNull;

public interface Sound$Emitter {
   @NotNull
   static Sound$Emitter self() {
      return SoundImpl.EMITTER_SELF;
   }
}
