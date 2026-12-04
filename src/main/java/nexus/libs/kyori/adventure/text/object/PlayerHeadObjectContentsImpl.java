/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.object;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$Builder;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$ProfileProperty;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContentsImpl$BuilderImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class PlayerHeadObjectContentsImpl
implements PlayerHeadObjectContents {
    @Nullable
    private final String name;
    @Nullable
    private final UUID id;
    private final List<PlayerHeadObjectContents$ProfileProperty> properties;
    private final boolean hat;
    @Nullable
    private final Key texture;

    PlayerHeadObjectContentsImpl(@Nullable String string, @Nullable UUID uUID, @NotNull List<PlayerHeadObjectContents$ProfileProperty> list, boolean bl2, @Nullable Key key) {
        this.name = string;
        this.id = uUID;
        this.properties = list.isEmpty() ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(Objects.requireNonNull(list, "properties")));
        this.hat = bl2;
        this.texture = key;
    }

    @Override
    @Nullable
    public String name() {
        return this.name;
    }

    @Override
    @Nullable
    public UUID id() {
        return this.id;
    }

    @Override
    @NotNull
    public List<PlayerHeadObjectContents$ProfileProperty> profileProperties() {
        return this.properties;
    }

    @Override
    public boolean hat() {
        return this.hat;
    }

    @Override
    @Nullable
    public Key texture() {
        return this.texture;
    }

    @Override
    @NotNull
    public PlayerHeadObjectContents$Builder toBuilder() {
        return new PlayerHeadObjectContentsImpl$BuilderImpl(this);
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof PlayerHeadObjectContents)) {
            return false;
        }
        PlayerHeadObjectContentsImpl playerHeadObjectContentsImpl = (PlayerHeadObjectContentsImpl)object;
        return Objects.equals(this.name, playerHeadObjectContentsImpl.name) && Objects.equals(this.id, playerHeadObjectContentsImpl.id) && Objects.equals(this.properties, playerHeadObjectContentsImpl.properties) && this.hat == playerHeadObjectContentsImpl.hat && Objects.equals(this.texture, playerHeadObjectContentsImpl.texture);
    }

    public int hashCode() {
        return Objects.hash(this.name, this.id, this.properties, this.hat, this.texture);
    }

    public String toString() {
        return Internals.toString(this);
    }

    static /* synthetic */ String access$000(PlayerHeadObjectContentsImpl playerHeadObjectContentsImpl) {
        return playerHeadObjectContentsImpl.name;
    }

    static /* synthetic */ UUID access$100(PlayerHeadObjectContentsImpl playerHeadObjectContentsImpl) {
        return playerHeadObjectContentsImpl.id;
    }

    static /* synthetic */ List access$200(PlayerHeadObjectContentsImpl playerHeadObjectContentsImpl) {
        return playerHeadObjectContentsImpl.properties;
    }

    static /* synthetic */ boolean access$300(PlayerHeadObjectContentsImpl playerHeadObjectContentsImpl) {
        return playerHeadObjectContentsImpl.hat;
    }

    static /* synthetic */ Key access$400(PlayerHeadObjectContentsImpl playerHeadObjectContentsImpl) {
        return playerHeadObjectContentsImpl.texture;
    }
}

