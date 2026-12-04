/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.PatternReplacementResult;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.TextComponent$Builder;
import nexus.libs.kyori.adventure.text.TextReplacementRenderer$State;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.TranslationArgument;
import nexus.libs.kyori.adventure.text.event.HoverEvent;
import nexus.libs.kyori.adventure.text.event.HoverEventSource;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.Style$Builder;
import nexus.libs.kyori.adventure.text.format.Style$Merge$Strategy;
import nexus.libs.kyori.adventure.text.format.StyleSetter;
import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import org.jetbrains.annotations.NotNull;

final class TextReplacementRenderer
implements ComponentRenderer<TextReplacementRenderer$State> {
    static final TextReplacementRenderer INSTANCE = new TextReplacementRenderer();

    private TextReplacementRenderer() {
    }

    @Override
    @NotNull
    public Component render(@NotNull Component component, @NotNull TextReplacementRenderer$State textReplacementRenderer$State) {
        ComponentLike componentLike;
        Object object;
        int n2;
        ArrayList<TranslationArgument> arrayList;
        HoverEvent<?> hoverEvent;
        if (!textReplacementRenderer$State.running) {
            return component;
        }
        boolean bl2 = textReplacementRenderer$State.firstMatch;
        textReplacementRenderer$State.firstMatch = true;
        List<Component> list = component.children();
        int n3 = list.size();
        StyleSetter<Style> styleSetter = component.style();
        ArrayList<TextComponent> arrayList2 = null;
        Component component2 = component;
        if (component instanceof TextComponent) {
            hoverEvent = ((TextComponent)component).content();
            arrayList = textReplacementRenderer$State.pattern.matcher((CharSequence)((Object)hoverEvent));
            n2 = 0;
            while (((Matcher)((Object)arrayList)).find()) {
                if ((object = textReplacementRenderer$State.continuer.shouldReplace((MatchResult)((Object)arrayList), ++textReplacementRenderer$State.matchCount, textReplacementRenderer$State.replaceCount)) == PatternReplacementResult.CONTINUE) continue;
                if (object == PatternReplacementResult.STOP) {
                    textReplacementRenderer$State.running = false;
                    break;
                }
                if (((Matcher)((Object)arrayList)).start() == 0) {
                    if (((Matcher)((Object)arrayList)).end() == ((String)((Object)hoverEvent)).length()) {
                        componentLike = textReplacementRenderer$State.replacement.apply((MatchResult)((Object)arrayList), (TextComponent$Builder)Component.text().content(((Matcher)((Object)arrayList)).group()).style(component.style()));
                        Component component3 = component2 = componentLike == null ? Component.empty() : componentLike.asComponent();
                        if (component2.style().hoverEvent() != null) {
                            styleSetter = styleSetter.hoverEvent((HoverEventSource)null);
                        }
                        component2 = component2.style(component2.style().merge(component.style(), Style$Merge$Strategy.IF_ABSENT_ON_TARGET));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList(n3 + component2.children().size());
                            arrayList2.addAll(component2.children());
                        }
                    } else {
                        component2 = Component.text("", component.style());
                        componentLike = textReplacementRenderer$State.replacement.apply((MatchResult)((Object)arrayList), Component.text().content(((Matcher)((Object)arrayList)).group()));
                        if (componentLike != null) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList(n3 + 1);
                            }
                            arrayList2.add((TextComponent)componentLike.asComponent());
                        }
                    }
                } else {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(n3 + 2);
                    }
                    if (textReplacementRenderer$State.firstMatch) {
                        component2 = ((TextComponent)component).content(((String)((Object)hoverEvent)).substring(0, ((Matcher)((Object)arrayList)).start()));
                    } else if (n2 < ((Matcher)((Object)arrayList)).start()) {
                        arrayList2.add(Component.text(((String)((Object)hoverEvent)).substring(n2, ((Matcher)((Object)arrayList)).start())));
                    }
                    componentLike = textReplacementRenderer$State.replacement.apply((MatchResult)((Object)arrayList), Component.text().content(((Matcher)((Object)arrayList)).group()));
                    if (componentLike != null) {
                        arrayList2.add((TextComponent)componentLike.asComponent());
                    }
                }
                ++textReplacementRenderer$State.replaceCount;
                textReplacementRenderer$State.firstMatch = false;
                n2 = ((Matcher)((Object)arrayList)).end();
            }
            if (n2 < ((String)((Object)hoverEvent)).length() && n2 > 0) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<TextComponent>(n3);
                }
                arrayList2.add(Component.text(((String)((Object)hoverEvent)).substring(n2)));
            }
        } else if (component2 instanceof TranslatableComponent) {
            hoverEvent = ((TranslatableComponent)component2).arguments();
            arrayList = null;
            int n4 = hoverEvent.size();
            for (n2 = 0; n2 < n4; ++n2) {
                TranslationArgument translationArgument;
                componentLike = (TranslationArgument)hoverEvent.get(n2);
                ComponentLike componentLike2 = translationArgument = componentLike.value() instanceof Component ? TranslationArgument.component(this.render((Component)componentLike.value(), textReplacementRenderer$State)) : componentLike;
                if (translationArgument != componentLike && arrayList == null) {
                    arrayList = new ArrayList<TranslationArgument>(n4);
                    if (n2 > 0) {
                        arrayList.addAll(hoverEvent.subList(0, n2));
                    }
                }
                if (arrayList == null) continue;
                arrayList.add(translationArgument);
            }
            if (arrayList != null) {
                component2 = ((TranslatableComponent)component2).arguments((List<? extends ComponentLike>)arrayList);
            }
        }
        if (textReplacementRenderer$State.running) {
            if (textReplacementRenderer$State.replaceInsideHoverEvents && (hoverEvent = styleSetter.hoverEvent()) != null && hoverEvent != (arrayList = hoverEvent.withRenderedValue(this, textReplacementRenderer$State))) {
                component2 = component2.style(arg_0 -> TextReplacementRenderer.lambda$render$0((HoverEvent)((Object)arrayList), arg_0));
            }
            boolean bl3 = true;
            for (int i2 = 0; i2 < n3; ++i2) {
                Component component4 = list.get(i2);
                object = this.render(component4, textReplacementRenderer$State);
                if (object != component4) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(n3);
                    }
                    if (bl3) {
                        arrayList2.addAll(list.subList(0, i2));
                    }
                    bl3 = false;
                }
                if (arrayList2 == null) continue;
                arrayList2.add((TextComponent)object);
                bl3 = false;
            }
        } else if (arrayList2 != null) {
            arrayList2.addAll(list);
        }
        textReplacementRenderer$State.firstMatch = bl2;
        if (arrayList2 != null) {
            return component2.children((List<? extends ComponentLike>)arrayList2);
        }
        return component2;
    }

    private static /* synthetic */ void lambda$render$0(HoverEvent hoverEvent, Style$Builder style$Builder) {
        style$Builder.hoverEvent((HoverEventSource)hoverEvent);
    }
}

