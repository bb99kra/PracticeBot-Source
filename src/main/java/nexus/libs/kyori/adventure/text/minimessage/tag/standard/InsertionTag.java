/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.StyleClaim;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.TokenEmitter;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

final class InsertionTag {
    private static final String INSERTION = "insert";
    static final TagResolver RESOLVER = SerializableResolver.claimingStyle("insert", InsertionTag::create, StyleClaim.claim("insert", Style::insertion, InsertionTag::emit));

    private InsertionTag() {
    }

    static Tag create(ArgumentQueue argumentQueue, Context context) {
        String string = argumentQueue.popOr("A value is required to produce an insertion component").value();
        return Tag.styling(style$Builder -> style$Builder.insertion(string));
    }

    static void emit(String string, TokenEmitter tokenEmitter) {
        tokenEmitter.tag(INSERTION).argument(string);
    }
}

