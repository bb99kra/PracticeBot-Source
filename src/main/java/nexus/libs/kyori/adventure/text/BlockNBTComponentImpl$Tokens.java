package nexus.libs.kyori.adventure.text;

import java.util.regex.Pattern;

final class BlockNBTComponentImpl$Tokens {
   static final Pattern LOCAL_PATTERN = Pattern.compile("^\\^(-?\\d+(\\.\\d+)?) \\^(-?\\d+(\\.\\d+)?) \\^(-?\\d+(\\.\\d+)?)$");
   static final Pattern WORLD_PATTERN = Pattern.compile("^(~?)(-?\\d+) (~?)(-?\\d+) (~?)(-?\\d+)$");
   static final String LOCAL_SYMBOL = "^";
   static final String RELATIVE_SYMBOL = "~";
   static final String ABSOLUTE_SYMBOL = "";

   private BlockNBTComponentImpl$Tokens() {
   }

   static BlockNBTComponent$WorldPos$Coordinate deserializeCoordinate(String var0, String var1) {
      int var2 = Integer.parseInt(var1);
      if (var0.equals("")) {
         return BlockNBTComponent$WorldPos$Coordinate.absolute(var2);
      } else if (var0.equals("~")) {
         return BlockNBTComponent$WorldPos$Coordinate.relative(var2);
      } else {
         throw new AssertionError();
      }
   }

   static String serializeLocal(double var0) {
      return "^" + var0;
   }

   static String serializeCoordinate(BlockNBTComponent$WorldPos$Coordinate var0) {
      return (var0.type() == BlockNBTComponent$WorldPos$Coordinate$Type.RELATIVE ? "~" : "") + var0.value();
   }
}
