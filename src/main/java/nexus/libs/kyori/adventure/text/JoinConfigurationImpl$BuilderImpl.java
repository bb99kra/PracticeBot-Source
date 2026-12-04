/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.JoinConfiguration;
import nexus.libs.kyori.adventure.text.JoinConfiguration$Builder;
import nexus.libs.kyori.adventure.text.JoinConfigurationImpl;
import nexus.libs.kyori.adventure.text.JoinConfigurationImpl$1;
import nexus.libs.kyori.adventure.text.format.Style;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class JoinConfigurationImpl$BuilderImpl
implements JoinConfiguration$Builder {
    private ComponentLike prefix;
    private ComponentLike suffix;
    private ComponentLike separator;
    private ComponentLike lastSeparator;
    private ComponentLike lastSeparatorIfSerial;
    private Function<ComponentLike, Component> convertor;
    private Predicate<ComponentLike> predicate;
    private Style rootStyle;

    JoinConfigurationImpl$BuilderImpl() {
        this(JoinConfigurationImpl.NULL);
    }

    private JoinConfigurationImpl$BuilderImpl(@NotNull JoinConfigurationImpl joinConfigurationImpl) {
        this.separator = JoinConfigurationImpl.access$900(joinConfigurationImpl);
        this.lastSeparator = JoinConfigurationImpl.access$1000(joinConfigurationImpl);
        this.prefix = JoinConfigurationImpl.access$1100(joinConfigurationImpl);
        this.suffix = JoinConfigurationImpl.access$1200(joinConfigurationImpl);
        this.convertor = JoinConfigurationImpl.access$1300(joinConfigurationImpl);
        this.lastSeparatorIfSerial = JoinConfigurationImpl.access$1400(joinConfigurationImpl);
        this.predicate = JoinConfigurationImpl.access$1500(joinConfigurationImpl);
        this.rootStyle = JoinConfigurationImpl.access$1600(joinConfigurationImpl);
    }

    @Override
    @NotNull
    public JoinConfiguration$Builder prefix(@Nullable ComponentLike componentLike) {
        this.prefix = componentLike;
        return this;
    }

    @Override
    @NotNull
    public JoinConfiguration$Builder suffix(@Nullable ComponentLike componentLike) {
        this.suffix = componentLike;
        return this;
    }

    @Override
    @NotNull
    public JoinConfiguration$Builder separator(@Nullable ComponentLike componentLike) {
        this.separator = componentLike;
        return this;
    }

    @Override
    @NotNull
    public JoinConfiguration$Builder lastSeparator(@Nullable ComponentLike componentLike) {
        this.lastSeparator = componentLike;
        return this;
    }

    @Override
    @NotNull
    public JoinConfiguration$Builder lastSeparatorIfSerial(@Nullable ComponentLike componentLike) {
        this.lastSeparatorIfSerial = componentLike;
        return this;
    }

    @Override
    @NotNull
    public JoinConfiguration$Builder convertor(@NotNull Function<ComponentLike, Component> function) {
        this.convertor = Objects.requireNonNull(function, "convertor");
        return this;
    }

    @Override
    @NotNull
    public JoinConfiguration$Builder predicate(@NotNull Predicate<ComponentLike> predicate) {
        this.predicate = Objects.requireNonNull(predicate, "predicate");
        return this;
    }

    @Override
    @NotNull
    public JoinConfiguration$Builder parentStyle(@NotNull Style style) {
        this.rootStyle = Objects.requireNonNull(style, "rootStyle");
        return this;
    }

    @Override
    @NotNull
    public JoinConfiguration build() {
        return new JoinConfigurationImpl(this, null);
    }

    static /* synthetic */ ComponentLike access$000(JoinConfigurationImpl$BuilderImpl joinConfigurationImpl$BuilderImpl) {
        return joinConfigurationImpl$BuilderImpl.prefix;
    }

    static /* synthetic */ ComponentLike access$100(JoinConfigurationImpl$BuilderImpl joinConfigurationImpl$BuilderImpl) {
        return joinConfigurationImpl$BuilderImpl.suffix;
    }

    static /* synthetic */ ComponentLike access$200(JoinConfigurationImpl$BuilderImpl joinConfigurationImpl$BuilderImpl) {
        return joinConfigurationImpl$BuilderImpl.separator;
    }

    static /* synthetic */ ComponentLike access$300(JoinConfigurationImpl$BuilderImpl joinConfigurationImpl$BuilderImpl) {
        return joinConfigurationImpl$BuilderImpl.lastSeparator;
    }

    static /* synthetic */ ComponentLike access$400(JoinConfigurationImpl$BuilderImpl joinConfigurationImpl$BuilderImpl) {
        return joinConfigurationImpl$BuilderImpl.lastSeparatorIfSerial;
    }

    static /* synthetic */ Function access$500(JoinConfigurationImpl$BuilderImpl joinConfigurationImpl$BuilderImpl) {
        return joinConfigurationImpl$BuilderImpl.convertor;
    }

    static /* synthetic */ Predicate access$600(JoinConfigurationImpl$BuilderImpl joinConfigurationImpl$BuilderImpl) {
        return joinConfigurationImpl$BuilderImpl.predicate;
    }

    static /* synthetic */ Style access$700(JoinConfigurationImpl$BuilderImpl joinConfigurationImpl$BuilderImpl) {
        return joinConfigurationImpl$BuilderImpl.rootStyle;
    }

    /* synthetic */ JoinConfigurationImpl$BuilderImpl(JoinConfigurationImpl joinConfigurationImpl, JoinConfigurationImpl$1 joinConfigurationImpl$1) {
        this(joinConfigurationImpl);
    }
}

