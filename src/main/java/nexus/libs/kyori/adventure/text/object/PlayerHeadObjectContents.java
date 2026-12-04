/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.object;

import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.object.ObjectContents;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$Builder;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$ProfileProperty;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContentsImpl$ProfilePropertyImpl;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface PlayerHeadObjectContents
extends ObjectContents {
    public static final boolean DEFAULT_HAT = true;

    @Nullable
    public String name();

    @Nullable
    public UUID id();

    @NotNull
    public List<PlayerHeadObjectContents$ProfileProperty> profileProperties();

    public boolean hat();

    @Nullable
    public Key texture();

    @Contract(value="-> new", pure=true)
    @NotNull
    public PlayerHeadObjectContents$Builder toBuilder();

    @Contract(value="_, _ -> new", pure=true)
    public static PlayerHeadObjectContents$ProfileProperty property(@NotNull String string, @NotNull String string2) {
        return new PlayerHeadObjectContentsImpl$ProfilePropertyImpl(Objects.requireNonNull(string, "name"), Objects.requireNonNull(string2, "value"), null);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    public static PlayerHeadObjectContents$ProfileProperty property(@NotNull String string, @NotNull String string2, @Nullable String string3) {
        return new PlayerHeadObjectContentsImpl$ProfilePropertyImpl(Objects.requireNonNull(string, "name"), Objects.requireNonNull(string2, "value"), string3);
    }

    @Override
    @NotNull
    default public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("name", this.name()), ExaminableProperty.of("id", this.id()), ExaminableProperty.of("profileProperties", this.profileProperties()), ExaminableProperty.of("hat", this.hat()), ExaminableProperty.of("texture", this.texture()));
    }
}

