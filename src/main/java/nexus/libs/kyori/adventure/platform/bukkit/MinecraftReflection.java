package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Objects;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class MinecraftReflection {
   private static final Lookup LOOKUP = MethodHandles.lookup();
   private static final String PREFIX_NMS = "net.minecraft.server";
   private static final String PREFIX_MC = "net.minecraft.";
   private static final String PREFIX_CRAFTBUKKIT = "org.bukkit.craftbukkit";
   private static final String CRAFT_SERVER = "CraftServer";
   @Nullable
   private static final String VERSION;

   private MinecraftReflection() {
   }

   @Nullable
   public static Class<?> findClass(@Nullable String... var0) {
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
   public static Class<?> needClass(@Nullable String... var0) {
      return Objects.requireNonNull(findClass(var0), "Could not find class from candidates" + Arrays.toString((Object[])var0));
   }

   public static boolean hasClass(@NotNull String... var0) {
      return findClass(var0) != null;
   }

   @Nullable
   public static MethodHandle findMethod(@Nullable Class<?> var0, String var1, @Nullable Class<?> var2, Class<?>... var3) {
      return findMethod(var0, new String[]{var1}, var2, var3);
   }

   @Nullable
   public static MethodHandle findMethod(@Nullable Class<?> var0, @Nullable String[] var1, @Nullable Class<?> var2, Class<?>... var3) {
      if (var0 != null && var2 != null) {
         for (Class var7 : var3) {
            if (var7 == null) {
               return null;
            }
         }

         for (String var13 : var1) {
            if (var13 != null) {
               try {
                  return LOOKUP.findVirtual(var0, var13, MethodType.methodType(var2, var3));
               } catch (IllegalAccessException | NoSuchMethodException var9) {
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static MethodHandle searchMethod(@Nullable Class<?> var0, @Nullable Integer var1, String var2, @Nullable Class<?> var3, Class<?>... var4) {
      return searchMethod(var0, var1, new String[]{var2}, var3, var4);
   }

   public static MethodHandle searchMethod(@Nullable Class<?> var0, @Nullable Integer var1, @Nullable String[] var2, @Nullable Class<?> var3, Class<?>... var4) {
      if (var0 != null && var3 != null) {
         for (Class var8 : var4) {
            if (var8 == null) {
               return null;
            }
         }

         for (String var18 : var2) {
            if (var18 != null) {
               try {
                  if (var1 != null && Modifier.isStatic(var1)) {
                     return LOOKUP.findStatic(var0, var18, MethodType.methodType(var3, var4));
                  }

                  return LOOKUP.findVirtual(var0, var18, MethodType.methodType(var3, var4));
               } catch (IllegalAccessException | NoSuchMethodException var11) {
               }
            }
         }

         for (Method var19 : var0.getDeclaredMethods()) {
            if (var1 != null && (var19.getModifiers() & var1) != 0 && Arrays.equals((Object[])var19.getParameterTypes(), (Object[])var4)) {
               try {
                  if (Modifier.isStatic(var1)) {
                     return LOOKUP.findStatic(var0, var19.getName(), MethodType.methodType(var3, var4));
                  }

                  return LOOKUP.findVirtual(var0, var19.getName(), MethodType.methodType(var3, var4));
               } catch (IllegalAccessException | NoSuchMethodException var10) {
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   @Nullable
   public static MethodHandle findStaticMethod(@Nullable Class<?> var0, String var1, @Nullable Class<?> var2, Class<?>... var3) {
      return findStaticMethod(var0, new String[]{var1}, var2, var3);
   }

   @Nullable
   public static MethodHandle findStaticMethod(@Nullable Class<?> var0, String[] var1, @Nullable Class<?> var2, Class<?>... var3) {
      if (var0 != null && var2 != null) {
         for (Class var7 : var3) {
            if (var7 == null) {
               return null;
            }
         }

         for (String var13 : var1) {
            try {
               return LOOKUP.findStatic(var0, var13, MethodType.methodType(var2, var3));
            } catch (IllegalAccessException | NoSuchMethodException var9) {
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static boolean hasField(@Nullable Class<?> var0, Class<?> var1, String... var2) {
      if (var0 == null) {
         return false;
      } else {
         for (String var6 : var2) {
            try {
               Field var7 = var0.getDeclaredField(var6);
               if (var7.getType() == var1) {
                  return true;
               }
            } catch (NoSuchFieldException var8) {
            }
         }

         return false;
      }
   }

   public static boolean hasMethod(@Nullable Class<?> var0, String var1, Class<?>... var2) {
      return hasMethod(var0, new String[]{var1}, var2);
   }

   public static boolean hasMethod(@Nullable Class<?> var0, String[] var1, Class<?>... var2) {
      if (var0 == null) {
         return false;
      } else {
         for (Class var6 : var2) {
            if (var6 == null) {
               return false;
            }
         }

         for (String var12 : var1) {
            try {
               var0.getMethod(var12, var2);
               return true;
            } catch (NoSuchMethodException var8) {
            }
         }

         return false;
      }
   }

   @Nullable
   public static MethodHandle findConstructor(@Nullable Class<?> var0, @Nullable Class<?>... var1) {
      if (var0 == null) {
         return null;
      } else {
         for (Class var5 : var1) {
            if (var5 == null) {
               return null;
            }
         }

         try {
            return LOOKUP.findConstructor(var0, MethodType.methodType(void.class, var1));
         } catch (IllegalAccessException | NoSuchMethodException var6) {
            return null;
         }
      }
   }

   @NotNull
   public static Field needField(@NotNull Class<?> var0, @NotNull String var1) {
      Field var2 = var0.getDeclaredField(var1);
      var2.setAccessible(true);
      return var2;
   }

   @Nullable
   public static Field findField(@Nullable Class<?> var0, @NotNull String... var1) {
      return findField(var0, null, var1);
   }

   @Nullable
   public static Field findField(@Nullable Class<?> var0, @Nullable Class<?> var1, @NotNull String... var2) {
      if (var0 == null) {
         return null;
      } else {
         for (String var7 : var2) {
            Field var3;
            try {
               var3 = var0.getDeclaredField(var7);
            } catch (NoSuchFieldException var9) {
               continue;
            }

            var3.setAccessible(true);
            if (var1 == null || var1.isAssignableFrom(var3.getType())) {
               return var3;
            }
         }

         return null;
      }
   }

   @Nullable
   public static MethodHandle findSetterOf(@Nullable Field var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            return LOOKUP.unreflectSetter(var0);
         } catch (IllegalAccessException var2) {
            return null;
         }
      }
   }

   @Nullable
   public static MethodHandle findGetterOf(@Nullable Field var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            return LOOKUP.unreflectGetter(var0);
         } catch (IllegalAccessException var2) {
            return null;
         }
      }
   }

   @Nullable
   public static Object findEnum(@Nullable Class<?> var0, @NotNull String var1) {
      return findEnum(var0, var1, Integer.MAX_VALUE);
   }

   @Nullable
   public static Object findEnum(@Nullable Class<?> var0, @NotNull String var1, int var2) {
      if (var0 != null && Enum.class.isAssignableFrom(var0)) {
         try {
            return Enum.valueOf(var0.asSubclass(Enum.class), var1);
         } catch (IllegalArgumentException var5) {
            Object[] var4 = var0.getEnumConstants();
            return var4.length > var2 ? var4[var2] : null;
         }
      } else {
         return null;
      }
   }

   public static boolean isCraftBukkit() {
      return VERSION != null;
   }

   @Nullable
   public static String findCraftClassName(@NotNull String var0) {
      return isCraftBukkit() ? "org.bukkit.craftbukkit" + VERSION + var0 : null;
   }

   @Nullable
   public static Class<?> findCraftClass(@NotNull String var0) {
      String var1 = findCraftClassName(var0);
      return var1 == null ? null : findClass(var1);
   }

   @Nullable
   public static <T> Class<? extends T> findCraftClass(@NotNull String var0, @NotNull Class<T> var1) {
      Class var2 = findCraftClass(var0);
      return var2 != null && Objects.requireNonNull(var1, "superClass").isAssignableFrom(var2) ? var2.asSubclass(var1) : null;
   }

   @NotNull
   public static Class<?> needCraftClass(@NotNull String var0) {
      return Objects.requireNonNull(findCraftClass(var0), "Could not find org.bukkit.craftbukkit class " + var0);
   }

   @Nullable
   public static String findNmsClassName(@NotNull String var0) {
      return isCraftBukkit() ? "net.minecraft.server" + VERSION + var0 : null;
   }

   @Nullable
   public static Class<?> findNmsClass(@NotNull String var0) {
      String var1 = findNmsClassName(var0);
      return var1 == null ? null : findClass(var1);
   }

   @NotNull
   public static Class<?> needNmsClass(@NotNull String var0) {
      return Objects.requireNonNull(findNmsClass(var0), "Could not find net.minecraft.server class " + var0);
   }

   @Nullable
   public static String findMcClassName(@NotNull String var0) {
      return isCraftBukkit() ? "net.minecraft." + var0 : null;
   }

   @Nullable
   public static Class<?> findMcClass(@NotNull String... var0) {
      for (String var4 : var0) {
         String var5 = findMcClassName(var4);
         if (var5 != null) {
            Class var6 = findClass(var5);
            if (var6 != null) {
               return var6;
            }
         }
      }

      return null;
   }

   @NotNull
   public static Class<?> needMcClass(@NotNull String... var0) {
      return Objects.requireNonNull(findMcClass(var0), "Could not find net.minecraft class from candidates" + Arrays.toString((Object[])var0));
   }

   public static Lookup lookup() {
      return LOOKUP;
   }

   static {
      Class var0 = Bukkit.getServer().getClass();
      if (!var0.getSimpleName().equals("CraftServer")) {
         VERSION = null;
      } else if (var0.getName().equals("org.bukkit.craftbukkit.CraftServer")) {
         VERSION = ".";
      } else {
         String var1 = var0.getName();
         var1 = var1.substring("org.bukkit.craftbukkit".length());
         var1 = var1.substring(0, var1.length() - "CraftServer".length());
         VERSION = var1;
      }
   }
}
