package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.jetbrains.annotations.Nullable;

final class CraftBukkitAccess$EntitySound {
   @Nullable
   static final Class<?> CLASS_CLIENTBOUND_ENTITY_SOUND = MinecraftReflection.findClass(
      MinecraftReflection.findNmsClassName("PacketPlayOutEntitySound"),
      MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutEntitySound"),
      MinecraftReflection.findMcClassName("network.protocol.game.ClientboundSoundEntityPacket")
   );
   @Nullable
   static final Class<?> CLASS_SOUND_SOURCE = MinecraftReflection.findClass(
      MinecraftReflection.findNmsClassName("SoundCategory"),
      MinecraftReflection.findMcClassName("sounds.SoundCategory"),
      MinecraftReflection.findMcClassName("sounds.SoundSource")
   );
   @Nullable
   static final Class<?> CLASS_SOUND_EVENT = MinecraftReflection.findClass(
      MinecraftReflection.findNmsClassName("SoundEffect"),
      MinecraftReflection.findMcClassName("sounds.SoundEffect"),
      MinecraftReflection.findMcClassName("sounds.SoundEvent")
   );
   @Nullable
   static final MethodHandle SOUND_SOURCE_GET_NAME;

   private CraftBukkitAccess$EntitySound() {
   }

   static boolean isSupported() {
      return SOUND_SOURCE_GET_NAME != null;
   }

   static {
      MethodHandle var0 = null;
      if (CLASS_SOUND_SOURCE != null) {
         for (Method var4 : CLASS_SOUND_SOURCE.getDeclaredMethods()) {
            if (var4.getReturnType().equals(String.class)
               && var4.getParameterCount() == 0
               && !"name".equals(var4.getName())
               && Modifier.isPublic(var4.getModifiers())) {
               try {
                  var0 = MinecraftReflection.lookup().unreflect(var4);
               } catch (IllegalAccessException var6) {
               }
               break;
            }
         }
      }

      SOUND_SOURCE_GET_NAME = var0;
   }
}
