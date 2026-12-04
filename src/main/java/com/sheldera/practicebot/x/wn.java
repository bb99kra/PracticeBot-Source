/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.wl;
import com.sheldera.practicebot.x.wo;
import com.sheldera.practicebot.x.wp;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

public class wn
implements wp {
    private final Logger dKz;

    public wn(Logger logger) {
        this.dKz = Objects.requireNonNull(logger, "logger");
    }

    @Override
    public void a(wl wl2, String string) {
        switch (wo.dKA[Objects.requireNonNull(wl2, "level").ordinal()]) {
            case 1: {
                this.dKz.log(Level.FINE, string);
                break;
            }
            case 2: {
                this.dKz.log(Level.INFO, string);
                break;
            }
            case 3: {
                this.dKz.log(Level.WARNING, string);
                break;
            }
            case 4: {
                this.dKz.log(Level.SEVERE, string);
            }
        }
    }

    @Override
    public void a(wl wl2, String string, Throwable throwable) {
        switch (wo.dKA[Objects.requireNonNull(wl2, "level").ordinal()]) {
            case 1: {
                this.dKz.log(Level.FINE, string, throwable);
                break;
            }
            case 2: {
                this.dKz.log(Level.INFO, string, throwable);
                break;
            }
            case 3: {
                this.dKz.log(Level.WARNING, string, throwable);
                break;
            }
            case 4: {
                this.dKz.log(Level.SEVERE, string, throwable);
            }
        }
    }
}

