/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.j;
import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public interface i {
    public static final i aa = new j();

    public Object g(Object var1);

    public Object a(Externalizable var1);

    public void b(Externalizable var1);

    public String as();

    public int at();

    public int au();

    public void av();

    public void a(ac<?> var1, int var2);

    public void a(ac<?> var1, int var2, int var3, Object var4);

    public <T> ac<T> aw();

    public void ax();

    public static void a(Object[] objectArray, ObjectOutput objectOutput) {
        objectOutput.writeShort(objectArray.length);
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            Object object = objectArray[i2];
            int n2 = object != null ? (Integer)object : -1;
            objectOutput.writeInt(n2);
        }
    }

    public static Object[] a(ObjectInput objectInput) {
        int n2 = objectInput.readShort();
        Object[] objectArray = new Object[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = objectInput.readInt();
            objectArray[i2] = n3 == -1 ? null : Integer.valueOf(n3);
        }
        return objectArray;
    }
}

