/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.format;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Spliterators;
import nexus.libs.kyori.adventure.text.format.DecorationMap;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import org.jetbrains.annotations.NotNull;

final class DecorationMap$KeySet
extends AbstractSet<TextDecoration> {
    DecorationMap$KeySet() {
    }

    @Override
    public boolean contains(Object object) {
        return object instanceof TextDecoration;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public Object[] toArray() {
        return Arrays.copyOf(DecorationMap.DECORATIONS, DecorationMap.access$100(), Object[].class);
    }

    @Override
    public <T> T[] toArray(T[] TArray) {
        if (TArray.length < DecorationMap.access$100()) {
            return Arrays.copyOf(DecorationMap.DECORATIONS, DecorationMap.access$100(), TArray.getClass());
        }
        System.arraycopy(DecorationMap.DECORATIONS, 0, TArray, 0, DecorationMap.access$100());
        if (TArray.length > DecorationMap.access$100()) {
            TArray[DecorationMap.access$100()] = null;
        }
        return TArray;
    }

    @Override
    @NotNull
    public Iterator<TextDecoration> iterator() {
        return Spliterators.iterator(Arrays.spliterator(DecorationMap.DECORATIONS));
    }

    @Override
    public int size() {
        return DecorationMap.access$100();
    }
}

