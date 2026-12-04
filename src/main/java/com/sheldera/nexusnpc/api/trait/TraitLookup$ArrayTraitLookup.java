/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.trait;

import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitLookup;
import java.util.ArrayList;
import java.util.function.Consumer;

public class TraitLookup$ArrayTraitLookup
implements TraitLookup {
    private final long[] aHZ;
    private final Trait[] aIa;

    public TraitLookup$ArrayTraitLookup(int n2) {
        int n3 = this.R(n2);
        this.aIa = new Trait[n3];
        this.aHZ = new long[n3 + 63 >>> 6];
    }

    @Override
    public void a(int n2, Trait trait) {
        this.aIa[n2] = trait;
        int n3 = n2 >>> 6;
        this.aHZ[n3] = this.aHZ[n3] | 1L << (n2 & 0x3F);
    }

    @Override
    public void clear() {
        int n2;
        for (n2 = 0; n2 < this.aIa.length; ++n2) {
            this.aIa[n2] = null;
        }
        for (n2 = 0; n2 < this.aHZ.length; ++n2) {
            this.aHZ[n2] = 0L;
        }
    }

    @Override
    public void forEach(Consumer<Trait> consumer) {
        for (int i2 = 0; i2 < this.aHZ.length; ++i2) {
            for (long i3 = this.aHZ[i2]; i3 != 0L; i3 &= i3 - 1L) {
                int n2 = Long.numberOfTrailingZeros(i3);
                int n3 = (i2 << 6) + n2;
                consumer.accept(this.aIa[n3]);
            }
        }
    }

    @Override
    public Trait O(int n2) {
        return this.aIa[n2];
    }

    @Override
    public boolean P(int n2) {
        return (this.aHZ[n2 >>> 6] & 1L << (n2 & 0x3F)) != 0L;
    }

    @Override
    public Iterable<Trait> nY() {
        ArrayList<Trait> arrayList = new ArrayList<Trait>();
        this.forEach(arrayList::add);
        return arrayList;
    }

    @Override
    public Trait Q(int n2) {
        Trait trait = this.aIa[n2];
        int n3 = n2 >>> 6;
        this.aHZ[n3] = this.aHZ[n3] & (1L << (n2 & 0x3F) ^ 0xFFFFFFFFFFFFFFFFL);
        return trait;
    }

    private int R(int n2) {
        int n3;
        for (n3 = 1; n3 < n2; n3 <<= 1) {
        }
        return n3;
    }
}

