package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ReflectUtil {
   private static final Object UNSAFE;
   private static final Lookup LOOKUP;
   private static final MethodHandle ALLOCATE_INSTANCE_HANDLE;
   private static final MethodType VOID_METHOD_TYPE = MethodType.methodType(void.class);
   private static final MethodType VIRTUAL_FIELD_SETTER = MethodType.methodType(void.class, Object.class, Object.class);

   private ReflectUtil() {
   }

   @NotNull
   public static Class<?> getClassOrThrow(String... var0) {
      return getOptionalClass(var0);
   }

   @Nullable
   public static Class<?> getOptionalClass(String... var0) {
      for (String var4 : var0) {
         if (var4 != null) {
            try {
               return Class.forName(var4);
            } catch (ClassNotFoundException var6) {
            }
         }
      }

      return null;
   }

   @NotNull
   public static Object getEnumInstance(@NotNull Class<?> var0, @NotNull String... var1) {
      for (String var5 : var1) {
         try {
            return Enum.valueOf(var0, var5);
         } catch (IllegalArgumentException var7) {
         }
      }

      throw new IllegalStateException("Enum " + var0.getName() + " instance with names either of  " + String.join(",", var1) + " not found");
   }

   @NotNull
   public static <T, V> FieldAccessor<T, V> findFieldUnchecked(@NotNull Class<?> var0, int var1, @NotNull Class<?> var2) {
      return findFieldUnchecked(var0, var1, var2, false);
   }

   @NotNull
   public static <T, V> FieldAccessor<T, V> findFieldUnchecked(@NotNull Class<?> var0, int var1, @NotNull Class<?> var2, boolean var3) {
      int var4 = 0;

      for (Field var8 : var0.getDeclaredFields()) {
         if (Modifier.isStatic(var8.getModifiers()) == var3 && var8.getType() == var2) {
            if (var4 == var1) {
               try {
                  MethodHandle var9 = LOOKUP.unreflectGetter(var8);
                  MethodHandle var10 = var3 && Modifier.isFinal(var8.getModifiers()) ? null : LOOKUP.unreflectSetter(var8).asType(VIRTUAL_FIELD_SETTER);
                  return new FieldAccessor<>(var9, var10);
               } catch (IllegalAccessException var11) {
                  throw new RuntimeException("failed to unreflect field setter", var11);
               }
            }

            var4++;
         }
      }

      throw new IllegalStateException("couldn't find field with class " + var2.getSimpleName() + " on " + var0.getSimpleName() + " at index " + var1);
   }

   @Nullable
   public static <T> ConstructorAccessor<T> findOptionalConstructor(@NotNull Class<T> var0, @NotNull Class<?>... var1) {
      try {
         MethodHandle var2 = LOOKUP.findConstructor(var0, MethodType.methodType(void.class, var1));
         return new ConstructorAccessor<>(convertToGeneric(var2));
      } catch (IllegalAccessException | NoSuchMethodException var3) {
         return null;
      }
   }

   @NotNull
   public static <T> ConstructorAccessor<T> findConstructor(@NotNull Class<T> var0, @NotNull Class<?>... var1) {
      return findOptionalConstructor(var0, var1);
   }

   @NotNull
   public static <T> PacketConstructor<T> getEmptyConstructor(@NotNull Class<T> var0) {
      try {
         MethodHandle var1 = LOOKUP.findConstructor(var0, VOID_METHOD_TYPE);
         return () -> {
            try {
               return (T)(Object)var1.invoke();
            } catch (Throwable var2x) {
               throw new IllegalStateException("couldn't create packet instance", var2x);
            }
         };
      } catch (IllegalAccessException | NoSuchMethodException var2) {
         return () -> {
            try {
               return (T)(Object)ALLOCATE_INSTANCE_HANDLE.invoke((Object)UNSAFE, (Class)var0);
            } catch (Throwable var2x) {
               throw new IllegalStateException("couldn't allocate packet instance using Unsafe", var2x);
            }
         };
      }
   }

   @NotNull
   public static MethodAccessor findMethod(@NotNull Class<?> var0, boolean var1, @NotNull MethodType var2, @NotNull String... var3) {
      return findOptionalMethod(var0, var1, var2, var3);
   }

   @Nullable
   public static <T> MethodAccessor findOptionalMethod(@NotNull Class<T> var0, boolean var1, @NotNull MethodType var2, @NotNull String... var3) {
      if (var3.length == 0) {
         throw new IllegalArgumentException("no method names passed");
      } else {
         String[] var4 = var3;
         int var5 = var3.length;
         int var6 = 0;

         while (var6 < var5) {
            String var7 = var4[var6];

            try {
               MethodHandle var8;
               if (var1) {
                  var8 = LOOKUP.findStatic(var0, var7, var2);
               } else {
                  var8 = LOOKUP.findVirtual(var0, var7, var2);
               }

               return new MethodAccessor(convertToGeneric(var8));
            } catch (NoSuchMethodException var10) {
               var6++;
            } catch (IllegalAccessException var11) {
               throw new RuntimeException(var11);
            }
         }

         return null;
      }
   }

   @NotNull
   private static MethodHandle convertToGeneric(@NotNull MethodHandle var0) {
      MethodHandle var1 = var0.asFixedArity();
      MethodType var2 = MethodType.genericMethodType(0, true);
      var1 = var1.asSpreader(Object[].class, var0.type().parameterCount());
      return var1.asType(var2);
   }

   static {
      Lookup var0 = MethodHandles.lookup();

      try {
         Class var1 = Class.forName("sun.misc.Unsafe");
         Field var2 = var1.getDeclaredField("theUnsafe");
         var2.setAccessible(true);
         UNSAFE = var2.get(null);
         ALLOCATE_INSTANCE_HANDLE = var0.findVirtual(UNSAFE.getClass(), "allocateInstance", MethodType.methodType(Object.class, Class.class));
      } catch (NoSuchFieldException | IllegalAccessException | NoSuchMethodException | ClassNotFoundException var10) {
         throw new ExceptionInInitializerError(var10);
      }

      Lookup var11;
      try {
         MethodHandle var12 = var0.findVirtual(UNSAFE.getClass(), "staticFieldOffset", MethodType.methodType(long.class, Field.class));
         MethodHandle var3 = var0.findVirtual(UNSAFE.getClass(), "staticFieldBase", MethodType.methodType(Object.class, Field.class));
         MethodHandle var4 = var0.findVirtual(UNSAFE.getClass(), "getObject", MethodType.methodType(Object.class, Object.class, long.class));
         Field var5 = Lookup.class.getDeclaredField("IMPL_LOOKUP");
         long var6 = (long)var12.invoke((Object)UNSAFE, (Field)var5);
         Object var8 = (Object)var3.invoke((Object)UNSAFE, (Field)var5);
         var11 = (Lookup)var4.invoke((Object)UNSAFE, (Object)var8, (long)var6);
      } catch (Throwable var9) {
         var9.printStackTrace();
         var11 = var0;
      }

      LOOKUP = var11;
   }
}
