package nexus.libs.kyori.adventure.text.serializer.bungeecord;

import com.google.gson.Gson;
import java.lang.reflect.Field;
import java.util.Objects;
import net.md_5.bungee.api.chat.BaseComponent;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.ComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.jetbrains.annotations.NotNull;

public final class BungeeComponentSerializer implements ComponentSerializer<Component, Component, BaseComponent[]> {
   private static boolean SUPPORTED = true;
   private static final BungeeComponentSerializer MODERN = new BungeeComponentSerializer(
      GsonComponentSerializer.gson(), LegacyComponentSerializer.builder().hexColors().useUnusualXRepeatedCharacterHexFormat().build()
   );
   private static final BungeeComponentSerializer PRE_1_16 = new BungeeComponentSerializer(
      GsonComponentSerializer.builder().downsampleColors().emitLegacyHoverEvent().build(), LegacyComponentSerializer.legacySection()
   );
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

   public static BungeeComponentSerializer of(GsonComponentSerializer var0, LegacyComponentSerializer var1) {
      return var0 != null && var1 != null ? new BungeeComponentSerializer(var0, var1) : null;
   }

   public static boolean inject(Gson var0) {
      boolean var1 = GsonInjections.injectGson(Objects.requireNonNull(var0, "existing"), var0x -> {
         GsonComponentSerializer.gson().populator().apply(var0x);
         var0x.registerTypeAdapterFactory(new SelfSerializable$AdapterFactory());
      });
      SUPPORTED &= var1;
      return var1;
   }

   private BungeeComponentSerializer(GsonComponentSerializer var1, LegacyComponentSerializer var2) {
      this.serializer = var1;
      this.legacySerializer = var2;
   }

   private static void bind() {
      try {
         Field var0 = GsonInjections.field(net.md_5.bungee.chat.ComponentSerializer.class, "gson");
         inject((Gson)var0.get(null));
      } catch (Throwable var1) {
         SUPPORTED = false;
      }
   }

   @NotNull
   public Component deserialize(@NotNull BaseComponent[] var1) {
      Objects.requireNonNull(var1, "input");
      return var1.length == 1 && var1[0] instanceof BungeeComponentSerializer$AdapterComponent
         ? BungeeComponentSerializer$AdapterComponent.access$000((BungeeComponentSerializer$AdapterComponent)var1[0])
         : this.serializer.deserialize(net.md_5.bungee.chat.ComponentSerializer.toString(var1));
   }

   @NotNull
   public BaseComponent[] serialize(@NotNull Component var1) {
      Objects.requireNonNull(var1, "component");
      return SUPPORTED
         ? new BaseComponent[]{new BungeeComponentSerializer$AdapterComponent(this, var1)}
         : net.md_5.bungee.chat.ComponentSerializer.parse(this.serializer.serialize(var1));
   }

   static {
      bind();
   }
}
