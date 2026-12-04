package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.logging.Level;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.platform.facet.FacetAudienceProvider;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;
import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import org.bukkit.Bukkit;
import org.bukkit.block.Block;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.command.ProxiedCommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

final class BukkitAudiencesImpl extends FacetAudienceProvider<CommandSender, BukkitAudience> implements BukkitAudiences, Listener {
   private static final Map<String, BukkitAudiences> INSTANCES = Collections.synchronizedMap(new HashMap<>(4));
   private final Plugin plugin;

   static BukkitAudiencesImpl$Builder builder(@NotNull Plugin var0) {
      return new BukkitAudiencesImpl$Builder(var0);
   }

   static BukkitAudiences instanceFor(@NotNull Plugin var0) {
      return builder(var0).build();
   }

   BukkitAudiencesImpl(@NotNull Plugin var1, @NotNull ComponentRenderer<Pointered> var2) {
      super(var2);
      this.plugin = Objects.requireNonNull(var1, "plugin");
      ConsoleCommandSender var3 = this.plugin.getServer().getConsoleSender();
      this.addViewer(var3);

      for (Player var5 : this.plugin.getServer().getOnlinePlayers()) {
         this.addViewer(var5);
      }

      this.registerEvent(PlayerJoinEvent.class, EventPriority.LOWEST, var1x -> this.addViewer(var1x.getPlayer()));
      this.registerEvent(PlayerQuitEvent.class, EventPriority.MONITOR, var1x -> this.removeViewer(var1x.getPlayer()));
   }

   @NotNull
   @Override
   public Audience sender(@NotNull CommandSender var1) {
      if (var1 instanceof Player) {
         return this.player((Player)var1);
      } else if (var1 instanceof ConsoleCommandSender) {
         return this.console();
      } else if (var1 instanceof ProxiedCommandSender) {
         return this.sender(((ProxiedCommandSender)var1).getCallee());
      } else {
         return (Audience)(!(var1 instanceof Entity) && !(var1 instanceof Block) ? this.createAudience(Collections.singletonList(var1)) : Audience.empty());
      }
   }

   @NotNull
   @Override
   public Audience player(@NotNull Player var1) {
      return super.player(var1.getUniqueId());
   }

   @NotNull
   protected BukkitAudience createAudience(@NotNull Collection<CommandSender> var1) {
      return new BukkitAudience(this.plugin, this, var1);
   }

   @Override
   public void close() {
      INSTANCES.remove(this.plugin.getName());
      super.close();
   }

   @NotNull
   @Override
   public ComponentFlattener flattener() {
      return BukkitComponentSerializer.FLATTENER;
   }

   private <T extends Event> void registerEvent(@NotNull Class<T> var1, @NotNull EventPriority var2, @NotNull Consumer<T> var3) {
      Objects.requireNonNull(var3, "callback");
      this.plugin.getServer().getPluginManager().registerEvent(var1, this, var2, (var1x, var2x) -> var3.accept(var2x), this.plugin, true);
   }

   static {
      Knob.OUT = var0 -> Bukkit.getLogger().log(Level.INFO, var0);
      Knob.ERR = (var0, var1) -> Bukkit.getLogger().log(Level.WARNING, var0, var1);
   }
}
