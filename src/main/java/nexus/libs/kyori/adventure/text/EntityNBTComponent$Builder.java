/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import nexus.libs.kyori.adventure.text.EntityNBTComponent;
import nexus.libs.kyori.adventure.text.NBTComponentBuilder;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface EntityNBTComponent$Builder
extends NBTComponentBuilder<EntityNBTComponent, EntityNBTComponent$Builder> {
    @Contract(value="_ -> this")
    @NotNull
    public EntityNBTComponent$Builder selector(@NotNull String var1);
}

