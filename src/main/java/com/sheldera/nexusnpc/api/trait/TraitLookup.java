/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.trait;

import com.sheldera.nexusnpc.api.trait.Trait;
import java.util.function.Consumer;

public interface TraitLookup {
    public void a(int var1, Trait var2);

    public void clear();

    public void forEach(Consumer<Trait> var1);

    public Trait O(int var1);

    public boolean P(int var1);

    public Iterable<Trait> nY();

    public Trait Q(int var1);
}

