/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import java.util.function.Consumer;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.LegacyHoverEventSerializer;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer$Builder;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions$HoverEventValueMode;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import nexus.libs.kyori.option.OptionState;
import nexus.libs.kyori.option.OptionState$Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface GsonComponentSerializer$Builder
extends AbstractBuilder<GsonComponentSerializer>,
JSONComponentSerializer$Builder,
Buildable$Builder<GsonComponentSerializer> {
    @Override
    @NotNull
    public GsonComponentSerializer$Builder options(@NotNull OptionState var1);

    @Override
    @NotNull
    public GsonComponentSerializer$Builder editOptions(@NotNull Consumer<OptionState$Builder> var1);

    @Override
    @Deprecated
    @NotNull
    default public GsonComponentSerializer$Builder downsampleColors() {
        return this.editOptions(optionState$Builder -> optionState$Builder.value(JSONOptions.EMIT_RGB, false));
    }

    @Deprecated
    @NotNull
    default public GsonComponentSerializer$Builder legacyHoverEventSerializer(@Nullable LegacyHoverEventSerializer legacyHoverEventSerializer) {
        return this.legacyHoverEventSerializer((nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer)legacyHoverEventSerializer);
    }

    @Override
    @NotNull
    public GsonComponentSerializer$Builder legacyHoverEventSerializer(nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer var1);

    @Override
    @Deprecated
    @NotNull
    default public GsonComponentSerializer$Builder emitLegacyHoverEvent() {
        return this.editOptions(optionState$Builder -> optionState$Builder.value(JSONOptions.EMIT_HOVER_EVENT_TYPE, JSONOptions$HoverEventValueMode.ALL));
    }

    @Override
    @NotNull
    public GsonComponentSerializer build();
}

