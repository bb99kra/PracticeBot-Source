/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import java.time.temporal.TemporalAmount;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.text.event.ClickCallback$Options;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface ClickCallback$Options$Builder
extends AbstractBuilder<ClickCallback.Options> {
    @NotNull
    public ClickCallback$Options$Builder uses(int var1);

    @NotNull
    public ClickCallback$Options$Builder lifetime(@NotNull TemporalAmount var1);
}

