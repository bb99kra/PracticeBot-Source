package nexus.libs.kyori.adventure.inventory;

import java.util.Collection;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface Book$Builder extends AbstractBuilder<Book>, Buildable$Builder<Book> {
   @Contract("_ -> this")
   @NotNull
   Book$Builder title(@NotNull Component var1);

   @Contract("_ -> this")
   @NotNull
   Book$Builder author(@NotNull Component var1);

   @Contract("_ -> this")
   @NotNull
   Book$Builder addPage(@NotNull Component var1);

   @Contract("_ -> this")
   @NotNull
   Book$Builder pages(@NotNull Component... var1);

   @Contract("_ -> this")
   @NotNull
   Book$Builder pages(@NotNull Collection<Component> var1);

   @NotNull
   Book build();
}
