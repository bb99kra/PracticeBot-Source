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
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat$Blank;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat$Fixed;
import nexus.libs.megavex.scoreboardlibrary.api.objective.ScoreFormat$Styled;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface ScoreFormat {
    @NotNull
    public static ScoreFormat$Blank blank() {
        return ScoreFormat$Blank.access$000();
    }

    @NotNull
    public static ScoreFormat$Fixed fixed(@NotNull ComponentLike componentLike) {
        Preconditions.checkNotNull((Object)componentLike);
        return new ScoreFormat$Fixed(componentLike.asComponent());
    }

    @NotNull
    public static ScoreFormat$Styled styled(@NotNull Style style) {
        Preconditions.checkNotNull((Object)style);
        return new ScoreFormat$Styled(style);
    }

    @NotNull
    public static ScoreFormat$Styled styled(StyleBuilderApplicable ... styleBuilderApplicableArray) {
        Preconditions.checkNotNull((Object)styleBuilderApplicableArray);
        return new ScoreFormat$Styled(Style.style(styleBuilderApplicableArray));
    }
}

