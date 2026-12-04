/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.renderer;

import java.text.MessageFormat;
import java.util.Locale;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer;
import nexus.libs.kyori.adventure.translation.Translator;
import nexus.libs.kyori.adventure.util.TriState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class TranslatableComponentRenderer$1
extends TranslatableComponentRenderer<Locale> {
    final /* synthetic */ Translator val$source;

    TranslatableComponentRenderer$1(Translator translator) {
        this.val$source = translator;
    }

    @Override
    @Nullable
    protected MessageFormat translate(@NotNull String string, @NotNull Locale locale) {
        return this.val$source.translate(string, locale);
    }

    @Override
    @NotNull
    protected Component renderTranslatableInner(@NotNull TranslatableComponent translatableComponent, @NotNull Locale locale) {
        TriState triState = this.val$source.hasAnyTranslations();
        if (triState == TriState.FALSE) {
            return translatableComponent;
        }
        Component component = this.val$source.canTranslate(translatableComponent.key(), locale) ? this.val$source.translate(translatableComponent, locale) : null;
        return component != null ? this.render(component, locale) : super.renderTranslatableInner(translatableComponent, locale);
    }
}

