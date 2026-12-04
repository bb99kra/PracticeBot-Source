package nexus.libs.kyori.adventure.text;

import java.util.regex.Matcher;
import nexus.libs.kyori.examination.Examinable;
import org.jetbrains.annotations.NotNull;

public interface BlockNBTComponent$Pos extends Examinable {
   @NotNull
   static BlockNBTComponent$Pos fromString(@NotNull String var0) {
      Matcher var1 = BlockNBTComponentImpl$Tokens.LOCAL_PATTERN.matcher(var0);
      if (var1.matches()) {
         return BlockNBTComponent$LocalPos.localPos(Double.parseDouble(var1.group(1)), Double.parseDouble(var1.group(3)), Double.parseDouble(var1.group(5)));
      } else {
         Matcher var2 = BlockNBTComponentImpl$Tokens.WORLD_PATTERN.matcher(var0);
         if (var2.matches()) {
            return BlockNBTComponent$WorldPos.worldPos(
               BlockNBTComponentImpl$Tokens.deserializeCoordinate(var2.group(1), var2.group(2)),
               BlockNBTComponentImpl$Tokens.deserializeCoordinate(var2.group(3), var2.group(4)),
               BlockNBTComponentImpl$Tokens.deserializeCoordinate(var2.group(5), var2.group(6))
            );
         } else {
            throw new IllegalArgumentException("Cannot convert position specification '" + var0 + "' into a position");
         }
      }
   }

   @NotNull
   String asString();
}
