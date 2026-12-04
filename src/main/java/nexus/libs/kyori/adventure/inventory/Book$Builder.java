/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.inventory;

import java.util.Collection;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.inventory.Book;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface Book$Builder
extends AbstractBuilder<Book>,
Buildable$Builder<Book> {
    @Contract(value="_ -> this")
    @NotNull
    public Book$Builder title(@NotNull Component var1);

    @Contract(value="_ -> this")
    @NotNull
    public Book$Builder author(@NotNull Component var1);

    @Contract(value="_ -> this")
    @NotNull
    public Book$Builder addPage(@NotNull Component var1);

    @Contract(value="_ -> this")
    @NotNull
    public Book$Builder pages(Component ... var1);

    @Contract(value="_ -> this")
    @NotNull
    public Book$Builder pages(@NotNull Collection<Component> var1);

    @Override
    @NotNull
    public Book build();
}

