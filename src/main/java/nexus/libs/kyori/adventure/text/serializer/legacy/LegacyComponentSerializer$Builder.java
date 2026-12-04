package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.util.List;
import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface LegacyComponentSerializer$Builder extends AbstractBuilder<LegacyComponentSerializer>, Buildable$Builder<LegacyComponentSerializer> {
   @NotNull
   LegacyComponentSerializer$Builder character(char var1);

   @NotNull
   LegacyComponentSerializer$Builder hexCharacter(char var1);

   @NotNull
   LegacyComponentSerializer$Builder extractUrls();

   @NotNull
   LegacyComponentSerializer$Builder extractUrls(@NotNull Pattern var1);

   @NotNull
   LegacyComponentSerializer$Builder extractUrls(@Nullable Style var1);

   @NotNull
   LegacyComponentSerializer$Builder extractUrls(@NotNull Pattern var1, @Nullable Style var2);

   @NotNull
   LegacyComponentSerializer$Builder hexColors();

   @NotNull
   LegacyComponentSerializer$Builder useUnusualXRepeatedCharacterHexFormat();

   @NotNull
   LegacyComponentSerializer$Builder flattener(@NotNull ComponentFlattener var1);

   @NotNull
   LegacyComponentSerializer$Builder formats(@NotNull List<CharacterAndFormat> var1);

   @NotNull
   LegacyComponentSerializer build();
}
