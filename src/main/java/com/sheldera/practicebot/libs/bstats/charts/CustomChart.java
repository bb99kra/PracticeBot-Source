/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.libs.bstats.charts;

import com.sheldera.practicebot.libs.bstats.json.JsonObjectBuilder;
import com.sheldera.practicebot.libs.bstats.json.JsonObjectBuilder$JsonObject;
import java.util.function.BiConsumer;

public abstract class CustomChart {
    private final String chartId;

    protected CustomChart(String string) {
        if (string == null) {
            throw new IllegalArgumentException("chartId must not be null");
        }
        this.chartId = string;
    }

    public JsonObjectBuilder$JsonObject getRequestJsonObject(BiConsumer<String, Throwable> biConsumer, boolean bl2) {
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        jsonObjectBuilder.appendField("chartId", this.chartId);
        try {
            JsonObjectBuilder$JsonObject jsonObjectBuilder$JsonObject = this.getChartData();
            if (jsonObjectBuilder$JsonObject == null) {
                return null;
            }
            jsonObjectBuilder.appendField("data", jsonObjectBuilder$JsonObject);
        }
        catch (Throwable throwable) {
            if (bl2) {
                biConsumer.accept("Failed to get data for custom chart with id " + this.chartId, throwable);
            }
            return null;
        }
        return jsonObjectBuilder.build();
    }

    protected abstract JsonObjectBuilder$JsonObject getChartData();
}

