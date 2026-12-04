/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wf;
import com.sheldera.practicebot.x.wi;
import com.sheldera.practicebot.x.wj;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import sun.misc.Unsafe;

public class wk {
    private static final Unsafe dKp;
    private final URLClassLoader dKq;
    private MethodHandle dKr = null;

    public wk(URLClassLoader uRLClassLoader, wi wi2) {
        Objects.requireNonNull(wi2, "libraryManager");
        this.dKq = Objects.requireNonNull(uRLClassLoader, "classLoader");
        try {
            Method method = URLClassLoader.class.getDeclaredMethod("addURL", URL.class);
            try {
                wk.RR();
            }
            catch (Exception exception) {
                // empty catch block
            }
            try {
                method.setAccessible(true);
            }
            catch (Exception exception) {
                if (exception.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
                    if (dKp != null) {
                        try {
                            this.dKr = this.a(method).bindTo(uRLClassLoader);
                            return;
                        }
                        catch (Exception exception2) {
                            this.dKr = null;
                        }
                    }
                    try {
                        this.a(wi2);
                        method.setAccessible(true);
                    }
                    catch (Exception exception3) {
                        System.err.println("Cannot access URLClassLoader#addURL(URL), if you are using Java 9+ try to add the following option to your java command: --add-opens java.base/java.net=ALL-UNNAMED");
                        throw new RuntimeException("Cannot access URLClassLoader#addURL(URL)", exception3);
                    }
                }
                throw new RuntimeException("Cannot set accessible URLClassLoader#addURL(URL)", exception);
            }
            this.dKr = MethodHandles.lookup().unreflect(method).bindTo(uRLClassLoader);
        }
        catch (IllegalAccessException | NoSuchMethodException reflectiveOperationException) {
            throw new RuntimeException(reflectiveOperationException);
        }
    }

    public void a(URL uRL) {
        try {
            this.dKr.invokeWithArguments(Objects.requireNonNull(uRL, "url"));
        }
        catch (Throwable throwable) {
            throw new RuntimeException(throwable);
        }
    }

    public void e(Path path) {
        try {
            this.a(Objects.requireNonNull(path, "path").toUri().toURL());
        }
        catch (MalformedURLException malformedURLException) {
            throw new IllegalArgumentException(malformedURLException);
        }
    }

    private static void RR() {
        Class<?> clazz = Class.forName("java.lang.Module");
        Method method = Class.class.getMethod("getModule", new Class[0]);
        Method method2 = clazz.getMethod("addOpens", String.class, clazz);
        Object object = method.invoke(URLClassLoader.class, new Object[0]);
        Object object2 = method.invoke(wk.class, new Object[0]);
        method2.invoke(object, URLClassLoader.class.getPackage().getName(), object2);
    }

    private MethodHandle a(Method method) {
        for (Field field : MethodHandles.Lookup.class.getDeclaredFields()) {
            if (field.getType() != MethodHandles.Lookup.class || !Modifier.isStatic(field.getModifiers()) || field.isSynthetic()) continue;
            try {
                MethodHandles.Lookup lookup = (MethodHandles.Lookup)dKp.getObject(dKp.staticFieldBase(field), dKp.staticFieldOffset(field));
                return lookup.unreflect(method);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        throw new RuntimeException("Cannot get privileged method handle.");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(wi wi2) {
        wj wj2 = new wj(new URL[0]);
        try {
            wj2.f(wi2.b(wf.RJ().fG("net.bytebuddy").fH("byte-buddy-agent").fI("1.12.1").fK("mcCtBT9cljUEniB5ESpPDYZMfVxEs1JRPllOiWTP+bM=").fE("https://repo1.maven.org/maven2/").RK()));
            Class<?> clazz = wj2.loadClass("net.bytebuddy.agent.ByteBuddyAgent");
            Object object = clazz.getDeclaredMethod("install", new Class[0]).invoke(null, new Object[0]);
            Class<?> clazz2 = Class.forName("java.lang.instrument.Instrumentation");
            Method method = clazz2.getDeclaredMethod("redefineModule", Class.forName("java.lang.Module"), Set.class, Map.class, Map.class, Set.class, Map.class);
            Method method2 = Class.class.getDeclaredMethod("getModule", new Class[0]);
            Map<String, Set<Object>> map = Collections.singletonMap("java.net", Collections.singleton(method2.invoke(this.getClass(), new Object[0])));
            method.invoke(object, method2.invoke(URLClassLoader.class, new Object[0]), Collections.emptySet(), Collections.emptyMap(), map, Collections.emptySet(), Collections.emptyMap());
        }
        finally {
            try {
                wj2.close();
            }
            catch (Exception exception) {}
        }
    }

    static {
        Unsafe unsafe = null;
        for (Field field : Unsafe.class.getDeclaredFields()) {
            try {
                if (field.getType() != Unsafe.class || !Modifier.isStatic(field.getModifiers())) continue;
                field.setAccessible(true);
                unsafe = (Unsafe)field.get(null);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        dKp = unsafe;
    }
}

