/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.format;

import java.util.Objects;
import nexus.libs.kyori.adventure.util.TriState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public enum TextDecoration$State {
    NOT_SET("not_set"),
    FALSE("false"),
    TRUE("true");

    private final String name;

    private TextDecoration$State(String string2) {
        this.name = string2;
    }

    public String toString() {
        return this.name;
    }

    @NotNull
    public static TextDecoration$State byBoolean(boolean bl2) {
        return bl2 ? TRUE : FALSE;
    }

    @NotNull
    public static TextDecoration$State byBoolean(@Nullable Boolean bl2) {
        return bl2 == null ? NOT_SET : TextDecoration$State.byBoolean((boolean)bl2);
    }

    @NotNull
    public static TextDecoration$State byTriState(@NotNull TriState triState) {
        Objects.requireNonNull(triState);
        switch (triState) {
            case TRUE: {
                return TRUE;
            }
            case FALSE: {
                return FALSE;
            }
            case NOT_SET: {
                return NOT_SET;
            }
        }
        throw new IllegalArgumentException("Unable to turn TriState: " + (Object)((Object)triState) + " into a TextDecoration.State");
    }
}

