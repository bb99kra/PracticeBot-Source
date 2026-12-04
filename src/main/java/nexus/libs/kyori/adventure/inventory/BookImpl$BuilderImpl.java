package nexus.libs.kyori.adventure.inventory;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

final class BookImpl$BuilderImpl implements Book$Builder {
   private Component title = Component.empty();
   private Component author = Component.empty();
   private final List<Component> pages = new ArrayList<>();

   @NotNull
   @Override
   public Book$Builder title(@NotNull Component var1) {
      this.title = Objects.requireNonNull(var1, "title");
      return this;
   }

   @NotNull
   @Override
   public Book$Builder author(@NotNull Component var1) {
      this.author = Objects.requireNonNull(var1, "author");
      return this;
   }

   @NotNull
   @Override
   public Book$Builder addPage(@NotNull Component var1) {
      this.pages.add(Objects.requireNonNull(var1, "page"));
      return this;
   }

   @NotNull
   @Override
   public Book$Builder pages(@NotNull Collection<Component> var1) {
      this.pages.addAll(Objects.requireNonNull(var1, "pages"));
      return this;
   }

   @NotNull
   @Override
   public Book$Builder pages(@NotNull Component... var1) {
      Collections.addAll(this.pages, var1);
      return this;
   }

   @NotNull
   @Override
   public Book build() {
      return new BookImpl(this.title, this.author, new ArrayList<>(this.pages));
   }
}
