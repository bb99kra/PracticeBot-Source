/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import nexus.libs.megavex.scoreboardlibrary.implementation.team.ScoreboardTeamImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask;
import org.jetbrains.annotations.NotNull;

public final class TeamManagerTask$RemoveTeam
extends TeamManagerTask {
    private final ScoreboardTeamImpl team;

    public TeamManagerTask$RemoveTeam(@NotNull ScoreboardTeamImpl scoreboardTeamImpl) {
        super(null);
        this.team = scoreboardTeamImpl;
    }

    @NotNull
    public ScoreboardTeamImpl team() {
        return this.team;
    }
}

