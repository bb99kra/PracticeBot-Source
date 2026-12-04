/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.TypeAdapterFactory
 *  net.md_5.bungee.api.chat.BaseComponent
 *  net.md_5.bungee.chat.ComponentSerializer
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.serializer.bungeecord;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapterFactory;
import java.lang.reflect.Field;
import java.util.Objects;
import net.md_5.bungee.api.chat.BaseComponent;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.ComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.bungeecord.BungeeComponentSerializer$AdapterComponent;
import nexus.libs.kyori.adventure.text.serializer.bungeecord.GsonInjections;
import nexus.libs.kyori.adventure.text.serializer.bungeecord.SelfSerializable$AdapterFactory;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.jetbrains.annotations.NotNull;

public final class BungeeComponentSerializer
implements ComponentSerializer<Component, Component, BaseComponent[]> {
    private static boolean SUPPORTED = true;
    private static final BungeeComponentSerializer MODERN;
    private static final BungeeComponentSerializer PRE_1_16;
    private final GsonComponentSerializer serializer;
    private final LegacyComponentSerializer legacySerializer;

    public static boolean isNative() {
        return SUPPORTED;
    }

    public static BungeeComponentSerializer get() {
        return MODERN;
    }

    public static BungeeComponentSerializer legacy() {
        return PRE_1_16;
    }

    public static BungeeComponentSerializer of(GsonComponentSerializer gsonComponentSerializer, LegacyComponentSerializer legacyComponentSerializer) {
        if (gsonComponentSerializer == null || legacyComponentSerializer == null) {
            return null;
        }
        return new BungeeComponentSerializer(gsonComponentSerializer, legacyComponentSerializer);
    }

    public static boolean inject(Gson gson) {
        boolean bl2 = GsonInjections.injectGson(Objects.requireNonNull(gson, "existing"), gsonBuilder -> {
            GsonComponentSerializer.gson().populator().apply((GsonBuilder)gsonBuilder);
            gsonBuilder.registerTypeAdapterFactory((TypeAdapterFactory)new SelfSerializable$AdapterFactory());
        });
        SUPPORTED &= bl2;
        return bl2;
    }

    private BungeeComponentSerializer(GsonComponentSerializer gsonComponentSerializer, LegacyComponentSerializer legacyComponentSerializer) {
        this.serializer = gsonComponentSerializer;
        this.legacySerializer = legacyComponentSerializer;
    }

    private static void bind() {
        try {
            Field field = GsonInjections.field(net.md_5.bungee.chat.ComponentSerializer.class, "gson");
            BungeeComponentSerializer.inject((Gson)field.get(null));
        }
        catch (Throwable throwable) {
            SUPPORTED = false;
        }
    }

    @Override
    @NotNull
    public Component deserialize(@NotNull BaseComponent[] baseComponentArray) {
        Objects.requireNonNull(baseComponentArray, "input");
        if (baseComponentArray.length == 1 && baseComponentArray[0] instanceof BungeeComponentSerializer$AdapterComponent) {
            return BungeeComponentSerializer$AdapterComponent.access$000((BungeeComponentSerializer$AdapterComponent)baseComponentArray[0]);
        }
        return this.serializer.deserialize(net.md_5.bungee.chat.ComponentSerializer.toString((BaseComponent[])baseComponentArray));
    }

    @Override
    @NotNull
    public BaseComponent[] serialize(@NotNull Component component) {
        Objects.requireNonNull(component, "component");
        if (SUPPORTED) {
            return new BaseComponent[]{new BungeeComponentSerializer$AdapterComponent(this, component)};
        }
        return net.md_5.bungee.chat.ComponentSerializer.parse((String)((String)this.serializer.serialize(component)));
    }

    static /* synthetic */ LegacyComponentSerializer access$100(BungeeComponentSerializer bungeeComponentSerializer) {
        return bungeeComponentSerializer.legacySerializer;
    }

    static /* synthetic */ GsonComponentSerializer access$200(BungeeComponentSerializer bungeeComponentSerializer) {
        return bungeeComponentSerializer.serializer;
    }

    static {
        BungeeComponentSerializer.bind();
        MODERN = new BungeeComponentSerializer(GsonComponentSerializer.gson(), LegacyComponentSerializer.builder().hexColors().useUnusualXRepeatedCharacterHexFormat().build());
        PRE_1_16 = new BungeeComponentSerializer(GsonComponentSerializer.builder().downsampleColors().emitLegacyHoverEvent().build(), LegacyComponentSerializer.legacySection());
    }
}

