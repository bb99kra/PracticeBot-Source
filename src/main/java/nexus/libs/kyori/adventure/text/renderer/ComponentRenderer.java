/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.renderer;

import java.util.function.Function;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

public interface ComponentRenderer<C> {
    @NotNull
    public Component render(@NotNull Component var1, @NotNull C var2);

    default public <T> ComponentRenderer<T> mapContext(Function<T, C> function) {
        return (component, object) -> this.render(component, function.apply(object));
    }
}

