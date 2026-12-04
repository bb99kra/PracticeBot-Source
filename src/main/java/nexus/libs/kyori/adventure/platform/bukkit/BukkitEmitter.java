package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.sound.Sound$Emitter;
import org.bukkit.entity.Entity;

final class BukkitEmitter implements Sound$Emitter {
   final Entity entity;

   BukkitEmitter(Entity var1) {
      this.entity = var1;
   }
}
