/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.AbstractComponentBuilder;
import nexus.libs.kyori.adventure.text.ScoreComponent;
import nexus.libs.kyori.adventure.text.ScoreComponent$Builder;
import nexus.libs.kyori.adventure.text.ScoreComponentImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ScoreComponentImpl$BuilderImpl
extends AbstractComponentBuilder<ScoreComponent, ScoreComponent$Builder>
implements ScoreComponent$Builder {
    @Nullable
    private String name;
    @Nullable
    private String objective;
    @Nullable
    private String value;

    ScoreComponentImpl$BuilderImpl() {
    }

    ScoreComponentImpl$BuilderImpl(@NotNull ScoreComponent scoreComponent) {
        super(scoreComponent);
        this.name = scoreComponent.name();
        this.objective = scoreComponent.objective();
        this.value = scoreComponent.value();
    }

    @Override
    @NotNull
    public ScoreComponent$Builder name(@NotNull String string) {
        this.name = Objects.requireNonNull(string, "name");
        return this;
    }

    @Override
    @NotNull
    public ScoreComponent$Builder objective(@NotNull String string) {
        this.objective = Objects.requireNonNull(string, "objective");
        return this;
    }

    @Override
    @Deprecated
    @NotNull
    public ScoreComponent$Builder value(@Nullable String string) {
        this.value = string;
        return this;
    }

    @Override
    @NotNull
    public ScoreComponent build() {
        if (this.name == null) {
            throw new IllegalStateException("name must be set");
        }
        if (this.objective == null) {
            throw new IllegalStateException("objective must be set");
        }
        return ScoreComponentImpl.create(this.children, this.buildStyle(), this.name, this.objective, this.value);
    }
}

