/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage;

import java.util.Iterator;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessageSerializer$Collector;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import org.jetbrains.annotations.NotNull;

final class MiniMessageSerializer {
    private MiniMessageSerializer() {
    }

    @NotNull
    static String serialize(@NotNull Component component, @NotNull SerializableResolver serializableResolver, boolean bl2) {
        StringBuilder stringBuilder = new StringBuilder();
        MiniMessageSerializer$Collector miniMessageSerializer$Collector = new MiniMessageSerializer$Collector(serializableResolver, bl2, stringBuilder);
        miniMessageSerializer$Collector.mark();
        MiniMessageSerializer.visit(component, miniMessageSerializer$Collector, serializableResolver, true);
        if (bl2) {
            miniMessageSerializer$Collector.popAll();
        } else {
            miniMessageSerializer$Collector.completeTag();
        }
        return stringBuilder.toString();
    }

    private static void visit(@NotNull Component component, MiniMessageSerializer$Collector miniMessageSerializer$Collector, SerializableResolver serializableResolver, boolean bl2) {
        serializableResolver.handle(component, miniMessageSerializer$Collector);
        Component component2 = miniMessageSerializer$Collector.flushClaims(component);
        if (component2 == null) {
            component2 = component;
        }
        Iterator<Component> iterator = component2.children().iterator();
        while (iterator.hasNext()) {
            miniMessageSerializer$Collector.mark();
            MiniMessageSerializer.visit(iterator.next(), miniMessageSerializer$Collector, serializableResolver, bl2 && !iterator.hasNext());
        }
        if (!bl2) {
            miniMessageSerializer$Collector.popToMark();
        }
    }
}

