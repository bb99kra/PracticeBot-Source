/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.libs.bstats.charts;

import com.sheldera.practicebot.libs.bstats.charts.CustomChart;
import com.sheldera.practicebot.libs.bstats.json.JsonObjectBuilder;
import com.sheldera.practicebot.libs.bstats.json.JsonObjectBuilder$JsonObject;
import java.util.concurrent.Callable;

public class SimplePie
extends CustomChart {
    private final Callable<String> callable;

    public SimplePie(String string, Callable<String> callable) {
        super(string);
        this.callable = callable;
    }

    @Override
    protected JsonObjectBuilder$JsonObject getChartData() {
        String string = this.callable.call();
        if (string == null || string.isEmpty()) {
            return null;
        }
        return new JsonObjectBuilder().appendField("value", string).build();
    }
}

