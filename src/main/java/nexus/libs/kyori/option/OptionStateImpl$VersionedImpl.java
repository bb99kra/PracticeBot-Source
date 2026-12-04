/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;
import nexus.libs.kyori.option.Option;
import nexus.libs.kyori.option.OptionSchema;
import nexus.libs.kyori.option.OptionState;
import nexus.libs.kyori.option.OptionState$Builder;
import nexus.libs.kyori.option.OptionState$Versioned;

final class OptionStateImpl$VersionedImpl
implements OptionState$Versioned {
    private final OptionSchema schema;
    private final SortedMap<Integer, OptionState> sets;
    private final int targetVersion;
    private final OptionState filtered;

    OptionStateImpl$VersionedImpl(OptionSchema optionSchema, SortedMap<Integer, OptionState> sortedMap, int n2, OptionState optionState) {
        this.schema = optionSchema;
        this.sets = sortedMap;
        this.targetVersion = n2;
        this.filtered = optionState;
    }

    @Override
    public OptionSchema schema() {
        return this.schema;
    }

    @Override
    public boolean has(Option<?> option) {
        return this.filtered.has(option);
    }

    @Override
    public <V> V value(Option<V> option) {
        return this.filtered.value(option);
    }

    @Override
    public Map<Integer, OptionState> childStates() {
        return Collections.unmodifiableSortedMap(this.sets.headMap(this.targetVersion + 1));
    }

    @Override
    public OptionState$Versioned at(int n2) {
        return new OptionStateImpl$VersionedImpl(this.schema, this.sets, n2, OptionStateImpl$VersionedImpl.flattened(this.schema, this.sets, n2));
    }

    public static OptionState flattened(OptionSchema optionSchema, SortedMap<Integer, OptionState> sortedMap, int n2) {
        SortedMap<Integer, OptionState> sortedMap2 = sortedMap.headMap(n2 + 1);
        OptionState$Builder optionState$Builder = optionSchema.stateBuilder();
        for (OptionState optionState : sortedMap2.values()) {
            optionState$Builder.values(optionState);
        }
        return optionState$Builder.build();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        OptionStateImpl$VersionedImpl optionStateImpl$VersionedImpl = (OptionStateImpl$VersionedImpl)object;
        return this.targetVersion == optionStateImpl$VersionedImpl.targetVersion && Objects.equals(this.schema, optionStateImpl$VersionedImpl.schema) && Objects.equals(this.sets, optionStateImpl$VersionedImpl.sets) && Objects.equals(this.filtered, optionStateImpl$VersionedImpl.filtered);
    }

    public int hashCode() {
        return Objects.hash(this.schema, this.sets, this.targetVersion, this.filtered);
    }

    public String toString() {
        return this.getClass().getSimpleName() + "{schema=" + this.schema + ", sets=" + this.sets + ", targetVersion=" + this.targetVersion + ", filtered=" + this.filtered + '}';
    }

    static /* synthetic */ OptionState access$100(OptionStateImpl$VersionedImpl optionStateImpl$VersionedImpl) {
        return optionStateImpl$VersionedImpl.filtered;
    }
}

