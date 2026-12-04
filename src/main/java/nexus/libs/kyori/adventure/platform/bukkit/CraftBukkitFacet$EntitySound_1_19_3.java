package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.sound.Sound;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

class CraftBukkitFacet$EntitySound_1_19_3 extends CraftBukkitFacet$PacketFacet<Player> implements CraftBukkitFacet$PartialEntitySound {
   @Override
   public boolean isSupported() {
      return CraftBukkitAccess$EntitySound_1_19_3.isSupported() && super.isSupported();
   }

   @Override
   public Object createForEntity(Sound var1, Entity var2) {
      try {
         Object var3 = (Object)CraftBukkitAccess.NEW_RESOURCE_LOCATION.invoke((String)var1.name().namespace(), (String)var1.name().value());
         Optional var4 = (Optional)CraftBukkitAccess$EntitySound_1_19_3.REGISTRY_GET_OPTIONAL
            .invoke((Object)CraftBukkitAccess$EntitySound_1_19_3.SOUND_EVENT_REGISTRY, (Object)var3);
         Object var5;
         if (var4.isPresent()) {
            var5 = var4.get();
         } else {
            var5 = (Object)CraftBukkitAccess$EntitySound_1_19_3.SOUND_EVENT_CREATE_VARIABLE_RANGE.invoke((Object)var3);
         }

         Object var6 = (Object)CraftBukkitAccess$EntitySound_1_19_3.REGISTRY_WRAP_AS_HOLDER
            .invoke((Object)CraftBukkitAccess$EntitySound_1_19_3.SOUND_EVENT_REGISTRY, (Object)var5);
         long var7 = var1.seed().orElseGet(() -> ThreadLocalRandom.current().nextLong());
         return (Object)CraftBukkitAccess$EntitySound_1_19_3.NEW_CLIENTBOUND_ENTITY_SOUND
            .invoke(
               (Object)var6, (Object)this.toVanilla(var1.source()), (Object)this.toNativeEntity(var2), (float)var1.volume(), (float)var1.pitch(), (long)var7
            );
      } catch (Throwable var9) {
         Knob.logError(var9, "Failed to send sound tracking an entity");
         return null;
      }
   }

   public void playSound(@NotNull Player var1, Object var2) {
      this.sendPacket(var1, var2);
   }
}
