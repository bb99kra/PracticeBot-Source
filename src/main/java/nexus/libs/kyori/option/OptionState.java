/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 */
package nexus.libs.kyori.option;

import nexus.libs.kyori.option.Option;
import nexus.libs.kyori.option.OptionSchema;
import nexus.libs.kyori.option.OptionState$Builder;
import nexus.libs.kyori.option.OptionState$VersionedBuilder;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface OptionState {
    @Deprecated
    public static OptionState emptyOptionState() {
        return OptionSchema.globalSchema().emptyState();
    }

    @Deprecated
    public static OptionState$Builder optionState() {
        return OptionSchema.globalSchema().stateBuilder();
    }

    @Deprecated
    public static OptionState$VersionedBuilder versionedOptionState() {
        return OptionSchema.globalSchema().versionedStateBuilder();
    }

    public OptionSchema schema();

    public boolean has(Option<?> var1);

    public <V> V value(Option<V> var1);
}

