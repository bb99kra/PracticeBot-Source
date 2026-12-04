package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.TextComponent;
import nexus.libs.kyori.adventure.text.TextComponent$Builder;
import nexus.libs.kyori.adventure.text.TextReplacementConfig;
import nexus.libs.kyori.adventure.text.flattener.ComponentFlattener;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;
import nexus.libs.kyori.adventure.text.format.TextFormat;
import nexus.libs.kyori.adventure.util.Services;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class LegacyComponentSerializerImpl implements LegacyComponentSerializer {
   static final Pattern DEFAULT_URL_PATTERN = Pattern.compile("(?:(https?)://)?([-\\w_.]+\\.\\w{2,})(/([A-Za-z0-9\\-._~!$&'()*+,;=:@/]|%[0-9A-Fa-f]{2})*)?");
   static final Pattern URL_SCHEME_PATTERN = Pattern.compile("^[a-z][a-z0-9+\\-.]*:");
   private static final TextDecoration[] DECORATIONS = TextDecoration.values();
   private static final char LEGACY_BUNGEE_HEX_CHAR = 'x';
   private static final Optional<LegacyComponentSerializer$Provider> SERVICE = Services.service(LegacyComponentSerializer$Provider.class);
   static final Consumer<LegacyComponentSerializer$Builder> BUILDER = SERVICE.map(LegacyComponentSerializer$Provider::legacy).orElseGet(() -> var0 -> {});
   private final char character;
   private final char hexCharacter;
   @Nullable
   private final TextReplacementConfig urlReplacementConfig;
   private final boolean hexColours;
   private final boolean useTerriblyStupidHexFormat;
   private final ComponentFlattener flattener;
   private final CharacterAndFormatSet formats;

   LegacyComponentSerializerImpl(
      char var1, char var2, @Nullable TextReplacementConfig var3, boolean var4, boolean var5, ComponentFlattener var6, CharacterAndFormatSet var7
   ) {
      this.character = var1;
      this.hexCharacter = var2;
      this.urlReplacementConfig = var3;
      this.hexColours = var4;
      this.useTerriblyStupidHexFormat = var5;
      this.flattener = var6;
      this.formats = var7;
   }

   @Nullable
   private LegacyComponentSerializerImpl$FormatCodeType determineFormatType(char var1, String var2, int var3) {
      if (var3 >= 14) {
         int var4 = var3 - 14;
         int var5 = var3 - 13;
         if (var2.charAt(var4) == this.character && var2.charAt(var5) == 'x') {
            return LegacyComponentSerializerImpl$FormatCodeType.BUNGEECORD_UNUSUAL_HEX;
         }
      }

      if (var1 == this.hexCharacter && var2.length() - var3 >= 6) {
         return LegacyComponentSerializerImpl$FormatCodeType.KYORI_HEX;
      } else {
         return this.formats.characters.indexOf(var1) != -1 ? LegacyComponentSerializerImpl$FormatCodeType.MOJANG_LEGACY : null;
      }
   }

   @Nullable
   static LegacyFormat legacyFormat(char var0) {
      int var1 = CharacterAndFormatSet.DEFAULT.characters.indexOf(var0);
      if (var1 != -1) {
         TextFormat var2 = CharacterAndFormatSet.DEFAULT.formats.get(var1);
         if (var2 instanceof NamedTextColor) {
            return new LegacyFormat((NamedTextColor)var2);
         }

         if (var2 instanceof TextDecoration) {
            return new LegacyFormat((TextDecoration)var2);
         }

         if (var2 instanceof Reset) {
            return LegacyFormat.RESET;
         }
      }

      return null;
   }

   @Nullable
   private LegacyComponentSerializerImpl$DecodedFormat decodeTextFormat(char var1, String var2, int var3) {
      LegacyComponentSerializerImpl$FormatCodeType var4 = this.determineFormatType(var1, var2, var3);
      if (var4 == null) {
         return null;
      } else {
         if (var4 == LegacyComponentSerializerImpl$FormatCodeType.KYORI_HEX) {
            TextColor var5 = tryParseHexColor(var2.substring(var3, var3 + 6));
            if (var5 != null) {
               return new LegacyComponentSerializerImpl$DecodedFormat(var4, var5, null);
            }
         } else {
            if (var4 == LegacyComponentSerializerImpl$FormatCodeType.MOJANG_LEGACY) {
               return new LegacyComponentSerializerImpl$DecodedFormat(var4, this.formats.formats.get(this.formats.characters.indexOf(var1)), null);
            }

            if (var4 == LegacyComponentSerializerImpl$FormatCodeType.BUNGEECORD_UNUSUAL_HEX) {
               StringBuilder var7 = new StringBuilder(6);

               for (int var6 = var3 - 1; var6 >= var3 - 11; var6 -= 2) {
                  var7.append(var2.charAt(var6));
               }

               TextColor var8 = tryParseHexColor(var7.reverse().toString());
               if (var8 != null) {
                  return new LegacyComponentSerializerImpl$DecodedFormat(var4, var8, null);
               }
            }
         }

         return null;
      }
   }

   @Nullable
   private static TextColor tryParseHexColor(String var0) {
      try {
         int var1 = Integer.parseInt(var0, 16);
         return TextColor.color(var1);
      } catch (NumberFormatException var2) {
         return null;
      }
   }

   private static boolean isHexTextColor(TextFormat var0) {
      return var0 instanceof TextColor && !(var0 instanceof NamedTextColor);
   }

   @Nullable
   private String toLegacyCode(TextFormat var1) {
      if (isHexTextColor((TextFormat)var1)) {
         TextColor var2 = (TextColor)var1;
         if (this.hexColours) {
            String var3 = String.format("%06x", var2.value());
            if (!this.useTerriblyStupidHexFormat) {
               return this.hexCharacter + var3;
            }

            StringBuilder var4 = new StringBuilder(String.valueOf('x'));
            int var5 = 0;

            for (int var6 = var3.length(); var5 < var6; var5++) {
               var4.append(this.character).append(var3.charAt(var5));
            }

            return var4.toString();
         }

         if (!(var2 instanceof NamedTextColor)) {
            var1 = TextColor.nearestColorTo(this.formats.colors, var2);
         }
      }

      int var7 = this.formats.formats.indexOf(var1);
      return var7 == -1 ? null : Character.toString(this.formats.characters.charAt(var7));
   }

   private TextComponent extractUrl(TextComponent var1) {
      if (this.urlReplacementConfig == null) {
         return var1;
      } else {
         Component var2 = var1.replaceText(this.urlReplacementConfig);
         return var2 instanceof TextComponent ? (TextComponent)var2 : Component.text().append(var2).build();
      }
   }

   @NotNull
   @Override
   public TextComponent deserialize(@NotNull String var1) {
      int var2 = var1.lastIndexOf(this.character, var1.length() - 2);
      if (var2 == -1) {
         return this.extractUrl(Component.text(var1));
      } else {
         ArrayList var3 = new ArrayList();
         TextComponent$Builder var4 = null;
         boolean var5 = false;
         int var6 = var1.length();

         do {
            LegacyComponentSerializerImpl$DecodedFormat var7 = this.decodeTextFormat(var1.charAt(var2 + 1), var1, var2 + 2);
            if (var7 != null) {
               int var8 = var2 + (var7.encodedFormat == LegacyComponentSerializerImpl$FormatCodeType.KYORI_HEX ? 8 : 2);
               if (var8 != var6) {
                  if (var4 != null) {
                     if (var5) {
                        var3.add(var4.build());
                        var5 = false;
                        var4 = Component.text();
                     } else {
                        var4 = Component.text().append(var4.build());
                     }
                  } else {
                     var4 = Component.text();
                  }

                  var4.content(var1.substring(var8, var6));
               } else if (var4 == null) {
                  var4 = Component.text();
               }

               if (!var5) {
                  var5 = applyFormat(var4, var7.format);
               }

               if (var7.encodedFormat == LegacyComponentSerializerImpl$FormatCodeType.BUNGEECORD_UNUSUAL_HEX) {
                  var2 -= 12;
               }

               var6 = var2;
            }

            var2 = var1.lastIndexOf(this.character, var2 - 1);
         } while (var2 != -1);

         if (var4 != null) {
            var3.add(var4.build());
         }

         String var9 = var6 > 0 ? var1.substring(0, var6) : "";
         if (var3.size() == 1 && var9.isEmpty()) {
            return this.extractUrl((TextComponent)var3.get(0));
         } else {
            Collections.reverse(var3);
            return this.extractUrl(Component.text().content(var9).append(var3).build());
         }
      }
   }

   @NotNull
   @Override
   public String serialize(@NotNull Component var1) {
      LegacyComponentSerializerImpl$Cereal var2 = new LegacyComponentSerializerImpl$Cereal(this, null);
      this.flattener.flatten(var1, var2);
      return var2.toString();
   }

   private static boolean applyFormat(TextComponent$Builder var0, @NotNull TextFormat var1) {
      if (var1 instanceof TextColor) {
         var0.colorIfAbsent((TextColor)var1);
         return true;
      } else if (var1 instanceof TextDecoration) {
         var0.decoration((TextDecoration)var1, TextDecoration$State.TRUE);
         return false;
      } else if (var1 instanceof Reset) {
         return true;
      } else {
         throw new IllegalArgumentException(String.format("unknown format '%s'", var1.getClass()));
      }
   }

   @NotNull
   public LegacyComponentSerializer$Builder toBuilder() {
      return new LegacyComponentSerializerImpl$BuilderImpl(this);
   }
}
