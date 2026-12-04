/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.command.CommandSender
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import nexus.libs.kyori.adventure.platform.bukkit.BukkitComponentSerializer;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitFacet;
import nexus.libs.kyori.adventure.platform.facet.Facet$Message;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class BukkitFacet$Message<V extends CommandSender>
extends BukkitFacet<V>
implements Facet$Message<V, String> {
    protected BukkitFacet$Message(@Nullable Class<? extends V> clazz) {
        super(clazz);
    }

    @Override
    @NotNull
    public String createMessage(@NotNull V v2, @NotNull Component component) {
        return BukkitComponentSerializer.legacy().serialize(component);
    }
}

