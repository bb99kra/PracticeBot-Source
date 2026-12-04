/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.object;

import java.util.Objects;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$ProfileProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class PlayerHeadObjectContentsImpl$ProfilePropertyImpl
implements PlayerHeadObjectContents$ProfileProperty {
    private final String name;
    private final String value;
    @Nullable
    private final String signature;

    PlayerHeadObjectContentsImpl$ProfilePropertyImpl(@NotNull String string, @NotNull String string2, @Nullable String string3) {
        this.name = string;
        this.value = string2;
        this.signature = string3;
    }

    @Override
    @NotNull
    public String name() {
        return this.name;
    }

    @Override
    @NotNull
    public String value() {
        return this.value;
    }

    @Override
    @Nullable
    public String signature() {
        return this.signature;
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof PlayerHeadObjectContentsImpl$ProfilePropertyImpl)) {
            return false;
        }
        PlayerHeadObjectContentsImpl$ProfilePropertyImpl playerHeadObjectContentsImpl$ProfilePropertyImpl = (PlayerHeadObjectContentsImpl$ProfilePropertyImpl)object;
        return Objects.equals(this.name, playerHeadObjectContentsImpl$ProfilePropertyImpl.name) && Objects.equals(this.value, playerHeadObjectContentsImpl$ProfilePropertyImpl.value) && Objects.equals(this.signature, playerHeadObjectContentsImpl$ProfilePropertyImpl.signature);
    }

    public int hashCode() {
        return Objects.hash(this.name, this.value, this.signature);
    }

    public String toString() {
        return Internals.toString(this);
    }
}

