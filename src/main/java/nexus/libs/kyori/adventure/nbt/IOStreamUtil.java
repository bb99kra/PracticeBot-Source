package nexus.libs.kyori.adventure.nbt;

import java.io.InputStream;
import java.io.OutputStream;

final class IOStreamUtil {
   private IOStreamUtil() {
   }

   static InputStream closeShield(InputStream var0) {
      return new IOStreamUtil$1(var0);
   }

   static OutputStream closeShield(OutputStream var0) {
      return new IOStreamUtil$2(var0);
   }
}
