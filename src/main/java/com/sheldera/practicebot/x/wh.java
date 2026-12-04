/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wf;
import com.sheldera.practicebot.x.wq;
import java.util.Base64;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Objects;
import java.util.UUID;

public class wh {
    private final Collection<String> dKh = new LinkedList<String>();
    private final Collection<String> dKi = new LinkedList<String>();
    private String OS;
    private String dJY;
    private String dJZ;
    private String cqk;
    private String dKb;
    private byte[] dKc;
    private boolean dKg;
    private final Collection<wq> dKj = new LinkedList<wq>();

    public wh fD(String string) {
        this.dKh.add(Objects.requireNonNull(string, "url"));
        return this;
    }

    public wh fE(String string) {
        this.dKi.add(Objects.requireNonNull(string, "repository").endsWith("/") ? string : string + '/');
        return this;
    }

    public wh fF(String string) {
        this.OS = string != null ? string : UUID.randomUUID().toString();
        return this;
    }

    public wh fG(String string) {
        this.dJY = Objects.requireNonNull(string, "groupId");
        return this;
    }

    public wh fH(String string) {
        this.dJZ = Objects.requireNonNull(string, "artifactId");
        return this;
    }

    public wh fI(String string) {
        this.cqk = Objects.requireNonNull(string, "version");
        return this;
    }

    public wh fJ(String string) {
        this.dKb = Objects.requireNonNull(string, "classifier");
        return this;
    }

    public wh g(byte[] byArray) {
        this.dKc = Objects.requireNonNull(byArray, "checksum");
        return this;
    }

    public wh fK(String string) {
        return this.g(Base64.getDecoder().decode(Objects.requireNonNull(string, "checksum")));
    }

    public wh aE(boolean bl2) {
        this.dKg = bl2;
        return this;
    }

    public wh a(wq wq2) {
        this.dKj.add(Objects.requireNonNull(wq2, "relocation"));
        return this;
    }

    public wh an(String string, String string2) {
        return this.a(new wq(string, string2));
    }

    public wf RK() {
        return new wf(this.dKh, this.dKi, this.OS, this.dJY, this.dJZ, this.cqk, this.dKb, this.dKc, this.dKj, this.dKg, null);
    }
}

