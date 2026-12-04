/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.block.Block
 *  org.bukkit.command.CommandSender
 *  org.bukkit.command.ConsoleCommandSender
 *  org.bukkit.command.ProxiedCommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.event.Event
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.PlayerJoinEvent
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.plugin.Plugin
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.logging.Level;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitAudience;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitAudiences;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitAudiencesImpl$Builder;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitComponentSerializer;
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

final class BukkitAudiencesImpl
extends FacetAudienceProvider<CommandSender, BukkitAudience>
implements BukkitAudiences,
Listener {
    private static final Map<String, BukkitAudiences> INSTANCES;
    private final Plugin plugin;

    static BukkitAudiencesImpl$Builder builder(@NotNull Plugin plugin) {
        return new BukkitAudiencesImpl$Builder(plugin);
    }

    static BukkitAudiences instanceFor(@NotNull Plugin plugin) {
        return BukkitAudiencesImpl.builder(plugin).build();
    }

    BukkitAudiencesImpl(@NotNull Plugin plugin, @NotNull ComponentRenderer<Pointered> componentRenderer) {
        super(componentRenderer);
        this.plugin = Objects.requireNonNull(plugin, "plugin");
        ConsoleCommandSender consoleCommandSender = this.plugin.getServer().getConsoleSender();
        this.addViewer(consoleCommandSender);
        for (Player player : this.plugin.getServer().getOnlinePlayers()) {
            this.addViewer(player);
        }
        this.registerEvent(PlayerJoinEvent.class, EventPriority.LOWEST, playerJoinEvent -> this.addViewer(playerJoinEvent.getPlayer()));
        this.registerEvent(PlayerQuitEvent.class, EventPriority.MONITOR, playerQuitEvent -> this.removeViewer(playerQuitEvent.getPlayer()));
    }

    @Override
    @NotNull
    public Audience sender(@NotNull CommandSender commandSender) {
        if (commandSender instanceof Player) {
            return this.player((Player)commandSender);
        }
        if (commandSender instanceof ConsoleCommandSender) {
            return this.console();
        }
        if (commandSender instanceof ProxiedCommandSender) {
            return this.sender(((ProxiedCommandSender)commandSender).getCallee());
        }
        if (commandSender instanceof Entity || commandSender instanceof Block) {
            return Audience.empty();
        }
        return this.createAudience(Collections.singletonList(commandSender));
    }

    @Override
    @NotNull
    public Audience player(@NotNull Player player) {
        return super.player(player.getUniqueId());
    }

    @Override
    @NotNull
    protected BukkitAudience createAudience(@NotNull Collection<CommandSender> collection) {
        return new BukkitAudience(this.plugin, this, collection);
    }

    @Override
    public void close() {
        INSTANCES.remove(this.plugin.getName());
        super.close();
    }

    @Override
    @NotNull
    public ComponentFlattener flattener() {
        return BukkitComponentSerializer.FLATTENER;
    }

    private <T extends Event> void registerEvent(@NotNull Class<T> clazz, @NotNull EventPriority eventPriority, @NotNull Consumer<T> consumer) {
        Objects.requireNonNull(consumer, "callback");
        this.plugin.getServer().getPluginManager().registerEvent(clazz, (Listener)this, eventPriority, (listener, event) -> consumer.accept(event), this.plugin, true);
    }

    static /* synthetic */ Map access$000() {
        return INSTANCES;
    }

    static /* synthetic */ Locale access$100() {
        return DEFAULT_LOCALE;
    }

    static {
        Knob.OUT = string -> Bukkit.getLogger().log(Level.INFO, (String)string);
        Knob.ERR = (string, throwable) -> Bukkit.getLogger().log(Level.WARNING, (String)string, (Throwable)throwable);
        INSTANCES = Collections.synchronizedMap(new HashMap(4));
    }
}

