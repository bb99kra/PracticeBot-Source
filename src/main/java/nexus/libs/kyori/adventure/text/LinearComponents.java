/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentBuilderApplicable;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.TextComponentImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.Style$Builder;
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import org.jetbrains.annotations.NotNull;

public final class LinearComponents {
    private LinearComponents() {
    }

    @NotNull
    public static Component linear(ComponentBuilderApplicable ... componentBuilderApplicableArray) {
        int n2;
        int n3 = componentBuilderApplicableArray.length;
        if (n3 == 0) {
            return Component.empty();
        }
        if (n3 == 1) {
            ComponentBuilderApplicable componentBuilderApplicable = componentBuilderApplicableArray[0];
            if (componentBuilderApplicable instanceof ComponentLike) {
                return ((ComponentLike)((Object)componentBuilderApplicable)).asComponent();
            }
            throw LinearComponents.nothingComponentLike();
        }
        TextComponentImpl$BuilderImpl textComponentImpl$BuilderImpl = new TextComponentImpl$BuilderImpl();
        Style$Builder style$Builder = null;
        for (n2 = 0; n2 < n3; ++n2) {
            ComponentBuilderApplicable componentBuilderApplicable = componentBuilderApplicableArray[n2];
            if (componentBuilderApplicable instanceof StyleBuilderApplicable) {
                if (style$Builder == null) {
                    style$Builder = Style.style();
                }
                style$Builder.apply((StyleBuilderApplicable)componentBuilderApplicable);
                continue;
            }
            if (style$Builder != null && componentBuilderApplicable instanceof ComponentLike) {
                textComponentImpl$BuilderImpl.applicableApply(((ComponentLike)((Object)componentBuilderApplicable)).asComponent().style(style$Builder));
                continue;
            }
            textComponentImpl$BuilderImpl.applicableApply(componentBuilderApplicable);
        }
        n2 = textComponentImpl$BuilderImpl.children.size();
        if (n2 == 0) {
            throw LinearComponents.nothingComponentLike();
        }
        if (n2 == 1 && !textComponentImpl$BuilderImpl.hasStyle()) {
            return (Component)textComponentImpl$BuilderImpl.children.get(0);
        }
        return textComponentImpl$BuilderImpl.build();
    }

    private static IllegalStateException nothingComponentLike() {
        return new IllegalStateException("Cannot build component linearly - nothing component-like was given");
    }
}

