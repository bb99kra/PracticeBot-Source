package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.util;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Optional;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import nexus.libs.kyori.adventure.translation.GlobalTranslator;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.PacketAccessors;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.RelocatedGson;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.MinecraftClasses;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.ReflectUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ModernComponentProvider {
   public static final boolean IS_NATIVE_ADVENTURE;
   private static final Object MINECRAFT_REGISTRY;
   private static final Object CODEC;
   private static final MethodHandle FROM_JSON_METHOD;

   private ModernComponentProvider() {
   }

   @NotNull
   public static Object fromAdventure(@NotNull Component var0, @Nullable Locale var1) {
      if (IS_NATIVE_ADVENTURE) {
         return PacketAccessors.fromAdventureComponent(var0);
      } else {
         Component var2 = var0;
         if (var1 != null) {
            var2 = GlobalTranslator.render(var0, var1);
         }

         Object var3 = RelocatedGson.convertToServerGson(GsonComponentSerializer.gson().serializeToTree(var2));
         if (FROM_JSON_METHOD == null) {
            Object var7 = PacketAccessors.CODEC_PARSE.invoke(CODEC, PacketAccessors.JSON_OPS, var3);
            return ((Optional)PacketAccessors.RESULT_UNWRAP_METHOD.invoke(var7)).get();
         } else {
            Object[] var4;
            if (MINECRAFT_REGISTRY != null) {
               var4 = new Object[]{var3, MINECRAFT_REGISTRY};
            } else {
               var4 = new Object[]{var3};
            }

            try {
               return FROM_JSON_METHOD.invokeWithArguments(var4);
            } catch (Throwable var6) {
               throw new RuntimeException(var6);
            }
         }
      }
   }

   static {
      String var0 = "net.ky".concat("ori.adventure.text");
      IS_NATIVE_ADVENTURE = PacketAccessors.ADVENTURE_COMPONENT_CLASS != null && Component.class.getPackage().getName().equals(var0);
      if (PacketAccessors.IS_1_20_5_OR_ABOVE) {
         Class var1;
         try {
            var1 = Class.forName(MinecraftClasses.craftBukkit("CraftRegistry"));
         } catch (ClassNotFoundException var9) {
            throw new ExceptionInInitializerError(var9);
         }

         try {
            Method var2 = var1.getMethod("getMinecraftRegistry");
            MINECRAFT_REGISTRY = var2.invoke(null);
         } catch (InvocationTargetException | IllegalAccessException | NoSuchMethodException var8) {
            throw new RuntimeException(var8);
         }
      } else {
         MINECRAFT_REGISTRY = null;
      }

      if (PacketAccessors.IS_1_21_6_OR_ABOVE) {
         CODEC = ReflectUtil.findFieldUnchecked(PacketAccessors.COMPONENT_SERIALIZATION_CLASS, 0, PacketAccessors.CODEC_CLASS, true).get(null);
         FROM_JSON_METHOD = null;
      } else {
         MethodHandle var10 = null;

         for (Method var5 : PacketAccessors.CHAT_SERIALIZER_CLASS.getMethods()) {
            if (var5.getParameterCount() >= 1
               && var5.getParameterCount() <= 2
               && var5.getParameterTypes()[0].getName().equals(RelocatedGson.SERVER_GSON_PKG + ".JsonElement")) {
               try {
                  var10 = MethodHandles.lookup().unreflect(var5);
                  break;
               } catch (IllegalAccessException var7) {
                  throw new ExceptionInInitializerError(var7);
               }
            }
         }

         if (var10 == null) {
            throw new ExceptionInInitializerError("failed to find chat component fromJson method");
         }

         FROM_JSON_METHOD = var10;
         CODEC = null;
      }
   }
}
