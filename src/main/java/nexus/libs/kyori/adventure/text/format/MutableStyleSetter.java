/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.format;

import java.util.Map;
import java.util.Objects;
import java.util.Set;
import nexus.libs.kyori.adventure.text.format.StyleSetter;
import nexus.libs.kyori.adventure.text.format.TextDecoration;
import nexus.libs.kyori.adventure.text.format.TextDecoration$State;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface MutableStyleSetter<T extends MutableStyleSetter<?>>
extends StyleSetter<T> {
    @Override
    @Contract(value="_ -> this")
    @NotNull
    default public T decorate(TextDecoration ... textDecorationArray) {
        int n2 = textDecorationArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.decorate(textDecorationArray[i2]);
        }
        return (T)this;
    }

    @Override
    @Contract(value="_ -> this")
    @NotNull
    default public T decorations(@NotNull Map<TextDecoration, TextDecoration$State> map) {
        Objects.requireNonNull(map, "decorations");
        for (Map.Entry<TextDecoration, TextDecoration$State> entry : map.entrySet()) {
            this.decoration(entry.getKey(), entry.getValue());
        }
        return (T)this;
    }

    @Override
    @Contract(value="_, _ -> this")
    @NotNull
    default public T decorations(@NotNull Set<TextDecoration> set, boolean bl2) {
        TextDecoration$State textDecoration$State = TextDecoration$State.byBoolean(bl2);
        set.forEach(textDecoration -> this.decoration((TextDecoration)textDecoration, textDecoration$State));
        return (T)this;
    }
}

