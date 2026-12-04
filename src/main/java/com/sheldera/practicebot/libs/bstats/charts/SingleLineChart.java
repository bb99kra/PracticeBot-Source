/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.libs.bstats.charts;

import com.sheldera.practicebot.libs.bstats.charts.CustomChart;
import com.sheldera.practicebot.libs.bstats.json.JsonObjectBuilder;
import com.sheldera.practicebot.libs.bstats.json.JsonObjectBuilder$JsonObject;
import java.util.concurrent.Callable;

public class SingleLineChart
extends CustomChart {
    private final Callable<Integer> callable;

    public SingleLineChart(String string, Callable<Integer> callable) {
        super(string);
        this.callable = callable;
    }

    @Override
    protected JsonObjectBuilder$JsonObject getChartData() {
        int n2 = this.callable.call();
        if (n2 == 0) {
            return null;
        }
        return new JsonObjectBuilder().appendField("value", n2).build();
    }
}

