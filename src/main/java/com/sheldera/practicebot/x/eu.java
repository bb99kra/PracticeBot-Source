/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.command.Injector;
import com.sheldera.practicebot.x.nL;
import java.lang.reflect.Constructor;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class eu
extends Injector {
    private final Object[] pZ;
    private static final /* synthetic */ String qa;

    public eu(Object ... objectArray) {
        super(objectArray);
        this.pZ = (Object[])objectArray.clone();
    }

    @Override
    public Object a(Class<?> clazz) {
        for (Constructor<?> constructor : clazz.getDeclaredConstructors()) {
            Class<?>[] classArray = constructor.getParameterTypes();
            if (!this.a(classArray)) continue;
            try {
                constructor.setAccessible(true);
                return constructor.newInstance(this.pZ);
            }
            catch (ReflectiveOperationException reflectiveOperationException) {
                Logger.getLogger(clazz.getName()).log(Level.SEVERE, qa + clazz.getName(), reflectiveOperationException);
                return null;
            }
        }
        return super.a(clazz);
    }

    private boolean a(Class<?>[] classArray) {
        if (classArray.length != this.pZ.length) {
            return false;
        }
        for (int i2 = 0; i2 < classArray.length; ++i2) {
            if (!(this.pZ[i2] == null ? classArray[i2].isPrimitive() : !classArray[i2].isAssignableFrom(this.pZ[i2].getClass()))) continue;
            return false;
        }
        return true;
    }

    static {
        qa = nL.h("0SXrvPnpdE2beSEg20J8YWtCQ6t5urC06BPxA/CplS+2pg==", -644853297);
    }
}

