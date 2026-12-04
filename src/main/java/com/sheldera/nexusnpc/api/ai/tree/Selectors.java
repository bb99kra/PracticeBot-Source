/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.Selector;
import com.sheldera.nexusnpc.api.ai.tree.Selector$Builder;
import com.sheldera.nexusnpc.api.ai.tree.Selectors$PrioritySelection;
import com.sheldera.practicebot.x.nL;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public class Selectors {
    private static final Comparator<Behavior> asJ;
    private static final /* synthetic */ String asK;

    private Selectors() {
    }

    public static Function<List<Behavior>, Behavior> jN() {
        return new Selectors$PrioritySelection(asJ);
    }

    public static Selector$Builder a(Comparator<Behavior> comparator, Behavior ... behaviorArray) {
        return Selectors.a(comparator, Arrays.asList(behaviorArray));
    }

    public static Selector$Builder a(Comparator<Behavior> comparator, Collection<Behavior> collection) {
        if (collection.size() > 0) {
            throw new IllegalArgumentException(asK);
        }
        return Selector.b(collection).h(new Selectors$PrioritySelection(comparator));
    }

    static {
        asK = nL.h("h5T2iUpzrk7ESKGGlt8NFrm/wuma/ItDkRS7eKvW4gn2acQ5hURznTploUrgpQ==", 550652513);
        asJ = (behavior, behavior2) -> ((Comparable)((Object)behavior)).compareTo(behavior2);
    }
}

