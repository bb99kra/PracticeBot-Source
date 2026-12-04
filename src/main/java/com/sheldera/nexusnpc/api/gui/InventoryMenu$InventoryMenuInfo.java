/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.gui;

import com.sheldera.nexusnpc.api.gui.ClickHandler;
import com.sheldera.nexusnpc.api.gui.InjectContext;
import com.sheldera.nexusnpc.api.gui.InventoryMenu$Bindable;
import com.sheldera.nexusnpc.api.gui.InventoryMenu$InventoryMenuInfo$1;
import com.sheldera.nexusnpc.api.gui.InventoryMenu$Invokable;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPattern;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.InventoryMenuTransition;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuPattern;
import com.sheldera.nexusnpc.api.gui.MenuSlot;
import com.sheldera.nexusnpc.api.gui.MenuTransition;
import com.sheldera.practicebot.x.nL;
import java.lang.annotation.Annotation;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

class InventoryMenu$InventoryMenuInfo {
    final InventoryMenu$Invokable<ClickHandler>[] aCe;
    Constructor<? extends InventoryMenuPage> aCf;
    final Map<String, MethodHandle> aCg;
    Menu aCh;
    final InventoryMenu$Bindable<MenuPattern>[] aCi;
    final InventoryMenu$Bindable<MenuSlot>[] aCj;
    final InventoryMenu$Bindable<MenuTransition>[] aCk;
    private static MethodHandles.Lookup ayj;
    private static final /* synthetic */ String aCl;

    public InventoryMenu$InventoryMenuInfo(Class<?> clazz) {
        this.aCi = this.a(clazz, MenuPattern.class, InventoryMenuPattern.class);
        this.aCj = this.a(clazz, MenuSlot.class, InventoryMenuSlot.class);
        this.aCk = this.a(clazz, MenuTransition.class, InventoryMenuTransition.class);
        this.aCe = this.i(clazz);
        this.aCg = this.j(clazz);
    }

    public InventoryMenuPage md() {
        if (this.aCf == null) {
            throw new RuntimeException(aCl);
        }
        try {
            return this.aCf.newInstance(new Object[0]);
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }

    /*
     * WARNING - void declaration
     */
    private <T extends Annotation> InventoryMenu$Bindable<T>[] a(Class<?> clazz, Class<T> clazz2, Class<?> clazz3) {
        void var8_14;
        ArrayList<InventoryMenu$Bindable<Annotation>> arrayList = new ArrayList<InventoryMenu$Bindable<Annotation>>();
        for (Field annotationArray : clazz.getDeclaredFields()) {
            annotationArray.setAccessible(true);
            Annotation[] annotationArray2 = annotationArray.getAnnotationsByType(clazz2);
            MethodHandle methodHandle = null;
            if (annotationArray.getType() == clazz3) {
                try {
                    methodHandle = ayj.unreflectSetter(annotationArray);
                }
                catch (IllegalAccessException illegalAccessException) {
                    illegalAccessException.printStackTrace();
                }
            }
            for (Annotation annotation : annotationArray2) {
                arrayList.add(new InventoryMenu$Bindable<Annotation>(methodHandle, annotation));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(Arrays.asList(clazz.getDeclaredConstructors()));
        arrayList2.addAll(Arrays.asList(clazz.getDeclaredMethods()));
        Annotation[] annotationArray = arrayList2.iterator();
        while (annotationArray.hasNext()) {
            AccessibleObject accessibleObject = (AccessibleObject)annotationArray.next();
            accessibleObject.setAccessible(true);
            for (Annotation annotation : accessibleObject.getAnnotationsByType(clazz2)) {
                arrayList.add(new InventoryMenu$Bindable<Annotation>(null, annotation));
            }
        }
        annotationArray = clazz.getAnnotationsByType(clazz2);
        int n2 = annotationArray.length;
        boolean bl2 = false;
        while (var8_14 < n2) {
            Annotation annotation = annotationArray[var8_14];
            arrayList.add(new InventoryMenu$Bindable<Annotation>(null, annotation));
            ++var8_14;
        }
        return arrayList.toArray(new InventoryMenu$Bindable[0]);
    }

    private InventoryMenu$Invokable<ClickHandler>[] i(Class<?> clazz) {
        ArrayList<InventoryMenu$Invokable<ClickHandler>> arrayList = new ArrayList<InventoryMenu$Invokable<ClickHandler>>();
        for (Method method : clazz.getDeclaredMethods()) {
            method.setAccessible(true);
            for (ClickHandler clickHandler : (ClickHandler[])method.getAnnotationsByType(ClickHandler.class)) {
                try {
                    arrayList.add(new InventoryMenu$Invokable<ClickHandler>(clickHandler, ayj.unreflect(method)));
                }
                catch (IllegalAccessException illegalAccessException) {
                    illegalAccessException.printStackTrace();
                }
            }
            for (Annotation annotation : (MenuSlot[])method.getAnnotationsByType(MenuSlot.class)) {
                try {
                    arrayList.add(new InventoryMenu$Invokable<InventoryMenu$InventoryMenuInfo$1>(new InventoryMenu$InventoryMenuInfo$1(this, (MenuSlot)annotation), ayj.unreflect(method)));
                }
                catch (IllegalAccessException illegalAccessException) {
                    illegalAccessException.printStackTrace();
                }
            }
        }
        return arrayList.toArray(new InventoryMenu$Invokable[0]);
    }

    private Map<String, MethodHandle> j(Class<?> clazz) {
        HashMap<String, MethodHandle> hashMap = new HashMap<String, MethodHandle>();
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            if (!field.isAnnotationPresent(InjectContext.class)) continue;
            try {
                hashMap.put(field.getName(), ayj.unreflectSetter(field));
            }
            catch (IllegalAccessException illegalAccessException) {
                illegalAccessException.printStackTrace();
            }
        }
        return hashMap;
    }

    public void a(Object object, Map<String, Object> map) {
        for (Map.Entry<String, MethodHandle> entry : this.aCg.entrySet()) {
            Object object2 = map.get(entry.getKey());
            if (object2 == null) continue;
            try {
                entry.getValue().invoke(object, object2);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    static {
        aCl = nL.h("+8mUBQYdpjRxZ02EV6iWXZAqCM3P/mk=", -1682394971);
        ayj = MethodHandles.lookup();
    }
}

