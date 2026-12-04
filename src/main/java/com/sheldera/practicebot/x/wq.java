/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wr;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Objects;

public class wq {
    private final String dKB;
    private final String dKC;
    private final Collection<String> dKD;
    private final Collection<String> dKE;

    public wq(String string, String string2, Collection<String> collection, Collection<String> collection2) {
        this.dKB = Objects.requireNonNull(string, "pattern").replace("{}", ".");
        this.dKC = Objects.requireNonNull(string2, "relocatedPattern").replace("{}", ".");
        this.dKD = collection != null ? Collections.unmodifiableList(new LinkedList<String>(collection)) : Collections.emptyList();
        this.dKE = collection2 != null ? Collections.unmodifiableList(new LinkedList<String>(collection2)) : Collections.emptyList();
    }

    public wq(String string, String string2) {
        this(string, string2, null, null);
    }

    public String me() {
        return this.dKB;
    }

    public String RV() {
        return this.dKC;
    }

    public Collection<String> RW() {
        return this.dKD;
    }

    public Collection<String> RX() {
        return this.dKE;
    }

    public static wr RY() {
        return new wr();
    }
}

