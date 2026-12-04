/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;
import java.util.Objects;

public class wj
extends URLClassLoader {
    public wj(URL ... uRLArray) {
        super(Objects.requireNonNull(uRLArray, "urls"), ClassLoader.getSystemClassLoader().getParent());
    }

    @Override
    public void addURL(URL uRL) {
        super.addURL(uRL);
    }

    public void f(Path path) {
        try {
            this.addURL(Objects.requireNonNull(path, "path").toUri().toURL());
        }
        catch (MalformedURLException malformedURLException) {
            throw new IllegalArgumentException(malformedURLException);
        }
    }

    static {
        ClassLoader.registerAsParallelCapable();
    }
}

