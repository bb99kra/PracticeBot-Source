/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.legacy.LegacyMinecraftClasses;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect.ReflectUtil;
import org.jetbrains.annotations.NotNull;

public final class ChatColorUtil {
    private static final MethodHandle FROM_NAME_METHOD;
    private static final MethodHandle GET_INDEX_METHOD;

    private ChatColorUtil() {
    }

    public static int getColorIndex(@NotNull NamedTextColor namedTextColor) {
        String string = NamedTextColor.NAMES.key(namedTextColor);
        try {
            Object object = FROM_NAME_METHOD.invoke(string);
            return GET_INDEX_METHOD.invoke(object);
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    static {
        Class<?> clazz = ReflectUtil.getClassOrThrow(LegacyMinecraftClasses.server("EnumChatFormat"));
        MethodHandles.Lookup lookup = MethodHandles.lookup();
        try {
            Method method = clazz.getMethod("b", String.class);
            FROM_NAME_METHOD = lookup.unreflect(method);
            Method method2 = clazz.getMethod("b", new Class[0]);
            GET_INDEX_METHOD = lookup.unreflect(method2);
        }
        catch (IllegalAccessException | NoSuchMethodException reflectiveOperationException) {
            throw new ExceptionInInitializerError(reflectiveOperationException);
        }
    }
}

