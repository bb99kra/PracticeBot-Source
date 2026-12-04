/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$ScheduledForRemoval
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.format;

import java.util.Set;
import nexus.libs.kyori.adventure.util.MonkeyBars;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

public enum Style$Merge {
    COLOR,
    SHADOW_COLOR,
    DECORATIONS,
    EVENTS,
    INSERTION,
    FONT;

    static final Set<Style$Merge> ALL;
    static final Set<Style$Merge> COLOR_AND_DECORATIONS;

    @NotNull
    public static Set<Style$Merge> all() {
        return ALL;
    }

    @NotNull
    public static Set<Style$Merge> colorAndDecorations() {
        return COLOR_AND_DECORATIONS;
    }

    @NotNull
    public static Set<Style$Merge> merges(Style$Merge ... style$MergeArray) {
        return MonkeyBars.enumSet(Style$Merge.class, (Enum[])style$MergeArray);
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static Set<Style$Merge> of(Style$Merge ... style$MergeArray) {
        return MonkeyBars.enumSet(Style$Merge.class, (Enum[])style$MergeArray);
    }

    static boolean hasAll(@NotNull Set<Style$Merge> set) {
        return set.size() == ALL.size();
    }

    static {
        ALL = Style$Merge.merges(Style$Merge.values());
        COLOR_AND_DECORATIONS = Style$Merge.merges(COLOR, DECORATIONS);
    }
}

