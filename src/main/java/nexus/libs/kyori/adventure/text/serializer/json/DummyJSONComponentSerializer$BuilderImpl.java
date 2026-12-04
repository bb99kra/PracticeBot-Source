/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.serializer.json;

import java.util.function.Consumer;
import nexus.libs.kyori.adventure.text.serializer.json.DummyJSONComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer$Builder;
import nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer;
import nexus.libs.kyori.option.OptionState;
import nexus.libs.kyori.option.OptionState$Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class DummyJSONComponentSerializer$BuilderImpl
implements JSONComponentSerializer$Builder {
    DummyJSONComponentSerializer$BuilderImpl() {
    }

    @Override
    @NotNull
    public JSONComponentSerializer$Builder options(@NotNull OptionState optionState) {
        return this;
    }

    @Override
    @NotNull
    public JSONComponentSerializer$Builder editOptions(@NotNull Consumer<OptionState$Builder> consumer) {
        return this;
    }

    @Override
    @Deprecated
    @NotNull
    public JSONComponentSerializer$Builder downsampleColors() {
        return this;
    }

    @Override
    @NotNull
    public JSONComponentSerializer$Builder legacyHoverEventSerializer(@Nullable LegacyHoverEventSerializer legacyHoverEventSerializer) {
        return this;
    }

    @Override
    @Deprecated
    @NotNull
    public JSONComponentSerializer$Builder emitLegacyHoverEvent() {
        return this;
    }

    @Override
    @NotNull
    public JSONComponentSerializer build() {
        return DummyJSONComponentSerializer.INSTANCE;
    }
}

