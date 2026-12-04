package nexus.libs.kyori.adventure.text;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ScoreComponent$Builder extends ComponentBuilder<ScoreComponent, ScoreComponent$Builder> {
   @Contract("_ -> this")
   @NotNull
   ScoreComponent$Builder name(@NotNull String var1);

   @Contract("_ -> this")
   @NotNull
   ScoreComponent$Builder objective(@NotNull String var1);

   @Deprecated
   @Contract("_ -> this")
   @NotNull
   ScoreComponent$Builder value(@Nullable String var1);
}
