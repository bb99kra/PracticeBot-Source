/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  org.bukkit.Bukkit
 *  org.bukkit.scoreboard.Scoreboard
 *  org.bukkit.scoreboard.Team
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.jp;
import com.sheldera.practicebot.x.jq;
import com.sheldera.practicebot.x.jx;
import javax.annotation.Nullable;
import org.bukkit.Bukkit;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

public class jv
implements jp {
    private static Scoreboard bsn;
    private final Scoreboard bso = jv.rk();

    @Override
    @Nullable
    public jq aV(String string) {
        Team team = this.bso.getTeam(string);
        if (team != null) {
            return new jx(team);
        }
        return null;
    }

    @Override
    public void aW(String string) {
        Team team = this.bso.getTeam(string);
        if (team != null) {
            team.unregister();
        }
    }

    @Override
    public jq aX(String string) {
        return new jx(this.bso.registerNewTeam(string));
    }

    private static Scoreboard rk() {
        if (bsn == null) {
            bsn = Bukkit.getScoreboardManager().getNewScoreboard();
        }
        return bsn;
    }
}

