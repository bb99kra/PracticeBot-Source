/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.object;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$Builder;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$ProfileProperty;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$SkinSource;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContentsImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class PlayerHeadObjectContentsImpl$BuilderImpl
implements PlayerHeadObjectContents$Builder {
    @Nullable
    private String name;
    @Nullable
    private UUID id;
    private final List<PlayerHeadObjectContents$ProfileProperty> properties = new ArrayList<PlayerHeadObjectContents$ProfileProperty>();
    private boolean hat = true;
    @Nullable
    private Key texture;

    PlayerHeadObjectContentsImpl$BuilderImpl() {
    }

    PlayerHeadObjectContentsImpl$BuilderImpl(@NotNull PlayerHeadObjectContentsImpl playerHeadObjectContentsImpl) {
        this.name = PlayerHeadObjectContentsImpl.access$000(playerHeadObjectContentsImpl);
        this.id = PlayerHeadObjectContentsImpl.access$100(playerHeadObjectContentsImpl);
        this.properties.addAll(PlayerHeadObjectContentsImpl.access$200(playerHeadObjectContentsImpl));
        this.hat = PlayerHeadObjectContentsImpl.access$300(playerHeadObjectContentsImpl);
        this.texture = PlayerHeadObjectContentsImpl.access$400(playerHeadObjectContentsImpl);
    }

    @Override
    public PlayerHeadObjectContents$Builder name(@Nullable String string) {
        this.name = string;
        return this;
    }

    @Override
    public PlayerHeadObjectContents$Builder id(@Nullable UUID uUID) {
        this.id = uUID;
        return this;
    }

    @Override
    public PlayerHeadObjectContents$Builder profileProperty(PlayerHeadObjectContents$ProfileProperty playerHeadObjectContents$ProfileProperty) {
        this.properties.add(Objects.requireNonNull(playerHeadObjectContents$ProfileProperty, "property"));
        return this;
    }

    @Override
    public PlayerHeadObjectContents$Builder profileProperties(@NotNull Collection<PlayerHeadObjectContents$ProfileProperty> collection) {
        for (PlayerHeadObjectContents$ProfileProperty playerHeadObjectContents$ProfileProperty : Objects.requireNonNull(collection, "properties")) {
            this.profileProperty(playerHeadObjectContents$ProfileProperty);
        }
        return this;
    }

    private void clearProfile() {
        this.name = null;
        this.id = null;
        this.properties.clear();
        this.texture = null;
    }

    @Override
    public PlayerHeadObjectContents$Builder skin(PlayerHeadObjectContents$SkinSource playerHeadObjectContents$SkinSource) {
        this.clearProfile();
        Objects.requireNonNull(playerHeadObjectContents$SkinSource, "skinSource").applySkinToPlayerHeadContents(this);
        return this;
    }

    @Override
    public PlayerHeadObjectContents$Builder hat(boolean bl2) {
        this.hat = bl2;
        return this;
    }

    @Override
    public PlayerHeadObjectContents$Builder texture(@Nullable Key key) {
        this.texture = key;
        return this;
    }

    @Override
    @NotNull
    public PlayerHeadObjectContents build() {
        return new PlayerHeadObjectContentsImpl(this.name, this.id, this.properties, this.hat, this.texture);
    }
}

