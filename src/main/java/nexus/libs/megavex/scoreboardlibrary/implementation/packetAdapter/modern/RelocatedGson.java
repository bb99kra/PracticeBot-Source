/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern;

import com.google.gson.JsonElement;
import java.lang.invoke.MethodType;
import java.lang.reflect.InvocationTargetException;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.MethodAccessor;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.ReflectUtil;

public final class RelocatedGson {
    public static final String SERVER_GSON_PKG = "com.go".concat("ogle.gson");
    public static final boolean IS_GSON_RELOCATED;
    public static final Object JSON_PARSER;
    public static final MethodAccessor PARSE_STRING_METHOD;

    private RelocatedGson() {
    }

    public static Object convertToServerGson(JsonElement jsonElement) {
        if (IS_GSON_RELOCATED) {
            assert (PARSE_STRING_METHOD != null);
            return PARSE_STRING_METHOD.invoke(JSON_PARSER, jsonElement.toString());
        }
        return jsonElement;
    }

    static {
        boolean bl2 = IS_GSON_RELOCATED = !JsonElement.class.getName().equals(SERVER_GSON_PKG + ".JsonElement");
        if (IS_GSON_RELOCATED) {
            try {
                Class<?> clazz = Class.forName(SERVER_GSON_PKG + ".JsonElement");
                Class<?> clazz2 = Class.forName(SERVER_GSON_PKG + ".JsonParser");
                JSON_PARSER = clazz2.getConstructors()[0].newInstance(new Object[0]);
                PARSE_STRING_METHOD = ReflectUtil.findMethod(clazz2, false, MethodType.methodType(clazz, String.class), "parse");
            }
            catch (ClassNotFoundException | IllegalAccessException | InstantiationException | InvocationTargetException reflectiveOperationException) {
                throw new RuntimeException(reflectiveOperationException);
            }
        } else {
            JSON_PARSER = null;
            PARSE_STRING_METHOD = null;
        }
    }
}

