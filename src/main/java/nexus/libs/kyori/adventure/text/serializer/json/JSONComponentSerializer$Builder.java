/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.serializer.json;

import java.util.function.Consumer;
import nexus.libs.kyori.adventure.text.serializer.json.JSONComponentSerializer;
import nexus.libs.kyori.adventure.text.serializer.json.LegacyHoverEventSerializer;
import nexus.libs.kyori.option.OptionState;
import nexus.libs.kyori.option.OptionState$Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface JSONComponentSerializer$Builder {
    @NotNull
    public JSONComponentSerializer$Builder options(@NotNull OptionState var1);

    @NotNull
    public JSONComponentSerializer$Builder editOptions(@NotNull Consumer<OptionState$Builder> var1);

    @Deprecated
    @NotNull
    public JSONComponentSerializer$Builder downsampleColors();

    @NotNull
    public JSONComponentSerializer$Builder legacyHoverEventSerializer(@Nullable LegacyHoverEventSerializer var1);

    @Deprecated
    @NotNull
    public JSONComponentSerializer$Builder emitLegacyHoverEvent();

    @NotNull
    public JSONComponentSerializer build();
}

