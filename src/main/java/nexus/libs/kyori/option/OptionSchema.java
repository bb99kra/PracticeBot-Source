/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 */
package nexus.libs.kyori.option;

import java.util.Objects;
import java.util.Set;
import nexus.libs.kyori.option.Option;
import nexus.libs.kyori.option.OptionSchema$Mutable;
import nexus.libs.kyori.option.OptionSchemaImpl;
import nexus.libs.kyori.option.OptionSchemaImpl$Instances;
import nexus.libs.kyori.option.OptionSchemaImpl$MutableImpl;
import nexus.libs.kyori.option.OptionState;
import nexus.libs.kyori.option.OptionState$Builder;
import nexus.libs.kyori.option.OptionState$VersionedBuilder;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.NonExtendable
public interface OptionSchema {
    public static OptionSchema$Mutable globalSchema() {
        return OptionSchemaImpl$Instances.GLOBAL;
    }

    public static OptionSchema$Mutable childSchema(OptionSchema optionSchema) {
        OptionSchemaImpl optionSchemaImpl = optionSchema instanceof OptionSchemaImpl$MutableImpl ? (OptionSchemaImpl)((OptionSchema$Mutable)optionSchema).frozenView() : (OptionSchemaImpl)optionSchema;
        return new OptionSchemaImpl$MutableImpl(new OptionSchemaImpl(Objects.requireNonNull(optionSchemaImpl, "impl")));
    }

    public static OptionSchema$Mutable emptySchema() {
        return new OptionSchemaImpl$MutableImpl(new OptionSchemaImpl(null));
    }

    public Set<Option<?>> knownOptions();

    public boolean has(Option<?> var1);

    public OptionState$Builder stateBuilder();

    public OptionState$VersionedBuilder versionedStateBuilder();

    public OptionState emptyState();
}

