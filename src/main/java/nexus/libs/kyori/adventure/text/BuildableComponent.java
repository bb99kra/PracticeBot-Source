/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentBuilder;
import nexus.libs.kyori.adventure.util.Buildable;
import org.jetbrains.annotations.NotNull;

@Deprecated
public interface BuildableComponent<C extends BuildableComponent<C, B>, B extends ComponentBuilder<C, B>>
extends Component,
Buildable<C, B> {
    @Override
    @NotNull
    public B toBuilder();
}

