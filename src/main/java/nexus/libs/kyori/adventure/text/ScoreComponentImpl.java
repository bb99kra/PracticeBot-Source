/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.text.AbstractComponent;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.ScoreComponent;
import nexus.libs.kyori.adventure.text.ScoreComponent$Builder;
import nexus.libs.kyori.adventure.text.ScoreComponentImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.format.Style;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ScoreComponentImpl
extends AbstractComponent
implements ScoreComponent {
    private final String name;
    private final String objective;
    @Deprecated
    @Nullable
    private final String value;

    static ScoreComponent create(@NotNull List<? extends ComponentLike> list, @NotNull Style style, @NotNull String string, @NotNull String string2, @Nullable String string3) {
        return new ScoreComponentImpl(ComponentLike.asComponents(list, IS_NOT_EMPTY), Objects.requireNonNull(style, "style"), Objects.requireNonNull(string, "name"), Objects.requireNonNull(string2, "objective"), string3);
    }

    ScoreComponentImpl(@NotNull List<Component> list, @NotNull Style style, @NotNull String string, @NotNull String string2, @Nullable String string3) {
        super(list, style);
        this.name = string;
        this.objective = string2;
        this.value = string3;
    }

    @Override
    @NotNull
    public String name() {
        return this.name;
    }

    @Override
    @NotNull
    public ScoreComponent name(@NotNull String string) {
        if (Objects.equals(this.name, string)) {
            return this;
        }
        return ScoreComponentImpl.create(this.children, this.style, string, this.objective, this.value);
    }

    @Override
    @NotNull
    public String objective() {
        return this.objective;
    }

    @Override
    @NotNull
    public ScoreComponent objective(@NotNull String string) {
        if (Objects.equals(this.objective, string)) {
            return this;
        }
        return ScoreComponentImpl.create(this.children, this.style, this.name, string, this.value);
    }

    @Override
    @Deprecated
    @Nullable
    public String value() {
        return this.value;
    }

    @Override
    @Deprecated
    @NotNull
    public ScoreComponent value(@Nullable String string) {
        if (Objects.equals(this.value, string)) {
            return this;
        }
        return ScoreComponentImpl.create(this.children, this.style, this.name, this.objective, string);
    }

    @Override
    @NotNull
    public ScoreComponent children(@NotNull List<? extends ComponentLike> list) {
        return ScoreComponentImpl.create(list, this.style, this.name, this.objective, this.value);
    }

    @Override
    @NotNull
    public ScoreComponent style(@NotNull Style style) {
        return ScoreComponentImpl.create(this.children, style, this.name, this.objective, this.value);
    }

    @Override
    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof ScoreComponent)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        ScoreComponent scoreComponent = (ScoreComponent)object;
        return Objects.equals(this.name, scoreComponent.name()) && Objects.equals(this.objective, scoreComponent.objective()) && Objects.equals(this.value, scoreComponent.value());
    }

    @Override
    public int hashCode() {
        int n2 = super.hashCode();
        n2 = 31 * n2 + this.name.hashCode();
        n2 = 31 * n2 + this.objective.hashCode();
        n2 = 31 * n2 + Objects.hashCode(this.value);
        return n2;
    }

    @Override
    public String toString() {
        return Internals.toString(this);
    }

    @Override
    @NotNull
    public ScoreComponent$Builder toBuilder() {
        return new ScoreComponentImpl$BuilderImpl(this);
    }
}

