/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet$Message;
import nexus.libs.kyori.adventure.platform.facet.Facet$Chat;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

class BukkitFacet$Chat
extends BukkitFacet$Message<CommandSender>
implements Facet$Chat<CommandSender, String> {
    protected BukkitFacet$Chat() {
        super(CommandSender.class);
    }

    @Override
    public void sendMessage(@NotNull CommandSender commandSender, @NotNull Identity identity, @NotNull String string, @NotNull Object object) {
        commandSender.sendMessage(string);
    }
}

