/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.internal.serializer;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.ClaimConsumer;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.Emitable;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.SerializableResolver;
import nexus.libs.kyori.adventure.text.minimessage.internal.serializer.StyleClaim;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface SerializableResolver$Single
extends SerializableResolver {
    @Override
    default public void handle(@NotNull Component component, @NotNull ClaimConsumer claimConsumer) {
        Emitable emitable;
        StyleClaim<?> styleClaim = this.claimStyle();
        if (styleClaim != null && !claimConsumer.styleClaimed(styleClaim.claimKey()) && (emitable = styleClaim.apply(component.style())) != null) {
            claimConsumer.style(styleClaim.claimKey(), emitable);
        }
        if (!claimConsumer.componentClaimed() && (emitable = this.claimComponent(component)) != null) {
            claimConsumer.component(emitable);
        }
    }

    @Nullable
    default public StyleClaim<?> claimStyle() {
        return null;
    }

    @Nullable
    default public Emitable claimComponent(@NotNull Component component) {
        return null;
    }
}

