package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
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

   public wk(URLClassLoader var1, wi var2) {
      Objects.requireNonNull(var2, "libraryManager");
      this.dKq = Objects.requireNonNull(var1, "classLoader");

      try {
         Method var3 = URLClassLoader.class.getDeclaredMethod("addURL", URL.class);

         try {
            RR();
         } catch (Exception var7) {
         }

         try {
            var3.setAccessible(true);
         } catch (Exception var9) {
            if (!var9.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
               throw new RuntimeException("Cannot set accessible URLClassLoader#addURL(URL)", var9);
            }

            if (dKp != null) {
               try {
                  this.dKr = this.a(var3).bindTo(var1);
                  return;
               } catch (Exception var8) {
                  this.dKr = null;
               }
            }

            try {
               this.a(var2);
               var3.setAccessible(true);
            } catch (Exception var6) {
               System.err
                  .println(
                     "Cannot access URLClassLoader#addURL(URL), if you are using Java 9+ try to add the following option to your java command: --add-opens java.base/java.net=ALL-UNNAMED"
                  );
               throw new RuntimeException("Cannot access URLClassLoader#addURL(URL)", var6);
            }
         }

         this.dKr = MethodHandles.lookup().unreflect(var3).bindTo(var1);
      } catch (IllegalAccessException | NoSuchMethodException var10) {
         throw new RuntimeException(var10);
      }
   }

   public void a(URL var1) {
      try {
         this.dKr.invokeWithArguments(Objects.requireNonNull(var1, "url"));
      } catch (Throwable var3) {
         throw new RuntimeException(var3);
      }
   }

   public void e(Path var1) {
      try {
         this.a(Objects.requireNonNull(var1, "path").toUri().toURL());
      } catch (MalformedURLException var3) {
         throw new IllegalArgumentException(var3);
      }
   }

   private static void RR() {
      Class var0 = Class.forName("java.lang.Module");
      Method var1 = Class.class.getMethod("getModule");
      Method var2 = var0.getMethod("addOpens", String.class, var0);
      Object var3 = var1.invoke(URLClassLoader.class);
      Object var4 = var1.invoke(wk.class);
      var2.invoke(var3, URLClassLoader.class.getPackage().getName(), var4);
   }

   private MethodHandle a(Method var1) {
      for (Field var5 : Lookup.class.getDeclaredFields()) {
         if (var5.getType() == Lookup.class && Modifier.isStatic(var5.getModifiers()) && !var5.isSynthetic()) {
            try {
               Lookup var6 = (Lookup)dKp.getObject(dKp.staticFieldBase(var5), dKp.staticFieldOffset(var5));
               return var6.unreflect(var1);
            } catch (Exception var7) {
            }
         }
      }

      throw new RuntimeException("Cannot get privileged method handle.");
   }

   private void a(wi var1) {
      wj var2 = new wj();

      try {
         var2.f(
            var1.b(
               wf.RJ()
                  .fG("net.bytebuddy")
                  .fH("byte-buddy-agent")
                  .fI("1.12.1")
                  .fK("mcCtBT9cljUEniB5ESpPDYZMfVxEs1JRPllOiWTP+bM=")
                  .fE("https://repo1.maven.org/maven2/")
                  .RK()
            )
         );
         Class var3 = var2.loadClass("net.bytebuddy.agent.ByteBuddyAgent");
         Object var4 = var3.getDeclaredMethod("install").invoke(null);
         Class var5 = Class.forName("java.lang.instrument.Instrumentation");
         Method var6 = var5.getDeclaredMethod("redefineModule", Class.forName("java.lang.Module"), Set.class, Map.class, Map.class, Set.class, Map.class);
         Method var7 = Class.class.getDeclaredMethod("getModule");
         Map var8 = Collections.singletonMap("java.net", Collections.singleton(var7.invoke(this.getClass())));
         var6.invoke(
            var4, var7.invoke(URLClassLoader.class), Collections.emptySet(), Collections.emptyMap(), var8, Collections.emptySet(), Collections.emptyMap()
         );
      } finally {
         try {
            var2.close();
         } catch (Exception var14) {
         }
      }
   }

   static {
      Unsafe var0 = null;

      for (Field var4 : Unsafe.class.getDeclaredFields()) {
         try {
            if (var4.getType() == Unsafe.class && Modifier.isStatic(var4.getModifiers())) {
               var4.setAccessible(true);
               var0 = (Unsafe)var4.get(null);
            }
         } catch (Exception var6) {
         }
      }

      dKp = var0;
   }
}
