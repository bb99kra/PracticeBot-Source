package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface KeybindComponent$Builder extends ComponentBuilder<KeybindComponent, KeybindComponent$Builder> {
   @Contract("_ -> this")
   @NotNull
   KeybindComponent$Builder keybind(@NotNull String var1);

   @Contract(
      pure = true
   )
   @NotNull
   default KeybindComponent$Builder keybind(@NotNull KeybindComponent$KeybindLike var1) {
      return this.keybind(Objects.requireNonNull(var1, "keybind").asKeybind());
   }
}
