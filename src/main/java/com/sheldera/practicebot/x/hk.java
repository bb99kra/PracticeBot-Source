/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.hj;

class hk
extends ClassValue<Integer> {
    final /* synthetic */ hj bhP;

    hk(hj hj2) {
        this.bhP = hj2;
    }

    protected Integer ae(Class<?> clazz) {
        return this.bhP.bhK.getAndIncrement();
    }

    @Override
    protected /* synthetic */ Object computeValue(Class clazz) {
        return this.ae(clazz);
    }
}

