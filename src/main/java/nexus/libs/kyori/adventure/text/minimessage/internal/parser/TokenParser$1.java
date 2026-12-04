package nexus.libs.kyori.adventure.text.minimessage.internal.parser;

// $VF: synthetic class
class TokenParser$1 {
   static {
      try {
         $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenType[TokenType.TEXT.ordinal()] = 1;
      } catch (NoSuchFieldError var9) {
      }

      try {
         $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenType[TokenType.OPEN_TAG.ordinal()] = 2;
      } catch (NoSuchFieldError var8) {
      }

      try {
         $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenType[TokenType.OPEN_CLOSE_TAG.ordinal()] = 3;
      } catch (NoSuchFieldError var7) {
      }

      try {
         $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenType[TokenType.CLOSE_TAG.ordinal()] = 4;
      } catch (NoSuchFieldError var6) {
      }

      $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenParser$SecondPassState = new int[TokenParser$SecondPassState.values().length];

      try {
         $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenParser$SecondPassState[TokenParser$SecondPassState.NORMAL.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenParser$SecondPassState[TokenParser$SecondPassState.STRING.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenParser$FirstPassState = new int[TokenParser$FirstPassState.values().length];

      try {
         $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenParser$FirstPassState[TokenParser$FirstPassState.NORMAL.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenParser$FirstPassState[TokenParser$FirstPassState.STRING.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenParser$FirstPassState[TokenParser$FirstPassState.TAG.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
