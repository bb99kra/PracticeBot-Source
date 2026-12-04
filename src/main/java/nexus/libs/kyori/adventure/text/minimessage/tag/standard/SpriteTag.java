/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ObjectComponent;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.object.ObjectContents;
import nexus.libs.kyori.adventure.text.object.SpriteObjectContents;
import org.jetbrains.annotations.Nullable;

final class SpriteTag {
    private static final String SPRITE = "sprite";
    static final TagResolver RESOLVER = SerializableResolver.claimingComponent("sprite", SpriteTag::create, SpriteTag::claimComponent);

    private SpriteTag() {
    }

    static Tag create(ArgumentQueue argumentQueue, Context context) {
        String string;
        String string2 = argumentQueue.popOr("An atlas id and or a sprite id is required to produce a sprite object component").value();
        String string3 = string = argumentQueue.hasNext() ? argumentQueue.pop().value() : null;
        if (string == null) {
            return Tag.selfClosingInserting(Component.object(ObjectContents.sprite(Key.key(string2))));
        }
        return Tag.selfClosingInserting(Component.object(ObjectContents.sprite(Key.key(string2), Key.key(string))));
    }

    @Nullable
    static Emitable claimComponent(Component component) {
        if (!(component instanceof ObjectComponent)) {
            return null;
        }
        ObjectContents objectContents = ((ObjectComponent)component).contents();
        if (!(objectContents instanceof SpriteObjectContents)) {
            return null;
        }
        SpriteObjectContents spriteObjectContents = (SpriteObjectContents)objectContents;
        Key key = spriteObjectContents.atlas();
        Key key2 = spriteObjectContents.sprite();
        if (key == SpriteObjectContents.DEFAULT_ATLAS) {
            return tokenEmitter -> tokenEmitter.tag(SPRITE).argument(key2.asString());
        }
        return tokenEmitter -> tokenEmitter.tag(SPRITE).argument(key.asString()).argument(key2.asString());
    }
}

