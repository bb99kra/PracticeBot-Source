/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option.value;

import nexus.libs.kyori.option.value.ValueSource;
import nexus.libs.kyori.option.value.ValueSources$EnvironmentVariable;
import nexus.libs.kyori.option.value.ValueSources$SystemProperty;

final class ValueSources {
    static final ValueSource ENVIRONMENT = new ValueSources$EnvironmentVariable("");
    static final ValueSource SYSTEM_PROPERTIES = new ValueSources$SystemProperty("");

    private ValueSources() {
    }
}

