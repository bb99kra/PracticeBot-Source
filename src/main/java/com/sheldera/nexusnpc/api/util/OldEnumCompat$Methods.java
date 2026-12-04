/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.util;

import com.sheldera.nexusnpc.api.util.OldEnumCompat;
import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandle;

class OldEnumCompat$Methods {
    private final Class<?> aLj;
    final MethodHandle aLk;
    final MethodHandle aLl;
    final MethodHandle aLm;
    private static final /* synthetic */ String aLn;
    private static final /* synthetic */ String aLo;
    private static final /* synthetic */ String aLp;

    public OldEnumCompat$Methods(Class<?> clazz) {
        this.aLj = clazz;
        this.aLl = OldEnumCompat.a(clazz, aLn, String.class);
        this.aLk = OldEnumCompat.a(clazz, aLo, new Class[0]);
        this.aLm = OldEnumCompat.a(clazz, aLp, new Class[0]);
    }

    static {
        aLn = nL.h("sDiIa+x7aw==", -836164321);
        aLo = nL.h("G+2oBw==", -1758384764);
        aLp = nL.h("muLTw4Y6", 886312911);
    }
}

