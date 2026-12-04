package nexus.libs.kyori.adventure.text;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface TextComponent$Builder extends ComponentBuilder<TextComponent, TextComponent$Builder> {
   @NotNull
   String content();

   @Contract("_ -> this")
   @NotNull
   TextComponent$Builder content(@NotNull String var1);
}
