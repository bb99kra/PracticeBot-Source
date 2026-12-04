/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.TranslationArgumentImpl;
import nexus.libs.kyori.adventure.text.TranslationArgumentLike;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface TranslationArgument
extends TranslationArgumentLike,
Examinable {
    @NotNull
    public static TranslationArgument bool(boolean bl2) {
        return new TranslationArgumentImpl(bl2);
    }

    @NotNull
    public static TranslationArgument numeric(@NotNull Number number) {
        return new TranslationArgumentImpl(Objects.requireNonNull(number, "value"));
    }

    @NotNull
    public static TranslationArgument component(@NotNull ComponentLike componentLike) {
        if (componentLike instanceof TranslationArgumentLike) {
            return ((TranslationArgumentLike)componentLike).asTranslationArgument();
        }
        return new TranslationArgumentImpl(Objects.requireNonNull(Objects.requireNonNull(componentLike, "value").asComponent(), "value.asComponent()"));
    }

    @NotNull
    public Object value();

    @Override
    @NotNull
    default public TranslationArgument asTranslationArgument() {
        return this;
    }
}

