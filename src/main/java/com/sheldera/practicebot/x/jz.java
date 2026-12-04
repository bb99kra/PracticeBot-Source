/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  org.bukkit.ChatColor
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.jq;
import com.sheldera.practicebot.x.jr;
import com.sheldera.practicebot.x.js;
import com.sheldera.practicebot.x.jt;
import com.sheldera.practicebot.x.lc;
import java.util.Locale;
import javax.annotation.Nullable;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.api.team.ScoreboardTeam;
import nexus.libs.megavex.scoreboardlibrary.api.team.TeamDisplay;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class jz
implements jq {
    private final ScoreboardTeam bsr;
    private final TeamDisplay bss;

    public jz(ScoreboardTeam scoreboardTeam) {
        this.bsr = scoreboardTeam;
        this.bss = scoreboardTeam.defaultDisplay();
    }

    @Override
    public void aY(String string) {
        this.bss.addEntry(string);
    }

    @Override
    public boolean aZ(String string) {
        return this.bss.entries().contains(string);
    }

    @Override
    public void bA(String string) {
        this.bss.removeEntry(string);
    }

    @Override
    public ChatColor getColor() {
        return this.a(this.bss.playerColor());
    }

    @Override
    public js rj() {
        return js.fromPacket(this.bss.nameTagVisibility());
    }

    @Override
    public jr rh() {
        return jr.fromPacket(this.bss.collisionRule());
    }

    @Override
    public void setColor(ChatColor chatColor) {
        this.bss.playerColor(this.a(chatColor));
    }

    @Override
    public void a(js js2) {
        NameTagVisibility nameTagVisibility = js2.getFoliaValue();
        this.bss.nameTagVisibility(nameTagVisibility);
    }

    @Override
    public void a(jr jr2) {
        CollisionRule collisionRule = jr2.getFoliaValue();
        this.bss.collisionRule(collisionRule);
    }

    @Override
    public Object ri() {
        return this.bsr;
    }

    @Override
    public String jx() {
        return this.bsr.name();
    }

    @Override
    public int getSize() {
        return this.bss.entries().size();
    }

    @Override
    public void refresh() {
        this.bss.refresh();
        for (Player player : this.bsr.teamManager().players()) {
            if (this.bsr.display(player) != this.bss) continue;
            this.b(player, jt.UPDATE);
        }
    }

    @Override
    public void a(Player player, jt jt2) {
        if (!this.bsr.teamManager().players().contains(player)) {
            this.bsr.teamManager().addPlayer(player);
        }
        if (jt2 == jt.REMOVE) {
            TeamDisplay teamDisplay = this.bsr.createDisplay();
            this.bsr.display(player, teamDisplay);
            this.b(player, jt2);
            return;
        }
        if (this.bsr.display(player) != this.bss) {
            this.bsr.display(player, this.bss);
        }
        this.b(player, jt2);
    }

    private void b(Player player, jt jt2) {
        lc.sendTeamPacket(player, this.jx(), this.bss.entries(), this.getColor(), this.rj() != js.NEVER_SHOW, this.rh() != jr.NEVER, jt2.getValue());
    }

    private ChatColor a(@Nullable NamedTextColor namedTextColor) {
        if (namedTextColor == null) {
            return null;
        }
        return ChatColor.valueOf((String)namedTextColor.toString().toUpperCase(Locale.ROOT));
    }

    private NamedTextColor a(@Nullable ChatColor chatColor) {
        if (chatColor == null) {
            return null;
        }
        return NamedTextColor.NAMES.value(chatColor.name().toLowerCase(Locale.ROOT));
    }
}

