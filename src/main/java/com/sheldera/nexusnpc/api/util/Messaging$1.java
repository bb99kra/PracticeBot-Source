/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.util;

import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenType;

class Messaging$1 {
    static final /* synthetic */ int[] aKW;

    static {
        aKW = new int[TokenType.values().length];
        try {
            Messaging$1.aKW[TokenType.TEXT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Messaging$1.aKW[TokenType.OPEN_TAG.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Messaging$1.aKW[TokenType.CLOSE_TAG.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Messaging$1.aKW[TokenType.OPEN_CLOSE_TAG.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

