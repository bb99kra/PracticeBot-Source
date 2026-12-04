/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ReferenceOpenHashMap
 */
package com.sheldera.nexusnpc.api.trait;

import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitLookup;
import it.unimi.dsi.fastutil.ints.Int2ReferenceOpenHashMap;
import java.util.function.Consumer;

public class TraitLookup$IntMapTraitLookup
implements TraitLookup {
    private final Int2ReferenceOpenHashMap<Trait> aIb = new Int2ReferenceOpenHashMap();

    @Override
    public void a(int n2, Trait trait) {
        this.aIb.put(n2, (Object)trait);
    }

    @Override
    public void clear() {
        this.aIb.clear();
    }

    @Override
    public void forEach(Consumer<Trait> consumer) {
        for (Trait trait : this.aIb.values()) {
            if (trait == null) continue;
            consumer.accept(trait);
        }
    }

    @Override
    public Trait O(int n2) {
        return (Trait)this.aIb.get(n2);
    }

    @Override
    public boolean P(int n2) {
        return this.aIb.containsKey(n2);
    }

    @Override
    public Iterable<Trait> nY() {
        return this.aIb.values();
    }

    @Override
    public Trait Q(int n2) {
        return (Trait)this.aIb.remove(n2);
    }
}

