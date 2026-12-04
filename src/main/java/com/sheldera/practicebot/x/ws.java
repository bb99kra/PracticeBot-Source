/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wf;
import com.sheldera.practicebot.x.wi;
import com.sheldera.practicebot.x.wj;
import com.sheldera.practicebot.x.wq;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URL;
import java.nio.file.Path;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Objects;

public class ws {
    private final Constructor<?> dKH;
    private final Method dKI;
    private final Constructor<?> dKJ;

    public ws(wi wi2) {
        Objects.requireNonNull(wi2, "libraryManager");
        wj wj2 = new wj(new URL[0]);
        wj2.f(wi2.b(wf.RJ().fG("org.ow2.asm").fH("asm-commons").fI("9.2").fK("vkzlMTiiOLtSLNeBz5Hzulzi9sqT7GLUahYqEnIl4KY=").fE("https://repo1.maven.org/maven2/").RK()));
        wj2.f(wi2.b(wf.RJ().fG("org.ow2.asm").fH("asm").fI("9.2").fK("udT+TXGTjfOIOfDspCqqpkz4sxPWeNoDbwyzyhmbR/U=").fE("https://repo1.maven.org/maven2/").RK()));
        wj2.f(wi2.b(wf.RJ().fG("me.lucko").fH("jar-relocator").fI("1.5").fK("0D6eM99gKpEYFNDydgnto3Df0ygZGdRVqy5ahtj0oIs=").fE("https://repo1.maven.org/maven2/").RK()));
        try {
            Class<?> clazz = wj2.loadClass("me.lucko.jarrelocator.JarRelocator");
            Class<?> clazz2 = wj2.loadClass("me.lucko.jarrelocator.Relocation");
            this.dKH = clazz.getConstructor(File.class, File.class, Collection.class);
            this.dKI = clazz.getMethod("run", new Class[0]);
            this.dKJ = clazz2.getConstructor(String.class, String.class, Collection.class, Collection.class);
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            throw new RuntimeException(reflectiveOperationException);
        }
    }

    public void a(Path path, Path path2, Collection<wq> collection) {
        Objects.requireNonNull(path, "in");
        Objects.requireNonNull(path2, "out");
        Objects.requireNonNull(collection, "relocations");
        try {
            LinkedList linkedList = new LinkedList();
            for (wq wq2 : collection) {
                linkedList.add(this.dKJ.newInstance(wq2.me(), wq2.RV(), wq2.RW(), wq2.RX()));
            }
            this.dKI.invoke(this.dKH.newInstance(path.toFile(), path2.toFile(), linkedList), new Object[0]);
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            throw new RuntimeException(reflectiveOperationException);
        }
    }
}

