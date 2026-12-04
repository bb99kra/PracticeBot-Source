/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.ApiStatus$ScheduledForRemoval
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.regex.Pattern;
import java.util.stream.Collector;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.BlockNBTComponent;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$Builder;
import nexus.libs.kyori.adventure.text.BlockNBTComponent$Pos;
import nexus.libs.kyori.adventure.text.BlockNBTComponentImpl;
import nexus.libs.kyori.adventure.text.BlockNBTComponentImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.ComponentBuilder;
import nexus.libs.kyori.adventure.text.ComponentBuilderApplicable;
import nexus.libs.kyori.adventure.text.ComponentCompaction;
import nexus.libs.kyori.adventure.text.ComponentIterator;
import nexus.libs.kyori.adventure.text.ComponentIteratorFlag;
import nexus.libs.kyori.adventure.text.ComponentIteratorType;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.EntityNBTComponent;
import nexus.libs.kyori.adventure.text.EntityNBTComponent$Builder;
import nexus.libs.kyori.adventure.text.EntityNBTComponentImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.JoinConfiguration;
import nexus.libs.kyori.adventure.text.JoinConfiguration$Builder;
import nexus.libs.kyori.adventure.text.JoinConfigurationImpl;
import nexus.libs.kyori.adventure.text.KeybindComponent;
import nexus.libs.kyori.adventure.text.KeybindComponent$Builder;
import nexus.libs.kyori.adventure.text.KeybindComponent$KeybindLike;
import nexus.libs.kyori.adventure.text.KeybindComponentImpl;
import nexus.libs.kyori.adventure.text.KeybindComponentImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.ObjectComponent;
import nexus.libs.kyori.adventure.text.ObjectComponent$Builder;
import nexus.libs.kyori.adventure.text.ObjectComponentImpl;
import nexus.libs.kyori.adventure.text.ObjectComponentImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.PatternReplacementResult;
import nexus.libs.kyori.adventure.text.ScopedComponentOverrideNotRequired;
import nexus.libs.kyori.adventure.text.ScoreComponent;
import nexus.libs.kyori.adventure.text.ScoreComponent$Builder;
import nexus.libs.kyori.adventure.text.ScoreComponentImpl;
import nexus.libs.kyori.adventure.text.ScoreComponentImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.SelectorComponent;
import nexus.libs.kyori.adventure.text.SelectorComponent$Builder;
import nexus.libs.kyori.adventure.text.SelectorComponentImpl;
import nexus.libs.kyori.adventure.text.SelectorComponentImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.StorageNBTComponent;
import nexus.libs.kyori.adventure.text.StorageNBTComponent$Builder;
import nexus.libs.kyori.adventure.text.StorageNBTComponentImpl;
import nexus.libs.kyori.adventure.text.StorageNBTComponentImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.TextComponent$Builder;
import nexus.libs.kyori.adventure.text.TextComponentImpl;
import nexus.libs.kyori.adventure.text.TextComponentImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.TextReplacementConfig;
import nexus.libs.kyori.adventure.text.TextReplacementConfig$Builder;
import nexus.libs.kyori.adventure.text.TextReplacementConfigImpl;
import nexus.libs.kyori.adventure.text.TextReplacementRenderer;
import nexus.libs.kyori.adventure.text.TranslatableComponent;
import nexus.libs.kyori.adventure.text.TranslatableComponent$Builder;
import nexus.libs.kyori.adventure.text.TranslatableComponentImpl;
import nexus.libs.kyori.adventure.text.TranslatableComponentImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.VirtualComponent;
import nexus.libs.kyori.adventure.text.VirtualComponentImpl;
import nexus.libs.kyori.adventure.text.VirtualComponentRenderer;
import nexus.libs.kyori.adventure.text.event.ClickEvent;
import nexus.libs.kyori.adventure.text.event.HoverEvent;
import nexus.libs.kyori.adventure.text.event.HoverEvent$ShowEntity;
import nexus.libs.kyori.adventure.text.event.HoverEventSource;
import nexus.libs.kyori.adventure.text.format.ShadowColor;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.Style$Builder;
import nexus.libs.kyori.adventure.text.format.Style$Merge;
import nexus.libs.kyori.adventure.text.format.Style$Merge$Strategy;
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import nexus.libs.kyori.adventure.text.format.StyleGetter;
import nexus.libs.kyori.adventure.text.format.StyleSetter;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;
import nexus.libs.kyori.adventure.text.object.ObjectContents;
import nexus.libs.kyori.adventure.translation.Translatable;
import nexus.libs.kyori.adventure.util.ARGBLike;
import nexus.libs.kyori.adventure.util.ForwardingIterator;
import nexus.libs.kyori.adventure.util.IntFunction2;
import nexus.libs.kyori.adventure.util.MonkeyBars;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Component
extends ComponentBuilderApplicable,
ComponentLike,
HoverEventSource<Component>,
StyleGetter,
StyleSetter<Component>,
Examinable {
    public static final BiPredicate<? super Component, ? super Component> EQUALS = Objects::equals;
    public static final BiPredicate<? super Component, ? super Component> EQUALS_IDENTITY = (component, component2) -> component == component2;
    public static final Predicate<? super Component> IS_NOT_EMPTY = component -> component != Component.empty();

    @NotNull
    public static TextComponent empty() {
        return TextComponentImpl.EMPTY;
    }

    @NotNull
    public static TextComponent newline() {
        return TextComponentImpl.NEWLINE;
    }

    @NotNull
    public static TextComponent space() {
        return TextComponentImpl.SPACE;
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TextComponent join(@NotNull ComponentLike componentLike, ComponentLike ... componentLikeArray) {
        return Component.join(componentLike, Arrays.asList(componentLikeArray));
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TextComponent join(@NotNull ComponentLike componentLike, Iterable<? extends ComponentLike> iterable) {
        Component component = Component.join(JoinConfiguration.separator(componentLike), iterable);
        if (component instanceof TextComponent) {
            return (TextComponent)component;
        }
        return (TextComponent)((TextComponent$Builder)Component.text().append(component)).build();
    }

    @Contract(pure=true)
    @NotNull
    public static Component join(JoinConfiguration$Builder joinConfiguration$Builder, ComponentLike ... componentLikeArray) {
        return Component.join(joinConfiguration$Builder, Arrays.asList(componentLikeArray));
    }

    @Contract(pure=true)
    @NotNull
    public static Component join(JoinConfiguration$Builder joinConfiguration$Builder, @NotNull Iterable<? extends ComponentLike> iterable) {
        return JoinConfigurationImpl.join((JoinConfiguration)joinConfiguration$Builder.build(), iterable);
    }

    @Contract(pure=true)
    @NotNull
    public static Component join(@NotNull JoinConfiguration joinConfiguration, ComponentLike ... componentLikeArray) {
        return Component.join(joinConfiguration, Arrays.asList(componentLikeArray));
    }

    @Contract(pure=true)
    @NotNull
    public static Component join(@NotNull JoinConfiguration joinConfiguration, @NotNull Iterable<? extends ComponentLike> iterable) {
        return JoinConfigurationImpl.join(joinConfiguration, iterable);
    }

    @NotNull
    public static Collector<Component, ? extends ComponentBuilder<?, ?>, Component> toComponent() {
        return Component.toComponent(Component.empty());
    }

    @NotNull
    public static Collector<Component, ? extends ComponentBuilder<?, ?>, Component> toComponent(@NotNull Component component) {
        return Collector.of(Component::text, (textComponent$Builder, component2) -> {
            if (component != Component.empty() && !textComponent$Builder.children().isEmpty()) {
                textComponent$Builder.append(component);
            }
            textComponent$Builder.append((Component)component2);
        }, (textComponent$Builder, textComponent$Builder2) -> {
            List<Component> list = textComponent$Builder.children();
            TextComponent$Builder textComponent$Builder3 = (TextComponent$Builder)Component.text().append(list);
            if (!list.isEmpty()) {
                textComponent$Builder3.append(component);
            }
            textComponent$Builder3.append(textComponent$Builder2.children());
            return textComponent$Builder3;
        }, ComponentBuilder::build, new Collector.Characteristics[0]);
    }

    @Contract(pure=true)
    public static BlockNBTComponent$Builder blockNBT() {
        return new BlockNBTComponentImpl$BuilderImpl();
    }

    @Contract(value="_ -> new")
    @NotNull
    public static BlockNBTComponent blockNBT(@NotNull Consumer<? super BlockNBTComponent$Builder> consumer) {
        return (BlockNBTComponent)AbstractBuilder.configureAndBuild(Component.blockNBT(), consumer);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static BlockNBTComponent blockNBT(@NotNull String string, BlockNBTComponent$Pos blockNBTComponent$Pos) {
        return Component.blockNBT(string, false, blockNBTComponent$Pos);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static BlockNBTComponent blockNBT(@NotNull String string, boolean bl2, BlockNBTComponent$Pos blockNBTComponent$Pos) {
        return Component.blockNBT(string, bl2, null, blockNBTComponent$Pos);
    }

    @Contract(value="_, _, _, _ -> new", pure=true)
    @NotNull
    public static BlockNBTComponent blockNBT(@NotNull String string, boolean bl2, @Nullable ComponentLike componentLike, BlockNBTComponent$Pos blockNBTComponent$Pos) {
        return BlockNBTComponentImpl.create(Collections.emptyList(), Style.empty(), string, bl2, componentLike, blockNBTComponent$Pos);
    }

    @Contract(pure=true)
    public static EntityNBTComponent$Builder entityNBT() {
        return new EntityNBTComponentImpl$BuilderImpl();
    }

    @Contract(value="_ -> new")
    @NotNull
    public static EntityNBTComponent entityNBT(@NotNull Consumer<? super EntityNBTComponent$Builder> consumer) {
        return (EntityNBTComponent)AbstractBuilder.configureAndBuild(Component.entityNBT(), consumer);
    }

    @Contract(value="_, _ -> new")
    @NotNull
    public static EntityNBTComponent entityNBT(@NotNull String string, @NotNull String string2) {
        return (EntityNBTComponent)((EntityNBTComponent$Builder)Component.entityNBT().nbtPath(string)).selector(string2).build();
    }

    @Contract(pure=true)
    public static KeybindComponent$Builder keybind() {
        return new KeybindComponentImpl$BuilderImpl();
    }

    @Contract(value="_ -> new")
    @NotNull
    public static KeybindComponent keybind(@NotNull Consumer<? super KeybindComponent$Builder> consumer) {
        return (KeybindComponent)AbstractBuilder.configureAndBuild(Component.keybind(), consumer);
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static KeybindComponent keybind(@NotNull String string) {
        return Component.keybind(string, Style.empty());
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static KeybindComponent keybind(KeybindComponent$KeybindLike keybindComponent$KeybindLike) {
        return Component.keybind(Objects.requireNonNull(keybindComponent$KeybindLike, "keybind").asKeybind(), Style.empty());
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static KeybindComponent keybind(@NotNull String string, @NotNull Style style) {
        return KeybindComponentImpl.create(Collections.emptyList(), Objects.requireNonNull(style, "style"), string);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static KeybindComponent keybind(KeybindComponent$KeybindLike keybindComponent$KeybindLike, @NotNull Style style) {
        return KeybindComponentImpl.create(Collections.emptyList(), Objects.requireNonNull(style, "style"), Objects.requireNonNull(keybindComponent$KeybindLike, "keybind").asKeybind());
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static KeybindComponent keybind(@NotNull String string, @Nullable TextColor textColor) {
        return Component.keybind(string, Style.style(textColor));
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static KeybindComponent keybind(KeybindComponent$KeybindLike keybindComponent$KeybindLike, @Nullable TextColor textColor) {
        return Component.keybind(Objects.requireNonNull(keybindComponent$KeybindLike, "keybind").asKeybind(), Style.style(textColor));
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static KeybindComponent keybind(@NotNull String string, @Nullable TextColor textColor, TextDecoration ... textDecorationArray) {
        return Component.keybind(string, Style.style(textColor, textDecorationArray));
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static KeybindComponent keybind(KeybindComponent$KeybindLike keybindComponent$KeybindLike, @Nullable TextColor textColor, TextDecoration ... textDecorationArray) {
        return Component.keybind(Objects.requireNonNull(keybindComponent$KeybindLike, "keybind").asKeybind(), Style.style(textColor, textDecorationArray));
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static KeybindComponent keybind(@NotNull String string, @Nullable TextColor textColor, @NotNull Set<TextDecoration> set) {
        return Component.keybind(string, Style.style(textColor, set));
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static KeybindComponent keybind(KeybindComponent$KeybindLike keybindComponent$KeybindLike, @Nullable TextColor textColor, @NotNull Set<TextDecoration> set) {
        return Component.keybind(Objects.requireNonNull(keybindComponent$KeybindLike, "keybind").asKeybind(), Style.style(textColor, set));
    }

    @Contract(pure=true)
    public static ObjectComponent$Builder object() {
        return new ObjectComponentImpl$BuilderImpl();
    }

    @Contract(value="_ -> new")
    @NotNull
    public static ObjectComponent object(@NotNull Consumer<? super ObjectComponent$Builder> consumer) {
        return (ObjectComponent)AbstractBuilder.configureAndBuild(Component.object(), consumer);
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static ObjectComponent object(@NotNull ObjectContents objectContents) {
        return ObjectComponentImpl.create(Collections.emptyList(), Style.empty(), objectContents);
    }

    @Contract(pure=true)
    public static ScoreComponent$Builder score() {
        return new ScoreComponentImpl$BuilderImpl();
    }

    @Contract(value="_ -> new")
    @NotNull
    public static ScoreComponent score(@NotNull Consumer<? super ScoreComponent$Builder> consumer) {
        return (ScoreComponent)AbstractBuilder.configureAndBuild(Component.score(), consumer);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static ScoreComponent score(@NotNull String string, @NotNull String string2) {
        return Component.score(string, string2, null);
    }

    @Deprecated
    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static ScoreComponent score(@NotNull String string, @NotNull String string2, @Nullable String string3) {
        return ScoreComponentImpl.create(Collections.emptyList(), Style.empty(), string, string2, string3);
    }

    @Contract(pure=true)
    public static SelectorComponent$Builder selector() {
        return new SelectorComponentImpl$BuilderImpl();
    }

    @Contract(value="_ -> new")
    @NotNull
    public static SelectorComponent selector(@NotNull Consumer<? super SelectorComponent$Builder> consumer) {
        return (SelectorComponent)AbstractBuilder.configureAndBuild(Component.selector(), consumer);
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static SelectorComponent selector(@NotNull String string) {
        return Component.selector(string, null);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static SelectorComponent selector(@NotNull String string, @Nullable ComponentLike componentLike) {
        return SelectorComponentImpl.create(Collections.emptyList(), Style.empty(), string, componentLike);
    }

    @Contract(pure=true)
    public static StorageNBTComponent$Builder storageNBT() {
        return new StorageNBTComponentImpl$BuilderImpl();
    }

    @Contract(value="_ -> new")
    @NotNull
    public static StorageNBTComponent storageNBT(@NotNull Consumer<? super StorageNBTComponent$Builder> consumer) {
        return (StorageNBTComponent)AbstractBuilder.configureAndBuild(Component.storageNBT(), consumer);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static StorageNBTComponent storageNBT(@NotNull String string, @NotNull Key key) {
        return Component.storageNBT(string, false, key);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static StorageNBTComponent storageNBT(@NotNull String string, boolean bl2, @NotNull Key key) {
        return Component.storageNBT(string, bl2, null, key);
    }

    @Contract(value="_, _, _, _ -> new", pure=true)
    @NotNull
    public static StorageNBTComponent storageNBT(@NotNull String string, boolean bl2, @Nullable ComponentLike componentLike, @NotNull Key key) {
        return StorageNBTComponentImpl.create(Collections.emptyList(), Style.empty(), string, bl2, componentLike, key);
    }

    @Contract(pure=true)
    public static TextComponent$Builder text() {
        return new TextComponentImpl$BuilderImpl();
    }

    @NotNull
    public static TextComponent textOfChildren(ComponentLike ... componentLikeArray) {
        if (componentLikeArray.length == 0) {
            return Component.empty();
        }
        return TextComponentImpl.create(Arrays.asList(componentLikeArray), Style.empty(), "");
    }

    @Contract(value="_ -> new")
    @NotNull
    public static TextComponent text(@NotNull Consumer<? super TextComponent$Builder> consumer) {
        return (TextComponent)AbstractBuilder.configureAndBuild(Component.text(), consumer);
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static TextComponent text(@NotNull String string) {
        if (string.isEmpty()) {
            return Component.empty();
        }
        return Component.text(string, Style.empty());
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(@NotNull String string, @NotNull Style style) {
        return TextComponentImpl.create(Collections.emptyList(), Objects.requireNonNull(style, "style"), string);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(@NotNull String string, @Nullable TextColor textColor) {
        return Component.text(string, Style.style(textColor));
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(@NotNull String string, @Nullable TextColor textColor, TextDecoration ... textDecorationArray) {
        return Component.text(string, Style.style(textColor, textDecorationArray));
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(@NotNull String string, @Nullable TextColor textColor, @NotNull Set<TextDecoration> set) {
        return Component.text(string, Style.style(textColor, set));
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static TextComponent text(boolean bl2) {
        return Component.text(String.valueOf(bl2));
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(boolean bl2, @NotNull Style style) {
        return Component.text(String.valueOf(bl2), style);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(boolean bl2, @Nullable TextColor textColor) {
        return Component.text(String.valueOf(bl2), textColor);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(boolean bl2, @Nullable TextColor textColor, TextDecoration ... textDecorationArray) {
        return Component.text(String.valueOf(bl2), textColor, textDecorationArray);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(boolean bl2, @Nullable TextColor textColor, @NotNull Set<TextDecoration> set) {
        return Component.text(String.valueOf(bl2), textColor, set);
    }

    @Contract(pure=true)
    @NotNull
    public static TextComponent text(char c2) {
        if (c2 == '\n') {
            return Component.newline();
        }
        if (c2 == ' ') {
            return Component.space();
        }
        return Component.text(String.valueOf(c2));
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(char c2, @NotNull Style style) {
        return Component.text(String.valueOf(c2), style);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(char c2, @Nullable TextColor textColor) {
        return Component.text(String.valueOf(c2), textColor);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(char c2, @Nullable TextColor textColor, TextDecoration ... textDecorationArray) {
        return Component.text(String.valueOf(c2), textColor, textDecorationArray);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(char c2, @Nullable TextColor textColor, @NotNull Set<TextDecoration> set) {
        return Component.text(String.valueOf(c2), textColor, set);
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static TextComponent text(double d2) {
        return Component.text(String.valueOf(d2));
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(double d2, @NotNull Style style) {
        return Component.text(String.valueOf(d2), style);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(double d2, @Nullable TextColor textColor) {
        return Component.text(String.valueOf(d2), textColor);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(double d2, @Nullable TextColor textColor, TextDecoration ... textDecorationArray) {
        return Component.text(String.valueOf(d2), textColor, textDecorationArray);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(double d2, @Nullable TextColor textColor, @NotNull Set<TextDecoration> set) {
        return Component.text(String.valueOf(d2), textColor, set);
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static TextComponent text(float f2) {
        return Component.text(String.valueOf(f2));
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(float f2, @NotNull Style style) {
        return Component.text(String.valueOf(f2), style);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(float f2, @Nullable TextColor textColor) {
        return Component.text(String.valueOf(f2), textColor);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(float f2, @Nullable TextColor textColor, TextDecoration ... textDecorationArray) {
        return Component.text(String.valueOf(f2), textColor, textDecorationArray);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(float f2, @Nullable TextColor textColor, @NotNull Set<TextDecoration> set) {
        return Component.text(String.valueOf(f2), textColor, set);
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static TextComponent text(int n2) {
        return Component.text(String.valueOf(n2));
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(int n2, @NotNull Style style) {
        return Component.text(String.valueOf(n2), style);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(int n2, @Nullable TextColor textColor) {
        return Component.text(String.valueOf(n2), textColor);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(int n2, @Nullable TextColor textColor, TextDecoration ... textDecorationArray) {
        return Component.text(String.valueOf(n2), textColor, textDecorationArray);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(int n2, @Nullable TextColor textColor, @NotNull Set<TextDecoration> set) {
        return Component.text(String.valueOf(n2), textColor, set);
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static TextComponent text(long l2) {
        return Component.text(String.valueOf(l2));
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(long l2, @NotNull Style style) {
        return Component.text(String.valueOf(l2), style);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(long l2, @Nullable TextColor textColor) {
        return Component.text(String.valueOf(l2), textColor);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(long l2, @Nullable TextColor textColor, TextDecoration ... textDecorationArray) {
        return Component.text(String.valueOf(l2), textColor, textDecorationArray);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TextComponent text(long l2, @Nullable TextColor textColor, @NotNull Set<TextDecoration> set) {
        return Component.text(String.valueOf(l2), textColor, set);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static <C> VirtualComponent virtual(@NotNull Class<C> clazz, @NotNull VirtualComponentRenderer<C> virtualComponentRenderer) {
        Objects.requireNonNull(clazz, "context type");
        Objects.requireNonNull(virtualComponentRenderer, "renderer");
        return VirtualComponentImpl.createVirtual(clazz, virtualComponentRenderer);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static <C> VirtualComponent virtual(@NotNull Class<C> clazz, @NotNull VirtualComponentRenderer<C> virtualComponentRenderer, @NotNull Style style) {
        Objects.requireNonNull(clazz, "context type");
        Objects.requireNonNull(virtualComponentRenderer, "renderer");
        return VirtualComponentImpl.createVirtual(clazz, virtualComponentRenderer, Collections.emptyList(), style);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static <C> VirtualComponent virtual(@NotNull Class<C> clazz, @NotNull VirtualComponentRenderer<C> virtualComponentRenderer, StyleBuilderApplicable ... styleBuilderApplicableArray) {
        Objects.requireNonNull(clazz, "context type");
        Objects.requireNonNull(virtualComponentRenderer, "renderer");
        return VirtualComponentImpl.createVirtual(clazz, virtualComponentRenderer, Collections.emptyList(), Style.style(styleBuilderApplicableArray));
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static <C> VirtualComponent virtual(@NotNull Class<C> clazz, @NotNull VirtualComponentRenderer<C> virtualComponentRenderer, @NotNull Iterable<StyleBuilderApplicable> iterable) {
        Objects.requireNonNull(clazz, "context type");
        Objects.requireNonNull(virtualComponentRenderer, "renderer");
        return VirtualComponentImpl.createVirtual(clazz, virtualComponentRenderer, Collections.emptyList(), Style.style(iterable));
    }

    @Contract(pure=true)
    public static TranslatableComponent$Builder translatable() {
        return new TranslatableComponentImpl$BuilderImpl();
    }

    @Contract(value="_ -> new")
    @NotNull
    public static TranslatableComponent translatable(@NotNull Consumer<? super TranslatableComponent$Builder> consumer) {
        return (TranslatableComponent)AbstractBuilder.configureAndBuild(Component.translatable(), consumer);
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string) {
        return Component.translatable(string, Style.empty());
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), Style.empty());
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @Nullable String string2) {
        return Component.translatable(string, string2, Style.empty());
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @Nullable String string) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), string, Style.empty());
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @NotNull Style style) {
        return TranslatableComponentImpl.create(Collections.emptyList(), Objects.requireNonNull(style, "style"), string, null, Collections.emptyList());
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @NotNull Style style) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), style);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @Nullable String string2, @NotNull Style style) {
        return TranslatableComponentImpl.create(Collections.emptyList(), Objects.requireNonNull(style, "style"), string, string2, Collections.emptyList());
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @Nullable String string, @NotNull Style style) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), string, style);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @Nullable String string2, StyleBuilderApplicable ... styleBuilderApplicableArray) {
        return Component.translatable(Objects.requireNonNull(string, "key"), string2, Style.style(styleBuilderApplicableArray));
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @Nullable String string, @NotNull Iterable<StyleBuilderApplicable> iterable) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), string, Style.style(iterable));
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @Nullable String string2, ComponentLike ... componentLikeArray) {
        return Component.translatable(string, string2, Style.empty(), componentLikeArray);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @Nullable String string, ComponentLike ... componentLikeArray) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), string, componentLikeArray);
    }

    @Contract(value="_, _, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @Nullable String string2, @NotNull Style style, ComponentLike ... componentLikeArray) {
        return TranslatableComponentImpl.create(Collections.emptyList(), Objects.requireNonNull(style, "style"), string, string2, Objects.requireNonNull(componentLikeArray, "args"));
    }

    @Contract(value="_, _, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @Nullable String string, @NotNull Style style, ComponentLike ... componentLikeArray) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), string, style, componentLikeArray);
    }

    @Contract(value="_, _, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @Nullable String string2, @NotNull Style style, @NotNull List<? extends ComponentLike> list) {
        return TranslatableComponentImpl.create(Collections.emptyList(), style, string, string2, Objects.requireNonNull(list, "args"));
    }

    @Contract(value="_, _, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @Nullable String string, @NotNull Style style, @NotNull List<? extends ComponentLike> list) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), string, style, list);
    }

    @Contract(value="_, _, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @Nullable String string2, @NotNull List<? extends ComponentLike> list, @NotNull Iterable<StyleBuilderApplicable> iterable) {
        return TranslatableComponentImpl.create(Collections.emptyList(), Style.style(iterable), string, string2, Objects.requireNonNull(list, "args"));
    }

    @Contract(value="_, _, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @Nullable String string, @NotNull List<? extends ComponentLike> list, @NotNull Iterable<StyleBuilderApplicable> iterable) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), string, list, iterable);
    }

    @Contract(value="_, _, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @Nullable String string2, @NotNull List<? extends ComponentLike> list, StyleBuilderApplicable ... styleBuilderApplicableArray) {
        return TranslatableComponentImpl.create(Collections.emptyList(), Style.style(styleBuilderApplicableArray), string, string2, Objects.requireNonNull(list, "args"));
    }

    @Contract(value="_, _, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @Nullable String string, @NotNull List<? extends ComponentLike> list, StyleBuilderApplicable ... styleBuilderApplicableArray) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), string, list, styleBuilderApplicableArray);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @Nullable TextColor textColor) {
        return Component.translatable(string, Style.style(textColor));
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @Nullable TextColor textColor) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), textColor);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @Nullable TextColor textColor, TextDecoration ... textDecorationArray) {
        return Component.translatable(string, Style.style(textColor, textDecorationArray));
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @Nullable TextColor textColor, TextDecoration ... textDecorationArray) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), textColor, textDecorationArray);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @Nullable TextColor textColor, @NotNull Set<TextDecoration> set) {
        return Component.translatable(string, Style.style(textColor, set));
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @Nullable TextColor textColor, @NotNull Set<TextDecoration> set) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), textColor, set);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, ComponentLike ... componentLikeArray) {
        return Component.translatable(string, Style.empty(), componentLikeArray);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, ComponentLike ... componentLikeArray) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), componentLikeArray);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @NotNull Style style, ComponentLike ... componentLikeArray) {
        return TranslatableComponentImpl.create(Collections.emptyList(), Objects.requireNonNull(style, "style"), string, null, Objects.requireNonNull(componentLikeArray, "args"));
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @NotNull Style style, ComponentLike ... componentLikeArray) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), style, componentLikeArray);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @Nullable TextColor textColor, ComponentLike ... componentLikeArray) {
        return Component.translatable(string, Style.style(textColor), componentLikeArray);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @Nullable TextColor textColor, ComponentLike ... componentLikeArray) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), textColor, componentLikeArray);
    }

    @Contract(value="_, _, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @Nullable TextColor textColor, @NotNull Set<TextDecoration> set, ComponentLike ... componentLikeArray) {
        return Component.translatable(string, Style.style(textColor, set), componentLikeArray);
    }

    @Contract(value="_, _, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @Nullable TextColor textColor, @NotNull Set<TextDecoration> set, ComponentLike ... componentLikeArray) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), textColor, set, componentLikeArray);
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @NotNull List<? extends ComponentLike> list) {
        return TranslatableComponentImpl.create(Collections.emptyList(), Style.empty(), string, null, Objects.requireNonNull(list, "args"));
    }

    @Contract(value="_, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @NotNull List<? extends ComponentLike> list) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), list);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @NotNull Style style, @NotNull List<? extends ComponentLike> list) {
        return TranslatableComponentImpl.create(Collections.emptyList(), Objects.requireNonNull(style, "style"), string, null, Objects.requireNonNull(list, "args"));
    }

    @Contract(value="_, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @NotNull Style style, @NotNull List<? extends ComponentLike> list) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), style, list);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    public static TranslatableComponent translatable(@NotNull String string, @Nullable TextColor textColor, @NotNull List<? extends ComponentLike> list) {
        return Component.translatable(string, Style.style(textColor), list);
    }

    @Contract(value="_, _, _ -> new", pure=true)
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @Nullable TextColor textColor, @NotNull List<? extends ComponentLike> list) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), textColor, list);
    }

    @Contract(value="_, _, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull String string, @Nullable TextColor textColor, @NotNull Set<TextDecoration> set, @NotNull List<? extends ComponentLike> list) {
        return Component.translatable(string, Style.style(textColor, set), list);
    }

    @Contract(value="_, _, _, _ -> new", pure=true)
    @NotNull
    public static TranslatableComponent translatable(@NotNull Translatable translatable, @Nullable TextColor textColor, @NotNull Set<TextDecoration> set, @NotNull List<? extends ComponentLike> list) {
        return Component.translatable(Objects.requireNonNull(translatable, "translatable").translationKey(), textColor, set, list);
    }

    @NotNull
    public List<Component> children();

    @Contract(pure=true)
    @NotNull
    public Component children(@NotNull List<? extends ComponentLike> var1);

    default public boolean contains(@NotNull Component component) {
        return this.contains(component, EQUALS_IDENTITY);
    }

    default public boolean contains(@NotNull Component component, @NotNull BiPredicate<? super Component, ? super Component> biPredicate) {
        if (biPredicate.test(this, component)) {
            return true;
        }
        for (Component component2 : this.children()) {
            if (!component2.contains(component, biPredicate)) continue;
            return true;
        }
        HoverEvent<?> hoverEvent = this.hoverEvent();
        if (hoverEvent != null) {
            Component component2;
            component2 = hoverEvent.value();
            Component component3 = null;
            if (component2 instanceof Component) {
                component3 = (Component)hoverEvent.value();
            } else if (component2 instanceof HoverEvent$ShowEntity) {
                component3 = ((HoverEvent$ShowEntity)((Object)component2)).name();
            }
            if (component3 != null) {
                if (biPredicate.test(component, component3)) {
                    return true;
                }
                for (Component component4 : component3.children()) {
                    if (!component4.contains(component, biPredicate)) continue;
                    return true;
                }
            }
        }
        return false;
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    default public void detectCycle(@NotNull Component component) {
        if (component.contains(this)) {
            throw new IllegalStateException("Component cycle detected between " + this + " and " + component);
        }
    }

    @Contract(pure=true)
    @NotNull
    default public Component append(@NotNull Component component) {
        return this.append((ComponentLike)component);
    }

    @NotNull
    default public Component append(@NotNull ComponentLike componentLike) {
        Objects.requireNonNull(componentLike, "like");
        Component component = componentLike.asComponent();
        Objects.requireNonNull(component, "component");
        if (component == Component.empty()) {
            return this;
        }
        List<Component> list = this.children();
        return this.children(MonkeyBars.addOne(list, component));
    }

    @Contract(pure=true)
    @NotNull
    default public Component append(@NotNull ComponentBuilder<?, ?> componentBuilder) {
        return this.append((Component)componentBuilder.build());
    }

    @Contract(pure=true)
    @NotNull
    default public Component appendNewline() {
        return this.append(Component.newline());
    }

    @Contract(pure=true)
    @NotNull
    default public Component appendSpace() {
        return this.append(Component.space());
    }

    @Contract(pure=true)
    @NotNull
    default public Component append(ComponentLike ... componentLikeArray) {
        if (componentLikeArray.length == 0) {
            return this;
        }
        ArrayList<Component> arrayList = new ArrayList<Component>(componentLikeArray.length + this.children().size());
        arrayList.addAll(this.children());
        Collections.addAll(arrayList, componentLikeArray);
        return this.children(arrayList);
    }

    @Contract(pure=true)
    @NotNull
    default public Component append(@NotNull List<? extends ComponentLike> list) {
        if (list.isEmpty()) {
            return this;
        }
        if (this.children().isEmpty()) {
            return this.children(list);
        }
        ArrayList<? extends ComponentLike> arrayList = new ArrayList<ComponentLike>(list.size() + this.children().size());
        arrayList.addAll(this.children());
        arrayList.addAll(list);
        return this.children(arrayList);
    }

    @Contract(pure=true)
    @NotNull
    default public Component applyFallbackStyle(@NotNull Style style) {
        Objects.requireNonNull(style, "style");
        return this.style(this.style().merge(style, Style$Merge$Strategy.IF_ABSENT_ON_TARGET));
    }

    @Contract(pure=true)
    @NotNull
    default public Component applyFallbackStyle(StyleBuilderApplicable ... styleBuilderApplicableArray) {
        return this.applyFallbackStyle(Style.style(styleBuilderApplicableArray));
    }

    @NotNull
    public Style style();

    @Contract(pure=true)
    @NotNull
    public Component style(@NotNull Style var1);

    @Contract(pure=true)
    @NotNull
    default public Component style(@NotNull Consumer<Style$Builder> consumer) {
        return this.style(this.style().edit(consumer));
    }

    @Contract(pure=true)
    @NotNull
    default public Component style(@NotNull Consumer<Style$Builder> consumer, Style$Merge$Strategy style$Merge$Strategy) {
        return this.style(this.style().edit(consumer, style$Merge$Strategy));
    }

    @Contract(pure=true)
    @NotNull
    default public Component style(Style$Builder style$Builder) {
        return this.style(style$Builder.build());
    }

    @Contract(pure=true)
    @NotNull
    default public Component mergeStyle(@NotNull Component component) {
        return this.mergeStyle(component, Style$Merge.all());
    }

    @Contract(pure=true)
    @NotNull
    default public Component mergeStyle(@NotNull Component component, Style$Merge ... style$MergeArray) {
        return this.mergeStyle(component, Style$Merge.merges(style$MergeArray));
    }

    @Contract(pure=true)
    @NotNull
    default public Component mergeStyle(@NotNull Component component, @NotNull Set<Style$Merge> set) {
        return this.style(this.style().merge(component.style(), set));
    }

    @Override
    @Nullable
    default public Key font() {
        return this.style().font();
    }

    @Override
    @NotNull
    default public Component font(@Nullable Key key) {
        return this.style(this.style().font(key));
    }

    @Override
    @Nullable
    default public TextColor color() {
        return this.style().color();
    }

    @Override
    @Nullable
    default public ShadowColor shadowColor() {
        return this.style().shadowColor();
    }

    @Override
    @Contract(pure=true)
    @NotNull
    default public Component color(@Nullable TextColor textColor) {
        return this.style(this.style().color(textColor));
    }

    @Override
    @Contract(pure=true)
    @NotNull
    default public Component colorIfAbsent(@Nullable TextColor textColor) {
        if (this.color() == null) {
            return this.color(textColor);
        }
        return this;
    }

    @Override
    @Contract(pure=true)
    @NotNull
    default public Component shadowColor(@Nullable ARGBLike aRGBLike) {
        return this.style((Style)this.style().shadowColor(aRGBLike));
    }

    @Override
    @Contract(pure=true)
    @NotNull
    default public Component shadowColorIfAbsent(@Nullable ARGBLike aRGBLike) {
        if (this.shadowColor() == null) {
            return this.shadowColor(aRGBLike);
        }
        return this;
    }

    @Override
    default public boolean hasDecoration(@NotNull TextDecoration textDecoration) {
        return StyleGetter.super.hasDecoration(textDecoration);
    }

    @Override
    @Contract(pure=true)
    @NotNull
    default public Component decorate(@NotNull TextDecoration textDecoration) {
        return (Component)StyleSetter.super.decorate(textDecoration);
    }

    @Override
    default public TextDecoration$State decoration(@NotNull TextDecoration textDecoration) {
        return this.style().decoration(textDecoration);
    }

    @Override
    @Contract(pure=true)
    @NotNull
    default public Component decoration(@NotNull TextDecoration textDecoration, boolean bl2) {
        return (Component)StyleSetter.super.decoration(textDecoration, bl2);
    }

    @Override
    @Contract(pure=true)
    @NotNull
    default public Component decoration(@NotNull TextDecoration textDecoration, TextDecoration$State textDecoration$State) {
        return this.style(this.style().decoration(textDecoration, textDecoration$State));
    }

    @Override
    @NotNull
    default public Component decorationIfAbsent(@NotNull TextDecoration textDecoration, TextDecoration$State textDecoration$State) {
        Objects.requireNonNull(textDecoration$State, "state");
        TextDecoration$State textDecoration$State2 = this.decoration(textDecoration);
        if (textDecoration$State2 == TextDecoration$State.NOT_SET) {
            return this.style(this.style().decoration(textDecoration, textDecoration$State));
        }
        return this;
    }

    @Override
    @NotNull
    default public Map<TextDecoration, TextDecoration$State> decorations() {
        return this.style().decorations();
    }

    @Override
    @Contract(pure=true)
    @NotNull
    default public Component decorations(@NotNull Map<TextDecoration, TextDecoration$State> map) {
        return this.style((Style)this.style().decorations((Map)map));
    }

    @Override
    @Nullable
    default public ClickEvent clickEvent() {
        return this.style().clickEvent();
    }

    @Override
    @Contract(pure=true)
    @NotNull
    default public Component clickEvent(@Nullable ClickEvent clickEvent) {
        return this.style(this.style().clickEvent(clickEvent));
    }

    @Override
    @Nullable
    default public HoverEvent<?> hoverEvent() {
        return this.style().hoverEvent();
    }

    @Override
    @Contract(pure=true)
    @NotNull
    default public Component hoverEvent(@Nullable HoverEventSource<?> hoverEventSource) {
        return this.style((Style)this.style().hoverEvent((HoverEventSource)hoverEventSource));
    }

    @Override
    @Nullable
    default public String insertion() {
        return this.style().insertion();
    }

    @Override
    @Contract(pure=true)
    @NotNull
    default public Component insertion(@Nullable String string) {
        return this.style(this.style().insertion(string));
    }

    default public boolean hasStyling() {
        return !this.style().isEmpty();
    }

    @ScopedComponentOverrideNotRequired
    @Contract(pure=true)
    @NotNull
    default public Component replaceText(@NotNull Consumer<TextReplacementConfig$Builder> consumer) {
        Objects.requireNonNull(consumer, "configurer");
        return this.replaceText((TextReplacementConfig)AbstractBuilder.configureAndBuild(TextReplacementConfig.builder(), consumer));
    }

    @ScopedComponentOverrideNotRequired
    @Contract(pure=true)
    @NotNull
    default public Component replaceText(@NotNull TextReplacementConfig textReplacementConfig) {
        Objects.requireNonNull(textReplacementConfig, "replacement");
        if (!(textReplacementConfig instanceof TextReplacementConfigImpl)) {
            throw new IllegalArgumentException("Provided replacement was a custom TextReplacementConfig implementation, which is not supported.");
        }
        return TextReplacementRenderer.INSTANCE.render(this, ((TextReplacementConfigImpl)textReplacementConfig).createState());
    }

    @ScopedComponentOverrideNotRequired
    @NotNull
    default public Component compact() {
        return this.compact(null);
    }

    @ScopedComponentOverrideNotRequired
    @NotNull
    default public Component compact(@Nullable Style style) {
        return ComponentCompaction.compact(this, style);
    }

    @NotNull
    default public Iterable<Component> iterable(@NotNull ComponentIteratorType componentIteratorType, ComponentIteratorFlag ... componentIteratorFlagArray) {
        return this.iterable(componentIteratorType, componentIteratorFlagArray == null ? Collections.emptySet() : MonkeyBars.enumSet(ComponentIteratorFlag.class, (Enum[])componentIteratorFlagArray));
    }

    @NotNull
    default public Iterable<Component> iterable(@NotNull ComponentIteratorType componentIteratorType, @NotNull Set<ComponentIteratorFlag> set) {
        Objects.requireNonNull(componentIteratorType, "type");
        Objects.requireNonNull(set, "flags");
        return new ForwardingIterator<Component>(() -> this.iterator(componentIteratorType, set), () -> this.spliterator(componentIteratorType, set));
    }

    @NotNull
    default public Iterator<Component> iterator(@NotNull ComponentIteratorType componentIteratorType, ComponentIteratorFlag ... componentIteratorFlagArray) {
        return this.iterator(componentIteratorType, componentIteratorFlagArray == null ? Collections.emptySet() : MonkeyBars.enumSet(ComponentIteratorFlag.class, (Enum[])componentIteratorFlagArray));
    }

    @NotNull
    default public Iterator<Component> iterator(@NotNull ComponentIteratorType componentIteratorType, @NotNull Set<ComponentIteratorFlag> set) {
        return new ComponentIterator(this, Objects.requireNonNull(componentIteratorType, "type"), Objects.requireNonNull(set, "flags"));
    }

    @NotNull
    default public Spliterator<Component> spliterator(@NotNull ComponentIteratorType componentIteratorType, ComponentIteratorFlag ... componentIteratorFlagArray) {
        return this.spliterator(componentIteratorType, componentIteratorFlagArray == null ? Collections.emptySet() : MonkeyBars.enumSet(ComponentIteratorFlag.class, (Enum[])componentIteratorFlagArray));
    }

    @NotNull
    default public Spliterator<Component> spliterator(@NotNull ComponentIteratorType componentIteratorType, @NotNull Set<ComponentIteratorFlag> set) {
        return Spliterators.spliteratorUnknownSize(this.iterator(componentIteratorType, set), 1296);
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @Contract(pure=true)
    @NotNull
    default public Component replaceText(@NotNull String string, @Nullable ComponentLike componentLike) {
        return this.replaceText((TextReplacementConfig$Builder textReplacementConfig$Builder) -> textReplacementConfig$Builder.matchLiteral(string).replacement(componentLike));
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @Contract(pure=true)
    @NotNull
    default public Component replaceText(@NotNull Pattern pattern, @NotNull Function<TextComponent$Builder, ComponentLike> function) {
        return this.replaceText((TextReplacementConfig$Builder textReplacementConfig$Builder) -> textReplacementConfig$Builder.match(pattern).replacement(function));
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @Contract(pure=true)
    @NotNull
    default public Component replaceFirstText(@NotNull String string, @Nullable ComponentLike componentLike) {
        return this.replaceText((TextReplacementConfig$Builder textReplacementConfig$Builder) -> textReplacementConfig$Builder.matchLiteral(string).once().replacement(componentLike));
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @Contract(pure=true)
    @NotNull
    default public Component replaceFirstText(@NotNull Pattern pattern, @NotNull Function<TextComponent$Builder, ComponentLike> function) {
        return this.replaceText((TextReplacementConfig$Builder textReplacementConfig$Builder) -> textReplacementConfig$Builder.match(pattern).once().replacement(function));
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @Contract(pure=true)
    @NotNull
    default public Component replaceText(@NotNull String string, @Nullable ComponentLike componentLike, int n2) {
        return this.replaceText((TextReplacementConfig$Builder textReplacementConfig$Builder) -> textReplacementConfig$Builder.matchLiteral(string).times(n2).replacement(componentLike));
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @Contract(pure=true)
    @NotNull
    default public Component replaceText(@NotNull Pattern pattern, @NotNull Function<TextComponent$Builder, ComponentLike> function, int n2) {
        return this.replaceText((TextReplacementConfig$Builder textReplacementConfig$Builder) -> textReplacementConfig$Builder.match(pattern).times(n2).replacement(function));
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @Contract(pure=true)
    @NotNull
    default public Component replaceText(@NotNull String string, @Nullable ComponentLike componentLike, @NotNull IntFunction2<PatternReplacementResult> intFunction2) {
        return this.replaceText((TextReplacementConfig$Builder textReplacementConfig$Builder) -> textReplacementConfig$Builder.matchLiteral(string).replacement(componentLike).condition(intFunction2));
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @Contract(pure=true)
    @NotNull
    default public Component replaceText(@NotNull Pattern pattern, @NotNull Function<TextComponent$Builder, ComponentLike> function, @NotNull IntFunction2<PatternReplacementResult> intFunction2) {
        return this.replaceText((TextReplacementConfig$Builder textReplacementConfig$Builder) -> textReplacementConfig$Builder.match(pattern).replacement(function).condition(intFunction2));
    }

    @NotNull
    public ComponentBuilder<?, ?> toBuilder();

    @Override
    default public void componentBuilderApply(@NotNull ComponentBuilder<?, ?> componentBuilder) {
        componentBuilder.append(this);
    }

    @Override
    @NotNull
    default public Component asComponent() {
        return this;
    }

    @Override
    @NotNull
    default public HoverEvent<Component> asHoverEvent(@NotNull UnaryOperator<Component> unaryOperator) {
        return HoverEvent.showText((Component)unaryOperator.apply(this));
    }

    @Override
    @NotNull
    default public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("style", this.style()), ExaminableProperty.of("children", this.children()));
    }
}

