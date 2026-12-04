package nexus.libs.kyori.adventure.text.serializer.legacy;

import nexus.libs.kyori.adventure.text.format.TextFormat;

final class LegacyComponentSerializerImpl$DecodedFormat {
   final LegacyComponentSerializerImpl$FormatCodeType encodedFormat;
   final TextFormat format;

   private LegacyComponentSerializerImpl$DecodedFormat(LegacyComponentSerializerImpl$FormatCodeType var1, TextFormat var2) {
      if (var2 == null) {
         throw new IllegalStateException("No format found");
      } else {
         this.encodedFormat = var1;
         this.format = var2;
      }
   }
}
