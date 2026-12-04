/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ut;

class uu
extends ClassValue<Integer> {
    final /* synthetic */ ut doX;

    uu(ut ut2) {
        this.doX = ut2;
    }

    protected Integer ae(Class<?> clazz) {
        return this.doX.doU.getAndIncrement();
    }

    @Override
    protected /* synthetic */ Object computeValue(Class clazz) {
        return this.ae(clazz);
    }
}

