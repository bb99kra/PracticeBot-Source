/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wq;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Objects;

public class wr {
    private String pattern;
    private String dKC;
    private final Collection<String> dKF = new LinkedList<String>();
    private final Collection<String> dKG = new LinkedList<String>();

    public wr fT(String string) {
        this.pattern = Objects.requireNonNull(string, "pattern");
        return this;
    }

    public wr fU(String string) {
        this.dKC = Objects.requireNonNull(string, "relocatedPattern");
        return this;
    }

    public wr fV(String string) {
        this.dKF.add(Objects.requireNonNull(string, "include"));
        return this;
    }

    public wr fW(String string) {
        this.dKG.add(Objects.requireNonNull(string, "exclude"));
        return this;
    }

    public wq RZ() {
        return new wq(this.pattern, this.dKC, this.dKF, this.dKG);
    }
}

