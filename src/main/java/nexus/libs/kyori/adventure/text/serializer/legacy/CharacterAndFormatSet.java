/*
 * Decompiled with CFR 0.152.
 */
package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.text.format.TextFormat;
import nexus.libs.kyori.adventure.text.serializer.legacy.CharacterAndFormat;

final class CharacterAndFormatSet {
    static final CharacterAndFormatSet DEFAULT = CharacterAndFormatSet.of(CharacterAndFormat.defaults());
    final List<TextFormat> formats;
    final List<TextColor> colors;
    final String characters;

    static CharacterAndFormatSet of(List<CharacterAndFormat> list) {
        int n2 = list.size();
        ArrayList<TextColor> arrayList = new ArrayList<TextColor>();
        ArrayList<TextFormat> arrayList2 = new ArrayList<TextFormat>(n2);
        StringBuilder stringBuilder = new StringBuilder(n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            CharacterAndFormat characterAndFormat = list.get(i2);
            char c2 = characterAndFormat.character();
            TextFormat textFormat = characterAndFormat.format();
            boolean bl2 = textFormat instanceof TextColor;
            stringBuilder.append(c2);
            arrayList2.add(textFormat);
            if (bl2) {
                arrayList.add((TextColor)textFormat);
            }
            if (!characterAndFormat.caseInsensitive()) continue;
            boolean bl3 = false;
            if (Character.isUpperCase(c2)) {
                stringBuilder.append(Character.toLowerCase(c2));
                bl3 = true;
            } else if (Character.isLowerCase(c2)) {
                stringBuilder.append(Character.toUpperCase(c2));
                bl3 = true;
            }
            if (!bl3) continue;
            arrayList2.add(textFormat);
            if (!bl2) continue;
            arrayList.add((TextColor)textFormat);
        }
        if (arrayList2.size() != stringBuilder.length()) {
            throw new IllegalStateException("formats length differs from characters length");
        }
        return new CharacterAndFormatSet(Collections.unmodifiableList(arrayList2), Collections.unmodifiableList(arrayList), stringBuilder.toString());
    }

    CharacterAndFormatSet(List<TextFormat> list, List<TextColor> list2, String string) {
        this.formats = list;
        this.colors = list2;
        this.characters = string;
    }
}

