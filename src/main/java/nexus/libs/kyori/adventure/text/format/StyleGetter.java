/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.format;

import java.util.EnumMap;
import java.util.Map;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.event.ClickEvent;
import nexus.libs.kyori.adventure.text.event.HoverEvent;
import nexus.libs.kyori.adventure.text.format.DecorationMap;
import nexus.libs.kyori.adventure.text.format.ShadowColor;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface StyleGetter {
    @Nullable
    public Key font();

    @Nullable
    public TextColor color();

    @Nullable
    public ShadowColor shadowColor();

    default public boolean hasDecoration(@NotNull TextDecoration textDecoration) {
        return this.decoration(textDecoration) == TextDecoration$State.TRUE;
    }

    public TextDecoration$State decoration(@NotNull TextDecoration var1);

    @NotNull
    default public Map<TextDecoration, TextDecoration$State> decorations() {
        EnumMap<TextDecoration, TextDecoration$State> enumMap = new EnumMap<TextDecoration, TextDecoration$State>(TextDecoration.class);
        for (TextDecoration textDecoration : DecorationMap.DECORATIONS) {
            TextDecoration$State textDecoration$State = this.decoration(textDecoration);
            enumMap.put(textDecoration, textDecoration$State);
        }
        return enumMap;
    }

    @Nullable
    public ClickEvent clickEvent();

    @Nullable
    public HoverEvent<?> hoverEvent();

    @Nullable
    public String insertion();
}

