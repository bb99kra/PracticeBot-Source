package nexus.libs.kyori.adventure.nbt;

final class CharBuffer {
   private final CharSequence sequence;
   private int index;

   CharBuffer(CharSequence var1) {
      this.sequence = var1;
   }

   public char peek() {
      return this.sequence.charAt(this.index);
   }

   public char peek(int var1) {
      return this.sequence.charAt(this.index + var1);
   }

   public char take() {
      return this.sequence.charAt(this.index++);
   }

   public boolean advance() {
      this.index++;
      return this.hasMore();
   }

   public boolean hasMore() {
      return this.index < this.sequence.length();
   }

   public boolean hasMore(int var1) {
      return this.index + var1 < this.sequence.length();
   }

   public CharSequence takeUntil(char var1) {
      var1 = Character.toLowerCase(var1);
      int var2 = -1;

      for (int var3 = this.index; var3 < this.sequence.length(); var3++) {
         if (this.sequence.charAt(var3) == '\\') {
            var3++;
         } else if (Character.toLowerCase(this.sequence.charAt(var3)) == var1) {
            var2 = var3;
            break;
         }
      }

      if (var2 == -1) {
         throw this.makeError("No occurrence of " + var1 + " was found");
      } else {
         CharSequence var5 = this.sequence.subSequence(this.index, var2);
         this.index = var2 + 1;
         return var5;
      }
   }

   public CharSequence takeRest() {
      int var1 = this.sequence.length();
      CharSequence var2 = this.sequence.subSequence(this.index, var1);
      this.index = var1;
      return var2;
   }

   public CharBuffer expect(char var1) {
      this.skipWhitespace();
      if (!this.hasMore()) {
         throw this.makeError("Expected character '" + var1 + "' but got EOF");
      } else if (this.peek() != var1) {
         throw this.makeError("Expected character '" + var1 + "' but got '" + this.peek() + "'");
      } else {
         this.take();
         return this;
      }
   }

   public boolean takeIf(char var1) {
      this.skipWhitespace();
      if (this.hasMore() && this.peek() == var1) {
         this.advance();
         return true;
      } else {
         return false;
      }
   }

   public CharBuffer skipWhitespace() {
      while (this.hasMore() && Character.isWhitespace(this.peek())) {
         this.advance();
      }

      return this;
   }

   public StringTagParseException makeError(String var1) {
      return new StringTagParseException(var1, this.sequence, this.index);
   }
}
