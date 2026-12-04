/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.libs.bstats.json;

import com.sheldera.practicebot.libs.bstats.json.JsonObjectBuilder$1;

public class JsonObjectBuilder$JsonObject {
    private final String value;

    private JsonObjectBuilder$JsonObject(String string) {
        this.value = string;
    }

    public String toString() {
        return this.value;
    }

    /* synthetic */ JsonObjectBuilder$JsonObject(String string, JsonObjectBuilder$1 jsonObjectBuilder$1) {
        this(string);
    }
}

