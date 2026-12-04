/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.scoreboard.Team$OptionStatus
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ju;
import com.sheldera.practicebot.x.nL;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import org.bukkit.scoreboard.Team;

public final class jr
extends Enum<jr>
implements ju<CollisionRule> {
    public static final /* enum */ jr ALWAYS;
    public static final /* enum */ jr NEVER;
    public static final /* enum */ jr PUSH_OTHER_TEAMS;
    public static final /* enum */ jr PUSH_OWN_TEAM;
    private final Team.OptionStatus bukkitValue;
    private final CollisionRule packetBasedValue;
    private static final /* synthetic */ jr[] $VALUES;
    private static final /* synthetic */ String $e$0;
    private static final /* synthetic */ String $e$1;
    private static final /* synthetic */ String $e$2;
    private static final /* synthetic */ String $e$3;

    public static jr[] values() {
        return (jr[])$VALUES.clone();
    }

    public static jr valueOf(String string) {
        return Enum.valueOf(jr.class, string);
    }

    private jr(CollisionRule collisionRule, Team.OptionStatus optionStatus) {
        this.packetBasedValue = collisionRule;
        this.bukkitValue = optionStatus;
    }

    @Override
    public Team.OptionStatus getBukkitValue() {
        return this.bukkitValue;
    }

    @Override
    public CollisionRule getFoliaValue() {
        return this.packetBasedValue;
    }

    public static jr fromBukkit(Team.OptionStatus optionStatus) {
        return (jr)ju.a((ju[])jr.values(), (Team.OptionStatus)optionStatus);
    }

    public static jr fromPacket(CollisionRule collisionRule) {
        return (jr)ju.a((ju[])jr.values(), (Object)((Object)collisionRule));
    }

    private static /* synthetic */ jr[] $values() {
        return new jr[]{ALWAYS, NEVER, PUSH_OTHER_TEAMS, PUSH_OWN_TEAM};
    }

    static {
        $e$0 = nL.h("JTBgoBRA", -986272047);
        $e$1 = nL.h("P98nO4Y=", -1813351301);
        $e$2 = nL.h("U8gL5WL5xVqieMl/dqogxw==", -594959881);
        $e$3 = nL.h("nBG2PDoDeh/JMogq8Q==", 796360255);
        ALWAYS = new jr(CollisionRule.ALWAYS, Team.OptionStatus.ALWAYS);
        NEVER = new jr(CollisionRule.NEVER, Team.OptionStatus.NEVER);
        PUSH_OTHER_TEAMS = new jr(CollisionRule.PUSH_OTHER_TEAMS, Team.OptionStatus.FOR_OTHER_TEAMS);
        PUSH_OWN_TEAM = new jr(CollisionRule.PUSH_OWN_TEAM, Team.OptionStatus.FOR_OWN_TEAM);
        $VALUES = jr.$values();
    }
}

