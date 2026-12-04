/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.util.ArrayList;
import java.util.List;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$PacketFacet;
import nexus.libs.kyori.adventure.platform.facet.Facet$Title;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet$Title
extends CraftBukkitFacet$PacketFacet<Player>
implements Facet$Title<Player, Object, List<Object>, List<?>> {
    CraftBukkitFacet$Title() {
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && CraftBukkitFacet.access$700() != null && CraftBukkitFacet.access$1200() != null;
    }

    @Override
    @NotNull
    public List<Object> createTitleCollection() {
        return new ArrayList<Object>();
    }

    @Override
    public void contributeTitle(@NotNull List<Object> list, @NotNull Object object) {
        try {
            list.add(CraftBukkitFacet.access$700().invoke(CraftBukkitFacet.access$1300(), object));
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to invoke title packet constructor", new Object[0]);
        }
    }

    @Override
    public void contributeSubtitle(@NotNull List<Object> list, @NotNull Object object) {
        try {
            list.add(CraftBukkitFacet.access$700().invoke(CraftBukkitFacet.access$1400(), object));
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to invoke subtitle packet constructor", new Object[0]);
        }
    }

    @Override
    public void contributeTimes(@NotNull List<Object> list, int n2, int n3, int n4) {
        try {
            list.add(CraftBukkitFacet.access$1200().invoke(n2, n3, n4));
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to invoke title animations packet constructor", new Object[0]);
        }
    }

    @Override
    @Nullable
    public List<?> completeTitle(@NotNull List<Object> list) {
        return list;
    }

    @Override
    public void showTitle(@NotNull Player player, @NotNull List<?> list) {
        for (Object obj : list) {
            this.sendMessage(player, obj);
        }
    }

    @Override
    public void clearTitle(@NotNull Player player) {
        try {
            if (CraftBukkitFacet.access$1500() != null) {
                this.sendPacket(player, CraftBukkitFacet.access$700().invoke(CraftBukkitFacet.access$1500(), null));
            } else {
                player.sendTitle("", "", -1, -1, -1);
            }
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to clear title", new Object[0]);
        }
    }

    @Override
    public void resetTitle(@NotNull Player player) {
        try {
            if (CraftBukkitFacet.access$1600() != null) {
                this.sendPacket(player, CraftBukkitFacet.access$700().invoke(CraftBukkitFacet.access$1600(), null));
            } else {
                player.resetTitle();
            }
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to clear title", new Object[0]);
        }
    }
}

