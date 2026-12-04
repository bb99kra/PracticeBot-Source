/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.libs.bstats.charts;

import com.sheldera.practicebot.libs.bstats.charts.CustomChart;
import com.sheldera.practicebot.libs.bstats.json.JsonObjectBuilder;
import com.sheldera.practicebot.libs.bstats.json.JsonObjectBuilder$JsonObject;
import java.util.Map;
import java.util.concurrent.Callable;

public class DrilldownPie
extends CustomChart {
    private final Callable<Map<String, Map<String, Integer>>> callable;

    public DrilldownPie(String string, Callable<Map<String, Map<String, Integer>>> callable) {
        super(string);
        this.callable = callable;
    }

    @Override
    public JsonObjectBuilder$JsonObject getChartData() {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        Map<String, Map<String, Integer>> map = this.callable.call();
        if (map == null || map.isEmpty()) {
            return null;
        }
        boolean bl2 = true;
        for (Map.Entry<String, Map<String, Integer>> entry : map.entrySet()) {
            JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
            boolean bl3 = true;
            for (Map.Entry<String, Integer> entry2 : map.get(entry.getKey()).entrySet()) {
                jsonObjectBuilder2.appendField(entry2.getKey(), entry2.getValue());
                bl3 = false;
            }
            if (bl3) continue;
            bl2 = false;
            jsonObjectBuilder.appendField(entry.getKey(), jsonObjectBuilder2.build());
        }
        if (bl2) {
            return null;
        }
        return new JsonObjectBuilder().appendField("values", jsonObjectBuilder.build()).build();
    }
}

