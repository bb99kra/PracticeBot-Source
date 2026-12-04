/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package nexus.libs.megavex.scoreboardlibrary.api.team.enums;

import org.jetbrains.annotations.ApiStatus;

public enum CollisionRule {
    ALWAYS("always"),
    NEVER("never"),
    PUSH_OTHER_TEAMS("pushOtherTeams"),
    PUSH_OWN_TEAM("pushOwnTeam");

    private final String key;

    private CollisionRule(String string2) {
        this.key = string2;
    }

    @ApiStatus.Internal
    public String key() {
        return this.key;
    }
}

