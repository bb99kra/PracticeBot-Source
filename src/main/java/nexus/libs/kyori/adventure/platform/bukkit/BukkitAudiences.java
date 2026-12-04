package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.function.Predicate;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.platform.AudienceProvider;
import nexus.libs.kyori.adventure.sound.Sound$Emitter;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

public interface BukkitAudiences extends AudienceProvider {
   @NotNull
   static BukkitAudiences create(@NotNull Plugin var0) {
      return BukkitAudiencesImpl.instanceFor(var0);
   }

   @NotNull
   static BukkitAudiences$Builder builder(@NotNull Plugin var0) {
      return BukkitAudiencesImpl.builder(var0);
   }

   static Sound$Emitter asEmitter(@NotNull Entity var0) {
      return new BukkitEmitter(var0);
   }

   @NotNull
   Audience sender(@NotNull CommandSender var1);

   @NotNull
   Audience player(@NotNull Player var1);

   @NotNull
   Audience filter(@NotNull Predicate<CommandSender> var1);
}
