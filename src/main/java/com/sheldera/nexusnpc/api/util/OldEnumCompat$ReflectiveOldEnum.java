/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.util;

import com.sheldera.nexusnpc.api.util.OldEnumCompat;
import com.sheldera.nexusnpc.api.util.OldEnumCompat$Methods;
import java.lang.reflect.Array;
import java.util.function.Function;

abstract class OldEnumCompat$ReflectiveOldEnum<T> {
    private final T aLq;
    private final OldEnumCompat$Methods aLr;

    OldEnumCompat$ReflectiveOldEnum(T t2, OldEnumCompat$Methods oldEnumCompat$Methods) {
        this.aLq = t2;
        this.aLr = oldEnumCompat$Methods;
    }

    public boolean equals(Object object) {
        try {
            return OldEnumCompat.aLb.invoke(object);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return false;
        }
    }

    public T oy() {
        return this.aLq;
    }

    public int hashCode() {
        try {
            return OldEnumCompat.aLc.invoke(this.aLq);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return 0;
        }
    }

    public String name() {
        try {
            return this.aLr.aLk.invoke(this.aLq);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    public String toString() {
        try {
            return OldEnumCompat.aLd.invoke(this.aLq);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return "";
        }
    }

    protected static <T> T a(String string, OldEnumCompat$Methods oldEnumCompat$Methods, Function<Object, T> function) {
        try {
            return function.apply(oldEnumCompat$Methods.aLl.invoke(string));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw illegalArgumentException;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }

    protected static <T> T[] a(OldEnumCompat$Methods oldEnumCompat$Methods, Function<Object, T> function) {
        try {
            Object[] objectArray = oldEnumCompat$Methods.aLm.invoke();
            Object[] objectArray2 = (Object[])Array.newInstance(function.apply(objectArray[0]).getClass(), objectArray.length);
            for (int i2 = 0; i2 < objectArray.length; ++i2) {
                objectArray2[i2] = function.apply(objectArray[i2]);
            }
            return objectArray2;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return null;
        }
    }
}

