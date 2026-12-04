/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.util.List;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.format.NamedTextColor;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.format.TextFormat;
import nexus.libs.kyori.adventure.text.serializer.legacy.CharacterAndFormatImpl;
import nexus.libs.kyori.adventure.text.serializer.legacy.CharacterAndFormatImpl$Defaults;
import nexus.libs.kyori.adventure.text.serializer.legacy.Reset;
import nexus.libs.kyori.examination.Examinable;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface CharacterAndFormat
extends Examinable {
    public static final CharacterAndFormat BLACK = CharacterAndFormat.characterAndFormat('0', NamedTextColor.BLACK, true);
    public static final CharacterAndFormat DARK_BLUE = CharacterAndFormat.characterAndFormat('1', NamedTextColor.DARK_BLUE, true);
    public static final CharacterAndFormat DARK_GREEN = CharacterAndFormat.characterAndFormat('2', NamedTextColor.DARK_GREEN, true);
    public static final CharacterAndFormat DARK_AQUA = CharacterAndFormat.characterAndFormat('3', NamedTextColor.DARK_AQUA, true);
    public static final CharacterAndFormat DARK_RED = CharacterAndFormat.characterAndFormat('4', NamedTextColor.DARK_RED, true);
    public static final CharacterAndFormat DARK_PURPLE = CharacterAndFormat.characterAndFormat('5', NamedTextColor.DARK_PURPLE, true);
    public static final CharacterAndFormat GOLD = CharacterAndFormat.characterAndFormat('6', NamedTextColor.GOLD, true);
    public static final CharacterAndFormat GRAY = CharacterAndFormat.characterAndFormat('7', NamedTextColor.GRAY, true);
    public static final CharacterAndFormat DARK_GRAY = CharacterAndFormat.characterAndFormat('8', NamedTextColor.DARK_GRAY, true);
    public static final CharacterAndFormat BLUE = CharacterAndFormat.characterAndFormat('9', NamedTextColor.BLUE, true);
    public static final CharacterAndFormat GREEN = CharacterAndFormat.characterAndFormat('a', NamedTextColor.GREEN, true);
    public static final CharacterAndFormat AQUA = CharacterAndFormat.characterAndFormat('b', NamedTextColor.AQUA, true);
    public static final CharacterAndFormat RED = CharacterAndFormat.characterAndFormat('c', NamedTextColor.RED, true);
    public static final CharacterAndFormat LIGHT_PURPLE = CharacterAndFormat.characterAndFormat('d', NamedTextColor.LIGHT_PURPLE, true);
    public static final CharacterAndFormat YELLOW = CharacterAndFormat.characterAndFormat('e', NamedTextColor.YELLOW, true);
    public static final CharacterAndFormat WHITE = CharacterAndFormat.characterAndFormat('f', NamedTextColor.WHITE, true);
    public static final CharacterAndFormat OBFUSCATED = CharacterAndFormat.characterAndFormat('k', TextDecoration.OBFUSCATED, true);
    public static final CharacterAndFormat BOLD = CharacterAndFormat.characterAndFormat('l', TextDecoration.BOLD, true);
    public static final CharacterAndFormat STRIKETHROUGH = CharacterAndFormat.characterAndFormat('m', TextDecoration.STRIKETHROUGH, true);
    public static final CharacterAndFormat UNDERLINED = CharacterAndFormat.characterAndFormat('n', TextDecoration.UNDERLINED, true);
    public static final CharacterAndFormat ITALIC = CharacterAndFormat.characterAndFormat('o', TextDecoration.ITALIC, true);
    public static final CharacterAndFormat RESET = CharacterAndFormat.characterAndFormat('r', Reset.INSTANCE, true);

    @NotNull
    public static CharacterAndFormat characterAndFormat(char c2, @NotNull TextFormat textFormat) {
        return CharacterAndFormat.characterAndFormat(c2, textFormat, false);
    }

    @NotNull
    public static CharacterAndFormat characterAndFormat(char c2, @NotNull TextFormat textFormat, boolean bl2) {
        return new CharacterAndFormatImpl(c2, textFormat, bl2);
    }

    @NotNull
    public static List<CharacterAndFormat> defaults() {
        return CharacterAndFormatImpl$Defaults.DEFAULTS;
    }

    public char character();

    @NotNull
    public TextFormat format();

    public boolean caseInsensitive();

    @Override
    @NotNull
    default public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("character", this.character()), ExaminableProperty.of("format", this.format()), ExaminableProperty.of("caseInsensitive", this.caseInsensitive()));
    }
}

