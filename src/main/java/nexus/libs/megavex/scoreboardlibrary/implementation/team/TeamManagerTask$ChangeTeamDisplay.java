/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import nexus.libs.megavex.scoreboardlibrary.implementation.team.ScoreboardTeamImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamDisplayImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class TeamManagerTask$ChangeTeamDisplay
extends TeamManagerTask {
    private final Player player;
    private final ScoreboardTeamImpl team;
    private final TeamDisplayImpl oldTeamDisplay;
    private final TeamDisplayImpl newTeamDisplay;

    public TeamManagerTask$ChangeTeamDisplay(@NotNull Player player, @NotNull ScoreboardTeamImpl scoreboardTeamImpl, @NotNull TeamDisplayImpl teamDisplayImpl, @NotNull TeamDisplayImpl teamDisplayImpl2) {
        super(null);
        this.player = player;
        this.team = scoreboardTeamImpl;
        this.oldTeamDisplay = teamDisplayImpl;
        this.newTeamDisplay = teamDisplayImpl2;
    }

    @NotNull
    public Player player() {
        return this.player;
    }

    @NotNull
    public ScoreboardTeamImpl team() {
        return this.team;
    }

    @NotNull
    public TeamDisplayImpl oldTeamDisplay() {
        return this.oldTeamDisplay;
    }

    @NotNull
    public TeamDisplayImpl newTeamDisplay() {
        return this.newTeamDisplay;
    }
}

