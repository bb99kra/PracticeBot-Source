/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.locale;

import java.util.Collection;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.GlobalLineInfo;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.SidebarLineHandler;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line.locale.LocaleLine;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class PostModernLocaleLine
implements LocaleLine {
    private final GlobalLineInfo info;
    private final SidebarLineHandler handler;

    public PostModernLocaleLine(GlobalLineInfo globalLineInfo, SidebarLineHandler sidebarLineHandler) {
        this.info = globalLineInfo;
        this.handler = sidebarLineHandler;
    }

    @Override
    @NotNull
    public GlobalLineInfo info() {
        return this.info;
    }

    @Override
    public void value(@NotNull Component component) {
    }

    @Override
    public void updateTeam() {
    }

    @Override
    public void sendScore(@NotNull Collection<Player> collection) {
        this.handler.localeLineHandler().sidebar().packetAdapter().sendScore(collection, this.info.player(), this.info.objectiveScore(), this.info.value(), this.info.scoreFormat());
    }

    @Override
    public void show(@NotNull Collection<Player> collection) {
        this.sendScore(collection);
    }

    @Override
    public void hide(@NotNull Collection<Player> collection) {
        this.handler.localeLineHandler().sidebar().packetAdapter().removeScore(collection, this.info.player());
    }
}

