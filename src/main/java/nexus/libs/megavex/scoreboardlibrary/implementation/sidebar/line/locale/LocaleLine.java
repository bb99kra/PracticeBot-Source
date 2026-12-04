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
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public interface LocaleLine {
    @NotNull
    public GlobalLineInfo info();

    public void value(@NotNull Component var1);

    public void updateTeam();

    default public void resetOldPlayer() {
    }

    public void sendScore(@NotNull Collection<Player> var1);

    public void show(@NotNull Collection<Player> var1);

    public void hide(@NotNull Collection<Player> var1);
}

