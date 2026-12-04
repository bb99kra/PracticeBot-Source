/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.inventory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import nexus.libs.kyori.adventure.inventory.Book$Builder;
import nexus.libs.kyori.adventure.inventory.BookImpl;
import nexus.libs.kyori.adventure.inventory.BookImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.util.Buildable;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Book
extends Buildable<Book, Book$Builder>,
Examinable {
    @NotNull
    public static Book book(@NotNull Component component, @NotNull Component component2, @NotNull Collection<Component> collection) {
        return new BookImpl(component, component2, new ArrayList<Component>(collection));
    }

    @NotNull
    public static Book book(@NotNull Component component, @NotNull Component component2, Component ... componentArray) {
        return Book.book(component, component2, Arrays.asList(componentArray));
    }

    @NotNull
    public static Book$Builder builder() {
        return new BookImpl$BuilderImpl();
    }

    @NotNull
    public Component title();

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public Book title(@NotNull Component var1);

    @NotNull
    public Component author();

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public Book author(@NotNull Component var1);

    @NotNull
    public List<Component> pages();

    @Contract(value="_ -> new", pure=true)
    @NotNull
    default public Book pages(Component ... componentArray) {
        return this.pages(Arrays.asList(componentArray));
    }

    @Contract(value="_ -> new", pure=true)
    @NotNull
    public Book pages(@NotNull List<Component> var1);

    @Override
    @NotNull
    default public Book$Builder toBuilder() {
        return Book.builder().title(this.title()).author(this.author()).pages(this.pages());
    }
}

