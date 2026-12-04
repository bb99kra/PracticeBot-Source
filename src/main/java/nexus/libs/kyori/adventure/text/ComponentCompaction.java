/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.jetbrains.annotations.VisibleForTesting
 */
package nexus.libs.kyori.adventure.text;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.TextComponentImpl;
import nexus.libs.kyori.adventure.text.VirtualComponent;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.Style$Merge$Strategy;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.VisibleForTesting;

final class ComponentCompaction {
    @VisibleForTesting
    static final boolean SIMPLIFY_STYLE_FOR_BLANK_COMPONENTS = false;

    private ComponentCompaction() {
    }

    static Component compact(@NotNull Component component, @Nullable Style style) {
        Component component2;
        Examinable examinable;
        int n2;
        Examinable examinable2;
        int n3;
        List<Component> list = component.children();
        Component component3 = component.children(Collections.emptyList());
        if (style != null) {
            component3 = component3.style(component.style().unmerge(style));
        }
        if ((n3 = list.size()) == 0) {
            if (ComponentCompaction.isBlank(component3)) {
                component3 = component3.style(ComponentCompaction.simplifyStyleForBlank(component3.style(), style));
            }
            return component3;
        }
        if (n3 == 1 && ComponentCompaction.isText(component3) && (examinable2 = (TextComponent)component3).content().isEmpty()) {
            Component component4 = list.get(0);
            return component4.style(component4.style().merge(component3.style(), Style$Merge$Strategy.IF_ABSENT_ON_TARGET)).compact();
        }
        examinable2 = component3.style();
        if (style != null) {
            examinable2 = examinable2.merge(style, Style$Merge$Strategy.IF_ABSENT_ON_TARGET);
        }
        ArrayList<Component> arrayList = new ArrayList<Component>(list.size());
        for (n2 = 0; n2 < list.size(); ++n2) {
            examinable = list.get(n2);
            if ((examinable = ComponentCompaction.compact((Component)examinable, (Style)examinable2)).children().isEmpty() && ComponentCompaction.isText((Component)examinable) && (component2 = (TextComponent)examinable).content().isEmpty()) continue;
            arrayList.add((Component)examinable);
        }
        if (ComponentCompaction.isText(component3)) {
            while (!arrayList.isEmpty()) {
                Component component5 = (Component)arrayList.get(0);
                examinable = component5.style().merge((Style)examinable2, Style$Merge$Strategy.IF_ABSENT_ON_TARGET);
                if (!ComponentCompaction.isText(component5) || !Objects.equals(examinable, examinable2)) break;
                component3 = ComponentCompaction.joinText((TextComponent)component3, (TextComponent)component5);
                arrayList.remove(0);
                arrayList.addAll(0, component5.children());
            }
        }
        n2 = 0;
        while (n2 + 1 < arrayList.size()) {
            Style style2;
            Style style3;
            examinable = (Component)arrayList.get(n2);
            component2 = (Component)arrayList.get(n2 + 1);
            if (examinable.children().isEmpty() && ComponentCompaction.isText((Component)examinable) && ComponentCompaction.isText(component2) && (style3 = examinable.style().merge((Style)examinable2, Style$Merge$Strategy.IF_ABSENT_ON_TARGET)).equals(style2 = component2.style().merge((Style)examinable2, Style$Merge$Strategy.IF_ABSENT_ON_TARGET))) {
                TextComponent textComponent = ComponentCompaction.joinText((TextComponent)examinable, (TextComponent)component2);
                arrayList.set(n2, textComponent);
                arrayList.remove(n2 + 1);
                continue;
            }
            ++n2;
        }
        if (arrayList.isEmpty() && ComponentCompaction.isBlank(component3)) {
            component3 = component3.style(ComponentCompaction.simplifyStyleForBlank(component3.style(), style));
        }
        return component3.children(arrayList);
    }

    private static boolean isBlank(Component component) {
        if (ComponentCompaction.isText(component)) {
            TextComponent textComponent = (TextComponent)component;
            String string = textComponent.content();
            for (int i2 = 0; i2 < string.length(); ++i2) {
                char c2 = string.charAt(i2);
                if (c2 == ' ') continue;
                return false;
            }
            return true;
        }
        return false;
    }

    @NotNull
    private static Style simplifyStyleForBlank(@NotNull Style style, @Nullable Style style2) {
        return style;
    }

    private static TextComponent joinText(TextComponent textComponent, TextComponent textComponent2) {
        return TextComponentImpl.create(textComponent2.children(), textComponent.style(), textComponent.content() + textComponent2.content());
    }

    private static boolean isText(Component component) {
        return component instanceof TextComponent && !(component instanceof VirtualComponent);
    }
}

