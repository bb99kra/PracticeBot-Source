/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.function.Consumer;
import nexus.libs.kyori.option.OptionSchema;
import nexus.libs.kyori.option.OptionState;
import nexus.libs.kyori.option.OptionState$Builder;
import nexus.libs.kyori.option.OptionState$Versioned;
import nexus.libs.kyori.option.OptionState$VersionedBuilder;
import nexus.libs.kyori.option.OptionStateImpl$BuilderImpl;
import nexus.libs.kyori.option.OptionStateImpl$VersionedImpl;

final class OptionStateImpl$VersionedBuilderImpl
implements OptionState$VersionedBuilder {
    private final OptionSchema schema;
    private final Map<Integer, OptionStateImpl$BuilderImpl> builders = new TreeMap<Integer, OptionStateImpl$BuilderImpl>();

    OptionStateImpl$VersionedBuilderImpl(OptionSchema optionSchema) {
        this.schema = optionSchema;
    }

    @Override
    public OptionState$Versioned build() {
        if (this.builders.isEmpty()) {
            return new OptionStateImpl$VersionedImpl(this.schema, Collections.emptySortedMap(), 0, this.schema.emptyState());
        }
        TreeMap<Integer, OptionState> treeMap = new TreeMap<Integer, OptionState>();
        for (Map.Entry<Integer, OptionStateImpl$BuilderImpl> entry : this.builders.entrySet()) {
            treeMap.put(entry.getKey(), entry.getValue().build());
        }
        return new OptionStateImpl$VersionedImpl(this.schema, treeMap, (Integer)treeMap.lastKey(), OptionStateImpl$VersionedImpl.flattened(this.schema, treeMap, (Integer)treeMap.lastKey()));
    }

    @Override
    public OptionState$VersionedBuilder version(int n3, Consumer<OptionState$Builder> consumer) {
        Objects.requireNonNull(consumer, "versionBuilder").accept(this.builders.computeIfAbsent(n3, n2 -> new OptionStateImpl$BuilderImpl(this.schema)));
        return this;
    }
}

