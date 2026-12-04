/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.line;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.TeamsPacketAdapter;
import nexus.libs.megavex.scoreboardlibrary.implementation.sidebar.AbstractSidebar;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class GlobalLineInfo {
    private final String player;
    private final int line;
    private final TeamsPacketAdapter packetAdapter;
    private Component value;
    private ScoreFormat scoreFormat;
    private int objectiveScore;
    private boolean updateScore;

    public GlobalLineInfo(@NotNull AbstractSidebar abstractSidebar, @NotNull String string, int n2) {
        this.player = string;
        this.line = n2;
        this.packetAdapter = abstractSidebar.scoreboardLibrary().packetAdapter().createTeamPacketAdapter("sidebar_line_" + n2);
    }

    @NotNull
    public String player() {
        return this.player;
    }

    public int line() {
        return this.line;
    }

    @NotNull
    public TeamsPacketAdapter packetAdapter() {
        return this.packetAdapter;
    }

    @Nullable
    public Component value() {
        return this.value;
    }

    public void value(@Nullable Component component) {
        this.value = component;
    }

    @Nullable
    public ScoreFormat scoreFormat() {
        return this.scoreFormat;
    }

    public void scoreFormat(@Nullable ScoreFormat scoreFormat) {
        this.scoreFormat = scoreFormat;
    }

    public int objectiveScore() {
        return this.objectiveScore;
    }

    public void objectiveScore(int n2) {
        this.objectiveScore = n2;
    }

    public boolean updateScore() {
        return this.updateScore;
    }

    public void updateScore(boolean bl2) {
        this.updateScore = bl2;
    }
}

