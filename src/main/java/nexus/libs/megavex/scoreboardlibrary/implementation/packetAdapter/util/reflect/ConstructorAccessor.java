package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect;

import java.lang.invoke.MethodHandle;
import org.jetbrains.annotations.NotNull;

public final class ConstructorAccessor<T> {
   private final MethodHandle handle;

   public ConstructorAccessor(@NotNull MethodHandle var1) {
      this.handle = var1;
   }

   @NotNull
   public T invoke(Object... var1) {
      try {
         return (T)(Object)this.handle.invokeExact(var1);
      } catch (Throwable var3) {
         throw new IllegalStateException("couldn't instantiate constructor", var3);
      }
   }
}
