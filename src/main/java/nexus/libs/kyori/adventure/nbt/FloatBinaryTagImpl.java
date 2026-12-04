package nexus.libs.kyori.adventure.nbt;

import java.util.stream.Stream;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Debug.Renderer;

@Renderer(
   text = "String.valueOf(this.value) + \"f\"",
   hasChildren = "false"
)
final class FloatBinaryTagImpl extends AbstractBinaryTag implements FloatBinaryTag {
   private final float value;

   FloatBinaryTagImpl(float var1) {
      this.value = var1;
   }

   @Override
   public float value() {
      return this.value;
   }

   @Override
   public byte byteValue() {
      return (byte)(ShadyPines.floor(this.value) & 0xFF);
   }

   @Override
   public double doubleValue() {
      return this.value;
   }

   @Override
   public float floatValue() {
      return this.value;
   }

   @Override
   public int intValue() {
      return ShadyPines.floor(this.value);
   }

   @Override
   public long longValue() {
      return (long)this.value;
   }

   @Override
   public short shortValue() {
      return (short)(ShadyPines.floor(this.value) & 65535);
   }

   @NotNull
   @Override
   public Number numberValue() {
      return this.value;
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         FloatBinaryTagImpl var2 = (FloatBinaryTagImpl)var1;
         return Float.floatToIntBits(this.value) == Float.floatToIntBits(var2.value);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Float.hashCode(this.value);
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("value", this.value));
   }
}
