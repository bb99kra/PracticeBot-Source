package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect;

import java.lang.invoke.MethodHandle;
import org.jetbrains.annotations.NotNull;

public final class MethodAccessor {
   private final MethodHandle handle;

   public MethodAccessor(@NotNull MethodHandle var1) {
      this.handle = var1;
   }

   public Object invoke(Object... var1) {
      try {
         return (Object)this.handle.invokeExact(var1);
      } catch (Throwable var3) {
         throw new IllegalStateException("couldn't set value of field", var3);
      }
   }
}
