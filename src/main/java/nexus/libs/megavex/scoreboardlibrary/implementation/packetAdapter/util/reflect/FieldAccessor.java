package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect;

import java.lang.invoke.MethodHandle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FieldAccessor<T, V> {
   private final MethodHandle getter;
   private final MethodHandle setter;

   public FieldAccessor(@NotNull MethodHandle var1, @Nullable MethodHandle var2) {
      this.getter = var1;
      this.setter = var2;
   }

   public Object get(@Nullable T var1) {
      try {
         return var1 == null ? (Object)this.getter.invoke() : (Object)this.getter.invoke((Object)var1);
      } catch (Throwable var3) {
         throw new IllegalStateException("couldn't set value of field", var3);
      }
   }

   public void set(T var1, V var2) {
      if (this.setter == null) {
         throw new IllegalStateException("cannot set static final field");
      } else {
         try {
            this.setter.invokeExact((Object)var1, (Object)var2);
         } catch (Throwable var4) {
            throw new IllegalStateException("couldn't set value of field", var4);
         }
      }
   }
}
