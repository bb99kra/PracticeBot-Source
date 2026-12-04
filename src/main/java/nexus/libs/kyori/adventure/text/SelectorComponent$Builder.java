package nexus.libs.kyori.adventure.text;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface SelectorComponent$Builder extends ComponentBuilder<SelectorComponent, SelectorComponent$Builder> {
   @Contract("_ -> this")
   @NotNull
   SelectorComponent$Builder pattern(@NotNull String var1);

   @Contract("_ -> this")
   @NotNull
   SelectorComponent$Builder separator(@Nullable ComponentLike var1);
}
