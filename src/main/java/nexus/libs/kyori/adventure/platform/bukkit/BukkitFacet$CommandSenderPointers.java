/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.permission.PermissionChecker;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet;
import nexus.libs.kyori.adventure.platform.facet.Facet$Pointers;
import nexus.libs.kyori.adventure.pointer.Pointers$Builder;
import nexus.libs.kyori.adventure.util.TriState;
import org.bukkit.command.CommandSender;

final class BukkitFacet$CommandSenderPointers
extends BukkitFacet<CommandSender>
implements Facet$Pointers<CommandSender> {
    BukkitFacet$CommandSenderPointers() {
        super(CommandSender.class);
    }

    @Override
    public void contributePointers(CommandSender commandSender, Pointers$Builder pointers$Builder) {
        pointers$Builder.withDynamic(Identity.NAME, () -> ((CommandSender)commandSender).getName());
        pointers$Builder.withStatic(PermissionChecker.POINTER, string -> {
            if (commandSender.isPermissionSet(string)) {
                return commandSender.hasPermission(string) ? TriState.TRUE : TriState.FALSE;
            }
            return TriState.NOT_SET;
        });
    }
}

