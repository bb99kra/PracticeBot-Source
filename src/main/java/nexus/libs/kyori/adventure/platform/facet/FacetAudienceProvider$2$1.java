/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.platform.facet;

import java.util.Iterator;
import java.util.NoSuchElementException;
import nexus.libs.kyori.adventure.platform.facet.FacetAudienceProvider$2;

class FacetAudienceProvider$2$1
implements Iterator<V> {
    private final Iterator<T> parent;
    private V next;
    final /* synthetic */ FacetAudienceProvider$2 this$0;

    FacetAudienceProvider$2$1(FacetAudienceProvider$2 facetAudienceProvider$2) {
        this.this$0 = facetAudienceProvider$2;
        this.parent = this.this$0.val$input.iterator();
        this.populate();
    }

    private void populate() {
        this.next = null;
        while (this.parent.hasNext()) {
            Object t2 = this.parent.next();
            if (!this.this$0.val$filter.test(t2)) continue;
            this.next = this.this$0.val$transformer.apply(t2);
            return;
        }
    }

    @Override
    public boolean hasNext() {
        return this.next != null;
    }

    @Override
    public V next() {
        if (this.next == null) {
            throw new NoSuchElementException();
        }
        Object v2 = this.next;
        this.populate();
        return v2;
    }
}

