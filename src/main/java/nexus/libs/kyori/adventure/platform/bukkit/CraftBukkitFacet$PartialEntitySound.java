package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nexus.libs.kyori.adventure.platform.facet.Facet$EntitySound;
import nexus.libs.kyori.adventure.sound.Sound;
import nexus.libs.kyori.adventure.sound.Sound$Emitter;
import nexus.libs.kyori.adventure.sound.Sound$Source;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

interface CraftBukkitFacet$PartialEntitySound extends Facet$EntitySound<Player, Object> {
   Map<String, Object> MC_SOUND_SOURCE_BY_NAME = new ConcurrentHashMap<>();

   default Object createForSelf(Player var1, Sound var2) {
      return this.createForEntity(var2, var1);
   }

   @Override
   default Object createForEmitter(Sound var1, Sound$Emitter var2) {
      Entity var3;
      if (var2 instanceof BukkitEmitter) {
         var3 = ((BukkitEmitter)var2).entity;
      } else {
         if (!(var2 instanceof Entity)) {
            return null;
         }

         var3 = (Entity)var2;
      }

      return this.createForEntity(var1, var3);
   }

   default Object toNativeEntity(Entity var1) {
      return !CraftBukkitFacet.access$900().isInstance(var1) ? null : (Object)CraftBukkitFacet.access$1000().invoke((Entity)var1);
   }

   default Object toVanilla(Sound$Source var1) {
      if (MC_SOUND_SOURCE_BY_NAME.isEmpty()) {
         for (Object var5 : CraftBukkitAccess$EntitySound.CLASS_SOUND_SOURCE.getEnumConstants()) {
            MC_SOUND_SOURCE_BY_NAME.put((String)CraftBukkitAccess$EntitySound.SOUND_SOURCE_GET_NAME.invoke((Object)var5), var5);
         }
      }

      return MC_SOUND_SOURCE_BY_NAME.get(Sound$Source.NAMES.key(var1));
   }

   Object createForEntity(Sound var1, Entity var2);
}
