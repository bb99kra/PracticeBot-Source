/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.AbstractComponentBuilder;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.TextComponent$Builder;
import nexus.libs.kyori.adventure.text.TextComponentImpl;
import org.jetbrains.annotations.NotNull;

class TextComponentImpl$BuilderImpl
extends AbstractComponentBuilder<TextComponent, TextComponent$Builder>
implements TextComponent$Builder {
    private String content = "";

    TextComponentImpl$BuilderImpl() {
    }

    TextComponentImpl$BuilderImpl(@NotNull TextComponent textComponent) {
        super(textComponent);
        this.content = textComponent.content();
    }

    @Override
    @NotNull
    public TextComponent$Builder content(@NotNull String string) {
        this.content = Objects.requireNonNull(string, "content");
        return this;
    }

    @Override
    @NotNull
    public String content() {
        return this.content;
    }

    @Override
    @NotNull
    public TextComponent build() {
        if (this.isEmpty()) {
            return Component.empty();
        }
        return TextComponentImpl.create(this.children, this.buildStyle(), this.content);
    }

    private boolean isEmpty() {
        return this.content.isEmpty() && this.children.isEmpty() && !this.hasStyle();
    }
}

