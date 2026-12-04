/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.format;

import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Spliterators;
import nexus.libs.kyori.adventure.text.format.DecorationMap;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;
import org.jetbrains.annotations.NotNull;

final class DecorationMap$Values
extends AbstractCollection<TextDecoration$State> {
    final /* synthetic */ DecorationMap this$0;

    DecorationMap$Values(DecorationMap decorationMap) {
        this.this$0 = decorationMap;
    }

    @Override
    @NotNull
    public Iterator<TextDecoration$State> iterator() {
        return Spliterators.iterator(Arrays.spliterator(this.toArray(DecorationMap.access$200())));
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public Object[] toArray() {
        Object[] objectArray = new Object[DecorationMap.access$100()];
        for (int i2 = 0; i2 < DecorationMap.access$100(); ++i2) {
            objectArray[i2] = this.this$0.get(DecorationMap.DECORATIONS[i2]);
        }
        return objectArray;
    }

    @Override
    public <T> T[] toArray(T[] TArray) {
        if (TArray.length < DecorationMap.access$100()) {
            return Arrays.copyOf(this.toArray(), DecorationMap.access$100(), TArray.getClass());
        }
        System.arraycopy(this.toArray(), 0, TArray, 0, DecorationMap.access$100());
        if (TArray.length > DecorationMap.access$100()) {
            TArray[DecorationMap.access$100()] = null;
        }
        return TArray;
    }

    @Override
    public boolean contains(Object object) {
        return object instanceof TextDecoration$State && super.contains(object);
    }

    @Override
    public int size() {
        return DecorationMap.access$100();
    }
}

