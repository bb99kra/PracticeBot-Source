/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.facet;

import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import nexus.libs.kyori.adventure.platform.facet.FacetAudienceProvider$2$1;
import org.jetbrains.annotations.NotNull;

class FacetAudienceProvider$2
implements Iterable<V> {
    final /* synthetic */ Iterable val$input;
    final /* synthetic */ Predicate val$filter;
    final /* synthetic */ Function val$transformer;

    FacetAudienceProvider$2(Iterable iterable, Predicate predicate, Function function) {
        this.val$input = iterable;
        this.val$filter = predicate;
        this.val$transformer = function;
    }

    @Override
    @NotNull
    public Iterator<V> iterator() {
        return new FacetAudienceProvider$2$1(this);
    }

    @Override
    public void forEach(Consumer<? super V> consumer) {
        for (Object t2 : this.val$input) {
            if (!this.val$filter.test(t2)) continue;
            consumer.accept(this.val$transformer.apply(t2));
        }
    }
}

