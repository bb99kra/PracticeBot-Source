/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import java.util.UUID;
import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ObjectComponent;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag$Argument;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.standard.SequentialHeadTag$PresentType;
import nexus.libs.kyori.adventure.text.object.ObjectContents;
import nexus.libs.kyori.adventure.text.object.PlayerHeadObjectContents;
import nexus.libs.kyori.adventure.util.TriState;
import org.jetbrains.annotations.Nullable;

final class SequentialHeadTag {
    private static final String HEAD = "head";
    private static final Pattern UUIDv4_PATTERN = Pattern.compile("[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ABCD][0-9a-f]{3}-[0-9a-f]{12}", 2);
    static final TagResolver RESOLVER = SerializableResolver.claimingComponent("head", SequentialHeadTag::create, SequentialHeadTag::claimComponent);

    private SequentialHeadTag() {
    }

    static Tag create(ArgumentQueue argumentQueue, Context context) {
        TriState triState;
        if (!argumentQueue.hasNext()) {
            return Tag.selfClosingInserting(Component.object(ObjectContents.playerHead().build()));
        }
        Tag$Argument tag$Argument = argumentQueue.pop();
        String string = tag$Argument.value();
        if (!argumentQueue.hasNext()) {
            triState = SequentialHeadTag.argumentToTriState(tag$Argument);
            if (triState != TriState.NOT_SET) {
                return Tag.selfClosingInserting(Component.object(ObjectContents.playerHead().hat(triState.toBooleanOrElse(true)).build()));
            }
        } else {
            triState = SequentialHeadTag.argumentToTriState(argumentQueue.pop());
        }
        if (argumentQueue.hasNext()) {
            throw context.newException("Too many arguments present", argumentQueue);
        }
        if (UUIDv4_PATTERN.matcher(string).matches()) {
            return Tag.selfClosingInserting(Component.object(ObjectContents.playerHead().id(UUID.fromString(string)).hat(triState.toBooleanOrElse(true)).build()));
        }
        if (string.contains("/") && Key.parseable(string)) {
            return Tag.selfClosingInserting(Component.object(ObjectContents.playerHead().texture(Key.key(string)).hat(triState.toBooleanOrElse(true)).build()));
        }
        return Tag.selfClosingInserting(Component.object(ObjectContents.playerHead().name(string).hat(triState.toBooleanOrElse(true)).build()));
    }

    @Nullable
    static Emitable claimComponent(Component component) {
        if (!(component instanceof ObjectComponent)) {
            return null;
        }
        ObjectContents objectContents = ((ObjectComponent)component).contents();
        if (!(objectContents instanceof PlayerHeadObjectContents)) {
            return null;
        }
        PlayerHeadObjectContents playerHeadObjectContents = (PlayerHeadObjectContents)objectContents;
        SequentialHeadTag$PresentType sequentialHeadTag$PresentType = null;
        if (playerHeadObjectContents.name() != null) {
            sequentialHeadTag$PresentType = SequentialHeadTag$PresentType.NAME;
        }
        if (playerHeadObjectContents.id() != null) {
            if (sequentialHeadTag$PresentType != null) {
                return null;
            }
            sequentialHeadTag$PresentType = SequentialHeadTag$PresentType.ID;
        }
        if (playerHeadObjectContents.texture() != null) {
            if (sequentialHeadTag$PresentType != null) {
                return null;
            }
            sequentialHeadTag$PresentType = SequentialHeadTag$PresentType.TEXTURE;
        }
        if (sequentialHeadTag$PresentType == null) {
            return tokenEmitter -> {
                tokenEmitter.tag(HEAD);
                if (!playerHeadObjectContents.hat()) {
                    tokenEmitter.argument(Boolean.toString(playerHeadObjectContents.hat()));
                }
            };
        }
        SequentialHeadTag$PresentType sequentialHeadTag$PresentType2 = sequentialHeadTag$PresentType;
        return tokenEmitter -> {
            tokenEmitter.tag(HEAD);
            String string = sequentialHeadTag$PresentType2.map(playerHeadObjectContents);
            tokenEmitter.argument(string);
            if (!playerHeadObjectContents.hat()) {
                tokenEmitter.argument(Boolean.toString(playerHeadObjectContents.hat()));
            }
        };
    }

    private static TriState argumentToTriState(Tag$Argument tag$Argument) {
        if (tag$Argument.isTrue()) {
            return TriState.TRUE;
        }
        if (tag$Argument.isFalse()) {
            return TriState.FALSE;
        }
        return TriState.NOT_SET;
    }
}

