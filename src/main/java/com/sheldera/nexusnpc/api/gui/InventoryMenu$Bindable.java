/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.gui;

import java.lang.invoke.MethodHandle;

class InventoryMenu$Bindable<T> {
    MethodHandle aCc;
    T aCd;

    public InventoryMenu$Bindable(MethodHandle methodHandle, T t2) {
        this.aCc = methodHandle;
        this.aCd = t2;
    }

    public void a(Object object, Object object2) {
        if (this.aCc == null) {
            return;
        }
        try {
            this.aCc.invoke(object, object2);
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }
}

