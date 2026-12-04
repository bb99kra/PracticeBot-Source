/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.io.IOException;

final class fo
extends RuntimeException {
    private static final long serialVersionUID = 1L;
    final IOException ais;

    fo(IOException iOException) {
        super(iOException);
        this.ais = iOException;
    }
}

