package nexus.libs.kyori.adventure.nbt;

final class Tokens {
   static final char COMPOUND_BEGIN = '{';
   static final char COMPOUND_END = '}';
   static final char COMPOUND_KEY_TERMINATOR = ':';
   static final char ARRAY_BEGIN = '[';
   static final char ARRAY_END = ']';
   static final char ARRAY_SIGNATURE_SEPARATOR = ';';
   static final char VALUE_SEPARATOR = ',';
   static final char SINGLE_QUOTE = '\'';
   static final char DOUBLE_QUOTE = '"';
   static final char ESCAPE_MARKER = '\\';
   static final char TYPE_BYTE = 'b';
   static final char TYPE_SHORT = 's';
   static final char TYPE_INT = 'i';
   static final char TYPE_LONG = 'l';
   static final char TYPE_FLOAT = 'f';
   static final char TYPE_DOUBLE = 'd';
   static final char TYPE_SIGNED = 's';
   static final char TYPE_UNSIGNED = 'u';
   static final String LITERAL_TRUE = "true";
   static final String LITERAL_FALSE = "false";
   static final String NEWLINE = System.getProperty("line.separator", "\n");
   static final char EOF = '\u0000';

   private Tokens() {
   }

   static boolean id(char var0) {
      return var0 >= 'a' && var0 <= 'z' || var0 >= 'A' && var0 <= 'Z' || var0 >= '0' && var0 <= '9' || var0 == '-' || var0 == '_' || var0 == '.' || var0 == '+';
   }

   static boolean numericType(char var0) {
      var0 = Character.toLowerCase(var0);
      return var0 == 'b' || var0 == 's' || var0 == 'i' || var0 == 'l' || var0 == 'f' || var0 == 'd';
   }
}
