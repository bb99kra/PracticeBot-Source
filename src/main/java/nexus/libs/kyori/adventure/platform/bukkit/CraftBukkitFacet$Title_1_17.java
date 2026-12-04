/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.bukkit;

import java.lang.invoke.MethodHandle;
import java.util.ArrayList;
import java.util.List;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet;
import nexus.libs.kyori.adventure.platform.bukkit.CraftBukkitFacet$PacketFacet;
import nexus.libs.kyori.adventure.platform.bukkit.MinecraftReflection;
import nexus.libs.kyori.adventure.platform.facet.Facet$Title;
import nexus.libs.kyori.adventure.platform.facet.Knob;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class CraftBukkitFacet$Title_1_17
extends CraftBukkitFacet$PacketFacet<Player>
implements Facet$Title<Player, Object, List<Object>, List<?>> {
    private static final Class<?> PACKET_SET_TITLE = MinecraftReflection.findMcClass("network.protocol.game.ClientboundSetTitleTextPacket");
    private static final Class<?> PACKET_SET_SUBTITLE = MinecraftReflection.findMcClass("network.protocol.game.ClientboundSetSubtitleTextPacket");
    private static final Class<?> PACKET_SET_TITLE_ANIMATION = MinecraftReflection.findMcClass("network.protocol.game.ClientboundSetTitlesAnimationPacket");
    private static final Class<?> PACKET_CLEAR_TITLES = MinecraftReflection.findMcClass("network.protocol.game.ClientboundClearTitlesPacket");
    private static final MethodHandle CONSTRUCTOR_SET_TITLE = MinecraftReflection.findConstructor(PACKET_SET_TITLE, CraftBukkitFacet.access$500());
    private static final MethodHandle CONSTRUCTOR_SET_SUBTITLE = MinecraftReflection.findConstructor(PACKET_SET_SUBTITLE, CraftBukkitFacet.access$500());
    private static final MethodHandle CONSTRUCTOR_SET_TITLE_ANIMATION = MinecraftReflection.findConstructor(PACKET_SET_TITLE_ANIMATION, Integer.TYPE, Integer.TYPE, Integer.TYPE);
    private static final MethodHandle CONSTRUCTOR_CLEAR_TITLES = MinecraftReflection.findConstructor(PACKET_CLEAR_TITLES, Boolean.TYPE);

    CraftBukkitFacet$Title_1_17() {
    }

    @Override
    public boolean isSupported() {
        return super.isSupported() && CONSTRUCTOR_SET_TITLE != null && CONSTRUCTOR_SET_SUBTITLE != null && CONSTRUCTOR_SET_TITLE_ANIMATION != null && CONSTRUCTOR_CLEAR_TITLES != null;
    }

    @Override
    @NotNull
    public List<Object> createTitleCollection() {
        return new ArrayList<Object>();
    }

    @Override
    public void contributeTitle(@NotNull List<Object> list, @NotNull Object object) {
        try {
            list.add(CONSTRUCTOR_SET_TITLE.invoke(object));
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to invoke title packet constructor", new Object[0]);
        }
    }

    @Override
    public void contributeSubtitle(@NotNull List<Object> list, @NotNull Object object) {
        try {
            list.add(CONSTRUCTOR_SET_SUBTITLE.invoke(object));
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to invoke subtitle packet constructor", new Object[0]);
        }
    }

    @Override
    public void contributeTimes(@NotNull List<Object> list, int n2, int n3, int n4) {
        try {
            list.add(CONSTRUCTOR_SET_TITLE_ANIMATION.invoke(n2, n3, n4));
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
            if (CONSTRUCTOR_CLEAR_TITLES != null) {
                this.sendPacket(player, CONSTRUCTOR_CLEAR_TITLES.invoke(false));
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
            if (CONSTRUCTOR_CLEAR_TITLES != null) {
                this.sendPacket(player, CONSTRUCTOR_CLEAR_TITLES.invoke(true));
            } else {
                player.resetTitle();
            }
        }
        catch (Throwable throwable) {
            Knob.logError(throwable, "Failed to clear title", new Object[0]);
        }
    }
}

