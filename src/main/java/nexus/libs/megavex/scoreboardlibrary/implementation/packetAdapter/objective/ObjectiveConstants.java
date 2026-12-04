/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.ChatColor
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.objective;

import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot$BelowName;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot$PlayerList;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot$Sidebar;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot$TeamSidebar;
import nexus.libs.megavex.scoreboardlibrary.implementation.commons.LegacyFormatUtil;
import nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.PropertiesPacketType;
import org.bukkit.ChatColor;
import org.jetbrains.annotations.NotNull;

public final class ObjectiveConstants {
    public static final int MODE_CREATE = 0;
    public static final int MODE_REMOVE = 1;
    public static final int MODE_UPDATE = 2;
    public static final int LEGACY_VALUE_CHAR_LIMIT = 32;

    private ObjectiveConstants() {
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

    public static int displaySlotIndex(@NotNull ObjectiveDisplaySlot objectiveDisplaySlot) {
        return ObjectiveConstants.displaySlotIndex(objectiveDisplaySlot, true);
    }

    public static int displaySlotIndex(@NotNull ObjectiveDisplaySlot objectiveDisplaySlot, boolean bl2) {
        if (objectiveDisplaySlot instanceof ObjectiveDisplaySlot$PlayerList) {
            return 0;
        }
        if (objectiveDisplaySlot instanceof ObjectiveDisplaySlot$Sidebar || !bl2 && objectiveDisplaySlot instanceof ObjectiveDisplaySlot$TeamSidebar) {
            return 1;
        }
        if (objectiveDisplaySlot instanceof ObjectiveDisplaySlot$BelowName) {
            return 2;
        }
        NamedTextColor namedTextColor = ((ObjectiveDisplaySlot$TeamSidebar)objectiveDisplaySlot).teamColor();
        char c2 = LegacyFormatUtil.getChar(namedTextColor);
        ChatColor chatColor = ChatColor.getByChar((char)c2);
        return 3 + chatColor.ordinal();
    }
}

