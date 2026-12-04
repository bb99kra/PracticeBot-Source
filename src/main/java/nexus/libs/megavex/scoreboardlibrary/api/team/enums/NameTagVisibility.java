/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 */
package nexus.libs.megavex.scoreboardlibrary.api.team.enums;

import org.jetbrains.annotations.ApiStatus;

public enum NameTagVisibility {
    ALWAYS("always"),
    NEVER("never"),
    HIDE_FOR_OTHER_TEAMS("hideForOtherTeams"),
    HIDE_FOR_OWN_TEAM("hideForOwnTeam");

    private final String key;

    private NameTagVisibility(String string2) {
        this.key = string2;
    }

    @ApiStatus.Internal
    public String key() {
        return this.key;
    }
}

