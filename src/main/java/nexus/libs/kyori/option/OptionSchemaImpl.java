/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.option;

import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import nexus.libs.kyori.option.Option;
import nexus.libs.kyori.option.OptionSchema;
import nexus.libs.kyori.option.OptionState;
import nexus.libs.kyori.option.OptionState$Builder;
import nexus.libs.kyori.option.OptionState$VersionedBuilder;
import nexus.libs.kyori.option.OptionStateImpl;
import nexus.libs.kyori.option.OptionStateImpl$BuilderImpl;
import nexus.libs.kyori.option.OptionStateImpl$VersionedBuilderImpl;

final class OptionSchemaImpl
implements OptionSchema {
    final OptionState emptyState;
    final ConcurrentMap<String, Option<?>> options = new ConcurrentHashMap();

    OptionSchemaImpl(OptionSchemaImpl optionSchemaImpl) {
        if (optionSchemaImpl != null) {
            this.options.putAll(optionSchemaImpl.options);
        }
        this.emptyState = new OptionStateImpl(this, new IdentityHashMap());
    }

    @Override
    public Set<Option<?>> knownOptions() {
        return Collections.unmodifiableSet(new HashSet(this.options.values()));
    }

    @Override
    public boolean has(Option<?> option) {
        Option option2 = (Option)this.options.get(option.id());
        return option2 != null && option2.equals(option);
    }

    @Override
    public OptionState$Builder stateBuilder() {
        return new OptionStateImpl$BuilderImpl(this);
    }

    @Override
    public OptionState$VersionedBuilder versionedStateBuilder() {
        return new OptionStateImpl$VersionedBuilderImpl(this);
    }

    @Override
    public OptionState emptyState() {
        return this.emptyState;
    }

    public String toString() {
        return "OptionSchemaImpl{options=" + this.options + '}';
    }
}

