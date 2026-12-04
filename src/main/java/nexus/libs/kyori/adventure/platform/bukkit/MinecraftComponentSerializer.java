package nexus.libs.kyori.adventure.platform.bukkit;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.ComponentSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.Experimental;

@Experimental
public final class MinecraftComponentSerializer implements ComponentSerializer<Component, Component, Object> {
   private static final MinecraftComponentSerializer INSTANCE = new MinecraftComponentSerializer();
   @Nullable
   private static final Class<?> CLASS_JSON_DESERIALIZER = MinecraftReflection.findClass("com.goo".concat("gle.gson.JsonDeserializer"));
   @Nullable
   private static final Class<?> CLASS_JSON_ELEMENT = MinecraftReflection.findClass("com.goo".concat("gle.gson.JsonElement"));
   @Nullable
   private static final Class<?> CLASS_JSON_OPS = MinecraftReflection.findClass("com.mo".concat("jang.serialization.JsonOps"));
   @Nullable
   private static final Class<?> CLASS_JSON_PARSER = MinecraftReflection.findClass("com.goo".concat("gle.gson.JsonParser"));
   @Nullable
   private static final Class<?> CLASS_CHAT_COMPONENT = MinecraftReflection.findClass(
      MinecraftReflection.findNmsClassName("IChatBaseComponent"),
      MinecraftReflection.findMcClassName("network.chat.IChatBaseComponent"),
      MinecraftReflection.findMcClassName("network.chat.Component")
   );
   @Nullable
   private static final Class<?> CLASS_COMPONENT_SERIALIZATION = MinecraftReflection.findClass(
      MinecraftReflection.findMcClassName("network.chat.ComponentSerialization")
   );
   @Nullable
   private static final Class<?> CLASS_CRAFT_REGISTRY = MinecraftReflection.findCraftClass("CraftRegistry");
   @Nullable
   private static final Class<?> CLASS_HOLDERLOOKUP_PROVIDER = MinecraftReflection.findClass(
      MinecraftReflection.findMcClassName("core.HolderLookup$Provider"), MinecraftReflection.findMcClassName("core.HolderLookup$a")
   );
   @Nullable
   private static final Class<?> CLASS_REGISTRY_ACCESS = MinecraftReflection.findClass(
      MinecraftReflection.findMcClassName("core.IRegistryCustom"), MinecraftReflection.findMcClassName("core.RegistryAccess")
   );
   @Nullable
   private static final MethodHandle PARSE_JSON = MinecraftReflection.findMethod(CLASS_JSON_PARSER, "parse", CLASS_JSON_ELEMENT, String.class);
   @Nullable
   private static final MethodHandle GET_REGISTRY = MinecraftReflection.findStaticMethod(CLASS_CRAFT_REGISTRY, "getMinecraftRegistry", CLASS_REGISTRY_ACCESS);
   private static final AtomicReference<RuntimeException> INITIALIZATION_ERROR = new AtomicReference<>(new UnsupportedOperationException());
   private static final Object JSON_OPS_INSTANCE;
   private static final Object JSON_PARSER_INSTANCE;
   private static final Object MC_TEXT_GSON;
   private static final Object REGISTRY_ACCESS;
   private static final MethodHandle TEXT_SERIALIZER_DESERIALIZE;
   private static final MethodHandle TEXT_SERIALIZER_SERIALIZE;
   private static final MethodHandle TEXT_SERIALIZER_DESERIALIZE_TREE;
   private static final MethodHandle TEXT_SERIALIZER_SERIALIZE_TREE;
   private static final MethodHandle COMPONENTSERIALIZATION_CODEC_ENCODE;
   private static final MethodHandle COMPONENTSERIALIZATION_CODEC_DECODE;
   private static final MethodHandle CREATE_SERIALIZATION_CONTEXT;
   private static final boolean SUPPORTED;

   public static boolean isSupported() {
      return SUPPORTED;
   }

   @NotNull
   public static MinecraftComponentSerializer get() {
      return INSTANCE;
   }

   @NotNull
   @Override
   public Component deserialize(@NotNull Object var1) {
      if (!SUPPORTED) {
         throw (RuntimeException)INITIALIZATION_ERROR.get();
      } else {
         try {
            Object var2;
            if (TEXT_SERIALIZER_SERIALIZE_TREE != null) {
               var2 = (Object)TEXT_SERIALIZER_SERIALIZE_TREE.invoke((Object)var1);
            } else {
               if (MC_TEXT_GSON == null) {
                  if (COMPONENTSERIALIZATION_CODEC_ENCODE != null && CREATE_SERIALIZATION_CONTEXT != null) {
                     Object var3 = (Object)CREATE_SERIALIZATION_CONTEXT.bindTo(REGISTRY_ACCESS).invoke((Object)JSON_OPS_INSTANCE);
                     Object var4 = (Object)COMPONENTSERIALIZATION_CODEC_ENCODE.invoke((Object)var1, (Object)var3, (Void)null);
                     Method var5 = var4.getClass().getMethod("getOrThrow", Function.class);
                     Object var6 = var5.invoke(var4, RuntimeException::new);
                     return (Component)BukkitComponentSerializer.gson().serializer().fromJson(var6.toString(), Component.class);
                  }

                  return BukkitComponentSerializer.gson().deserialize((String)TEXT_SERIALIZER_SERIALIZE.invoke((Object)var1));
               }

               var2 = ((Gson)MC_TEXT_GSON).toJsonTree(var1);
            }

            return (Component)BukkitComponentSerializer.gson().serializer().fromJson(var2.toString(), Component.class);
         } catch (Throwable var7) {
            throw new UnsupportedOperationException(var7);
         }
      }
   }

   @NotNull
   @Override
   public Object serialize(@NotNull Component var1) {
      if (!SUPPORTED) {
         throw (RuntimeException)INITIALIZATION_ERROR.get();
      } else if (TEXT_SERIALIZER_DESERIALIZE_TREE == null && MC_TEXT_GSON == null) {
         try {
            if (COMPONENTSERIALIZATION_CODEC_DECODE != null && CREATE_SERIALIZATION_CONTEXT != null) {
               Object var9 = (Object)CREATE_SERIALIZATION_CONTEXT.bindTo(REGISTRY_ACCESS).invoke((Object)JSON_OPS_INSTANCE);
               Object var10 = (Object)COMPONENTSERIALIZATION_CODEC_DECODE.invoke(
                  (Object)var9, (JsonElement)BukkitComponentSerializer.gson().serializeToTree(var1)
               );
               Method var4 = var10.getClass().getMethod("getOrThrow", Function.class);
               Object var5 = var4.invoke(var10, RuntimeException::new);
               Method var6 = var5.getClass().getMethod("getFirst");
               return var6.invoke(var5);
            } else {
               return (Object)TEXT_SERIALIZER_DESERIALIZE.invoke((String)BukkitComponentSerializer.gson().serialize(var1));
            }
         } catch (Throwable var7) {
            throw new UnsupportedOperationException(var7);
         }
      } else {
         JsonElement var2 = BukkitComponentSerializer.gson().serializer().toJsonTree(var1);

         try {
            if (TEXT_SERIALIZER_DESERIALIZE_TREE != null) {
               Object var3 = (Object)PARSE_JSON.invoke((Object)JSON_PARSER_INSTANCE, (String)var2.toString());
               return (Object)TEXT_SERIALIZER_DESERIALIZE_TREE.invoke((Object)var3);
            } else {
               return ((Gson)MC_TEXT_GSON).fromJson(var2, CLASS_CHAT_COMPONENT);
            }
         } catch (Throwable var8) {
            throw new UnsupportedOperationException(var8);
         }
      }
   }

   static {
      Object var0 = null;
      Object var1 = null;
      Object var2 = null;
      Object var3 = null;
      MethodHandle var4 = null;
      MethodHandle var5 = null;
      MethodHandle var6 = null;
      MethodHandle var7 = null;
      MethodHandle var8 = null;
      MethodHandle var9 = null;
      MethodHandle var10 = null;

      try {
         if (CLASS_JSON_OPS != null) {
            Field var11 = CLASS_JSON_OPS.getField("INSTANCE");
            var11.setAccessible(true);
            var1 = var11.get(null);
         }

         if (CLASS_JSON_PARSER != null) {
            var2 = CLASS_JSON_PARSER.getDeclaredConstructor().newInstance();
         }

         if (CLASS_CHAT_COMPONENT != null) {
            Object var25 = GET_REGISTRY != null ? (Object)GET_REGISTRY.invoke() : null;
            var3 = var25;
            Class var12 = Arrays.stream(CLASS_CHAT_COMPONENT.getClasses()).filter(var0x -> {
               if (CLASS_JSON_DESERIALIZER != null) {
                  return CLASS_JSON_DESERIALIZER.isAssignableFrom((Class<?>)var0x);
               } else {
                  for (Class var4x : var0x.getInterfaces()) {
                     if (var4x.getSimpleName().equals("JsonDeserializer")) {
                        return true;
                     }
                  }

                  return false;
               }
            }).findAny().orElse(MinecraftReflection.findNmsClass("ChatSerializer"));
            if (var12 != null) {
               Field var13 = Arrays.stream(var12.getDeclaredFields())
                  .filter(var0x -> Modifier.isStatic(var0x.getModifiers()))
                  .filter(var0x -> var0x.getType().equals(Gson.class))
                  .findFirst()
                  .orElse(null);
               if (var13 != null) {
                  var13.setAccessible(true);
                  var0 = var13.get(null);
               }
            }

            ArrayList var26 = new ArrayList();
            if (var12 != null) {
               var26.add(var12);
            }

            var26.addAll(Arrays.asList(CLASS_CHAT_COMPONENT.getClasses()));

            for (Class var15 : var26) {
               Method[] var16 = var15.getDeclaredMethods();
               Method var17 = Arrays.stream(var16)
                  .filter(var0x -> Modifier.isStatic(var0x.getModifiers()))
                  .filter(var0x -> CLASS_CHAT_COMPONENT.isAssignableFrom(var0x.getReturnType()))
                  .filter(var0x -> var0x.getParameterCount() == 1 && var0x.getParameterTypes()[0].equals(String.class))
                  .min(Comparator.comparing(Method::getName))
                  .orElse(null);
               Method var18 = Arrays.stream(var16)
                  .filter(var0x -> Modifier.isStatic(var0x.getModifiers()))
                  .filter(var0x -> var0x.getReturnType().equals(String.class))
                  .filter(var0x -> var0x.getParameterCount() == 1 && CLASS_CHAT_COMPONENT.isAssignableFrom(var0x.getParameterTypes()[0]))
                  .findFirst()
                  .orElse(null);
               Method var19 = Arrays.stream(var16)
                  .filter(var0x -> Modifier.isStatic(var0x.getModifiers()))
                  .filter(var0x -> CLASS_CHAT_COMPONENT.isAssignableFrom(var0x.getReturnType()))
                  .filter(var0x -> var0x.getParameterCount() == 1 && var0x.getParameterTypes()[0].equals(CLASS_JSON_ELEMENT))
                  .findFirst()
                  .orElse(null);
               Method var20 = Arrays.stream(var16)
                  .filter(var0x -> Modifier.isStatic(var0x.getModifiers()))
                  .filter(var0x -> var0x.getReturnType().equals(CLASS_JSON_ELEMENT))
                  .filter(var0x -> var0x.getParameterCount() == 1 && CLASS_CHAT_COMPONENT.isAssignableFrom(var0x.getParameterTypes()[0]))
                  .findFirst()
                  .orElse(null);
               Method var21 = Arrays.stream(var16)
                  .filter(var0x -> Modifier.isStatic(var0x.getModifiers()))
                  .filter(var0x -> CLASS_CHAT_COMPONENT.isAssignableFrom(var0x.getReturnType()))
                  .filter(var0x -> var0x.getParameterCount() == 2)
                  .filter(var0x -> var0x.getParameterTypes()[0].equals(CLASS_JSON_ELEMENT))
                  .filter(var1x -> var1x.getParameterTypes()[1].isInstance(var25))
                  .findFirst()
                  .orElse(null);
               Method var22 = Arrays.stream(var16)
                  .filter(var0x -> Modifier.isStatic(var0x.getModifiers()))
                  .filter(var0x -> var0x.getReturnType().equals(CLASS_JSON_ELEMENT))
                  .filter(var0x -> var0x.getParameterCount() == 2)
                  .filter(var0x -> CLASS_CHAT_COMPONENT.isAssignableFrom(var0x.getParameterTypes()[0]))
                  .filter(var1x -> var1x.getParameterTypes()[1].isInstance(var25))
                  .findFirst()
                  .orElse(null);
               if (var17 != null) {
                  var4 = MinecraftReflection.lookup().unreflect(var17);
               }

               if (var18 != null) {
                  var5 = MinecraftReflection.lookup().unreflect(var18);
               }

               if (var19 != null) {
                  var6 = MinecraftReflection.lookup().unreflect(var19);
               } else if (var21 != null) {
                  var21.setAccessible(true);
                  var6 = MethodHandles.insertArguments(MinecraftReflection.lookup().unreflect(var21), 1, var25);
               }

               if (var20 != null) {
                  var7 = MinecraftReflection.lookup().unreflect(var20);
               } else if (var22 != null) {
                  var22.setAccessible(true);
                  var7 = MethodHandles.insertArguments(MinecraftReflection.lookup().unreflect(var22), 1, var25);
               }
            }

            if (var25 != null && CLASS_HOLDERLOOKUP_PROVIDER != null) {
               for (Method var33 : CLASS_HOLDERLOOKUP_PROVIDER.getDeclaredMethods()) {
                  var33.setAccessible(true);
                  if (var33.getParameterCount() == 1
                     && var33.getParameterTypes()[0].getSimpleName().equals("DynamicOps")
                     && var33.getReturnType().getSimpleName().contains("RegistryOps")) {
                     var10 = MinecraftReflection.lookup().unreflect(var33);
                     break;
                  }
               }
            }

            if (CLASS_COMPONENT_SERIALIZATION != null) {
               for (Field var34 : CLASS_COMPONENT_SERIALIZATION.getDeclaredFields()) {
                  if (Modifier.isStatic(var34.getModifiers()) && var34.getType().getSimpleName().equals("Codec")) {
                     var34.setAccessible(true);
                     Object var35 = var34.get(null);
                     Class var36 = var35.getClass();

                     for (Method var23 : var36.getDeclaredMethods()) {
                        if (var23.getName().equals("decode")) {
                           var9 = MinecraftReflection.lookup().unreflect(var23).bindTo(var35);
                        } else if (var23.getName().equals("encode")) {
                           var8 = MinecraftReflection.lookup().unreflect(var23).bindTo(var35);
                        }
                     }
                     break;
                  }
               }
            }
         }
      } catch (Throwable var24) {
         INITIALIZATION_ERROR.set(new UnsupportedOperationException("Error occurred during initialization", var24));
      }

      MC_TEXT_GSON = var0;
      JSON_OPS_INSTANCE = var1;
      JSON_PARSER_INSTANCE = var2;
      TEXT_SERIALIZER_DESERIALIZE = var4;
      TEXT_SERIALIZER_SERIALIZE = var5;
      TEXT_SERIALIZER_DESERIALIZE_TREE = var6;
      TEXT_SERIALIZER_SERIALIZE_TREE = var7;
      COMPONENTSERIALIZATION_CODEC_ENCODE = var8;
      COMPONENTSERIALIZATION_CODEC_DECODE = var9;
      CREATE_SERIALIZATION_CONTEXT = var10;
      REGISTRY_ACCESS = var3;
      SUPPORTED = MC_TEXT_GSON != null
         || TEXT_SERIALIZER_DESERIALIZE != null && TEXT_SERIALIZER_SERIALIZE != null
         || TEXT_SERIALIZER_DESERIALIZE_TREE != null && TEXT_SERIALIZER_SERIALIZE_TREE != null
         || COMPONENTSERIALIZATION_CODEC_ENCODE != null
            && COMPONENTSERIALIZATION_CODEC_DECODE != null
            && CREATE_SERIALIZATION_CONTEXT != null
            && JSON_OPS_INSTANCE != null;
   }
}
