package nexus.libs.kyori.adventure.nbt;

import java.util.stream.Stream;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Debug.Renderer;

@Renderer(
   text = "\"\\\"\" + this.value + \"\\\"\"",
   hasChildren = "false"
)
final class StringBinaryTagImpl extends AbstractBinaryTag implements StringBinaryTag {
   private final String value;

   StringBinaryTagImpl(String var1) {
      this.value = var1;
   }

   @NotNull
   @Override
   public String value() {
      return this.value;
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         StringBinaryTagImpl var2 = (StringBinaryTagImpl)var1;
         return this.value.equals(var2.value);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.value.hashCode();
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("value", this.value));
   }
}
