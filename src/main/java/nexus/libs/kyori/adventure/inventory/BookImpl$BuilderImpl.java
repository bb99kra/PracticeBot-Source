/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.inventory;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.inventory.Book;
import nexus.libs.kyori.adventure.inventory.Book$Builder;
import nexus.libs.kyori.adventure.inventory.BookImpl;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

final class BookImpl$BuilderImpl
implements Book$Builder {
    private Component title = Component.empty();
    private Component author = Component.empty();
    private final List<Component> pages = new ArrayList<Component>();

    BookImpl$BuilderImpl() {
    }

    @Override
    @NotNull
    public Book$Builder title(@NotNull Component component) {
        this.title = Objects.requireNonNull(component, "title");
        return this;
    }

    @Override
    @NotNull
    public Book$Builder author(@NotNull Component component) {
        this.author = Objects.requireNonNull(component, "author");
        return this;
    }

    @Override
    @NotNull
    public Book$Builder addPage(@NotNull Component component) {
        this.pages.add(Objects.requireNonNull(component, "page"));
        return this;
    }

    @Override
    @NotNull
    public Book$Builder pages(@NotNull Collection<Component> collection) {
        this.pages.addAll(Objects.requireNonNull(collection, "pages"));
        return this;
    }

    @Override
    @NotNull
    public Book$Builder pages(Component ... componentArray) {
        Collections.addAll(this.pages, componentArray);
        return this;
    }

    @Override
    @NotNull
    public Book build() {
        return new BookImpl(this.title, this.author, new ArrayList<Component>(this.pages));
    }
}

