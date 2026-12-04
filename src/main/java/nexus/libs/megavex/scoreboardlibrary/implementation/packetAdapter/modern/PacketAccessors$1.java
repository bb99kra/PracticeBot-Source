/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.modern;

import nexus.libs.megavex.scoreboardlibrary.api.team.enums.CollisionRule;
import nexus.libs.megavex.scoreboardlibrary.api.team.enums.NameTagVisibility;

class PacketAccessors$1 {
    static final /* synthetic */ int[] $SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$NameTagVisibility;
    static final /* synthetic */ int[] $SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$CollisionRule;

    static {
        $SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$CollisionRule = new int[CollisionRule.values().length];
        try {
            PacketAccessors$1.$SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$CollisionRule[CollisionRule.NEVER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            PacketAccessors$1.$SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$CollisionRule[CollisionRule.ALWAYS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            PacketAccessors$1.$SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$CollisionRule[CollisionRule.PUSH_OTHER_TEAMS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            PacketAccessors$1.$SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$CollisionRule[CollisionRule.PUSH_OWN_TEAM.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        $SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$NameTagVisibility = new int[NameTagVisibility.values().length];
        try {
            PacketAccessors$1.$SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$NameTagVisibility[NameTagVisibility.NEVER.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            PacketAccessors$1.$SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$NameTagVisibility[NameTagVisibility.ALWAYS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            PacketAccessors$1.$SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$NameTagVisibility[NameTagVisibility.HIDE_FOR_OTHER_TEAMS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            PacketAccessors$1.$SwitchMap$net$megavex$scoreboardlibrary$api$team$enums$NameTagVisibility[NameTagVisibility.HIDE_FOR_OWN_TEAM.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

