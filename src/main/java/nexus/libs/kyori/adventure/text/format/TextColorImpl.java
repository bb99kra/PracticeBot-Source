/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Debug$Renderer
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.format;

import nexus.libs.kyori.adventure.text.format.TextColor;
import nexus.libs.kyori.adventure.util.HSVLike;
import org.jetbrains.annotations.Debug;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Debug.Renderer(text="asHexString()")
final class TextColorImpl
implements TextColor {
    private final int value;

    TextColorImpl(int n2) {
        this.value = n2;
    }

    @Override
    public int value() {
        return this.value;
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof TextColorImpl)) {
            return false;
        }
        TextColorImpl textColorImpl = (TextColorImpl)object;
        return this.value == textColorImpl.value;
    }

    public int hashCode() {
        return this.value;
    }

    public String toString() {
        return this.asHexString();
    }

    static float distance(@NotNull HSVLike hSVLike, @NotNull HSVLike hSVLike2) {
        float f2 = 3.0f * Math.min(Math.abs(hSVLike.h() - hSVLike2.h()), 1.0f - Math.abs(hSVLike.h() - hSVLike2.h()));
        float f3 = hSVLike.s() - hSVLike2.s();
        float f4 = hSVLike.v() - hSVLike2.v();
        return f2 * f2 + f3 * f3 + f4 * f4;
    }
}

