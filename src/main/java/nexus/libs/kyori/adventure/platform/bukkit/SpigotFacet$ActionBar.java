/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.ChatMessageType
 *  net.md_5.bungee.api.chat.BaseComponent
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.BaseComponent;
import nexus.libs.kyori.adventure.platform.bukkit.SpigotFacet$ChatWithType;
import nexus.libs.kyori.adventure.platform.facet.Facet$ActionBar;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

final class SpigotFacet$ActionBar
extends SpigotFacet$ChatWithType
implements Facet$ActionBar<Player, BaseComponent[]> {
    SpigotFacet$ActionBar() {
    }

    @Override
    public void sendMessage(@NotNull Player player, BaseComponent[] baseComponentArray) {
        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, baseComponentArray);
    }
}

