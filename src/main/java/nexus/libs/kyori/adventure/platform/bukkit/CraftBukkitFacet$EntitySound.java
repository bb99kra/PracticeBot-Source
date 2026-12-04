package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.sound.Sound;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

class CraftBukkitFacet$EntitySound extends CraftBukkitFacet$PacketFacet<Player> implements CraftBukkitFacet$PartialEntitySound {
   private static final Class<?> CLASS_CLIENTBOUND_CUSTOM_SOUND = MinecraftReflection.findClass(
      MinecraftReflection.findNmsClassName("PacketPlayOutCustomSoundEffect"),
      MinecraftReflection.findMcClassName("network.protocol.game.ClientboundCustomSoundPacket"),
      MinecraftReflection.findMcClassName("network.protocol.game.PacketPlayOutCustomSoundEffect")
   );
   private static final Class<?> CLASS_VEC3 = MinecraftReflection.findClass(
      MinecraftReflection.findNmsClassName("Vec3D"),
      MinecraftReflection.findMcClassName("world.phys.Vec3D"),
      MinecraftReflection.findMcClassName("world.phys.Vec3")
   );
   private static final MethodHandle NEW_CLIENTBOUND_ENTITY_SOUND;
   private static final MethodHandle NEW_CLIENTBOUND_CUSTOM_SOUND;
   private static final MethodHandle NEW_VEC3 = MinecraftReflection.findConstructor(CLASS_VEC3, double.class, double.class, double.class);
   private static final MethodHandle NEW_RESOURCE_LOCATION = MinecraftReflection.findConstructor(
      CraftBukkitAccess.CLASS_RESOURCE_LOCATION, String.class, String.class
   );
   private static final MethodHandle REGISTRY_GET_OPTIONAL = MinecraftReflection.searchMethod(
      CraftBukkitAccess.CLASS_REGISTRY, 1, "getOptional", Optional.class, CraftBukkitAccess.CLASS_RESOURCE_LOCATION
   );
   private static final Object REGISTRY_SOUND_EVENT;

   @Override
   public boolean isSupported() {
      return super.isSupported()
         && NEW_CLIENTBOUND_ENTITY_SOUND != null
         && NEW_RESOURCE_LOCATION != null
         && REGISTRY_SOUND_EVENT != null
         && REGISTRY_GET_OPTIONAL != null
         && CraftBukkitFacet.access$1000() != null
         && CraftBukkitAccess$EntitySound.isSupported();
   }

   @Override
   public Object createForEntity(Sound var1, Entity var2) {
      try {
         Object var3 = this.toNativeEntity(var2);
         if (var3 == null) {
            return null;
         }

         Object var4 = this.toVanilla(var1.source());
         if (var4 == null) {
            return null;
         }

         Object var5 = (Object)NEW_RESOURCE_LOCATION.invoke((String)var1.name().namespace(), (String)var1.name().value());
         Optional var6 = (Optional)REGISTRY_GET_OPTIONAL.invoke((Object)REGISTRY_SOUND_EVENT, (Object)var5);
         long var7 = var1.seed().orElseGet(() -> ThreadLocalRandom.current().nextLong());
         if (var6.isPresent()) {
            return (Object)NEW_CLIENTBOUND_ENTITY_SOUND.invoke(
               (Object)var6.get(), (Object)var4, (Object)var3, (float)var1.volume(), (float)var1.pitch(), (long)var7
            );
         }

         if (NEW_CLIENTBOUND_CUSTOM_SOUND != null && NEW_VEC3 != null) {
            Location var9 = var2.getLocation();
            return (Object)NEW_CLIENTBOUND_CUSTOM_SOUND.invoke(
               (Object)var5,
               (Object)var4,
               (Object)(Object)NEW_VEC3.invoke((double)var9.getX(), (double)var9.getY(), (double)var9.getZ()),
               (float)var1.volume(),
               (float)var1.pitch(),
               (long)var7
            );
         }
      } catch (Throwable var10) {
         Knob.logError(var10, "Failed to send sound tracking an entity");
      }

      return null;
   }

   public void playSound(@NotNull Player var1, Object var2) {
      this.sendPacket(var1, var2);
   }

   static {
      MethodHandle var0 = MinecraftReflection.findConstructor(
         CraftBukkitAccess$EntitySound.CLASS_CLIENTBOUND_ENTITY_SOUND,
         CraftBukkitAccess$EntitySound.CLASS_SOUND_EVENT,
         CraftBukkitAccess$EntitySound.CLASS_SOUND_SOURCE,
         CraftBukkitFacet.access$1100(),
         float.class,
         float.class,
         long.class
      );
      if (var0 == null) {
         var0 = MinecraftReflection.findConstructor(
            CraftBukkitAccess$EntitySound.CLASS_CLIENTBOUND_ENTITY_SOUND,
            CraftBukkitAccess$EntitySound.CLASS_SOUND_EVENT,
            CraftBukkitAccess$EntitySound.CLASS_SOUND_SOURCE,
            CraftBukkitFacet.access$1100(),
            float.class,
            float.class
         );
         if (var0 != null) {
            var0 = MethodHandles.dropArguments(var0, 5, long.class);
         }
      }

      NEW_CLIENTBOUND_ENTITY_SOUND = var0;
      var0 = MinecraftReflection.findConstructor(
         CLASS_CLIENTBOUND_CUSTOM_SOUND,
         CraftBukkitAccess.CLASS_RESOURCE_LOCATION,
         CraftBukkitAccess$EntitySound.CLASS_SOUND_SOURCE,
         CLASS_VEC3,
         float.class,
         float.class,
         long.class
      );
      if (var0 == null) {
         var0 = MinecraftReflection.findConstructor(
            CLASS_CLIENTBOUND_CUSTOM_SOUND,
            CraftBukkitAccess.CLASS_RESOURCE_LOCATION,
            CraftBukkitAccess$EntitySound.CLASS_SOUND_SOURCE,
            CLASS_VEC3,
            float.class,
            float.class
         );
         if (var0 != null) {
            var0 = MethodHandles.dropArguments(var0, 5, long.class);
         }
      }

      NEW_CLIENTBOUND_CUSTOM_SOUND = var0;
      var0 = null;
      if (CraftBukkitAccess.CLASS_REGISTRY != null) {
         try {
            Field var1 = MinecraftReflection.findField(CraftBukkitAccess.CLASS_REGISTRY, "SOUND_EVENT");
            if (var1 != null) {
               var0 = (MethodHandle)var1.get(null);
            } else {
               Object var2 = null;

               for (Field var6 : CraftBukkitAccess.CLASS_REGISTRY.getDeclaredFields()) {
                  byte var7 = 28;
                  if ((var6.getModifiers() & 28) == 28 && var6.getType().equals(CraftBukkitAccess.CLASS_WRITABLE_REGISTRY)) {
                     var6.setAccessible(true);
                     var2 = var6.get(null);
                     break;
                  }
               }

               if (var2 != null) {
                  var0 = (MethodHandle)(Optional)REGISTRY_GET_OPTIONAL.invoke(
                        (Object)var2, (Object)(Object)NEW_RESOURCE_LOCATION.invoke((String)"minecraft", (String)"sound_event")
                     )
                     .orElse(null);
               }
            }
         } catch (Throwable var8) {
            Knob.logError(var8, "Failed to initialize EntitySound CraftBukkit facet");
         }
      }

      REGISTRY_SOUND_EVENT = var0;
   }
}
