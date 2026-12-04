package nexus.libs.kyori.adventure.text.serializer.legacy;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.serializer.ComponentSerializer;
import nexus.libs.kyori.adventure.util.Buildable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface LegacyComponentSerializer
   extends ComponentSerializer<Component, TextComponent, String>,
   Buildable<LegacyComponentSerializer, LegacyComponentSerializer$Builder> {
   char SECTION_CHAR = '§';
   char AMPERSAND_CHAR = '&';
   char HEX_CHAR = '#';

   @NotNull
   static LegacyComponentSerializer legacySection() {
      return LegacyComponentSerializerImpl$Instances.SECTION;
   }

   @NotNull
   static LegacyComponentSerializer legacyAmpersand() {
      return LegacyComponentSerializerImpl$Instances.AMPERSAND;
   }

   @NotNull
   static LegacyComponentSerializer legacy(char var0) {
      if (var0 == 167) {
         return legacySection();
      } else {
         return var0 == '&' ? legacyAmpersand() : builder().character(var0).build();
      }
   }

   @Nullable
   static LegacyFormat parseChar(char var0) {
      return LegacyComponentSerializerImpl.legacyFormat(var0);
   }

   @NotNull
   static LegacyComponentSerializer$Builder builder() {
      return new LegacyComponentSerializerImpl$BuilderImpl();
   }

   @NotNull
   TextComponent deserialize(@NotNull String var1);

   @NotNull
   String serialize(@NotNull Component var1);
}
