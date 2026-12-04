/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wg;
import com.sheldera.practicebot.x.wh;
import com.sheldera.practicebot.x.wq;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Objects;
import java.util.UUID;

public class wf {
    private final Collection<String> dJV;
    private final Collection<String> dJW;
    private final String dJX;
    private final String dJY;
    private final String dJZ;
    private final String dKa;
    private final String dKb;
    private final byte[] dKc;
    private final Collection<wq> dKd;
    private final String dKe;
    private final String dKf;
    private final boolean dKg;

    private wf(Collection<String> collection, String string, String string2, String string3, String string4, String string5, byte[] byArray, Collection<wq> collection2, boolean bl2) {
        this(collection, null, string, string2, string3, string4, string5, byArray, collection2, bl2);
    }

    private wf(Collection<String> collection, Collection<String> collection2, String string, String string2, String string3, String string4, String string5, byte[] byArray, Collection<wq> collection3, boolean bl2) {
        this.dJV = collection != null ? Collections.unmodifiableList(new LinkedList<String>(collection)) : Collections.emptyList();
        this.dJX = string != null ? string : UUID.randomUUID().toString();
        this.dJY = Objects.requireNonNull(string2, "groupId").replace("{}", ".");
        this.dJZ = Objects.requireNonNull(string3, "artifactId");
        this.dKa = Objects.requireNonNull(string4, "version");
        this.dKb = string5;
        this.dKc = byArray;
        this.dKd = collection3 != null ? Collections.unmodifiableList(new LinkedList<wq>(collection3)) : Collections.emptyList();
        String string6 = this.dJY.replace('.', '/') + '/' + string3 + '/' + string4 + '/' + string3 + '-' + string4;
        if (this.RC()) {
            string6 = string6 + '-' + string5;
        }
        this.dKe = string6 + ".jar";
        this.dJW = collection2 != null ? Collections.unmodifiableList(new LinkedList<String>(collection2)) : Collections.emptyList();
        this.dKf = this.RG() ? string6 + "-relocated.jar" : null;
        this.dKg = bl2;
    }

    public Collection<String> Rw() {
        return this.dJV;
    }

    public Collection<String> Rx() {
        return this.dJW;
    }

    public String Ry() {
        return this.dJX;
    }

    public String Rz() {
        return this.dJY;
    }

    public String RA() {
        return this.dJZ;
    }

    public String getVersion() {
        return this.dKa;
    }

    public String RB() {
        return this.dKb;
    }

    public boolean RC() {
        return this.dKb != null;
    }

    public byte[] RD() {
        return this.dKc;
    }

    public boolean RE() {
        return this.dKc != null;
    }

    public Collection<wq> RF() {
        return this.dKd;
    }

    public boolean RG() {
        return !this.dKd.isEmpty();
    }

    public String ol() {
        return this.dKe;
    }

    public String RH() {
        return this.dKf;
    }

    public boolean RI() {
        return this.dKg;
    }

    public String toString() {
        String string = this.dJY + ':' + this.dJZ + ':' + this.dKa;
        if (this.RC()) {
            string = string + ':' + this.dKb;
        }
        return string;
    }

    public static wh RJ() {
        return new wh();
    }

    /* synthetic */ wf(Collection collection, Collection collection2, String string, String string2, String string3, String string4, String string5, byte[] byArray, Collection collection3, boolean bl2, wg wg2) {
        this(collection, collection2, string, string2, string3, string4, string5, byArray, collection3, bl2);
    }
}

