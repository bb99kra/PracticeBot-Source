/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ud;

public final class ui {
    private final ud doC;

    ui(ud ud2) {
        this.doC = ud2;
    }

    public <T> T get(Object object) {
        return (T)this.doC.NU().dataGet(this.doC, object);
    }

    public boolean ba(Object object) {
        return this.doC.NU().dataHas(this.doC, object);
    }

    public void bb(Object object) {
        this.doC.NU().dataRemove(this.doC, object);
    }

    public void set(Object object, Object object2) {
        this.doC.NU().dataSet(this.doC, object, object2, false);
    }

    public void b(Object object, Object object2) {
        this.doC.NU().dataSet(this.doC, object, object2, true);
    }
}

