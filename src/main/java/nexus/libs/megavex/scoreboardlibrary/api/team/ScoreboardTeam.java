/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.api.team;

import nexus.libs.megavex.scoreboardlibrary.api.team.TeamDisplay;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamManager;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public interface ScoreboardTeam {
    @NotNull
    public TeamManager teamManager();

    @NotNull
    public String name();

    @NotNull
    public TeamDisplay defaultDisplay();

    @NotNull
    public TeamDisplay display(@NotNull Player var1);

    public void display(@NotNull Player var1, @NotNull TeamDisplay var2);

    @NotNull
    public TeamDisplay createDisplay();
}

