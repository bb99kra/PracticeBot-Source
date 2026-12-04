package nexus.libs.kyori.adventure.nbt;

import java.util.Collections;

final class ListBinaryTag0 {
   private static final String WRAPPER_KEY = "";

   private ListBinaryTag0() {
   }

   static BinaryTag unbox(CompoundBinaryTag var0) {
      if (var0.size() == 1) {
         BinaryTag var1 = var0.get("");
         if (var1 != null) {
            return var1;
         }
      }

      return var0;
   }

   static CompoundBinaryTag box(BinaryTag var0) {
      return (CompoundBinaryTag)(needsBox(var0) ? new CompoundBinaryTagImpl(Collections.singletonMap("", var0)) : (CompoundBinaryTag)var0);
   }

   private static boolean needsBox(BinaryTag var0) {
      if (!(var0 instanceof CompoundBinaryTag)) {
         return true;
      } else {
         CompoundBinaryTag var1 = (CompoundBinaryTag)var0;
         return var1.size() == 1 && var1.get("") != null;
      }
   }
}
