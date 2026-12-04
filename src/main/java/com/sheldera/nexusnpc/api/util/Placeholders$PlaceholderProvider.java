/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.util;

import com.sheldera.nexusnpc.api.util.Placeholders$PlaceholderFunction;
import java.util.regex.Pattern;

class Placeholders$PlaceholderProvider {
    Placeholders$PlaceholderFunction aMk;
    Pattern aMl;

    Placeholders$PlaceholderProvider(Pattern pattern, Placeholders$PlaceholderFunction placeholders$PlaceholderFunction) {
        this.aMl = pattern;
        this.aMk = placeholders$PlaceholderFunction;
    }
}

