/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nexus.libs.kyori.adventure.text.serializer.legacy.CharacterAndFormat;

final class CharacterAndFormatImpl$Defaults {
    static final List<CharacterAndFormat> DEFAULTS = CharacterAndFormatImpl$Defaults.createDefaults();

    private CharacterAndFormatImpl$Defaults() {
    }

    static List<CharacterAndFormat> createDefaults() {
        ArrayList<CharacterAndFormat> arrayList = new ArrayList<CharacterAndFormat>(22);
        arrayList.add(CharacterAndFormat.BLACK);
        arrayList.add(CharacterAndFormat.DARK_BLUE);
        arrayList.add(CharacterAndFormat.DARK_GREEN);
        arrayList.add(CharacterAndFormat.DARK_AQUA);
        arrayList.add(CharacterAndFormat.DARK_RED);
        arrayList.add(CharacterAndFormat.DARK_PURPLE);
        arrayList.add(CharacterAndFormat.GOLD);
        arrayList.add(CharacterAndFormat.GRAY);
        arrayList.add(CharacterAndFormat.DARK_GRAY);
        arrayList.add(CharacterAndFormat.BLUE);
        arrayList.add(CharacterAndFormat.GREEN);
        arrayList.add(CharacterAndFormat.AQUA);
        arrayList.add(CharacterAndFormat.RED);
        arrayList.add(CharacterAndFormat.LIGHT_PURPLE);
        arrayList.add(CharacterAndFormat.YELLOW);
        arrayList.add(CharacterAndFormat.WHITE);
        arrayList.add(CharacterAndFormat.OBFUSCATED);
        arrayList.add(CharacterAndFormat.BOLD);
        arrayList.add(CharacterAndFormat.STRIKETHROUGH);
        arrayList.add(CharacterAndFormat.UNDERLINED);
        arrayList.add(CharacterAndFormat.ITALIC);
        arrayList.add(CharacterAndFormat.RESET);
        return Collections.unmodifiableList(arrayList);
    }
}

