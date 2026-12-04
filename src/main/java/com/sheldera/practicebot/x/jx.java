/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.bukkit.entity.Player
 *  org.bukkit.scoreboard.Team
 *  org.bukkit.scoreboard.Team$Option
 *  org.bukkit.scoreboard.Team$OptionStatus
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.jq;
import com.sheldera.practicebot.x.jr;
import com.sheldera.practicebot.x.js;
import com.sheldera.practicebot.x.jt;
import com.sheldera.practicebot.x.lc;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Team;

public class jx
implements jq {
    private final Team bsp;

    public jx(Team team) {
        this.bsp = team;
    }

    @Override
    public void aY(String string) {
        this.bsp.addEntry(string);
    }

    @Override
    public boolean aZ(String string) {
        return this.bsp.hasEntry(string);
    }

    @Override
    public void bA(String string) {
        this.bsp.removeEntry(string);
    }

    @Override
    public ChatColor getColor() {
        return this.bsp.getColor();
    }

    @Override
    public js rj() {
        return js.fromBukkit(this.bsp.getOption(Team.Option.NAME_TAG_VISIBILITY));
    }

    @Override
    public jr rh() {
        return jr.fromBukkit(this.bsp.getOption(Team.Option.COLLISION_RULE));
    }

    @Override
    public void setColor(ChatColor chatColor) {
        this.bsp.setColor(chatColor);
    }

    @Override
    public void a(js js2) {
        Team.OptionStatus optionStatus = js2.getBukkitValue();
        this.bsp.setOption(Team.Option.NAME_TAG_VISIBILITY, optionStatus);
    }

    @Override
    public void a(jr jr2) {
        Team.OptionStatus optionStatus = jr2.getBukkitValue();
        this.bsp.setOption(Team.Option.COLLISION_RULE, optionStatus);
    }

    public Team rm() {
        return this.bsp;
    }

    @Override
    public String jx() {
        return this.bsp.getName();
    }

    @Override
    public void a(Player player, jt jt2) {
        lc.sendTeamPacket(player, this.bsp, jt2.getValue());
    }

    @Override
    public int getSize() {
        return this.bsp.getSize();
    }

    @Override
    public /* synthetic */ Object ri() {
        return this.rm();
    }
}

