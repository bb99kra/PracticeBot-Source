/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.util;

import java.util.concurrent.TimeUnit;

class SpigotUtil$1 {
    static final /* synthetic */ int[] aMW;

    static {
        aMW = new int[TimeUnit.values().length];
        try {
            SpigotUtil$1.aMW[TimeUnit.NANOSECONDS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            SpigotUtil$1.aMW[TimeUnit.MICROSECONDS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            SpigotUtil$1.aMW[TimeUnit.MILLISECONDS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            SpigotUtil$1.aMW[TimeUnit.SECONDS.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            SpigotUtil$1.aMW[TimeUnit.MINUTES.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            SpigotUtil$1.aMW[TimeUnit.HOURS.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            SpigotUtil$1.aMW[TimeUnit.DAYS.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

