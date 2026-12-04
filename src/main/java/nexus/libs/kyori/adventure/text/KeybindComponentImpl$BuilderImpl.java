package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class KeybindComponentImpl$BuilderImpl extends AbstractComponentBuilder<KeybindComponent, KeybindComponent$Builder> implements KeybindComponent$Builder {
   @Nullable
   private String keybind;

   KeybindComponentImpl$BuilderImpl() {
   }

   KeybindComponentImpl$BuilderImpl(@NotNull KeybindComponent var1) {
      super(var1);
      this.keybind = var1.keybind();
   }

   @NotNull
   @Override
   public KeybindComponent$Builder keybind(@NotNull String var1) {
      this.keybind = Objects.requireNonNull(var1, "keybind");
      return this;
   }

   @NotNull
   public KeybindComponent build() {
      if (this.keybind == null) {
         throw new IllegalStateException("keybind must be set");
      } else {
         return KeybindComponentImpl.create(this.children, this.buildStyle(), this.keybind);
      }
   }
}
