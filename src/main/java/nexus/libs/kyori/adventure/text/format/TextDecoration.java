/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.format;

import nexus.libs.kyori.adventure.text.format.Style$Builder;
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;
import nexus.libs.kyori.adventure.text.format.TextDecorationAndState;
import nexus.libs.kyori.adventure.text.format.TextDecorationAndStateImpl;
import nexus.libs.kyori.adventure.text.format.TextFormat;
import nexus.libs.kyori.adventure.util.Index;
import nexus.libs.kyori.adventure.util.TriState;
import org.jetbrains.annotations.NotNull;

public enum TextDecoration implements StyleBuilderApplicable,
TextFormat
{
    OBFUSCATED("obfuscated"),
    BOLD("bold"),
    STRIKETHROUGH("strikethrough"),
    UNDERLINED("underlined"),
    ITALIC("italic");

    public static final Index<String, TextDecoration> NAMES;
    private final String name;

    private TextDecoration(String string2) {
        this.name = string2;
    }

    @Deprecated
    @NotNull
    public final TextDecorationAndState as(boolean bl2) {
        return this.withState(bl2);
    }

    @Deprecated
    @NotNull
    public final TextDecorationAndState as(@NotNull TextDecoration$State textDecoration$State) {
        return this.withState(textDecoration$State);
    }

    @NotNull
    public final TextDecorationAndState withState(boolean bl2) {
        return new TextDecorationAndStateImpl(this, TextDecoration$State.byBoolean(bl2));
    }

    @NotNull
    public final TextDecorationAndState withState(@NotNull TextDecoration$State textDecoration$State) {
        return new TextDecorationAndStateImpl(this, textDecoration$State);
    }

    @NotNull
    public final TextDecorationAndState withState(@NotNull TriState triState) {
        return new TextDecorationAndStateImpl(this, TextDecoration$State.byTriState(triState));
    }

    @Override
    public void styleApply(Style$Builder style$Builder) {
        style$Builder.decorate(this);
    }

    @NotNull
    public String toString() {
        return this.name;
    }

    static {
        NAMES = Index.create(TextDecoration.class, textDecoration -> textDecoration.name);
    }
}

