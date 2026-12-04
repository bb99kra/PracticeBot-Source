/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.audience.MessageType;
import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$PacketFacet;
import nexus.libs.kyori.adventure.platform.facet.Facet$Chat;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

class CraftBukkitFacet$Chat
extends CraftBukkitFacet$PacketFacet<CommandSender>
implements Facet$Chat<CommandSender, Object> {
    CraftBukkitFacet$Chat() {
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && CraftBukkitFacet.access$200() != null;
    }

    @Override
    public void sendMessage(@NotNull CommandSender commandSender, @NotNull Identity identity, @NotNull Object object, @NotNull Object object2) {
        Object object3 = object2 == MessageType.CHAT ? CraftBukkitFacet.access$300() : CraftBukkitFacet.access$400();
        try {
            this.sendMessage(commandSender, CraftBukkitFacet.access$200().invoke(object, object3, identity.uuid()));
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to invoke PacketPlayOutChat constructor: %s %s", object, object3);
        }
    }
}

