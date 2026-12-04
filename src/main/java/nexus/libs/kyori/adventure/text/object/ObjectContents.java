/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.object;

import java.util.Collections;
import java.util.Objects;
import java.util.UUID;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$Builder;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents$SkinSource;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContentsImpl;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContentsImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.object.SpriteObjectContents;
import nexus.libs.kyori.adventure.text.object.SpriteObjectContentsImpl;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface ObjectContents
extends Examinable {
    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static SpriteObjectContents sprite(@NotNull Key key, @NotNull Key key2) {
        return new SpriteObjectContentsImpl(Objects.requireNonNull(key, "atlas"), Objects.requireNonNull(key2, "sprite"));
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static SpriteObjectContents sprite(@NotNull Key key) {
        return new SpriteObjectContentsImpl(SpriteObjectContents.DEFAULT_ATLAS, Objects.requireNonNull(key, "sprite"));
    }

    @Contract(value="-> new", pure=true)
    public static PlayerHeadObjectContents$Builder playerHead() {
        return new PlayerHeadObjectContentsImpl$BuilderImpl();
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static PlayerHeadObjectContents playerHead(@NotNull String string) {
        return new PlayerHeadObjectContentsImpl(string, null, Collections.emptyList(), true, null);
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static PlayerHeadObjectContents playerHead(@NotNull UUID uUID) {
        return new PlayerHeadObjectContentsImpl(null, uUID, Collections.emptyList(), true, null);
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static PlayerHeadObjectContents playerHead(PlayerHeadObjectContents.SkinSource skinSource) {
        return ObjectContents.playerHead().skin(skinSource).build();
    }
}

