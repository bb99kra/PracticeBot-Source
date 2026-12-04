/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option.value;

import nexus.libs.kyori.option.Option;
import nexus.libs.kyori.option.value.ValueSources$EnvironmentVariable;
import nexus.libs.kyori.option.value.ValueSources$SystemProperty;

@FunctionalInterface
public interface ValueSource {
    public static ValueSource environmentVariable() {
        return ValueSource.environmentVariable("");
    }

    public static ValueSource environmentVariable(String string) {
        return new ValueSources$EnvironmentVariable(string);
    }

    public static ValueSource systemProperty() {
        return ValueSource.systemProperty("");
    }

    public static ValueSource systemProperty(String string) {
        return new ValueSources$SystemProperty(string);
    }

    public <T> T value(Option<T> var1);
}

