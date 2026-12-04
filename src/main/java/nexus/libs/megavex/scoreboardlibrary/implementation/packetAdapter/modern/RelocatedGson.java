package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern;

import com.google.gson.JsonElement;
import java.lang.invoke.MethodType;
import java.lang.reflect.InvocationTargetException;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.MethodAccessor;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.ReflectUtil;

public final class RelocatedGson {
   public static final String SERVER_GSON_PKG = "com.go".concat("ogle.gson");
   public static final boolean IS_GSON_RELOCATED = !JsonElement.class.getName().equals(SERVER_GSON_PKG + ".JsonElement");
   public static final Object JSON_PARSER;
   public static final MethodAccessor PARSE_STRING_METHOD;

   private RelocatedGson() {
   }

   public static Object convertToServerGson(JsonElement var0) {
      if (IS_GSON_RELOCATED) {
         assert PARSE_STRING_METHOD != null;

         return PARSE_STRING_METHOD.invoke(JSON_PARSER, var0.toString());
      } else {
         return var0;
      }
   }

   static {
      if (IS_GSON_RELOCATED) {
         try {
            Class var0 = Class.forName(SERVER_GSON_PKG + ".JsonElement");
            Class var1 = Class.forName(SERVER_GSON_PKG + ".JsonParser");
            JSON_PARSER = var1.getConstructors()[0].newInstance();
            PARSE_STRING_METHOD = ReflectUtil.findMethod(var1, false, MethodType.methodType(var0, String.class), "parse");
         } catch (InvocationTargetException | InstantiationException | IllegalAccessException | ClassNotFoundException var2) {
            throw new RuntimeException(var2);
         }
      } else {
         JSON_PARSER = null;
         PARSE_STRING_METHOD = null;
      }
   }
}
