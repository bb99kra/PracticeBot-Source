/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.chat.BaseComponent
 *  org.bukkit.command.CommandSender
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import net.md_5.bungee.api.chat.BaseComponent;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.bukkit.SpigotFacet$Message;
import nexus.libs.kyori.adventure.platform.facet.Facet$Chat;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

final class SpigotFacet$Chat
extends SpigotFacet$Message<CommandSender>
implements Facet$Chat<CommandSender, BaseComponent[]> {
    private static final boolean SUPPORTED = MinecraftReflection.hasClass("org.bukkit.command.CommandSender$Spigot");

    protected SpigotFacet$Chat() {
        super(CommandSender.class);
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && SUPPORTED;
    }

    @Override
    public void sendMessage(@NotNull CommandSender commandSender, @NotNull Identity identity, BaseComponent[] baseComponentArray, @NotNull Object object) {
        commandSender.spigot().sendMessage(baseComponentArray);
    }
}

