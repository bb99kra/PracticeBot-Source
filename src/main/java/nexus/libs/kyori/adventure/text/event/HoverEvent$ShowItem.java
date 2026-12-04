/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$ScheduledForRemoval
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.event;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.key.Keyed;
import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import nexus.libs.kyori.adventure.text.event.DataComponentValue;
import nexus.libs.kyori.adventure.text.event.DataComponentValueConverterRegistry;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HoverEvent$ShowItem
implements Examinable {
    private final Key item;
    private final int count;
    @Nullable
    private final BinaryTagHolder nbt;
    private final Map<Key, DataComponentValue> dataComponents;

    @NotNull
    public static HoverEvent$ShowItem showItem(@NotNull Key key, int n2) {
        return HoverEvent$ShowItem.showItem((Keyed)key, n2, Collections.emptyMap());
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static HoverEvent$ShowItem of(@NotNull Key key, int n2) {
        return HoverEvent$ShowItem.showItem((Keyed)key, n2, Collections.emptyMap());
    }

    @NotNull
    public static HoverEvent$ShowItem showItem(@NotNull Keyed keyed, int n2) {
        return HoverEvent$ShowItem.showItem(keyed, n2, Collections.emptyMap());
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static HoverEvent$ShowItem of(@NotNull Keyed keyed, int n2) {
        return HoverEvent$ShowItem.of(keyed, n2, null);
    }

    @Deprecated
    @NotNull
    public static HoverEvent$ShowItem showItem(@NotNull Key key, int n2, @Nullable BinaryTagHolder binaryTagHolder) {
        return new HoverEvent$ShowItem(Objects.requireNonNull(key, "item"), n2, binaryTagHolder, Collections.emptyMap());
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static HoverEvent$ShowItem of(@NotNull Key key, int n2, @Nullable BinaryTagHolder binaryTagHolder) {
        return new HoverEvent$ShowItem(Objects.requireNonNull(key, "item"), n2, binaryTagHolder, Collections.emptyMap());
    }

    @Deprecated
    @NotNull
    public static HoverEvent$ShowItem showItem(@NotNull Keyed keyed, int n2, @Nullable BinaryTagHolder binaryTagHolder) {
        return new HoverEvent$ShowItem(Objects.requireNonNull(keyed, "item").key(), n2, binaryTagHolder, Collections.emptyMap());
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static HoverEvent$ShowItem of(@NotNull Keyed keyed, int n2, @Nullable BinaryTagHolder binaryTagHolder) {
        return new HoverEvent$ShowItem(Objects.requireNonNull(keyed, "item").key(), n2, binaryTagHolder, Collections.emptyMap());
    }

    @NotNull
    public static HoverEvent$ShowItem showItem(@NotNull Keyed keyed, int n2, @NotNull Map<Key, ? extends DataComponentValue> map) {
        return new HoverEvent$ShowItem(Objects.requireNonNull(keyed, "item").key(), n2, null, map);
    }

    private HoverEvent$ShowItem(@NotNull Key key, int n2, @Nullable BinaryTagHolder binaryTagHolder, @NotNull Map<Key, ? extends DataComponentValue> map) {
        this.item = key;
        this.count = n2;
        this.nbt = binaryTagHolder;
        this.dataComponents = Collections.unmodifiableMap(new HashMap<Key, DataComponentValue>(map));
    }

    @NotNull
    public Key item() {
        return this.item;
    }

    @NotNull
    public HoverEvent$ShowItem item(@NotNull Key key) {
        if (Objects.requireNonNull(key, "item").equals(this.item)) {
            return this;
        }
        return new HoverEvent$ShowItem(key, this.count, this.nbt, this.dataComponents);
    }

    public int count() {
        return this.count;
    }

    @NotNull
    public HoverEvent$ShowItem count(int n2) {
        if (n2 == this.count) {
            return this;
        }
        return new HoverEvent$ShowItem(this.item, n2, this.nbt, this.dataComponents);
    }

    @Deprecated
    @Nullable
    public BinaryTagHolder nbt() {
        return this.nbt;
    }

    @Deprecated
    @NotNull
    public HoverEvent$ShowItem nbt(@Nullable BinaryTagHolder binaryTagHolder) {
        if (Objects.equals(binaryTagHolder, this.nbt)) {
            return this;
        }
        return new HoverEvent$ShowItem(this.item, this.count, binaryTagHolder, Collections.emptyMap());
    }

    @NotNull
    public Map<Key, DataComponentValue> dataComponents() {
        return this.dataComponents;
    }

    @NotNull
    public HoverEvent$ShowItem dataComponents(@NotNull Map<Key, DataComponentValue> map) {
        if (Objects.equals(this.dataComponents, map)) {
            return this;
        }
        return new HoverEvent$ShowItem(this.item, this.count, null, map.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(new HashMap<Key, DataComponentValue>(map)));
    }

    @NotNull
    public <V extends DataComponentValue> Map<Key, V> dataComponentsAs(@NotNull Class<V> clazz) {
        if (this.dataComponents.isEmpty()) {
            return Collections.emptyMap();
        }
        HashMap<Key, V> hashMap = new HashMap<Key, V>(this.dataComponents.size());
        for (Map.Entry<Key, DataComponentValue> entry : this.dataComponents.entrySet()) {
            hashMap.put(entry.getKey(), DataComponentValueConverterRegistry.convert(clazz, entry.getKey(), entry.getValue()));
        }
        return Collections.unmodifiableMap(hashMap);
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        HoverEvent$ShowItem hoverEvent$ShowItem = (HoverEvent$ShowItem)object;
        return this.item.equals(hoverEvent$ShowItem.item) && this.count == hoverEvent$ShowItem.count && Objects.equals(this.nbt, hoverEvent$ShowItem.nbt) && Objects.equals(this.dataComponents, hoverEvent$ShowItem.dataComponents);
    }

    public int hashCode() {
        int n2 = this.item.hashCode();
        n2 = 31 * n2 + Integer.hashCode(this.count);
        n2 = 31 * n2 + Objects.hashCode(this.nbt);
        n2 = 31 * n2 + Objects.hashCode(this.dataComponents);
        return n2;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("item", this.item), ExaminableProperty.of("count", this.count), ExaminableProperty.of("nbt", this.nbt), ExaminableProperty.of("dataComponents", this.dataComponents));
    }

    public String toString() {
        return Internals.toString(this);
    }
}

