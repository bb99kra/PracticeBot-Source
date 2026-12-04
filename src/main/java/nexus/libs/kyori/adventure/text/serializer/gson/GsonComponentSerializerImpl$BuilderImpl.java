/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.serializer.gson;

import java.util.Objects;
import java.util.function.Consumer;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializer$Builder;
import nexus.libs.kyori.adventure.text.serializer.gson.GsonComponentSerializerImpl;
import nexus.libs.kyori.adventure.text.serializer.json.JSONOptions;
import nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer;
import nexus.libs.kyori.option.OptionState;
import nexus.libs.kyori.option.OptionState$Builder;
import org.jetbrains.annotations.NotNull;

final class GsonComponentSerializerImpl$BuilderImpl
implements GsonComponentSerializer$Builder {
    private OptionState flags = JSONOptions.byDataVersion();
    private LegacyHoverEventSerializer legacyHoverSerializer;

    GsonComponentSerializerImpl$BuilderImpl() {
        GsonComponentSerializerImpl.BUILDER.accept(this);
    }

    GsonComponentSerializerImpl$BuilderImpl(GsonComponentSerializerImpl gsonComponentSerializerImpl) {
        this();
        this.flags = GsonComponentSerializerImpl.access$100(gsonComponentSerializerImpl);
        this.legacyHoverSerializer = GsonComponentSerializerImpl.access$200(gsonComponentSerializerImpl);
    }

    @Override
    @NotNull
    public GsonComponentSerializer$Builder options(@NotNull OptionState optionState) {
        this.flags = Objects.requireNonNull(optionState, "flags");
        return this;
    }

    @Override
    @NotNull
    public GsonComponentSerializer$Builder editOptions(@NotNull Consumer<OptionState$Builder> consumer) {
        OptionState$Builder optionState$Builder = JSONOptions.schema().stateBuilder().values(this.flags);
        Objects.requireNonNull(consumer, "flagEditor").accept(optionState$Builder);
        this.flags = optionState$Builder.build();
        return this;
    }

    @Override
    @NotNull
    public GsonComponentSerializer$Builder legacyHoverEventSerializer(LegacyHoverEventSerializer legacyHoverEventSerializer) {
        this.legacyHoverSerializer = legacyHoverEventSerializer;
        return this;
    }

    @Override
    @NotNull
    public GsonComponentSerializer build() {
        return new GsonComponentSerializerImpl(this.flags, this.legacyHoverSerializer);
    }
}

