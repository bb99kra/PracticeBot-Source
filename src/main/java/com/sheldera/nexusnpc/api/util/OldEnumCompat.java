/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.util;

import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;

public class OldEnumCompat {
    static final MethodHandle aLb;
    static final MethodHandle aLc;
    static final MethodHandle aLd;
    private static final /* synthetic */ String aLe;
    private static final /* synthetic */ String aLf;
    private static final /* synthetic */ String aLg;

    static MethodHandle a(Class<?> clazz, String string, Class<?> ... classArray) {
        try {
            Method method = null;
            try {
                method = clazz.getMethod(string, classArray);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
            return MethodHandles.publicLookup().unreflect(method);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    static {
        aLe = nL.h("9za8cSVI", -282704207);
        aLf = nL.h("db2vM1oZ/og=", -849130140);
        aLg = nL.h("lNd5jlBN9PM=", 800384428);
        aLb = OldEnumCompat.a(Object.class, aLe, Object.class);
        aLc = OldEnumCompat.a(Object.class, aLf, new Class[0]);
        aLd = OldEnumCompat.a(Object.class, aLg, new Class[0]);
    }
}

