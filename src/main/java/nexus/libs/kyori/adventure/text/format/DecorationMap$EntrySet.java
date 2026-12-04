/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.format;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import nexus.libs.kyori.adventure.text.format.DecorationMap;
import nexus.libs.kyori.adventure.text.format.DecorationMap$EntrySet$1;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;
import org.jetbrains.annotations.NotNull;

final class DecorationMap$EntrySet
extends AbstractSet<Map.Entry<TextDecoration, TextDecoration$State>> {
    final /* synthetic */ DecorationMap this$0;

    DecorationMap$EntrySet(DecorationMap decorationMap) {
        this.this$0 = decorationMap;
    }

    @Override
    @NotNull
    public Iterator<Map.Entry<TextDecoration, TextDecoration$State>> iterator() {
        return new DecorationMap$EntrySet$1(this);
    }

    @Override
    public int size() {
        return DecorationMap.access$100();
    }
}

