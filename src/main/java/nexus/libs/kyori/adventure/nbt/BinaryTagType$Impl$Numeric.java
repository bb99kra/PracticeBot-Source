package nexus.libs.kyori.adventure.nbt;

import org.jetbrains.annotations.Nullable;

class BinaryTagType$Impl$Numeric<T extends BinaryTag> extends BinaryTagType$Impl<T> {
   BinaryTagType$Impl$Numeric(Class<T> var1, byte var2, BinaryTagType$Reader<T> var3, @Nullable BinaryTagType$Writer<T> var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   boolean numeric() {
      return true;
   }

   @Override
   public String toString() {
      return BinaryTagType.class.getSimpleName() + '[' + this.type.getSimpleName() + " " + this.id + " (numeric)]";
   }
}
