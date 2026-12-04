/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.flattener;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener$Builder;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattenerImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.flattener.FlattenerListener;
import nexus.libs.kyori.adventure.util.Buildable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface ComponentFlattener
extends Buildable<ComponentFlattener, ComponentFlattener$Builder> {
    public static final int NO_NESTING_LIMIT = -1;

    @NotNull
    public static ComponentFlattener$Builder builder() {
        return new ComponentFlattenerImpl$BuilderImpl();
    }

    @NotNull
    public static ComponentFlattener basic() {
        return ComponentFlattenerImpl.BASIC;
    }

    @NotNull
    public static ComponentFlattener textOnly() {
        return ComponentFlattenerImpl.TEXT_ONLY;
    }

    public void flatten(@NotNull Component var1, @NotNull FlattenerListener var2);
}

