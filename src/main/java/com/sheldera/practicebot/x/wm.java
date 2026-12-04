/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wl;
import com.sheldera.practicebot.x.wp;
import java.util.Objects;

public class wm {
    private final wp dKx;
    private wl dKy = wl.dKt;

    public wm(wp wp2) {
        this.dKx = Objects.requireNonNull(wp2, "adapter");
    }

    public wl RU() {
        return this.dKy;
    }

    public void b(wl wl2) {
        this.dKy = Objects.requireNonNull(wl2, "level");
    }

    private boolean c(wl wl2) {
        return Objects.requireNonNull(wl2, "level").compareTo(this.dKy) >= 0;
    }

    public void a(wl wl2, String string) {
        if (this.c(wl2)) {
            this.dKx.a(wl2, string);
        }
    }

    public void a(wl wl2, String string, Throwable throwable) {
        if (this.c(wl2)) {
            this.dKx.a(wl2, string, throwable);
        }
    }

    public void fQ(String string) {
        this.a(wl.dKs, string);
    }

    public void c(String string, Throwable throwable) {
        this.a(wl.dKs, string, throwable);
    }

    public void fR(String string) {
        this.a(wl.dKt, string);
    }

    public void d(String string, Throwable throwable) {
        this.a(wl.dKt, string, throwable);
    }

    public void eP(String string) {
        this.a(wl.dKu, string);
    }

    public void e(String string, Throwable throwable) {
        this.a(wl.dKu, string, throwable);
    }

    public void fS(String string) {
        this.a(wl.dKv, string);
    }

    public void f(String string, Throwable throwable) {
        this.a(wl.dKv, string, throwable);
    }
}

