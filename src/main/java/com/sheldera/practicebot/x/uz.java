/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;

public final class uz
extends Record {
    private final boolean dpZ;
    private final String dqa;
    private final String dqb;
    private final String dqc;
    private static final /* synthetic */ String dqd;

    public uz(boolean bl2, String string, String string2, String string3) {
        this.dpZ = bl2;
        this.dqa = string;
        this.dqb = string2;
        this.dqc = string3;
    }

    static uz ak(String string, String string2) {
        return new uz(true, null, string, string2);
    }

    static uz eM(String string) {
        return new uz(false, string, "", "");
    }

    public String Oq() {
        try {
            byte[] byArray = MessageDigest.getInstance(dqd).digest(this.dqc.getBytes(StandardCharsets.UTF_8));
            return Base64.getUrlEncoder().withoutPadding().encodeToString(byArray).substring(0, 22);
        }
        catch (Exception exception) {
            return "";
        }
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{uz.class, "valid;reason;fingerprint;watermark", "dpZ", "dqa", "dqb", "dqc"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{uz.class, "valid;reason;fingerprint;watermark", "dpZ", "dqa", "dqb", "dqc"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{uz.class, "valid;reason;fingerprint;watermark", "dpZ", "dqa", "dqb", "dqc"}, this, object);
    }

    public boolean Ao() {
        return this.dpZ;
    }

    public String hk() {
        return this.dqa;
    }

    public String Or() {
        return this.dqb;
    }

    public String Oo() {
        return this.dqc;
    }

    static {
        dqd = nL.h("k7c3dIwHrA==", 1199238060);
    }
}

