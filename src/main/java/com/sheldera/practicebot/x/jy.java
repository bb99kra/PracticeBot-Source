/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.jp;
import com.sheldera.practicebot.x.jq;
import com.sheldera.practicebot.x.jz;
import nexus.libs.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamManager;

public class jy
implements jp {
    private final TeamManager bsq;

    public jy(TeamManager teamManager) {
        this.bsq = teamManager;
    }

    @Override
    public jq aX(String string) {
        return new jz(this.bsq.createIfAbsent(string));
    }

    @Override
    public jq aV(String string) {
        ScoreboardTeam scoreboardTeam = this.bsq.team(string);
        return scoreboardTeam != null ? new jz(scoreboardTeam) : null;
    }

    @Override
    public void aW(String string) {
        this.bsq.removeTeam(string);
    }
}

