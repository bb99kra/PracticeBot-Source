/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.team;

import java.util.Collection;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamDisplayImpl;
import nexus.libs.megavex.scoreboardlibrary.implementation.team.TeamManagerTask;
import org.jetbrains.annotations.NotNull;

public final class TeamManagerTask$RemoveEntries
extends TeamManagerTask {
    private final TeamDisplayImpl teamDisplay;
    private final Collection<String> entry;

    public TeamManagerTask$RemoveEntries(@NotNull TeamDisplayImpl teamDisplayImpl, @NotNull Collection<String> collection) {
        super(null);
        this.teamDisplay = teamDisplayImpl;
        this.entry = collection;
    }

    @NotNull
    public TeamDisplayImpl teamDisplay() {
        return this.teamDisplay;
    }

    @NotNull
    public Collection<String> entries() {
        return this.entry;
    }
}

