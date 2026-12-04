/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.minimessage.tag.standard;

import nexus.libs.kyori.adventure.text.event.ClickEvent;
import nexus.libs.kyori.adventure.text.event.ClickEvent$Action;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.minimessage.Context;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.QuotingOverride;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.StyleClaim;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.ArgumentQueue;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

final class ClickTag {
    private static final String CLICK = "click";
    static final TagResolver RESOLVER = SerializableResolver.claimingStyle("click", ClickTag::create, StyleClaim.claim("click", Style::clickEvent, (clickEvent, tokenEmitter) -> tokenEmitter.tag(CLICK).argument(ClickEvent$Action.NAMES.key(clickEvent.action())).argument(clickEvent.value(), QuotingOverride.QUOTED)));

    private ClickTag() {
    }

    static Tag create(ArgumentQueue argumentQueue, Context context) {
        String string = argumentQueue.popOr(() -> "A click tag requires an action of one of " + ClickEvent$Action.NAMES.keys()).lowerValue();
        ClickEvent$Action clickEvent$Action = ClickEvent$Action.NAMES.value(string);
        if (clickEvent$Action == null) {
            throw context.newException("Unknown click event action '" + string + "'", argumentQueue);
        }
        String string2 = argumentQueue.popOr("Click event actions require a value").value();
        return Tag.styling(ClickEvent.clickEvent(clickEvent$Action, string2));
    }
}

