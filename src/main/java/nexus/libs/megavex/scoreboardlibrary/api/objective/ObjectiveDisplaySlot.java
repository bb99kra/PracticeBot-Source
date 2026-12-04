/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.api.objective;

import com.google.common.base.Preconditions;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot$BelowName;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot$PlayerList;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot$Sidebar;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot$TeamSidebar;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface ObjectiveDisplaySlot {
    @NotNull
    public static ObjectiveDisplaySlot$PlayerList playerList() {
        return ObjectiveDisplaySlot$PlayerList.access$000();
    }

    @NotNull
    public static ObjectiveDisplaySlot$Sidebar sidebar() {
        return ObjectiveDisplaySlot$Sidebar.access$100();
    }

    @NotNull
    public static ObjectiveDisplaySlot$BelowName belowName() {
        return ObjectiveDisplaySlot$BelowName.access$200();
    }

    @NotNull
    public static ObjectiveDisplaySlot$TeamSidebar teamSidebar(@NotNull NamedTextColor namedTextColor) {
        Preconditions.checkNotNull((Object)namedTextColor);
        return new ObjectiveDisplaySlot$TeamSidebar(namedTextColor, null);
    }
}

