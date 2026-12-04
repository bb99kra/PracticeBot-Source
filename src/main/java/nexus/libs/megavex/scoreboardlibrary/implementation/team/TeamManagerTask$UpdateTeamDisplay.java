/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamDisplayImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask;
import org.jetbrains.annotations.NotNull;

public final class TeamManagerTask$UpdateTeamDisplay
extends TeamManagerTask {
    private final TeamDisplayImpl teamDisplay;

    public TeamManagerTask$UpdateTeamDisplay(@NotNull TeamDisplayImpl teamDisplayImpl) {
        super(null);
        this.teamDisplay = teamDisplayImpl;
    }

    @NotNull
    public TeamDisplayImpl teamDisplay() {
        return this.teamDisplay;
    }
}

