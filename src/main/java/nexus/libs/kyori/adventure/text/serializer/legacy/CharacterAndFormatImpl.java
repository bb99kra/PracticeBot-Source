/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.serializer.legacy;

import java.util.Objects;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.text.format.TextFormat;
import nexus.libs.kyori.adventure.text.serializer.legacy.CharacterAndFormat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class CharacterAndFormatImpl
implements CharacterAndFormat {
    private final char character;
    private final TextFormat format;
    private final boolean caseInsensitive;

    CharacterAndFormatImpl(char c2, @NotNull TextFormat textFormat, boolean bl2) {
        this.character = c2;
        this.format = Objects.requireNonNull(textFormat, "format");
        this.caseInsensitive = bl2;
    }

    @Override
    public char character() {
        return this.character;
    }

    @Override
    @NotNull
    public TextFormat format() {
        return this.format;
    }

    @Override
    public boolean caseInsensitive() {
        return this.caseInsensitive;
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof CharacterAndFormatImpl)) {
            return false;
        }
        CharacterAndFormatImpl characterAndFormatImpl = (CharacterAndFormatImpl)object;
        return this.character == characterAndFormatImpl.character && this.format.equals(characterAndFormatImpl.format) && this.caseInsensitive == characterAndFormatImpl.caseInsensitive;
    }

    public int hashCode() {
        int n2 = this.character;
        n2 = 31 * n2 + this.format.hashCode();
        n2 = 31 * n2 + Boolean.hashCode(this.caseInsensitive);
        return n2;
    }

    @NotNull
    public String toString() {
        return Internals.toString(this);
    }
}

