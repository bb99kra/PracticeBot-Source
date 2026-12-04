package nexus.libs.kyori.adventure.nbt;

final class ShadyPines {
   private ShadyPines() {
   }

   static int floor(double var0) {
      int var2 = (int)var0;
      return var0 < var2 ? var2 - 1 : var2;
   }

   static int floor(float var0) {
      int var1 = (int)var0;
      return var0 < var1 ? var1 - 1 : var1;
   }
}
