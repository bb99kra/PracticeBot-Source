/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.internal.parser;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import nexus.libs.kyori.adventure.text.minimessage.internal.TagInternals;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.ParsingExceptionImpl;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.Token;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenParser$1;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenParser$FirstPassState;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenParser$SecondPassState;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenParser$TagProvider;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.TokenType;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.match.MatchedTokenConsumer;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.match.StringResolvingMatchedTokenConsumer;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.match.TokenListProducingMatchedTokenConsumer;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.node.ElementNode;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.node.RootNode;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.node.TagNode;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.node.TagPart;
import nexus.libs.kyori.adventure.text.minimessage.internal.parser.node.TextNode;
import nexus.libs.kyori.adventure.text.minimessage.tag.Inserting;
import nexus.libs.kyori.adventure.text.minimessage.tag.ParserDirective;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.Internal
public final class TokenParser {
    private static final int MAX_DEPTH = 16;
    public static final char TAG_START = '<';
    public static final char TAG_END = '>';
    public static final char CLOSE_TAG = '/';
    public static final char SEPARATOR = ':';
    public static final char ESCAPE = '\\';

    private TokenParser() {
    }

    public static RootNode parse(@NotNull TokenParser$TagProvider tokenParser$TagProvider, @NotNull Predicate<String> predicate, @NotNull String string, @NotNull String string2, boolean bl2) {
        List<Token> list = TokenParser.tokenize(string, false);
        return TokenParser.buildTree(tokenParser$TagProvider, predicate, list, string, string2, bl2);
    }

    public static String resolvePreProcessTags(String string, TokenParser$TagProvider tokenParser$TagProvider) {
        String string2;
        int n2 = 0;
        String string3 = string;
        do {
            string2 = string3;
            StringResolvingMatchedTokenConsumer stringResolvingMatchedTokenConsumer = new StringResolvingMatchedTokenConsumer(string2, tokenParser$TagProvider);
            TokenParser.parseString(string2, false, stringResolvingMatchedTokenConsumer);
            string3 = stringResolvingMatchedTokenConsumer.result();
        } while (++n2 < 16 && !string2.equals(string3));
        return string2;
    }

    public static List<Token> tokenize(String string, boolean bl2) {
        TokenListProducingMatchedTokenConsumer tokenListProducingMatchedTokenConsumer = new TokenListProducingMatchedTokenConsumer(string);
        TokenParser.parseString(string, bl2, tokenListProducingMatchedTokenConsumer);
        Object object = tokenListProducingMatchedTokenConsumer.result();
        TokenParser.parseSecondPass(string, (List<Token>)object);
        return object;
    }

    public static void parseString(String string, boolean bl2, MatchedTokenConsumer<?> matchedTokenConsumer) {
        int n2;
        TokenParser$FirstPassState tokenParser$FirstPassState = TokenParser$FirstPassState.NORMAL;
        boolean bl3 = false;
        int n3 = 0;
        int n4 = -1;
        int n5 = 0;
        int n6 = string.length();
        for (n2 = 0; n2 < n6; ++n2) {
            int n7;
            int n8 = string.codePointAt(n2);
            if (!bl2 && n8 == 167 && n2 + 1 < n6 && ((n7 = Character.toLowerCase(string.codePointAt(n2 + 1))) >= 48 && n7 <= 57 || n7 >= 97 && n7 <= 102 || n7 == 114 || n7 >= 107 && n7 <= 111)) {
                throw new ParsingExceptionImpl("Legacy formatting codes have been detected in a MiniMessage string - this is unsupported behaviour. Please refer to the Adventure documentation (https://docs.papermc.io/adventure/) for more information.", string, null, true, new Token(n2, n2 + 2, TokenType.TEXT));
            }
            if (!Character.isBmpCodePoint(n8)) {
                ++n2;
            }
            if (!bl3) {
                if (n8 == 92 && n2 + 1 < string.length()) {
                    n7 = string.codePointAt(n2 + 1);
                    switch (tokenParser$FirstPassState) {
                        case NORMAL: {
                            bl3 = n7 == 60 || n7 == 92;
                            break;
                        }
                        case STRING: {
                            bl3 = n5 == n7 || n7 == 92;
                            break;
                        }
                        case TAG: {
                            if (n7 != 60) break;
                            bl3 = true;
                            tokenParser$FirstPassState = TokenParser$FirstPassState.NORMAL;
                        }
                    }
                    if (bl3) {
                        continue;
                    }
                }
            } else {
                bl3 = false;
                continue;
            }
            switch (tokenParser$FirstPassState) {
                case NORMAL: {
                    if (n8 != 60) break;
                    n4 = n2;
                    tokenParser$FirstPassState = TokenParser$FirstPassState.TAG;
                    break;
                }
                case TAG: {
                    switch (n8) {
                        case 62: {
                            if (n2 == n4 + 1) {
                                tokenParser$FirstPassState = TokenParser$FirstPassState.NORMAL;
                                break;
                            }
                            if (n3 != n4) {
                                matchedTokenConsumer.accept(n3, n4, TokenType.TEXT);
                            }
                            n3 = n2 + 1;
                            TokenType tokenType = TokenType.OPEN_TAG;
                            if (TokenParser.boundsCheck(string, n4, 1) && string.charAt(n4 + 1) == '/') {
                                tokenType = TokenType.CLOSE_TAG;
                            } else if (TokenParser.boundsCheck(string, n4, 2) && string.charAt(n2 - 1) == '/') {
                                tokenType = TokenType.OPEN_CLOSE_TAG;
                            }
                            matchedTokenConsumer.accept(n4, n3, tokenType);
                            tokenParser$FirstPassState = TokenParser$FirstPassState.NORMAL;
                            break;
                        }
                        case 60: {
                            n4 = n2;
                            break;
                        }
                        case 34: 
                        case 39: {
                            n5 = (char)n8;
                            if (string.indexOf(n8, n2 + 1) == -1) break;
                            tokenParser$FirstPassState = TokenParser$FirstPassState.STRING;
                        }
                    }
                    break;
                }
                case STRING: {
                    if (n8 != n5) break;
                    tokenParser$FirstPassState = TokenParser$FirstPassState.TAG;
                }
            }
            if (n2 != n6 - 1 || tokenParser$FirstPassState != TokenParser$FirstPassState.TAG) continue;
            n2 = n4;
            tokenParser$FirstPassState = TokenParser$FirstPassState.NORMAL;
        }
        n2 = matchedTokenConsumer.lastEndIndex();
        if (n2 == -1) {
            matchedTokenConsumer.accept(0, string.length(), TokenType.TEXT);
        } else if (n2 != string.length()) {
            matchedTokenConsumer.accept(n2, string.length(), TokenType.TEXT);
        }
    }

    private static void parseSecondPass(String string, List<Token> list) {
        for (Token token : list) {
            int n2;
            TokenType tokenType = token.type();
            if (tokenType != TokenType.OPEN_TAG && tokenType != TokenType.OPEN_CLOSE_TAG && tokenType != TokenType.CLOSE_TAG) continue;
            int n3 = tokenType == TokenType.CLOSE_TAG ? token.startIndex() + 2 : token.startIndex() + 1;
            int n4 = tokenType == TokenType.OPEN_CLOSE_TAG ? token.endIndex() - 2 : token.endIndex() - 1;
            TokenParser$SecondPassState tokenParser$SecondPassState = TokenParser$SecondPassState.NORMAL;
            boolean bl2 = false;
            int n5 = 0;
            int n6 = n3;
            block9: for (n2 = n3; n2 < n4; ++n2) {
                int n7 = string.codePointAt(n2);
                if (!Character.isBmpCodePoint(n2)) {
                    ++n2;
                }
                if (!bl2) {
                    if (n7 == 92 && n2 + 1 < string.length()) {
                        int n8 = string.codePointAt(n2 + 1);
                        switch (tokenParser$SecondPassState) {
                            case NORMAL: {
                                bl2 = n8 == 60 || n8 == 92;
                                break;
                            }
                            case STRING: {
                                boolean bl3 = bl2 = n5 == n8 || n8 == 92;
                            }
                        }
                        if (bl2) {
                            continue;
                        }
                    }
                } else {
                    bl2 = false;
                    continue;
                }
                switch (tokenParser$SecondPassState) {
                    case NORMAL: {
                        if (n7 == 58) {
                            if (TokenParser.boundsCheck(string, n2, 2) && string.charAt(n2 + 1) == '/' && string.charAt(n2 + 2) == '/') continue block9;
                            if (n6 == n2) {
                                TokenParser.insert(token, new Token(n2, n2, TokenType.TAG_VALUE));
                                ++n6;
                                continue block9;
                            }
                            TokenParser.insert(token, new Token(n6, n2, TokenType.TAG_VALUE));
                            n6 = n2 + 1;
                            continue block9;
                        }
                        if (n7 != 39 && n7 != 34) continue block9;
                        tokenParser$SecondPassState = TokenParser$SecondPassState.STRING;
                        n5 = (char)n7;
                        continue block9;
                    }
                    case STRING: {
                        if (n7 != n5) continue block9;
                        tokenParser$SecondPassState = TokenParser$SecondPassState.NORMAL;
                    }
                }
            }
            if (token.childTokens() == null || token.childTokens().isEmpty()) {
                TokenParser.insert(token, new Token(n3, n4, TokenType.TAG_VALUE));
                continue;
            }
            n2 = token.childTokens().get(token.childTokens().size() - 1).endIndex();
            if (n2 == n4) continue;
            TokenParser.insert(token, new Token(n2 + 1, n4, TokenType.TAG_VALUE));
        }
    }

    /*
     * WARNING - void declaration
     */
    private static RootNode buildTree(@NotNull TokenParser$TagProvider tokenParser$TagProvider, @NotNull Predicate<String> predicate, @NotNull List<Token> list, @NotNull String string, @NotNull String string2, boolean bl2) {
        TagNode tagNode;
        Object object;
        Object object2;
        RootNode rootNode = new RootNode(string, string2);
        ElementNode elementNode = rootNode;
        for (Token tokenArray : list) {
            object2 = tokenArray.type();
            switch (TokenParser$1.$SwitchMap$net$kyori$adventure$text$minimessage$internal$parser$TokenType[((Enum)object2).ordinal()]) {
                case 1: {
                    elementNode.addChild(new TextNode(elementNode, tokenArray, string));
                    break;
                }
                case 2: 
                case 3: {
                    Object object3;
                    Token token = tokenArray.childTokens().get(0);
                    object = string.substring(token.startIndex(), token.endIndex());
                    if (!TagInternals.sanitizeAndCheckValidTagName((String)object)) {
                        elementNode.addChild(new TextNode(elementNode, tokenArray, string));
                        break;
                    }
                    tagNode = new TagNode(elementNode, tokenArray, string, tokenParser$TagProvider);
                    if (predicate.test(tagNode.name())) {
                        object3 = tokenParser$TagProvider.resolve(tagNode);
                        if (object3 == null) {
                            elementNode.addChild(new TextNode(elementNode, tokenArray, string));
                            break;
                        }
                        if (object3 == ParserDirective.RESET) {
                            if (bl2) {
                                throw new ParsingExceptionImpl("<reset> tags are not allowed when strict mode is enabled", string, tokenArray);
                            }
                            elementNode = rootNode;
                            break;
                        }
                        tagNode.tag((Tag)object3);
                        elementNode.addChild(tagNode);
                        if (object2 == TokenType.OPEN_CLOSE_TAG || object3 instanceof Inserting && !((Inserting)object3).allowsChildren()) break;
                        elementNode = tagNode;
                        break;
                    }
                    elementNode.addChild(new TextNode(elementNode, tokenArray, string));
                    break;
                }
                case 4: {
                    Object object4;
                    Object object3 = tokenArray.childTokens();
                    if (object3.isEmpty()) {
                        throw new IllegalStateException("CLOSE_TAG token somehow has no children - the parser should not allow this. Original text: " + string);
                    }
                    ArrayList<String> arrayList = new ArrayList<String>(object3.size());
                    Object object5 = object3.iterator();
                    while (object5.hasNext()) {
                        object4 = object5.next();
                        arrayList.add(TagPart.unquoteAndEscape(string, ((Token)object4).startIndex(), ((Token)object4).endIndex()));
                    }
                    object5 = (String)arrayList.get(0);
                    if (predicate.test((String)object5)) {
                        object4 = tokenParser$TagProvider.resolve((String)object5);
                        if (object4 == ParserDirective.RESET) {
                            break;
                        }
                    } else {
                        elementNode.addChild(new TextNode(elementNode, tokenArray, string));
                        break;
                    }
                    object4 = elementNode;
                    while (object4 instanceof TagNode) {
                        List<TagPart> list2 = ((TagNode)object4).parts();
                        if (TokenParser.tagCloses(arrayList, list2)) {
                            Object object6;
                            if (object4 != elementNode && bl2) {
                                object6 = "Unclosed tag encountered; " + ((TagNode)elementNode).name() + " is not closed, because " + arrayList.get(0) + " was closed first.";
                                throw new ParsingExceptionImpl((String)object6, string, ((ElementNode)object4).token(), elementNode.token(), tokenArray);
                            }
                            object6 = ((ElementNode)object4).parent();
                            if (object6 != null) {
                                elementNode = object6;
                                break;
                            }
                            throw new IllegalStateException("Root node matched with close tag value, this should not be possible. Original text: " + string);
                        }
                        object4 = ((ElementNode)object4).parent();
                    }
                    if (object4 != null && !(object4 instanceof RootNode)) break;
                    elementNode.addChild(new TextNode(elementNode, tokenArray, string));
                    break;
                }
            }
        }
        if (bl2 && rootNode != elementNode) {
            void var9_11;
            ArrayList arrayList = new ArrayList();
            RootNode rootNode2 = elementNode;
            while (var9_11 != null && var9_11 instanceof TagNode) {
                arrayList.add((TagNode)var9_11);
                ElementNode elementNode2 = var9_11.parent();
            }
            Token[] tokenArray = new Token[arrayList.size()];
            object2 = new StringBuilder("All tags must be explicitly closed while in strict mode. End of string found with open tags: ");
            int n2 = 0;
            object = arrayList.listIterator(arrayList.size());
            while (object.hasPrevious()) {
                tagNode = (TagNode)object.previous();
                tokenArray[n2++] = tagNode.token();
                ((StringBuilder)object2).append(tagNode.name());
                if (!object.hasPrevious()) continue;
                ((StringBuilder)object2).append(", ");
            }
            throw new ParsingExceptionImpl(((StringBuilder)object2).toString(), string, tokenArray);
        }
        return rootNode;
    }

    private static boolean tagCloses(List<String> list, List<TagPart> list2) {
        if (list.size() > list2.size()) {
            return false;
        }
        if (!list.get(0).equalsIgnoreCase(list2.get(0).value())) {
            return false;
        }
        for (int i2 = 1; i2 < list.size(); ++i2) {
            if (list.get(i2).equals(list2.get(i2).value())) continue;
            return false;
        }
        return true;
    }

    private static boolean boundsCheck(String string, int n2, int n3) {
        return n2 + n3 < string.length();
    }

    private static void insert(Token token, Token token2) {
        if (token.childTokens() == null) {
            token.childTokens(Collections.singletonList(token2));
            return;
        }
        if (token.childTokens().size() == 1) {
            ArrayList<Token> arrayList = new ArrayList<Token>(3);
            arrayList.add(token.childTokens().get(0));
            arrayList.add(token2);
            token.childTokens(arrayList);
        } else {
            token.childTokens().add(token2);
        }
    }

    public static String unescape(String string, int n2, int n3, IntPredicate intPredicate) {
        int n4 = n2;
        int n5 = string.indexOf(92, n4);
        if (n5 == -1 || n5 >= n3) {
            return string.substring(n4, n3);
        }
        StringBuilder stringBuilder = new StringBuilder(n3 - n2);
        while (n5 != -1 && n5 + 1 < n3) {
            if (intPredicate.test(string.codePointAt(n5 + 1))) {
                stringBuilder.append(string, n4, n5);
                if (++n5 >= n3) {
                    n4 = n3;
                    break;
                }
                int n6 = string.codePointAt(n5);
                stringBuilder.appendCodePoint(n6);
                n5 = Character.isBmpCodePoint(n6) ? ++n5 : (n5 += 2);
                if (n5 >= n3) {
                    n4 = n3;
                    break;
                }
            } else {
                stringBuilder.append(string, n4, ++n5);
            }
            n4 = n5;
            n5 = string.indexOf(92, n4);
        }
        stringBuilder.append(string, n4, n3);
        return stringBuilder.toString();
    }
}

