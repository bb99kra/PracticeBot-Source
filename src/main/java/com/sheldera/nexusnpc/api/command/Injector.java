/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.command;

import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.practicebot.x.nL;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.List;

public class Injector {
    private final Class<?>[] ayi;
    private final List<Object> args;
    private static final MethodHandles.Lookup ayj;
    private static final /* synthetic */ String ayk;
    private static final /* synthetic */ String ayl;

    public Injector(Object ... objectArray) {
        this.args = Arrays.asList(objectArray);
        this.ayi = new Class[objectArray.length];
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            this.ayi[i2] = objectArray[i2].getClass();
        }
    }

    public Object a(Class<?> clazz) {
        try {
            return ayj.findConstructor(clazz, MethodType.methodType(Void.TYPE, this.ayi)).invokeWithArguments(this.args);
        }
        catch (IllegalAccessException | NoSuchMethodException reflectiveOperationException) {
            try {
                Constructor<?> constructor = clazz.getDeclaredConstructor(new Class[0]);
                constructor.setAccessible(true);
                return constructor.newInstance(new Object[0]);
            }
            catch (Exception exception) {
                Messaging.f(ayk + clazz + ayl);
                exception.printStackTrace();
                return null;
            }
        }
        catch (Throwable throwable) {
            Messaging.f(ayk + clazz + ayl);
            throwable.printStackTrace();
            return null;
        }
    }

    static {
        ayk = nL.h("2zdFOR07uIad/36I77x41fNppwxm77oH0xW89fn3E0dkDw==", 1952457806);
        ayl = nL.h("898=", -905782931);
        ayj = MethodHandles.lookup();
    }
}

