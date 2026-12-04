package nexus.libs.kyori.adventure.text;

import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.text.format.Style;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class KeybindComponentImpl extends AbstractComponent implements KeybindComponent {
   private final String keybind;

   static KeybindComponent create(@NotNull List<? extends ComponentLike> var0, @NotNull Style var1, @NotNull String var2) {
      return new KeybindComponentImpl(
         ComponentLike.asComponents(var0, IS_NOT_EMPTY), Objects.requireNonNull(var1, "style"), Objects.requireNonNull(var2, "keybind")
      );
   }

   KeybindComponentImpl(@NotNull List<Component> var1, @NotNull Style var2, @NotNull String var3) {
      super(var1, var2);
      this.keybind = var3;
   }

   @NotNull
   @Override
   public String keybind() {
      return this.keybind;
   }

   @NotNull
   @Override
   public KeybindComponent keybind(@NotNull String var1) {
      return (KeybindComponent)(Objects.equals(this.keybind, var1) ? this : create(this.children, this.style, var1));
   }

   @NotNull
   public KeybindComponent children(@NotNull List<? extends ComponentLike> var1) {
      return create(var1, this.style, this.keybind);
   }

   @NotNull
   public KeybindComponent style(@NotNull Style var1) {
      return create(this.children, var1, this.keybind);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof KeybindComponent)) {
         return false;
      } else if (!super.equals(var1)) {
         return false;
      } else {
         KeybindComponent var2 = (KeybindComponent)var1;
         return Objects.equals(this.keybind, var2.keybind());
      }
   }

   @Override
   public int hashCode() {
      int var1 = super.hashCode();
      return 31 * var1 + this.keybind.hashCode();
   }

   @Override
   public String toString() {
      return Internals.toString(this);
   }

   @NotNull
   public KeybindComponent$Builder toBuilder() {
      return new KeybindComponentImpl$BuilderImpl(this);
   }
}
