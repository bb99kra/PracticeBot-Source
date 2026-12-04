/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.internal.properties;

import java.util.function.Function;
import nexus.libs.kyori.adventure.internal.properties.AdventureProperties$Property;
import nexus.libs.kyori.adventure.internal.properties.AdventurePropertiesImpl;
import nexus.libs.kyori.adventure.internal.properties.AdventurePropertiesImpl$Providers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class AdventurePropertiesImpl$PropertyImpl<T>
implements AdventureProperties$Property<T> {
    private final String name;
    private final Function<String, T> parser;
    @Nullable
    private final T defaultValue;
    private final boolean allowProviderDefaultOverride;
    private boolean valueCalculated;
    @Nullable
    private T value;

    AdventurePropertiesImpl$PropertyImpl(@NotNull String string, @NotNull Function<String, T> function, @Nullable T t2, boolean bl2) {
        this.name = string;
        this.parser = function;
        this.defaultValue = t2;
        this.allowProviderDefaultOverride = bl2;
    }

    @Override
    @Nullable
    public T value() {
        if (!this.valueCalculated) {
            String string = AdventurePropertiesImpl.systemPropertyName(this.name);
            String string2 = System.getProperty(string, AdventurePropertiesImpl.access$000().getProperty(this.name));
            if (string2 != null) {
                this.value = this.parser.apply(string2);
            }
            if (this.value == null) {
                this.value = this.allowProviderDefaultOverride ? AdventurePropertiesImpl$Providers.DEFAULT_PROVIDER.map(adventureProperties$DefaultOverrideProvider -> adventureProperties$DefaultOverrideProvider.overrideDefault(this, this.defaultValue)).orElse(this.defaultValue) : this.defaultValue;
            }
            this.valueCalculated = true;
        }
        return this.value;
    }

    public boolean equals(@Nullable Object object) {
        return this == object;
    }

    public int hashCode() {
        return this.name.hashCode();
    }
}

