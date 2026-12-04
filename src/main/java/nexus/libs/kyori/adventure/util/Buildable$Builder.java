/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.util;

import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

@Deprecated
public interface Buildable$Builder<R>
extends AbstractBuilder<R> {
    @Override
    @Contract(value="-> new", pure=true)
    @NotNull
    public R build();
}

