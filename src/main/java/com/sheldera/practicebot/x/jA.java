/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.jB;
import com.sheldera.practicebot.x.jp;
import com.sheldera.practicebot.x.jv;
import com.sheldera.practicebot.x.jy;
import nexus.libs.megavex.scoreboardlibrary.api.ScoreboardLibrary;
import nexus.libs.megavex.scoreboardlibrary.api.exception.NoPacketAdapterAvailableException;
import nexus.libs.megavex.scoreboardlibrary.api.noop.NoopScoreboardLibrary;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamManager;
import nexus.libs.megavex.scoreboardlibrary.implementation.ScoreboardLibraryImpl;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class jA
implements jB {
    private ScoreboardLibrary bst;
    private final TeamManager bsu;

    public jA(Plugin plugin) {
        try {
            this.bst = new ScoreboardLibraryImpl(plugin);
        }
        catch (NoPacketAdapterAvailableException noPacketAdapterAvailableException) {
            this.bst = new NoopScoreboardLibrary();
        }
        this.bsu = this.bst.createTeamManager();
    }

    @Override
    public void addPlayer(Player player) {
        this.bsu.addPlayer(player);
    }

    @Override
    public void close() {
        this.bst.close();
    }

    @Override
    public jp rl() {
        return SpigotUtil.oF() ? new jy(this.bsu) : new jv();
    }

    @Override
    public void removePlayer(Player player) {
        this.bsu.removePlayer(player);
    }
}

