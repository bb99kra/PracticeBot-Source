/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.event.HoverEvent$Action$1;
import nexus.libs.kyori.adventure.text.event.HoverEvent$Action$2;
import nexus.libs.kyori.adventure.text.event.HoverEvent$Action$3;
import nexus.libs.kyori.adventure.text.event.HoverEvent$Action$4;
import nexus.libs.kyori.adventure.text.event.HoverEvent$Action$Renderer;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowEntity;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowItem;
import nexus.libs.kyori.adventure.util.Index;
import org.jetbrains.annotations.NotNull;

public final class HoverEvent$Action<V> {
    public static final HoverEvent$Action<Component> SHOW_TEXT = new HoverEvent$Action<Component>("show_text", Component.class, true, new HoverEvent$Action$1());
    public static final HoverEvent$Action<HoverEvent$ShowItem> SHOW_ITEM = new HoverEvent$Action<HoverEvent$ShowItem>("show_item", HoverEvent$ShowItem.class, true, new HoverEvent$Action$2());
    public static final HoverEvent$Action<HoverEvent$ShowEntity> SHOW_ENTITY = new HoverEvent$Action<HoverEvent$ShowEntity>("show_entity", HoverEvent$ShowEntity.class, true, new HoverEvent$Action$3());
    @Deprecated
    public static final HoverEvent$Action<String> SHOW_ACHIEVEMENT = new HoverEvent$Action<String>("show_achievement", String.class, true, new HoverEvent$Action$4());
    public static final Index<String, HoverEvent$Action<?>> NAMES = Index.create(hoverEvent$Action -> hoverEvent$Action.name, SHOW_TEXT, SHOW_ITEM, SHOW_ENTITY, SHOW_ACHIEVEMENT);
    private final String name;
    private final Class<V> type;
    private final boolean readable;
    private final HoverEvent$Action$Renderer<V> renderer;

    HoverEvent$Action(String string, Class<V> clazz, boolean bl2, HoverEvent$Action$Renderer<V> hoverEvent$Action$Renderer) {
        this.name = string;
        this.type = clazz;
        this.readable = bl2;
        this.renderer = hoverEvent$Action$Renderer;
    }

    @NotNull
    public Class<V> type() {
        return this.type;
    }

    public boolean readable() {
        return this.readable;
    }

    @NotNull
    public String toString() {
        return this.name;
    }

    static /* synthetic */ HoverEvent$Action$Renderer access$000(HoverEvent$Action hoverEvent$Action) {
        return hoverEvent$Action.renderer;
    }
}

