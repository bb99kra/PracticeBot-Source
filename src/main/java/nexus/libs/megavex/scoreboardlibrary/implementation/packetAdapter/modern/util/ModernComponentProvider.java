/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern.util;

import java.lang.constant.Constable;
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
    public static Object fromAdventure(@NotNull Component component, @Nullable Locale locale) {
        if (IS_NATIVE_ADVENTURE) {
            return PacketAccessors.fromAdventureComponent(component);
        }
        Component component2 = component;
        if (locale != null) {
            component2 = GlobalTranslator.render(component, locale);
        }
        Object object = RelocatedGson.convertToServerGson(GsonComponentSerializer.gson().serializeToTree(component2));
        if (FROM_JSON_METHOD == null) {
            Object object2 = PacketAccessors.CODEC_PARSE.invoke(CODEC, PacketAccessors.JSON_OPS, object);
            return ((Optional)PacketAccessors.RESULT_UNWRAP_METHOD.invoke(object2)).get();
        }
        Object[] objectArray = MINECRAFT_REGISTRY != null ? new Object[]{object, MINECRAFT_REGISTRY} : new Object[]{object};
        try {
            return FROM_JSON_METHOD.invokeWithArguments(objectArray);
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    static {
        Constable constable;
        String string = "net.ky".concat("ori.adventure.text");
        boolean bl2 = IS_NATIVE_ADVENTURE = PacketAccessors.ADVENTURE_COMPONENT_CLASS != null && Component.class.getPackage().getName().equals(string);
        if (PacketAccessors.IS_1_20_5_OR_ABOVE) {
            try {
                constable = Class.forName(MinecraftClasses.craftBukkit("CraftRegistry"));
            }
            catch (ClassNotFoundException classNotFoundException) {
                throw new ExceptionInInitializerError(classNotFoundException);
            }
            try {
                Method method = constable.getMethod("getMinecraftRegistry", new Class[0]);
                MINECRAFT_REGISTRY = method.invoke(null, new Object[0]);
            }
            catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException reflectiveOperationException) {
                throw new RuntimeException(reflectiveOperationException);
            }
        }
        MINECRAFT_REGISTRY = null;
        if (PacketAccessors.IS_1_21_6_OR_ABOVE) {
            CODEC = ReflectUtil.findFieldUnchecked(PacketAccessors.COMPONENT_SERIALIZATION_CLASS, 0, PacketAccessors.CODEC_CLASS, true).get(null);
            FROM_JSON_METHOD = null;
        } else {
            constable = null;
            for (Method method : PacketAccessors.CHAT_SERIALIZER_CLASS.getMethods()) {
                if (method.getParameterCount() < 1 || method.getParameterCount() > 2 || !method.getParameterTypes()[0].getName().equals(RelocatedGson.SERVER_GSON_PKG + ".JsonElement")) continue;
                try {
                    constable = MethodHandles.lookup().unreflect(method);
                    break;
                }
                catch (IllegalAccessException illegalAccessException) {
                    throw new ExceptionInInitializerError(illegalAccessException);
                }
            }
            if (constable == null) {
                throw new ExceptionInInitializerError("failed to find chat component fromJson method");
            }
            FROM_JSON_METHOD = constable;
            CODEC = null;
        }
    }
}

