/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$ScheduledForRemoval
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.event;

import java.util.Objects;
import java.util.UUID;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.key.Keyed;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HoverEvent$ShowEntity
implements Examinable {
    private final Key type;
    private final UUID id;
    private final Component name;

    @NotNull
    public static HoverEvent$ShowEntity showEntity(@NotNull Key key, @NotNull UUID uUID) {
        return HoverEvent$ShowEntity.showEntity(key, uUID, null);
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static HoverEvent$ShowEntity of(@NotNull Key key, @NotNull UUID uUID) {
        return HoverEvent$ShowEntity.of(key, uUID, null);
    }

    @NotNull
    public static HoverEvent$ShowEntity showEntity(@NotNull Keyed keyed, @NotNull UUID uUID) {
        return HoverEvent$ShowEntity.showEntity(keyed, uUID, null);
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static HoverEvent$ShowEntity of(@NotNull Keyed keyed, @NotNull UUID uUID) {
        return HoverEvent$ShowEntity.of(keyed, uUID, null);
    }

    @NotNull
    public static HoverEvent$ShowEntity showEntity(@NotNull Key key, @NotNull UUID uUID, @Nullable Component component) {
        return new HoverEvent$ShowEntity(Objects.requireNonNull(key, "type"), Objects.requireNonNull(uUID, "id"), component);
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static HoverEvent$ShowEntity of(@NotNull Key key, @NotNull UUID uUID, @Nullable Component component) {
        return new HoverEvent$ShowEntity(Objects.requireNonNull(key, "type"), Objects.requireNonNull(uUID, "id"), component);
    }

    @NotNull
    public static HoverEvent$ShowEntity showEntity(@NotNull Keyed keyed, @NotNull UUID uUID, @Nullable Component component) {
        return new HoverEvent$ShowEntity(Objects.requireNonNull(keyed, "type").key(), Objects.requireNonNull(uUID, "id"), component);
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static HoverEvent$ShowEntity of(@NotNull Keyed keyed, @NotNull UUID uUID, @Nullable Component component) {
        return new HoverEvent$ShowEntity(Objects.requireNonNull(keyed, "type").key(), Objects.requireNonNull(uUID, "id"), component);
    }

    private HoverEvent$ShowEntity(@NotNull Key key, @NotNull UUID uUID, @Nullable Component component) {
        this.type = key;
        this.id = uUID;
        this.name = component;
    }

    @NotNull
    public Key type() {
        return this.type;
    }

    @NotNull
    public HoverEvent$ShowEntity type(@NotNull Key key) {
        if (Objects.requireNonNull(key, "type").equals(this.type)) {
            return this;
        }
        return new HoverEvent$ShowEntity(key, this.id, this.name);
    }

    @NotNull
    public HoverEvent$ShowEntity type(@NotNull Keyed keyed) {
        return this.type(Objects.requireNonNull(keyed, "type").key());
    }

    @NotNull
    public UUID id() {
        return this.id;
    }

    @NotNull
    public HoverEvent$ShowEntity id(@NotNull UUID uUID) {
        if (Objects.requireNonNull(uUID).equals(this.id)) {
            return this;
        }
        return new HoverEvent$ShowEntity(this.type, uUID, this.name);
    }

    @Nullable
    public Component name() {
        return this.name;
    }

    @NotNull
    public HoverEvent$ShowEntity name(@Nullable Component component) {
        if (Objects.equals(component, this.name)) {
            return this;
        }
        return new HoverEvent$ShowEntity(this.type, this.id, component);
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        HoverEvent$ShowEntity hoverEvent$ShowEntity = (HoverEvent$ShowEntity)object;
        return this.type.equals(hoverEvent$ShowEntity.type) && this.id.equals(hoverEvent$ShowEntity.id) && Objects.equals(this.name, hoverEvent$ShowEntity.name);
    }

    public int hashCode() {
        int n2 = this.type.hashCode();
        n2 = 31 * n2 + this.id.hashCode();
        n2 = 31 * n2 + Objects.hashCode(this.name);
        return n2;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("type", this.type), ExaminableProperty.of("id", this.id), ExaminableProperty.of("name", this.name));
    }

    public String toString() {
        return Internals.toString(this);
    }

    static /* synthetic */ Component access$100(HoverEvent$ShowEntity hoverEvent$ShowEntity) {
        return hoverEvent$ShowEntity.name;
    }
}

