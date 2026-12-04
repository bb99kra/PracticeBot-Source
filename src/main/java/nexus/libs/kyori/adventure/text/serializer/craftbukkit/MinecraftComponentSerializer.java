package nexus.libs.kyori.adventure.text.serializer.craftbukkit;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.serializer.ComponentSerializer;
import org.jetbrains.annotations.NotNull;

@Deprecated
public final class MinecraftComponentSerializer implements ComponentSerializer<Component, Component, Object> {
   private static final MinecraftComponentSerializer INSTANCE = new MinecraftComponentSerializer();
   private final nexus.libs.kyori.adventure.platform.bukkit.MinecraftComponentSerializer realSerial = nexus.libs.kyori.adventure.platform.bukkit.MinecraftComponentSerializer.get();

   public static boolean isSupported() {
      return nexus.libs.kyori.adventure.platform.bukkit.MinecraftComponentSerializer.isSupported();
   }

   @NotNull
   public static MinecraftComponentSerializer get() {
      return INSTANCE;
   }

   @NotNull
   @Override
   public Component deserialize(@NotNull Object var1) {
      return this.realSerial.deserialize(var1);
   }

   @NotNull
   @Override
   public Object serialize(@NotNull Component var1) {
      return this.realSerial.serialize(var1);
   }
}
