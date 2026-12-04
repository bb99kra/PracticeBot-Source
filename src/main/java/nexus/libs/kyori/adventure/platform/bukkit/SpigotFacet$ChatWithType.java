/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.ChatMessageType
 *  net.md_5.bungee.api.chat.BaseComponent
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.BaseComponent;
import nexus.libs.kyori.adventure.audience.MessageType;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.bukkit.SpigotFacet;
import nexus.libs.kyori.adventure.platform.bukkit.SpigotFacet$Message;
import nexus.libs.kyori.adventure.platform.facet.Facet$Chat;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class SpigotFacet$ChatWithType
extends SpigotFacet$Message<Player>
implements Facet$Chat<Player, BaseComponent[]> {
    private static final Class<?> PLAYER_CLASS = MinecraftReflection.findClass("org.bukkit.entity.Player$Spigot");
    private static final boolean SUPPORTED = MinecraftReflection.hasMethod(PLAYER_CLASS, "sendMessage", SpigotFacet.access$000(), BUNGEE_COMPONENT_TYPE);

    protected SpigotFacet$ChatWithType() {
        super(Player.class);
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && SUPPORTED;
    }

    @Nullable
    private ChatMessageType createType(@NotNull MessageType messageType) {
        if (messageType == MessageType.CHAT) {
            return ChatMessageType.CHAT;
        }
        if (messageType == MessageType.SYSTEM) {
            return ChatMessageType.SYSTEM;
        }
        Knob.logUnsupported(this, (Object)messageType);
        return null;
    }

    @Override
    public void sendMessage(@NotNull Player player, @NotNull Identity identity, BaseComponent[] baseComponentArray, @NotNull Object object) {
        ChatMessageType chatMessageType;
        ChatMessageType chatMessageType2 = chatMessageType = object instanceof MessageType ? this.createType((MessageType)((Object)object)) : ChatMessageType.SYSTEM;
        if (chatMessageType != null) {
            player.spigot().sendMessage(chatMessageType, baseComponentArray);
        }
    }
}

