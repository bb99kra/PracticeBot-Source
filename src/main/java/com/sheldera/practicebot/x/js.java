/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.scoreboard.Team$OptionStatus
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ju;
import com.sheldera.practicebot.x.nL;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;
import org.bukkit.scoreboard.Team;

public final class js
extends Enum<js>
implements ju<NameTagVisibility> {
    public static final /* enum */ js ALWAYS_SHOW;
    public static final /* enum */ js HIDE_FOR_OTHER_TEAMS;
    public static final /* enum */ js HIDE_FOR_OWN_TEAM;
    public static final /* enum */ js NEVER_SHOW;
    private final Team.OptionStatus bukkitValue;
    private final NameTagVisibility packetBasedValue;
    private static final /* synthetic */ js[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public static js[] values() {
        return (js[])$VALUES.clone();
    }

    public static js valueOf(String string) {
        return Enum.valueOf(js.class, string);
    }

    private js(NameTagVisibility nameTagVisibility, Team.OptionStatus optionStatus) {
        this.packetBasedValue = nameTagVisibility;
        this.bukkitValue = optionStatus;
    }

    @Override
    public Team.OptionStatus getBukkitValue() {
        return this.bukkitValue;
    }

    @Override
    public NameTagVisibility getFoliaValue() {
        return this.packetBasedValue;
    }

    public static js fromBukkit(Team.OptionStatus optionStatus) {
        return (js)ju.a((ju[])js.values(), (Team.OptionStatus)optionStatus);
    }

    public static js fromPacket(NameTagVisibility nameTagVisibility) {
        return (js)ju.a((ju[])js.values(), (Object)((Object)nameTagVisibility));
    }

    private static /* synthetic */ js[] $values() {
        return new js[]{ALWAYS_SHOW, HIDE_FOR_OTHER_TEAMS, HIDE_FOR_OWN_TEAM, NEVER_SHOW};
    }

    static {
        $e$0 = nL.h("OikWjhdKRHkdWc4=", -522449041);
        $e$1 = nL.h("Q4AGT2y0zJ/bP5MdgAqZYlOgkjg=", 1213329400);
        $e$2 = nL.h("ML3E1HMHpfPGlzJpyz1iz9U=", -493129340);
        $e$3 = nL.h("8inJTwm1ypYuFw==", 944161814);
        ALWAYS_SHOW = new js(NameTagVisibility.ALWAYS, Team.OptionStatus.ALWAYS);
        HIDE_FOR_OTHER_TEAMS = new js(NameTagVisibility.HIDE_FOR_OTHER_TEAMS, Team.OptionStatus.FOR_OTHER_TEAMS);
        HIDE_FOR_OWN_TEAM = new js(NameTagVisibility.HIDE_FOR_OWN_TEAM, Team.OptionStatus.FOR_OWN_TEAM);
        NEVER_SHOW = new js(NameTagVisibility.NEVER, Team.OptionStatus.NEVER);
        $VALUES = js.$values();
    }
}

