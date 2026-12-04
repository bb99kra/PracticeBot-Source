/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.event;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.key.Keyed;
import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.event.DataComponentValue;
import nexus.libs.kyori.adventure.text.event.HoverEvent$Action;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowEntity;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowItem;
import nexus.libs.kyori.adventure.text.event.HoverEventSource;
import nexus.libs.kyori.adventure.text.format.Style$Builder;
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HoverEvent<V>
implements HoverEventSource<V>,
StyleBuilderApplicable,
Examinable {
    private final HoverEvent$Action<V> action;
    private final V value;

    @NotNull
    public static HoverEvent<Component> showText(@NotNull ComponentLike componentLike) {
        return HoverEvent.showText(componentLike.asComponent());
    }

    @NotNull
    public static HoverEvent<Component> showText(@NotNull Component component) {
        return new HoverEvent<Component>(HoverEvent$Action.SHOW_TEXT, component);
    }

    @NotNull
    public static HoverEvent<HoverEvent$ShowItem> showItem(@NotNull Key key, int n2) {
        return HoverEvent.showItem((Keyed)key, n2, Collections.emptyMap());
    }

    @NotNull
    public static HoverEvent<HoverEvent$ShowItem> showItem(@NotNull Keyed keyed, int n2) {
        return HoverEvent.showItem(keyed, n2, Collections.emptyMap());
    }

    @Deprecated
    @NotNull
    public static HoverEvent<HoverEvent$ShowItem> showItem(@NotNull Key key, int n2, @Nullable BinaryTagHolder binaryTagHolder) {
        return HoverEvent.showItem(HoverEvent$ShowItem.showItem(key, n2, binaryTagHolder));
    }

    @Deprecated
    @NotNull
    public static HoverEvent<HoverEvent$ShowItem> showItem(@NotNull Keyed keyed, int n2, @Nullable BinaryTagHolder binaryTagHolder) {
        return HoverEvent.showItem(HoverEvent$ShowItem.showItem(keyed, n2, binaryTagHolder));
    }

    @NotNull
    public static HoverEvent<HoverEvent$ShowItem> showItem(@NotNull Keyed keyed, int n2, @NotNull Map<Key, ? extends DataComponentValue> map) {
        return HoverEvent.showItem(HoverEvent$ShowItem.showItem(keyed, n2, map));
    }

    @NotNull
    public static HoverEvent<HoverEvent$ShowItem> showItem(@NotNull HoverEvent$ShowItem hoverEvent$ShowItem) {
        return new HoverEvent<HoverEvent$ShowItem>(HoverEvent$Action.SHOW_ITEM, hoverEvent$ShowItem);
    }

    @NotNull
    public static HoverEvent<HoverEvent$ShowEntity> showEntity(@NotNull Key key, @NotNull UUID uUID) {
        return HoverEvent.showEntity(key, uUID, null);
    }

    @NotNull
    public static HoverEvent<HoverEvent$ShowEntity> showEntity(@NotNull Keyed keyed, @NotNull UUID uUID) {
        return HoverEvent.showEntity(keyed, uUID, null);
    }

    @NotNull
    public static HoverEvent<HoverEvent$ShowEntity> showEntity(@NotNull Key key, @NotNull UUID uUID, @Nullable Component component) {
        return HoverEvent.showEntity(HoverEvent$ShowEntity.of(key, uUID, component));
    }

    @NotNull
    public static HoverEvent<HoverEvent$ShowEntity> showEntity(@NotNull Keyed keyed, @NotNull UUID uUID, @Nullable Component component) {
        return HoverEvent.showEntity(HoverEvent$ShowEntity.of(keyed, uUID, component));
    }

    @NotNull
    public static HoverEvent<HoverEvent$ShowEntity> showEntity(@NotNull HoverEvent$ShowEntity hoverEvent$ShowEntity) {
        return new HoverEvent<HoverEvent$ShowEntity>(HoverEvent$Action.SHOW_ENTITY, hoverEvent$ShowEntity);
    }

    @Deprecated
    @NotNull
    public static HoverEvent<String> showAchievement(@NotNull String string) {
        return new HoverEvent<String>(HoverEvent$Action.SHOW_ACHIEVEMENT, string);
    }

    @NotNull
    public static <V> HoverEvent<V> hoverEvent(@NotNull HoverEvent$Action<V> hoverEvent$Action, @NotNull V v2) {
        return new HoverEvent<V>(hoverEvent$Action, v2);
    }

    private HoverEvent(@NotNull HoverEvent$Action<V> hoverEvent$Action, @NotNull V v2) {
        this.action = Objects.requireNonNull(hoverEvent$Action, "action");
        this.value = Objects.requireNonNull(v2, "value");
    }

    @NotNull
    public HoverEvent$Action<V> action() {
        return this.action;
    }

    @NotNull
    public V value() {
        return this.value;
    }

    @NotNull
    public HoverEvent<V> value(@NotNull V v2) {
        return new HoverEvent<V>(this.action, v2);
    }

    @NotNull
    public <C> HoverEvent<V> withRenderedValue(@NotNull ComponentRenderer<C> componentRenderer, @NotNull C c2) {
        V v2 = this.value;
        V v3 = HoverEvent$Action.access$000(this.action).render(componentRenderer, c2, v2);
        if (v3 != v2) {
            return new HoverEvent<V>(this.action, v3);
        }
        return this;
    }

    @Override
    @NotNull
    public HoverEvent<V> asHoverEvent() {
        return this;
    }

    @Override
    @NotNull
    public HoverEvent<V> asHoverEvent(@NotNull UnaryOperator<V> unaryOperator) {
        if (unaryOperator == UnaryOperator.identity()) {
            return this;
        }
        return new HoverEvent<V>(this.action, unaryOperator.apply(this.value));
    }

    @Override
    public void styleApply(Style$Builder style$Builder) {
        style$Builder.hoverEvent((HoverEventSource)this);
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        HoverEvent hoverEvent = (HoverEvent)object;
        return this.action == hoverEvent.action && this.value.equals(hoverEvent.value);
    }

    public int hashCode() {
        int n2 = this.action.hashCode();
        n2 = 31 * n2 + this.value.hashCode();
        return n2;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("action", this.action), ExaminableProperty.of("value", this.value));
    }

    public String toString() {
        return Internals.toString(this);
    }
}

