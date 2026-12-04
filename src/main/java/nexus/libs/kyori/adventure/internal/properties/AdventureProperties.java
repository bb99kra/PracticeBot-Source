/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.internal.properties;

import java.util.function.Function;
import nexus.libs.kyori.adventure.internal.properties.AdventureProperties$Property;
import nexus.libs.kyori.adventure.internal.properties.AdventurePropertiesImpl;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.Internal
public final class AdventureProperties {
    public static final AdventureProperties$Property<Boolean> DEBUG = AdventureProperties.property("debug", Boolean::parseBoolean, false);
    public static final AdventureProperties$Property<String> DEFAULT_TRANSLATION_LOCALE = AdventureProperties.property("defaultTranslationLocale", Function.identity(), null);
    public static final AdventureProperties$Property<Boolean> SERVICE_LOAD_FAILURES_ARE_FATAL = AdventureProperties.property("serviceLoadFailuresAreFatal", Boolean::parseBoolean, Boolean.TRUE, false);
    public static final AdventureProperties$Property<Boolean> TEXT_WARN_WHEN_LEGACY_FORMATTING_DETECTED = AdventureProperties.property("text.warnWhenLegacyFormattingDetected", Boolean::parseBoolean, Boolean.FALSE);
    public static final AdventureProperties$Property<Integer> DEFAULT_FLATTENER_NESTING_LIMIT = AdventureProperties.property("defaultFlattenerNestingLimit", Integer::parseInt, -1);

    private AdventureProperties() {
    }

    @NotNull
    public static <T> AdventureProperties$Property<T> property(@NotNull String string, @NotNull Function<String, T> function, @Nullable T t2) {
        return AdventureProperties.property(string, function, t2, true);
    }

    @NotNull
    public static <T> AdventureProperties$Property<T> property(@NotNull String string, @NotNull Function<String, T> function, @Nullable T t2, boolean bl2) {
        return AdventurePropertiesImpl.property(string, function, t2, bl2);
    }
}

