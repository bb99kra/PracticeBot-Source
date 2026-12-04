/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.i;
import java.io.Externalizable;

public class j
implements i {
    private ac<?> ab;

    @Override
    public Object a(Externalizable externalizable) {
        return externalizable;
    }

    @Override
    public Object g(Object object) {
        return object;
    }

    @Override
    public void b(Externalizable externalizable) {
    }

    @Override
    public String as() {
        return "NONE";
    }

    @Override
    public int at() {
        return -1;
    }

    @Override
    public int au() {
        return -1;
    }

    @Override
    public void av() {
    }

    @Override
    public void a(ac<?> ac2, int n2) {
        this.ab = ac2;
    }

    @Override
    public void a(ac<?> ac2, int n2, int n3, Object object) {
        this.ab = ac2;
    }

    @Override
    public <T> ac<T> aw() {
        return this.ab;
    }

    @Override
    public void ax() {
    }
}

