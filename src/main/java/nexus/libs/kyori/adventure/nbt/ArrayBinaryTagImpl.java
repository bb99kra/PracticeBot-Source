package nexus.libs.kyori.adventure.nbt;

abstract class ArrayBinaryTagImpl extends AbstractBinaryTag implements ArrayBinaryTag {
   static void checkIndex(int var0, int var1) {
      if (var0 < 0 || var0 >= var1) {
         throw new IndexOutOfBoundsException("Index out of bounds: " + var0);
      }
   }
}
