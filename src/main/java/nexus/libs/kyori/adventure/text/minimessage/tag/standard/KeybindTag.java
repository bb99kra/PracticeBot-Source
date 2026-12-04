/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.KeybindComponent;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.jetbrains.annotations.Nullable;

final class KeybindTag {
    public static final String KEYBIND = "key";
    static final TagResolver RESOLVER = SerializableResolver.claimingComponent("key", KeybindTag::create, KeybindTag::emit);

    private KeybindTag() {
    }

    static Tag create(ArgumentQueue argumentQueue, Context context) {
        return Tag.inserting(Component.keybind(argumentQueue.popOr("A keybind id is required").value()));
    }

    @Nullable
    static Emitable emit(Component component) {
        if (!(component instanceof KeybindComponent)) {
            return null;
        }
        String string = ((KeybindComponent)component).keybind();
        return tokenEmitter -> tokenEmitter.tag(KEYBIND).argument(string);
    }
}

