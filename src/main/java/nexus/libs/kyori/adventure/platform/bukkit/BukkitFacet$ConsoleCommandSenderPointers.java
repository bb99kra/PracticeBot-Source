/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.ConsoleCommandSender
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet;
import nexus.libs.kyori.adventure.platform.facet.Facet$Pointers;
import nexus.libs.kyori.adventure.platform.facet.FacetPointers;
import nexus.libs.kyori.adventure.platform.facet.FacetPointers$Type;
import nexus.libs.kyori.adventure.pointer.Pointers$Builder;
import org.bukkit.command.ConsoleCommandSender;

final class BukkitFacet$ConsoleCommandSenderPointers
extends BukkitFacet<ConsoleCommandSender>
implements Facet$Pointers<ConsoleCommandSender> {
    BukkitFacet$ConsoleCommandSenderPointers() {
        super(ConsoleCommandSender.class);
    }

    @Override
    public void contributePointers(ConsoleCommandSender consoleCommandSender, Pointers$Builder pointers$Builder) {
        pointers$Builder.withStatic(FacetPointers.TYPE, FacetPointers$Type.CONSOLE);
    }
}

