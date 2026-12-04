/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.Objects;
import java.util.function.Function;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents;

enum SequentialHeadTag$PresentType {
    NAME(PlayerHeadObjectContents::name),
    ID(playerHeadObjectContents -> Objects.requireNonNull(playerHeadObjectContents.id()).toString()),
    TEXTURE(playerHeadObjectContents -> Objects.requireNonNull(playerHeadObjectContents.texture()).asMinimalString());

    private final Function<PlayerHeadObjectContents, String> mappingFunction;

    private SequentialHeadTag$PresentType(Function<PlayerHeadObjectContents, String> function) {
        this.mappingFunction = function;
    }

    public String map(PlayerHeadObjectContents playerHeadObjectContents) {
        return this.mappingFunction.apply(playerHeadObjectContents);
    }
}

