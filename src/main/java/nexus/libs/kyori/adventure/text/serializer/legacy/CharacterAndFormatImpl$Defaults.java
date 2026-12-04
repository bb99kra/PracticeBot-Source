package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class CharacterAndFormatImpl$Defaults {
   static final List<CharacterAndFormat> DEFAULTS = createDefaults();

   private CharacterAndFormatImpl$Defaults() {
   }

   static List<CharacterAndFormat> createDefaults() {
      ArrayList var0 = new ArrayList(22);
      var0.add(CharacterAndFormat.BLACK);
      var0.add(CharacterAndFormat.DARK_BLUE);
      var0.add(CharacterAndFormat.DARK_GREEN);
      var0.add(CharacterAndFormat.DARK_AQUA);
      var0.add(CharacterAndFormat.DARK_RED);
      var0.add(CharacterAndFormat.DARK_PURPLE);
      var0.add(CharacterAndFormat.GOLD);
      var0.add(CharacterAndFormat.GRAY);
      var0.add(CharacterAndFormat.DARK_GRAY);
      var0.add(CharacterAndFormat.BLUE);
      var0.add(CharacterAndFormat.GREEN);
      var0.add(CharacterAndFormat.AQUA);
      var0.add(CharacterAndFormat.RED);
      var0.add(CharacterAndFormat.LIGHT_PURPLE);
      var0.add(CharacterAndFormat.YELLOW);
      var0.add(CharacterAndFormat.WHITE);
      var0.add(CharacterAndFormat.OBFUSCATED);
      var0.add(CharacterAndFormat.BOLD);
      var0.add(CharacterAndFormat.STRIKETHROUGH);
      var0.add(CharacterAndFormat.UNDERLINED);
      var0.add(CharacterAndFormat.ITALIC);
      var0.add(CharacterAndFormat.RESET);
      return Collections.unmodifiableList(var0);
   }
}
