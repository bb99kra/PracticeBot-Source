package nexus.libs.kyori.adventure.platform.bukkit;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

final class CraftBukkitFacet$AbstractBook$TrustedByteArrayOutputStream extends ByteArrayOutputStream {
   private CraftBukkitFacet$AbstractBook$TrustedByteArrayOutputStream() {
   }

   public InputStream toInputStream() {
      return new ByteArrayInputStream(this.buf, 0, this.count);
   }
}
