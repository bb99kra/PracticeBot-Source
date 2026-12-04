/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Throwables
 *  com.google.common.collect.Maps
 *  org.bukkit.entity.EntityType
 */
package com.sheldera.practicebot.x;

import com.google.common.base.Throwables;
import com.google.common.collect.Maps;
import com.sheldera.practicebot.x.hb;
import com.sheldera.practicebot.x.nL;
import java.lang.reflect.Constructor;
import java.util.Map;
import org.bukkit.entity.EntityType;

public class hc {
    private static final Map<EntityType, Constructor<? extends hb>> bfR;
    private static final /* synthetic */ String bfS;

    public static boolean e(EntityType entityType) {
        return bfR.containsKey(entityType);
    }

    public static hb f(EntityType entityType) {
        Constructor<? extends hb> constructor = bfR.get(entityType);
        if (constructor == null) {
            throw new IllegalArgumentException(bfS + entityType);
        }
        try {
            return constructor.newInstance(new Object[0]);
        }
        catch (Throwable throwable) {
            Throwables.getRootCause((Throwable)throwable).printStackTrace();
            return null;
        }
    }

    public static void a(EntityType entityType, Class<? extends hb> clazz) {
        try {
            Constructor<? extends hb> constructor = clazz.getConstructor(new Class[0]);
            constructor.setAccessible(true);
            bfR.put(entityType, constructor);
        }
        catch (NoSuchMethodException noSuchMethodException) {
            noSuchMethodException.printStackTrace();
        }
        catch (SecurityException securityException) {
            securityException.printStackTrace();
        }
    }

    static {
        bfS = nL.h("va9ZH5bUCuXXim6IQY4y7AxHwSk=", 78846134);
        bfR = Maps.newEnumMap(EntityType.class);
    }
}

