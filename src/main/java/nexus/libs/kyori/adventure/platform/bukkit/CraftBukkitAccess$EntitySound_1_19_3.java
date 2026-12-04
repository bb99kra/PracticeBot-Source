package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import java.util.Optional;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.jetbrains.annotations.Nullable;

final class CraftBukkitAccess$EntitySound_1_19_3 {
   @Nullable
   static final MethodHandle REGISTRY_GET_OPTIONAL = MinecraftReflection.searchMethod(
      CraftBukkitAccess.CLASS_REGISTRY, 1, "getOptional", Optional.class, CraftBukkitAccess.CLASS_RESOURCE_LOCATION
   );
   @Nullable
   static final MethodHandle REGISTRY_WRAP_AS_HOLDER = MinecraftReflection.searchMethod(
      CraftBukkitAccess.CLASS_REGISTRY, 1, "wrapAsHolder", CraftBukkitAccess.CLASS_HOLDER, Object.class
   );
   @Nullable
   static final MethodHandle SOUND_EVENT_CREATE_VARIABLE_RANGE = MinecraftReflection.searchMethod(
      CraftBukkitAccess$EntitySound.CLASS_SOUND_EVENT,
      9,
      "createVariableRangeEvent",
      CraftBukkitAccess$EntitySound.CLASS_SOUND_EVENT,
      CraftBukkitAccess.CLASS_RESOURCE_LOCATION
   );
   @Nullable
   static final MethodHandle NEW_CLIENTBOUND_ENTITY_SOUND = MinecraftReflection.findConstructor(
      CraftBukkitAccess$EntitySound.CLASS_CLIENTBOUND_ENTITY_SOUND,
      CraftBukkitAccess.CLASS_HOLDER,
      CraftBukkitAccess$EntitySound.CLASS_SOUND_SOURCE,
      CraftBukkitAccess.CLASS_NMS_ENTITY,
      float.class,
      float.class,
      long.class
   );
   @Nullable
   static final Object SOUND_EVENT_REGISTRY;

   private CraftBukkitAccess$EntitySound_1_19_3() {
   }

   static boolean isSupported() {
      return NEW_CLIENTBOUND_ENTITY_SOUND != null
         && SOUND_EVENT_REGISTRY != null
         && CraftBukkitAccess.NEW_RESOURCE_LOCATION != null
         && REGISTRY_GET_OPTIONAL != null
         && REGISTRY_WRAP_AS_HOLDER != null
         && SOUND_EVENT_CREATE_VARIABLE_RANGE != null;
   }

   static {
      Object var0 = null;

      try {
         Field var1 = MinecraftReflection.findField(CraftBukkitAccess.CLASS_BUILT_IN_REGISTRIES, CraftBukkitAccess.CLASS_REGISTRY, "SOUND_EVENT");
         if (var1 != null) {
            var0 = var1.get(null);
         } else if (CraftBukkitAccess.CLASS_BUILT_IN_REGISTRIES != null && REGISTRY_GET_OPTIONAL != null && CraftBukkitAccess.NEW_RESOURCE_LOCATION != null) {
            Object var2 = null;

            for (Field var6 : CraftBukkitAccess.CLASS_BUILT_IN_REGISTRIES.getDeclaredFields()) {
               byte var7 = 26;
               if ((var6.getModifiers() & 26) == 26 && var6.getType().equals(CraftBukkitAccess.CLASS_WRITABLE_REGISTRY)) {
                  var6.setAccessible(true);
                  var2 = var6.get(null);
                  break;
               }
            }

            if (var2 != null) {
               var0 = (Optional)REGISTRY_GET_OPTIONAL.invoke(
                     (Object)var2, (Object)(Object)CraftBukkitAccess.NEW_RESOURCE_LOCATION.invoke((String)"minecraft", (String)"sound_event")
                  )
                  .orElse(null);
            }
         }
      } catch (Throwable var8) {
         Knob.logError(var8, "Failed to initialize EntitySound_1_19_3 CraftBukkit facet");
      }

      SOUND_EVENT_REGISTRY = var0;
   }
}
