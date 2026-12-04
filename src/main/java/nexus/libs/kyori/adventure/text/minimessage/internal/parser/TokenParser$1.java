/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.minimessage.internal.parser;

import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenParser$FirstPassState;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenParser$SecondPassState;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenType;

class TokenParser$1 {
    static final /* synthetic */ int[] $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenParser$FirstPassState;
    static final /* synthetic */ int[] $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenParser$SecondPassState;
    static final /* synthetic */ int[] $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenType;

    static {
        $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenType = new int[TokenType.values().length];
        try {
            TokenParser$1.$SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenType[TokenType.TEXT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            TokenParser$1.$SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenType[TokenType.OPEN_TAG.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            TokenParser$1.$SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenType[TokenType.OPEN_CLOSE_TAG.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            TokenParser$1.$SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenType[TokenType.CLOSE_TAG.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenParser$SecondPassState = new int[TokenParser$SecondPassState.values().length];
        try {
            TokenParser$1.$SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenParser$SecondPassState[TokenParser$SecondPassState.NORMAL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            TokenParser$1.$SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenParser$SecondPassState[TokenParser$SecondPassState.STRING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        $SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenParser$FirstPassState = new int[TokenParser$FirstPassState.values().length];
        try {
            TokenParser$1.$SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenParser$FirstPassState[TokenParser$FirstPassState.NORMAL.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            TokenParser$1.$SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenParser$FirstPassState[TokenParser$FirstPassState.STRING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            TokenParser$1.$SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenParser$FirstPassState[TokenParser$FirstPassState.TAG.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

