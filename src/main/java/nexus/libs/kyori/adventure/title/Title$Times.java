/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.ApiStatus$ScheduledForRemoval
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.title;

import java.time.Duration;
import nexus.libs.kyori.adventure.title.TitleImpl$TimesImpl;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Title$Times
extends Examinable {
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static Title$Times of(@NotNull Duration duration, @NotNull Duration duration2, @NotNull Duration duration3) {
        return Title$Times.times(duration, duration2, duration3);
    }

    @NotNull
    public static Title$Times times(@NotNull Duration duration, @NotNull Duration duration2, @NotNull Duration duration3) {
        return new TitleImpl$TimesImpl(duration, duration2, duration3);
    }

    @NotNull
    public Duration fadeIn();

    @NotNull
    public Duration stay();

    @NotNull
    public Duration fadeOut();
}

