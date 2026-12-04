/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.format;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.event.ClickEvent;
import nexus.libs.kyori.adventure.text.event.HoverEvent;
import nexus.libs.kyori.adventure.text.event.HoverEventSource;
import nexus.libs.kyori.adventure.text.format.Style$Builder;
import nexus.libs.kyori.adventure.text.format.Style$Merge;
import nexus.libs.kyori.adventure.text.format.Style$Merge$Strategy;
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import nexus.libs.kyori.adventure.text.format.StyleGetter;
import nexus.libs.kyori.adventure.text.format.StyleImpl;
import nexus.libs.kyori.adventure.text.format.StyleImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.format.StyleSetter;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;
import nexus.libs.kyori.adventure.util.Buildable;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Style
extends StyleGetter,
StyleSetter<Style>,
Buildable<Style, Style$Builder>,
Examinable {
    public static final Key DEFAULT_FONT = Key.key("default");

    @NotNull
    public static Style empty() {
        return StyleImpl.EMPTY;
    }

    @NotNull
    public static Style$Builder style() {
        return new StyleImpl$BuilderImpl();
    }

    @NotNull
    public static Style style(@NotNull Consumer<Style$Builder> consumer) {
        return (Style)AbstractBuilder.configureAndBuild(Style.style(), consumer);
    }

    @NotNull
    public static Style style(@Nullable TextColor textColor) {
        return Style.empty().color(textColor);
    }

    @NotNull
    public static Style style(@NotNull TextDecoration textDecoration) {
        return Style.style().decoration(textDecoration, true).build();
    }

    @NotNull
    public static Style style(@Nullable TextColor textColor, TextDecoration ... textDecorationArray) {
        Style$Builder style$Builder = Style.style();
        style$Builder.color(textColor);
        style$Builder.decorate(textDecorationArray);
        return style$Builder.build();
    }

    @NotNull
    public static Style style(@Nullable TextColor textColor, Set<TextDecoration> set) {
        Style$Builder style$Builder = Style.style();
        style$Builder.color(textColor);
        if (!set.isEmpty()) {
            for (TextDecoration textDecoration : set) {
                style$Builder.decoration(textDecoration, true);
            }
        }
        return style$Builder.build();
    }

    @NotNull
    public static Style style(StyleBuilderApplicable ... styleBuilderApplicableArray) {
        int n2 = styleBuilderApplicableArray.length;
        if (n2 == 0) {
            return Style.empty();
        }
        Style$Builder style$Builder = Style.style();
        for (int i2 = 0; i2 < n2; ++i2) {
            StyleBuilderApplicable styleBuilderApplicable = styleBuilderApplicableArray[i2];
            if (styleBuilderApplicable == null) continue;
            styleBuilderApplicable.styleApply(style$Builder);
        }
        return style$Builder.build();
    }

    @NotNull
    public static Style style(@NotNull Iterable<? extends StyleBuilderApplicable> iterable) {
        Style$Builder style$Builder = Style.style();
        for (StyleBuilderApplicable styleBuilderApplicable : iterable) {
            styleBuilderApplicable.styleApply(style$Builder);
        }
        return style$Builder.build();
    }

    @NotNull
    default public Style edit(@NotNull Consumer<Style$Builder> consumer) {
        return this.edit(consumer, Style$Merge$Strategy.ALWAYS);
    }

    @NotNull
    default public Style edit(@NotNull Consumer<Style$Builder> consumer, Style$Merge$Strategy style$Merge$Strategy) {
        return Style.style((Style$Builder style$Builder) -> {
            if (style$Merge$Strategy == Style$Merge$Strategy.ALWAYS) {
                style$Builder.merge(this, style$Merge$Strategy);
            }
            consumer.accept((Style$Builder)style$Builder);
            if (style$Merge$Strategy == Style$Merge$Strategy.IF_ABSENT_ON_TARGET) {
                style$Builder.merge(this, style$Merge$Strategy);
            }
        });
    }

    @Override
    @Nullable
    public Key font();

    @Override
    @NotNull
    public Style font(@Nullable Key var1);

    @Override
    @Nullable
    public TextColor color();

    @Override
    @NotNull
    public Style color(@Nullable TextColor var1);

    @Override
    @NotNull
    public Style colorIfAbsent(@Nullable TextColor var1);

    @Override
    default public boolean hasDecoration(@NotNull TextDecoration textDecoration) {
        return StyleGetter.super.hasDecoration(textDecoration);
    }

    @Override
    public TextDecoration$State decoration(@NotNull TextDecoration var1);

    @Override
    @NotNull
    default public Style decorate(@NotNull TextDecoration textDecoration) {
        return (Style)StyleSetter.super.decorate(textDecoration);
    }

    @Override
    @NotNull
    default public Style decoration(@NotNull TextDecoration textDecoration, boolean bl2) {
        return (Style)StyleSetter.super.decoration(textDecoration, bl2);
    }

    @Override
    @NotNull
    public Style decoration(@NotNull TextDecoration var1, TextDecoration$State var2);

    @Override
    @NotNull
    public Style decorationIfAbsent(@NotNull TextDecoration var1, TextDecoration$State var2);

    @Override
    @NotNull
    default public Map<TextDecoration, TextDecoration$State> decorations() {
        return StyleGetter.super.decorations();
    }

    @Override
    @NotNull
    public Style decorations(@NotNull Map<TextDecoration, TextDecoration$State> var1);

    @Override
    @Nullable
    public ClickEvent clickEvent();

    @Override
    @NotNull
    public Style clickEvent(@Nullable ClickEvent var1);

    @Override
    @Nullable
    public HoverEvent<?> hoverEvent();

    @Override
    @NotNull
    public Style hoverEvent(@Nullable HoverEventSource<?> var1);

    @Override
    @Nullable
    public String insertion();

    @Override
    @NotNull
    public Style insertion(@Nullable String var1);

    @NotNull
    default public Style merge(@NotNull Style style) {
        return this.merge(style, Style$Merge.all());
    }

    @NotNull
    default public Style merge(@NotNull Style style, Style$Merge$Strategy style$Merge$Strategy) {
        return this.merge(style, style$Merge$Strategy, Style$Merge.all());
    }

    @NotNull
    default public Style merge(@NotNull Style style, @NotNull Style$Merge style$Merge) {
        return this.merge(style, Collections.singleton(style$Merge));
    }

    @NotNull
    default public Style merge(@NotNull Style style, Style$Merge$Strategy style$Merge$Strategy, @NotNull Style$Merge style$Merge) {
        return this.merge(style, style$Merge$Strategy, Collections.singleton(style$Merge));
    }

    @NotNull
    default public Style merge(@NotNull Style style, Style$Merge ... style$MergeArray) {
        return this.merge(style, Style$Merge.merges(style$MergeArray));
    }

    @NotNull
    default public Style merge(@NotNull Style style, Style$Merge$Strategy style$Merge$Strategy, Style$Merge ... style$MergeArray) {
        return this.merge(style, style$Merge$Strategy, Style$Merge.merges(style$MergeArray));
    }

    @NotNull
    default public Style merge(@NotNull Style style, @NotNull Set<Style$Merge> set) {
        return this.merge(style, Style$Merge$Strategy.ALWAYS, set);
    }

    @NotNull
    public Style merge(@NotNull Style var1, Style$Merge$Strategy var2, @NotNull Set<Style$Merge> var3);

    @NotNull
    public Style unmerge(@NotNull Style var1);

    public boolean isEmpty();

    @Override
    @NotNull
    public Style$Builder toBuilder();
}

