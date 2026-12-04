/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.trait;

import com.sheldera.practicebot.x.nL;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;

public class TraitPersistentVariable$AnnotationInvocationHandler
implements InvocationHandler {
    private final Map<String, Object> aIc;
    private static final /* synthetic */ String aId;
    private static final /* synthetic */ String aIe;
    private static final /* synthetic */ String aIf;
    private static final /* synthetic */ String aIg;

    public TraitPersistentVariable$AnnotationInvocationHandler(Map<String, Object> map) {
        this.aIc = map;
    }

    @Override
    public Object invoke(Object object, Method method, Object[] objectArray) {
        if (this.aIc.containsKey(method.getName())) {
            return this.aIc.get(method.getName());
        }
        if (aId.equals(method.getName())) {
            return aIe + method.getDeclaringClass().getSimpleName() + this.aIc.toString();
        }
        throw new UnsupportedOperationException(aIf + method.getName() + aIg);
    }

    public static <T extends Annotation> T c(Class<T> clazz, Map<String, Object> map) {
        return (T)((Annotation)Proxy.newProxyInstance(clazz.getClassLoader(), new Class[]{clazz}, (InvocationHandler)new TraitPersistentVariable$AnnotationInvocationHandler(map)));
    }

    static {
        aId = nL.h("5R1MBhFk+Zs=", 942394886);
        aIe = nL.h("n+ntgdvzpCLi", -952585168);
        aIf = nL.h("F7V4muCEZw==", 337722521);
        aIg = nL.h("6ofRs8Ri9XF0zDxEMHc=", -1915296544);
    }
}

