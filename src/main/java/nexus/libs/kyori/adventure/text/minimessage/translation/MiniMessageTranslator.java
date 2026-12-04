/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.translation;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.TranslationArgument;
import nexus.libs.kyori.adventure.text.TranslationArgumentLike;
import nexus.libs.kyori.adventure.text.VirtualComponent;
import nexus.libs.kyori.adventure.text.VirtualComponentRenderer;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.minimessage.MiniMessage;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import nexus.libs.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import nexus.libs.kyori.adventure.text.minimessage.translation.ArgumentTag;
import nexus.libs.kyori.adventure.text.minimessage.translation.LocalePointered;
import nexus.libs.kyori.adventure.text.minimessage.translation.MiniMessageTranslatorArgument;
import nexus.libs.kyori.adventure.text.minimessage.translation.MiniMessageTranslatorTarget;
import nexus.libs.kyori.adventure.translation.Translator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class MiniMessageTranslator
implements Translator {
    private final MiniMessage miniMessage;

    public MiniMessageTranslator() {
        this(MiniMessage.miniMessage());
    }

    public MiniMessageTranslator(@NotNull MiniMessage miniMessage) {
        this.miniMessage = Objects.requireNonNull(miniMessage, "miniMessage");
    }

    @Nullable
    protected abstract String getMiniMessageString(@NotNull String var1, @NotNull Locale var2);

    @Override
    @Nullable
    public final MessageFormat translate(@NotNull String string, @NotNull Locale locale) {
        return null;
    }

    @Override
    @Nullable
    public final Component translate(@NotNull TranslatableComponent translatableComponent, @NotNull Locale locale) {
        Object object;
        Component component;
        String string = this.getMiniMessageString(translatableComponent.key(), locale);
        if (string == null) {
            return null;
        }
        Pointered pointered = new LocalePointered(locale);
        List<TranslationArgument> list = translatableComponent.arguments();
        if (list.isEmpty()) {
            component = this.miniMessage.deserialize(string, pointered);
        } else {
            object = TagResolver.builder();
            ArrayList<Tag> arrayList = new ArrayList<Tag>(list.size());
            boolean bl2 = false;
            for (TranslationArgument translationArgument : list) {
                Object object2 = translationArgument.value();
                if (object2 instanceof VirtualComponent) {
                    VirtualComponentRenderer<?> virtualComponentRenderer = ((VirtualComponent)object2).renderer();
                    if (virtualComponentRenderer instanceof MiniMessageTranslatorTarget) {
                        if (bl2) {
                            throw new IllegalArgumentException("Multiple Argument.target() translation arguments have been set!");
                        }
                        pointered = ((MiniMessageTranslatorTarget)virtualComponentRenderer).pointered();
                        bl2 = true;
                        continue;
                    }
                    if (virtualComponentRenderer instanceof MiniMessageTranslatorArgument) {
                        Tag tag;
                        MiniMessageTranslatorArgument miniMessageTranslatorArgument = (MiniMessageTranslatorArgument)virtualComponentRenderer;
                        Object t2 = miniMessageTranslatorArgument.data();
                        if (t2 instanceof TranslationArgumentLike) {
                            tag = Tag.selfClosingInserting((TranslationArgumentLike)t2);
                            object.tag(miniMessageTranslatorArgument.name(), tag);
                            arrayList.add(tag);
                            continue;
                        }
                        if (t2 instanceof Tag) {
                            tag = (Tag)t2;
                            object.tag(miniMessageTranslatorArgument.name(), tag);
                            arrayList.add(tag);
                            continue;
                        }
                        if (t2 instanceof TagResolver) {
                            object.resolvers((TagResolver)t2);
                        } else {
                            throw new IllegalArgumentException("Unknown translator argument type: " + t2.getClass());
                        }
                    }
                }
                arrayList.add(Tag.selfClosingInserting(translationArgument));
            }
            component = this.miniMessage.deserialize(string, pointered, (TagResolver)new ArgumentTag(arrayList, object.build()));
        }
        object = translatableComponent.style();
        if (!object.isEmpty()) {
            component = component.applyFallbackStyle((Style)object);
        }
        return component.append(translatableComponent.children());
    }
}

