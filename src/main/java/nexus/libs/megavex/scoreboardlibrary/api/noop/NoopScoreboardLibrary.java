/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.api.noop;

import java.util.Locale;
import nexus.libs.megavex.scoreboardlibrary.api.ScoreboardLibrary;
import nexus.libs.megavex.scoreboardlibrary.api.noop.NoopObjectiveManager;
import nexus.libs.megavex.scoreboardlibrary.api.noop.NoopSidebar;
import nexus.libs.megavex.scoreboardlibrary.api.noop.NoopTeamManager;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveManager;
import nexus.libs.megavex.scoreboardlibrary.api.sidebar.Sidebar;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class NoopScoreboardLibrary
implements ScoreboardLibrary {
    private boolean closed = false;

    @Override
    @NotNull
    public Sidebar createSidebar(int n2, @Nullable Locale locale, @NotNull String string) {
        this.checkClosed();
        return new NoopSidebar(n2, string, locale);
    }

    @Override
    @NotNull
    public TeamManager createTeamManager() {
        this.checkClosed();
        return new NoopTeamManager();
    }

    @Override
    @NotNull
    public ObjectiveManager createObjectiveManager() {
        this.checkClosed();
        return new NoopObjectiveManager();
    }

    @Override
    public void close() {
        this.closed = true;
    }

    @Override
    public boolean closed() {
        return this.closed;
    }

    private void checkClosed() {
        if (this.closed) {
            throw new IllegalStateException("NoopScoreboardLibrary is closed");
        }
    }
}

