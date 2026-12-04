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
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.object.SpriteObjectContents;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class SpriteObjectContentsImpl
implements SpriteObjectContents {
    private final Key atlas;
    private final Key sprite;

    SpriteObjectContentsImpl(@NotNull Key key, @NotNull Key key2) {
        this.atlas = key;
        this.sprite = key2;
    }

    @Override
    @NotNull
    public Key atlas() {
        return this.atlas;
    }

    @Override
    @NotNull
    public Key sprite() {
        return this.sprite;
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof SpriteObjectContents)) {
            return false;
        }
        SpriteObjectContentsImpl spriteObjectContentsImpl = (SpriteObjectContentsImpl)object;
        return Objects.equals(this.atlas, spriteObjectContentsImpl.atlas()) && Objects.equals(this.sprite, spriteObjectContentsImpl.sprite());
    }

    public int hashCode() {
        int n2 = this.atlas.hashCode();
        n2 = 31 * n2 + this.sprite.hashCode();
        return n2;
    }

    public String toString() {
        return Internals.toString(this);
    }
}

