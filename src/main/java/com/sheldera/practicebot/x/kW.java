/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Sets;
import com.sheldera.practicebot.x.kX;
import com.sheldera.practicebot.x.lc;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class kW {
    private final Set<kX> bzq = Sets.newHashSet();
    private List<Object> bzr;

    public void a(UUID uUID, Consumer<Object> consumer) {
        this.bzq.add(new kX(uUID, consumer));
    }

    public void q(UUID uUID) {
        this.bzq.remove(new kX(uUID, null));
    }

    public void ao(Object object) {
        if (this.bzr != null) {
            this.bzr.add(object);
            return;
        }
        for (kX kX2 : this.bzq) {
            kX2.bzs.accept(object);
        }
    }

    public void a(Object object, List<UUID> list) {
        for (kX kX2 : this.bzq) {
            if (list.contains(kX2.uuid)) continue;
            kX2.bzs.accept(object);
        }
    }

    public void a(Object object, Predicate<UUID> predicate) {
        for (kX kX2 : this.bzq) {
            if (predicate.test(kX2.uuid)) continue;
            kX2.bzs.accept(object);
        }
    }

    public void sD() {
        this.bzr = new ArrayList<Object>();
    }

    public void sE() {
        Iterable<Object> iterable = lc.createBundlePacket(this.bzr);
        this.bzr = null;
        for (Object object : iterable) {
            for (kX kX2 : this.bzq) {
                kX2.bzs.accept(object);
            }
        }
    }
}

