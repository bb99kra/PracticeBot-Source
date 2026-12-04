/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team;

import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.EntriesPacketType;

class TeamConstants$1 {
    static final /* synthetic */ int[] $SwitchMap$net$megavex$scoreboardlibrary$implementation$packetAdapter$PropertiesPacketType;
    static final /* synthetic */ int[] $SwitchMap$net$megavex$scoreboardlibrary$implementation$packetAdapter$team$EntriesPacketType;

    static {
        $SwitchMap$net$megavex$scoreboardlibrary$implementation$packetAdapter$team$EntriesPacketType = new int[EntriesPacketType.values().length];
        try {
            TeamConstants$1.$SwitchMap$net$megavex$scoreboardlibrary$implementation$packetAdapter$team$EntriesPacketType[EntriesPacketType.ADD.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            TeamConstants$1.$SwitchMap$net$megavex$scoreboardlibrary$implementation$packetAdapter$team$EntriesPacketType[EntriesPacketType.REMOVE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        $SwitchMap$net$megavex$scoreboardlibrary$implementation$packetAdapter$PropertiesPacketType = new int[PropertiesPacketType.values().length];
        try {
            TeamConstants$1.$SwitchMap$net$megavex$scoreboardlibrary$implementation$packetAdapter$PropertiesPacketType[PropertiesPacketType.CREATE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            TeamConstants$1.$SwitchMap$net$megavex$scoreboardlibrary$implementation$packetAdapter$PropertiesPacketType[PropertiesPacketType.UPDATE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

