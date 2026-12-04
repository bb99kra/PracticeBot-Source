/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.translation;

import java.text.MessageFormat;
import java.util.Locale;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.translation.AbstractTranslationStore;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ComponentTranslationStore
extends AbstractTranslationStore<Component> {
    ComponentTranslationStore(@NotNull Key key) {
        super(key);
    }

    @Override
    @Nullable
    public MessageFormat translate(@NotNull String string, @NotNull Locale locale) {
        return null;
    }

    @Override
    @Nullable
    public Component translate(@NotNull TranslatableComponent translatableComponent, @NotNull Locale locale) {
        Component component = (Component)this.translationValue(translatableComponent.key(), locale);
        if (component == null) {
            return null;
        }
        return component.append(translatableComponent.children());
    }
}

