/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.renderer;

import java.text.AttributedCharacterIterator;
import java.text.FieldPosition;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import nexus.libs.kyori.adventure.text.BlockNBTComponent;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$Builder;
import nexus.libs.kyori.adventure.text.BuildableComponent;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentBuilder;
import nexus.libs.kyori.adventure.text.EntityNBTComponent;
import nexus.libs.kyori.adventure.text.EntityNBTComponent$Builder;
import nexus.libs.kyori.adventure.text.KeybindComponent;
import nexus.libs.kyori.adventure.text.KeybindComponent$Builder;
import nexus.libs.kyori.adventure.text.NBTComponent;
import nexus.libs.kyori.adventure.text.NBTComponentBuilder;
import nexus.libs.kyori.adventure.text.ScoreComponent;
import nexus.libs.kyori.adventure.text.ScoreComponent$Builder;
import nexus.libs.kyori.adventure.text.SelectorComponent;
import nexus.libs.kyori.adventure.text.SelectorComponent$Builder;
import nexus.libs.kyori.adventure.text.StorageNBTComponent;
import nexus.libs.kyori.adventure.text.StorageNBTComponent$Builder;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.TextComponent$Builder;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.TranslatableComponent$Builder;
import nexus.libs.kyori.adventure.text.TranslationArgument;
import nexus.libs.kyori.adventure.text.VirtualComponent;
import nexus.libs.kyori.adventure.text.event.HoverEvent;
import nexus.libs.kyori.adventure.text.format.Style$Merge;
import nexus.libs.kyori.adventure.text.renderer.AbstractComponentRenderer;
import nexus.libs.kyori.adventure.text.renderer.TranslatableComponentRenderer$1;
import nexus.libs.kyori.adventure.translation.Translator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class TranslatableComponentRenderer<C>
extends AbstractComponentRenderer<C> {
    private static final Set<Style$Merge> MERGES;

    @NotNull
    public static TranslatableComponentRenderer<Locale> usingTranslationSource(@NotNull Translator translator) {
        Objects.requireNonNull(translator, "source");
        return new TranslatableComponentRenderer$1(translator);
    }

    @Nullable
    protected MessageFormat translate(@NotNull String string, @NotNull C c2) {
        return null;
    }

    @Nullable
    protected MessageFormat translate(@NotNull String string, @Nullable String string2, @NotNull C c2) {
        return this.translate(string, c2);
    }

    @Override
    @NotNull
    protected Component renderBlockNbt(@NotNull BlockNBTComponent blockNBTComponent, @NotNull C c2) {
        BlockNBTComponent$Builder blockNBTComponent$Builder = this.nbt(c2, Component.blockNBT(), blockNBTComponent).pos(blockNBTComponent.pos());
        return this.mergeStyleAndOptionallyDeepRender(blockNBTComponent, blockNBTComponent$Builder, c2);
    }

    @Override
    @NotNull
    protected Component renderEntityNbt(@NotNull EntityNBTComponent entityNBTComponent, @NotNull C c2) {
        EntityNBTComponent$Builder entityNBTComponent$Builder = this.nbt(c2, Component.entityNBT(), entityNBTComponent).selector(entityNBTComponent.selector());
        return this.mergeStyleAndOptionallyDeepRender(entityNBTComponent, entityNBTComponent$Builder, c2);
    }

    @Override
    @NotNull
    protected Component renderStorageNbt(@NotNull StorageNBTComponent storageNBTComponent, @NotNull C c2) {
        StorageNBTComponent$Builder storageNBTComponent$Builder = this.nbt(c2, Component.storageNBT(), storageNBTComponent).storage(storageNBTComponent.storage());
        return this.mergeStyleAndOptionallyDeepRender(storageNBTComponent, storageNBTComponent$Builder, c2);
    }

    protected <O extends NBTComponent<O, B>, B extends NBTComponentBuilder<O, B>> B nbt(@NotNull C c2, B b2, O o2) {
        b2.nbtPath(o2.nbtPath()).interpret(o2.interpret());
        Component component = o2.separator();
        if (component != null) {
            b2.separator(this.render(component, c2));
        }
        return b2;
    }

    @Override
    @NotNull
    protected Component renderKeybind(@NotNull KeybindComponent keybindComponent, @NotNull C c2) {
        KeybindComponent$Builder keybindComponent$Builder = Component.keybind().keybind(keybindComponent.keybind());
        return this.mergeStyleAndOptionallyDeepRender(keybindComponent, keybindComponent$Builder, c2);
    }

    @Override
    @NotNull
    protected Component renderScore(@NotNull ScoreComponent scoreComponent, @NotNull C c2) {
        ScoreComponent$Builder scoreComponent$Builder = Component.score().name(scoreComponent.name()).objective(scoreComponent.objective()).value(scoreComponent.value());
        return this.mergeStyleAndOptionallyDeepRender(scoreComponent, scoreComponent$Builder, c2);
    }

    @Override
    @NotNull
    protected Component renderSelector(@NotNull SelectorComponent selectorComponent, @NotNull C c2) {
        SelectorComponent$Builder selectorComponent$Builder = Component.selector().pattern(selectorComponent.pattern());
        return this.mergeStyleAndOptionallyDeepRender(selectorComponent, selectorComponent$Builder, c2);
    }

    @Override
    @NotNull
    protected Component renderText(@NotNull TextComponent textComponent, @NotNull C c2) {
        TextComponent$Builder textComponent$Builder = Component.text().content(textComponent.content());
        return this.mergeStyleAndOptionallyDeepRender(textComponent, textComponent$Builder, c2);
    }

    @Override
    @NotNull
    protected Component renderTranslatable(@NotNull TranslatableComponent translatableComponent, @NotNull C c2) {
        List<TranslationArgument> list = translatableComponent.arguments();
        List<Component> list2 = translatableComponent.children();
        if (!list.isEmpty() || !list2.isEmpty()) {
            TranslatableComponent$Builder translatableComponent$Builder = (TranslatableComponent$Builder)translatableComponent.toBuilder();
            if (!list.isEmpty()) {
                ArrayList<TranslationArgument> arrayList = new ArrayList<TranslationArgument>(list);
                for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                    TranslationArgument translationArgument = (TranslationArgument)arrayList.get(i2);
                    if (!(translationArgument.value() instanceof Component) || translationArgument.value() instanceof VirtualComponent) continue;
                    arrayList.set(i2, TranslationArgument.component(this.render((Component)translationArgument.value(), c2)));
                }
                translatableComponent$Builder.arguments(arrayList);
            }
            translatableComponent = (TranslatableComponent)translatableComponent$Builder.build();
        }
        return this.renderTranslatableInner(translatableComponent, c2);
    }

    @NotNull
    protected Component renderTranslatableInner(@NotNull TranslatableComponent translatableComponent, @NotNull C c2) {
        MessageFormat messageFormat = this.translate(translatableComponent.key(), translatableComponent.fallback(), c2);
        if (messageFormat == null) {
            return this.optionallyRenderChildrenAndStyle(translatableComponent, c2);
        }
        List<TranslationArgument> list = translatableComponent.arguments();
        TextComponent$Builder textComponent$Builder = Component.text();
        this.mergeStyle(translatableComponent, textComponent$Builder, c2);
        if (list.isEmpty()) {
            textComponent$Builder.content(messageFormat.format(null, new StringBuffer(), null).toString());
            return this.optionallyRenderChildrenAppendAndBuild(translatableComponent.children(), textComponent$Builder, c2);
        }
        Object[] objectArray = new Object[list.size()];
        StringBuffer stringBuffer = messageFormat.format(objectArray, new StringBuffer(), (FieldPosition)null);
        AttributedCharacterIterator attributedCharacterIterator = messageFormat.formatToCharacterIterator(objectArray);
        while (attributedCharacterIterator.getIndex() < attributedCharacterIterator.getEndIndex()) {
            int n2 = attributedCharacterIterator.getRunLimit();
            Integer n3 = (Integer)attributedCharacterIterator.getAttribute(MessageFormat.Field.ARGUMENT);
            if (n3 != null) {
                TranslationArgument translationArgument = list.get(n3);
                textComponent$Builder.append(translationArgument.asComponent());
            } else {
                textComponent$Builder.append((Component)Component.text(stringBuffer.substring(attributedCharacterIterator.getIndex(), n2)));
            }
            attributedCharacterIterator.setIndex(n2);
        }
        return this.optionallyRenderChildrenAppendAndBuild(translatableComponent.children(), textComponent$Builder, c2);
    }

    protected Component optionallyRenderChildrenAndStyle(Component styleSetter, C c2) {
        List<Component> list;
        HoverEvent<?> hoverEvent = styleSetter.hoverEvent();
        if (hoverEvent != null) {
            styleSetter = styleSetter.hoverEvent(hoverEvent.withRenderedValue(this, c2));
        }
        if ((list = styleSetter.children()).isEmpty()) {
            return styleSetter;
        }
        ArrayList arrayList = new ArrayList(list.size());
        list.forEach(component -> arrayList.add(this.render((Component)component, c2)));
        return styleSetter.children(arrayList);
    }

    protected <O extends BuildableComponent<O, B>, B extends ComponentBuilder<O, B>> O mergeStyleAndOptionallyDeepRender(Component component, B b2, C c2) {
        this.mergeStyle(component, b2, c2);
        return this.optionallyRenderChildrenAppendAndBuild(component.children(), b2, c2);
    }

    protected <O extends BuildableComponent<O, B>, B extends ComponentBuilder<O, B>> O optionallyRenderChildrenAppendAndBuild(List<Component> list, B b2, C c2) {
        if (!list.isEmpty()) {
            list.forEach(component -> b2.append(this.render((Component)component, c2)));
        }
        return (O)b2.build();
    }

    protected <B extends ComponentBuilder<?, ?>> void mergeStyle(Component component, B b2, C c2) {
        b2.mergeStyle(component, MERGES);
        b2.clickEvent(component.clickEvent());
        HoverEvent<?> hoverEvent = component.hoverEvent();
        if (hoverEvent != null) {
            b2.hoverEvent(hoverEvent.withRenderedValue(this, c2));
        }
    }

    static {
        EnumSet<Style$Merge> enumSet = EnumSet.allOf(Style$Merge.class);
        enumSet.remove((Object)Style$Merge.EVENTS);
        MERGES = Collections.unmodifiableSet(enumSet);
    }
}

