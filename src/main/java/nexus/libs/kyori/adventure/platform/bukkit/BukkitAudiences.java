/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.function.Predicate;
import nexus.libs.kyori.adventure.audience.Audience;
import nexus.libs.kyori.adventure.platform.AudienceProvider;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitAudiences$Builder;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitAudiencesImpl;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitEmitter;
import nexus.libs.kyori.adventure.sound.Sound$Emitter;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

public interface BukkitAudiences
extends AudienceProvider {
    @NotNull
    public static BukkitAudiences create(@NotNull Plugin plugin) {
        return BukkitAudiencesImpl.instanceFor(plugin);
    }

    @NotNull
    public static BukkitAudiences$Builder builder(@NotNull Plugin plugin) {
        return BukkitAudiencesImpl.builder(plugin);
    }

    public static Sound$Emitter asEmitter(@NotNull Entity entity) {
        return new BukkitEmitter(entity);
    }

    @NotNull
    public Audience sender(@NotNull CommandSender var1);

    @NotNull
    public Audience player(@NotNull Player var1);

    @NotNull
    public Audience filter(@NotNull Predicate<CommandSender> var1);
}

