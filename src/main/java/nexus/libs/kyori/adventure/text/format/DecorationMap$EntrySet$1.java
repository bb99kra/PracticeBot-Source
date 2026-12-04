/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.format;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import nexus.libs.kyori.adventure.text.format.DecorationMap;
import nexus.libs.kyori.adventure.text.format.DecorationMap$EntrySet;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;

class DecorationMap$EntrySet$1
implements Iterator<Map.Entry<TextDecoration, TextDecoration$State>> {
    private final Iterator<TextDecoration> decorations = DecorationMap.access$000().iterator();
    private final Iterator<TextDecoration$State> states;
    final /* synthetic */ DecorationMap$EntrySet this$1;

    DecorationMap$EntrySet$1(DecorationMap$EntrySet decorationMap$EntrySet) {
        this.this$1 = decorationMap$EntrySet;
        this.states = this.this$1.this$0.values().iterator();
    }

    @Override
    public boolean hasNext() {
        return this.decorations.hasNext() && this.states.hasNext();
    }

    @Override
    public Map.Entry<TextDecoration, TextDecoration$State> next() {
        if (this.hasNext()) {
            return new AbstractMap.SimpleImmutableEntry<TextDecoration, TextDecoration$State>(this.decorations.next(), this.states.next());
        }
        throw new NoSuchElementException();
    }
}

