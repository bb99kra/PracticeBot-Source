/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.IOException;

class StringTagParseException
extends IOException {
    private static final long serialVersionUID = -3001637554903912905L;
    private final CharSequence buffer;
    private final int position;

    StringTagParseException(String string, CharSequence charSequence, int n2) {
        super(string);
        this.buffer = charSequence;
        this.position = n2;
    }

    @Override
    public String getMessage() {
        return super.getMessage() + "(at position " + this.position + ")";
    }
}

