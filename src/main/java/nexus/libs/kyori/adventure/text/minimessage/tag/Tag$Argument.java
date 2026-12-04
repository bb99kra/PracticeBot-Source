/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.tag;

import java.util.Locale;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface Tag$Argument {
    @NotNull
    public String value();

    @NotNull
    default public String lowerValue() {
        return this.value().toLowerCase(Locale.ROOT);
    }

    default public boolean isTrue() {
        return "true".equals(this.value()) || "on".equals(this.value());
    }

    default public boolean isFalse() {
        return "false".equals(this.value()) || "off".equals(this.value());
    }

    @NotNull
    default public OptionalInt asInt() {
        try {
            return OptionalInt.of(Integer.parseInt(this.value()));
        }
        catch (NumberFormatException numberFormatException) {
            return OptionalInt.empty();
        }
    }

    @NotNull
    default public OptionalDouble asDouble() {
        try {
            return OptionalDouble.of(Double.parseDouble(this.value()));
        }
        catch (NumberFormatException numberFormatException) {
            return OptionalDouble.empty();
        }
    }
}

