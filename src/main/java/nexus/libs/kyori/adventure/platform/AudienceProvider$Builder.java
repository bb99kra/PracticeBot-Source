/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform;

import java.util.function.Function;
import nexus.libs.kyori.adventure.platform.AudienceProvider;
import nexus.libs.kyori.adventure.pointer.Pointered;
import nexus.libs.kyori.adventure.text.renderer.ComponentRenderer;
import org.jetbrains.annotations.NotNull;

public interface AudienceProvider$Builder<P extends AudienceProvider, B extends AudienceProvider$Builder<P, B>> {
    @NotNull
    public B componentRenderer(@NotNull ComponentRenderer<Pointered> var1);

    @NotNull
    public B partition(@NotNull Function<Pointered, ?> var1);

    @NotNull
    default public <T> B componentRenderer(@NotNull Function<Pointered, T> function, @NotNull ComponentRenderer<T> componentRenderer) {
        return this.partition(function).componentRenderer(componentRenderer.mapContext(function));
    }

    @NotNull
    public P build();
}

