package com.sheldera.practicebot.x;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Objects;

public class ws {
   private final Constructor<?> dKH;
   private final Method dKI;
   private final Constructor<?> dKJ;

   public ws(wi var1) {
      Objects.requireNonNull(var1, "libraryManager");
      wj var2 = new wj();
      var2.f(
         var1.b(
            wf.RJ().fG("org.ow2.asm").fH("asm-commons").fI("9.2").fK("vkzlMTiiOLtSLNeBz5Hzulzi9sqT7GLUahYqEnIl4KY=").fE("https://repo1.maven.org/maven2/").RK()
         )
      );
      var2.f(
         var1.b(wf.RJ().fG("org.ow2.asm").fH("asm").fI("9.2").fK("udT+TXGTjfOIOfDspCqqpkz4sxPWeNoDbwyzyhmbR/U=").fE("https://repo1.maven.org/maven2/").RK())
      );
      var2.f(
         var1.b(
            wf.RJ().fG("me.lucko").fH("jar-relocator").fI("1.5").fK("0D6eM99gKpEYFNDydgnto3Df0ygZGdRVqy5ahtj0oIs=").fE("https://repo1.maven.org/maven2/").RK()
         )
      );

      try {
         Class var3 = var2.loadClass("me.lucko.jarrelocator.JarRelocator");
         Class var4 = var2.loadClass("me.lucko.jarrelocator.Relocation");
         this.dKH = var3.getConstructor(File.class, File.class, Collection.class);
         this.dKI = var3.getMethod("run");
         this.dKJ = var4.getConstructor(String.class, String.class, Collection.class, Collection.class);
      } catch (ReflectiveOperationException var5) {
         throw new RuntimeException(var5);
      }
   }

   public void a(Path var1, Path var2, Collection<wq> var3) {
      Objects.requireNonNull(var1, "in");
      Objects.requireNonNull(var2, "out");
      Objects.requireNonNull(var3, "relocations");

      try {
         LinkedList var4 = new LinkedList();

         for (wq var6 : var3) {
            var4.add(this.dKJ.newInstance(var6.me(), var6.RV(), var6.RW(), var6.RX()));
         }

         this.dKI.invoke(this.dKH.newInstance(var1.toFile(), var2.toFile(), var4));
      } catch (ReflectiveOperationException var7) {
         throw new RuntimeException(var7);
      }
   }
}
