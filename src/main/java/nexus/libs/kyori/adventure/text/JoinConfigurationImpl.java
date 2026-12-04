/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.Iterator;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.JoinConfiguration;
import nexus.libs.kyori.adventure.text.JoinConfiguration$Builder;
import nexus.libs.kyori.adventure.text.JoinConfigurationImpl$1;
import nexus.libs.kyori.adventure.text.JoinConfigurationImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.TextComponent$Builder;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class JoinConfigurationImpl
implements JoinConfiguration {
    static final Function<ComponentLike, Component> DEFAULT_CONVERTOR = ComponentLike::asComponent;
    static final Predicate<ComponentLike> DEFAULT_PREDICATE = componentLike -> true;
    static final JoinConfigurationImpl NULL = new JoinConfigurationImpl();
    static final JoinConfiguration STANDARD_NEW_LINES = JoinConfiguration.separator(Component.newline());
    static final JoinConfiguration STANDARD_SPACES = JoinConfiguration.separator(Component.space());
    static final JoinConfiguration STANDARD_COMMA_SEPARATED = JoinConfiguration.separator(Component.text(","));
    static final JoinConfiguration STANDARD_COMMA_SPACE_SEPARATED = JoinConfiguration.separator(Component.text(", "));
    static final JoinConfiguration STANDARD_ARRAY_LIKE = (JoinConfiguration)JoinConfiguration.builder().separator(Component.text(", ")).prefix(Component.text("[")).suffix(Component.text("]")).build();
    private final Component prefix;
    private final Component suffix;
    private final Component separator;
    private final Component lastSeparator;
    private final Component lastSeparatorIfSerial;
    private final Function<ComponentLike, Component> convertor;
    private final Predicate<ComponentLike> predicate;
    private final Style rootStyle;

    private JoinConfigurationImpl() {
        this.prefix = null;
        this.suffix = null;
        this.separator = null;
        this.lastSeparator = null;
        this.lastSeparatorIfSerial = null;
        this.convertor = DEFAULT_CONVERTOR;
        this.predicate = DEFAULT_PREDICATE;
        this.rootStyle = Style.empty();
    }

    private JoinConfigurationImpl(@NotNull JoinConfigurationImpl$BuilderImpl joinConfigurationImpl$BuilderImpl) {
        this.prefix = ComponentLike.unbox(JoinConfigurationImpl$BuilderImpl.access$000(joinConfigurationImpl$BuilderImpl));
        this.suffix = ComponentLike.unbox(JoinConfigurationImpl$BuilderImpl.access$100(joinConfigurationImpl$BuilderImpl));
        this.separator = ComponentLike.unbox(JoinConfigurationImpl$BuilderImpl.access$200(joinConfigurationImpl$BuilderImpl));
        this.lastSeparator = ComponentLike.unbox(JoinConfigurationImpl$BuilderImpl.access$300(joinConfigurationImpl$BuilderImpl));
        this.lastSeparatorIfSerial = ComponentLike.unbox(JoinConfigurationImpl$BuilderImpl.access$400(joinConfigurationImpl$BuilderImpl));
        this.convertor = JoinConfigurationImpl$BuilderImpl.access$500(joinConfigurationImpl$BuilderImpl);
        this.predicate = JoinConfigurationImpl$BuilderImpl.access$600(joinConfigurationImpl$BuilderImpl);
        this.rootStyle = JoinConfigurationImpl$BuilderImpl.access$700(joinConfigurationImpl$BuilderImpl);
    }

    @Override
    @Nullable
    public Component prefix() {
        return this.prefix;
    }

    @Override
    @Nullable
    public Component suffix() {
        return this.suffix;
    }

    @Override
    @Nullable
    public Component separator() {
        return this.separator;
    }

    @Override
    @Nullable
    public Component lastSeparator() {
        return this.lastSeparator;
    }

    @Override
    @Nullable
    public Component lastSeparatorIfSerial() {
        return this.lastSeparatorIfSerial;
    }

    @Override
    @NotNull
    public Function<ComponentLike, Component> convertor() {
        return this.convertor;
    }

    @Override
    @NotNull
    public Predicate<ComponentLike> predicate() {
        return this.predicate;
    }

    @Override
    @NotNull
    public Style parentStyle() {
        return this.rootStyle;
    }

    @Override
    public JoinConfiguration$Builder toBuilder() {
        return new JoinConfigurationImpl$BuilderImpl(this, null);
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("prefix", this.prefix), ExaminableProperty.of("suffix", this.suffix), ExaminableProperty.of("separator", this.separator), ExaminableProperty.of("lastSeparator", this.lastSeparator), ExaminableProperty.of("lastSeparatorIfSerial", this.lastSeparatorIfSerial), ExaminableProperty.of("convertor", this.convertor), ExaminableProperty.of("predicate", this.predicate), ExaminableProperty.of("rootStyle", this.rootStyle));
    }

    public String toString() {
        return Internals.toString(this);
    }

    @Contract(pure=true)
    @NotNull
    static Component join(@NotNull JoinConfiguration joinConfiguration, @NotNull Iterable<? extends ComponentLike> iterable) {
        TextComponent$Builder textComponent$Builder;
        Objects.requireNonNull(joinConfiguration, "config");
        Objects.requireNonNull(iterable, "components");
        Iterator<? extends ComponentLike> iterator = iterable.iterator();
        if (!iterator.hasNext()) {
            return JoinConfigurationImpl.singleElementJoin(joinConfiguration, null);
        }
        ComponentLike componentLike = Objects.requireNonNull(iterator.next(), "Null elements in \"components\" are not allowed");
        int n2 = 0;
        if (!iterator.hasNext()) {
            return JoinConfigurationImpl.singleElementJoin(joinConfiguration, componentLike);
        }
        Component component = joinConfiguration.prefix();
        Component component2 = joinConfiguration.suffix();
        Function<ComponentLike, Component> function = joinConfiguration.convertor();
        Predicate<ComponentLike> predicate = joinConfiguration.predicate();
        Style style = joinConfiguration.parentStyle();
        boolean bl2 = style != Style.empty();
        Component component3 = joinConfiguration.separator();
        boolean bl3 = component3 != null;
        TextComponent$Builder textComponent$Builder2 = textComponent$Builder = bl2 ? (TextComponent$Builder)Component.text().style(style) : Component.text();
        if (component != null) {
            textComponent$Builder.append(component);
        }
        while (componentLike != null) {
            if (!predicate.test(componentLike)) {
                if (!iterator.hasNext()) break;
                componentLike = iterator.next();
                continue;
            }
            textComponent$Builder.append(Objects.requireNonNull(function.apply(componentLike), "Null output from \"convertor\" is not allowed"));
            ++n2;
            if (!iterator.hasNext()) {
                componentLike = null;
                continue;
            }
            componentLike = Objects.requireNonNull(iterator.next(), "Null elements in \"components\" are not allowed");
            if (iterator.hasNext()) {
                if (!bl3) continue;
                textComponent$Builder.append(component3);
                continue;
            }
            Component component4 = null;
            if (n2 > 1) {
                component4 = joinConfiguration.lastSeparatorIfSerial();
            }
            if (component4 == null) {
                component4 = joinConfiguration.lastSeparator();
            }
            if (component4 == null) {
                component4 = joinConfiguration.separator();
            }
            if (component4 == null) continue;
            textComponent$Builder.append(component4);
        }
        if (component2 != null) {
            textComponent$Builder.append(component2);
        }
        return textComponent$Builder.build();
    }

    @NotNull
    static Component singleElementJoin(@NotNull JoinConfiguration joinConfiguration, @Nullable ComponentLike componentLike) {
        boolean bl2;
        Component component = joinConfiguration.prefix();
        Component component2 = joinConfiguration.suffix();
        Function<ComponentLike, Component> function = joinConfiguration.convertor();
        Predicate<ComponentLike> predicate = joinConfiguration.predicate();
        Style style = joinConfiguration.parentStyle();
        boolean bl3 = bl2 = style != Style.empty();
        if (component == null && component2 == null) {
            Component component3 = componentLike == null || !predicate.test(componentLike) ? Component.empty() : function.apply(componentLike);
            return bl2 ? ((TextComponent$Builder)((TextComponent$Builder)Component.text().style(style)).append(component3)).build() : component3;
        }
        TextComponent$Builder textComponent$Builder = Component.text();
        if (component != null) {
            textComponent$Builder.append(component);
        }
        if (componentLike != null && predicate.test(componentLike)) {
            textComponent$Builder.append(function.apply(componentLike));
        }
        if (component2 != null) {
            textComponent$Builder.append(component2);
        }
        return bl2 ? ((TextComponent$Builder)((TextComponent$Builder)Component.text().style(style)).append(textComponent$Builder)).build() : textComponent$Builder.build();
    }

    static /* synthetic */ Component access$900(JoinConfigurationImpl joinConfigurationImpl) {
        return joinConfigurationImpl.separator;
    }

    static /* synthetic */ Component access$1000(JoinConfigurationImpl joinConfigurationImpl) {
        return joinConfigurationImpl.lastSeparator;
    }

    static /* synthetic */ Component access$1100(JoinConfigurationImpl joinConfigurationImpl) {
        return joinConfigurationImpl.prefix;
    }

    static /* synthetic */ Component access$1200(JoinConfigurationImpl joinConfigurationImpl) {
        return joinConfigurationImpl.suffix;
    }

    static /* synthetic */ Function access$1300(JoinConfigurationImpl joinConfigurationImpl) {
        return joinConfigurationImpl.convertor;
    }

    static /* synthetic */ Component access$1400(JoinConfigurationImpl joinConfigurationImpl) {
        return joinConfigurationImpl.lastSeparatorIfSerial;
    }

    static /* synthetic */ Predicate access$1500(JoinConfigurationImpl joinConfigurationImpl) {
        return joinConfigurationImpl.predicate;
    }

    static /* synthetic */ Style access$1600(JoinConfigurationImpl joinConfigurationImpl) {
        return joinConfigurationImpl.rootStyle;
    }

    /* synthetic */ JoinConfigurationImpl(JoinConfigurationImpl$BuilderImpl joinConfigurationImpl$BuilderImpl, JoinConfigurationImpl$1 joinConfigurationImpl$1) {
        this(joinConfigurationImpl$BuilderImpl);
    }
}

