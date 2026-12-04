/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team;

import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.team.EntriesPacketType;
import org.jetbrains.annotations.NotNull;

public final class TeamConstants {
    public static final int DISPLAY_NAME_LEGACY_LIMIT = 32;
    public static final int PREFIX_SUFFIX_LEGACY_LIMIT = 16;
    public static final int MODE_CREATE = 0;
    public static final int MODE_REMOVE = 1;
    public static final int MODE_UPDATE = 2;
    public static final int MODE_ADD_ENTRIES = 3;
    public static final int MODE_REMOVE_ENTRIES = 4;

    private TeamConstants() {
    }

    public static int mode(@NotNull PropertiesPacketType propertiesPacketType) {
        switch (propertiesPacketType) {
            case CREATE: {
                return 0;
            }
            case UPDATE: {
                return 2;
            }
        }
        throw new IllegalStateException();
    }

    public static int mode(@NotNull EntriesPacketType entriesPacketType) {
        switch (entriesPacketType) {
            case ADD: {
                return 3;
            }
            case REMOVE: {
                return 4;
            }
        }
        throw new IllegalStateException();
    }
}

