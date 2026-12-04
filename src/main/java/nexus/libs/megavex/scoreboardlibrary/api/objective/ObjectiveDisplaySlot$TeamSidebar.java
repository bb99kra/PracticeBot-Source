/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.api.objective;

import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ObjectiveDisplaySlot$1;
import org.jetbrains.annotations.NotNull;

public class ObjectiveDisplaySlot$TeamSidebar
implements ObjectiveDisplaySlot {
    private final NamedTextColor teamColor;

    private ObjectiveDisplaySlot$TeamSidebar(@NotNull NamedTextColor namedTextColor) {
        this.teamColor = namedTextColor;
    }

    @NotNull
    public NamedTextColor teamColor() {
        return this.teamColor;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        ObjectiveDisplaySlot$TeamSidebar objectiveDisplaySlot$TeamSidebar = (ObjectiveDisplaySlot$TeamSidebar)object;
        return this.teamColor.equals(objectiveDisplaySlot$TeamSidebar.teamColor);
    }

    public int hashCode() {
        return this.teamColor.hashCode();
    }

    public String toString() {
        return "TeamSidebar{teamColor=" + this.teamColor + "}";
    }

    /* synthetic */ ObjectiveDisplaySlot$TeamSidebar(NamedTextColor namedTextColor, ObjectiveDisplaySlot$1 objectiveDisplaySlot$1) {
        this(namedTextColor);
    }
}

