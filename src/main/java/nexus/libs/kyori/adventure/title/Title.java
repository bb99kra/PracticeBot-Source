/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.title;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.title.Title$Times;
import nexus.libs.kyori.adventure.title.TitleImpl;
import nexus.libs.kyori.adventure.title.TitlePart;
import nexus.libs.kyori.adventure.util.Ticks;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Title
extends Examinable {
    public static final Title$Times DEFAULT_TIMES = Title$Times.times(Ticks.duration(10L), Ticks.duration(70L), Ticks.duration(20L));

    @NotNull
    public static Title title(@NotNull Component component, @NotNull Component component2) {
        return Title.title(component, component2, DEFAULT_TIMES);
    }

    @NotNull
    public static Title title(@NotNull Component component, @NotNull Component component2, @Nullable Title$Times title$Times) {
        return new TitleImpl(component, component2, title$Times);
    }

    @NotNull
    public static Title title(@NotNull Component component, @NotNull Component component2, int n2, int n3, int n4) {
        return new TitleImpl(component, component2, Title$Times.times(Ticks.duration(n2), Ticks.duration(n3), Ticks.duration(n4)));
    }

    @NotNull
    public Component title();

    @NotNull
    public Component subtitle();

    @Nullable
    public Title$Times times();

    public <T> T part(@NotNull TitlePart<T> var1);
}

