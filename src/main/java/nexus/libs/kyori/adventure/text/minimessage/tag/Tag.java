/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.tag;

import java.util.Arrays;
import java.util.Objects;
import java.util.function.Consumer;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.format.Style$Builder;
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import nexus.libs.kyori.adventure.text.minimessage.tag.CallbackStylingTagImpl;
import nexus.libs.kyori.adventure.text.minimessage.tag.InsertingImpl;
import nexus.libs.kyori.adventure.text.minimessage.tag.PreProcess;
import nexus.libs.kyori.adventure.text.minimessage.tag.PreProcessTagImpl;
import nexus.libs.kyori.adventure.text.minimessage.tag.StylingTagImpl;
import org.jetbrains.annotations.NotNull;

public interface Tag {
    @NotNull
    public static PreProcess preProcessParsed(@NotNull String string) {
        return new PreProcessTagImpl(Objects.requireNonNull(string, "content"));
    }

    @NotNull
    public static Tag inserting(@NotNull Component component) {
        return new InsertingImpl(true, Objects.requireNonNull(component, "content must not be null"));
    }

    @NotNull
    public static Tag inserting(@NotNull ComponentLike componentLike) {
        return Tag.inserting(Objects.requireNonNull(componentLike, "value").asComponent());
    }

    @NotNull
    public static Tag selfClosingInserting(@NotNull Component component) {
        return new InsertingImpl(false, Objects.requireNonNull(component, "content must not be null"));
    }

    @NotNull
    public static Tag selfClosingInserting(@NotNull ComponentLike componentLike) {
        return Tag.selfClosingInserting(Objects.requireNonNull(componentLike, "value").asComponent());
    }

    @NotNull
    public static Tag styling(Consumer<Style$Builder> consumer) {
        return new CallbackStylingTagImpl(consumer);
    }

    @NotNull
    public static Tag styling(StyleBuilderApplicable ... styleBuilderApplicableArray) {
        Objects.requireNonNull(styleBuilderApplicableArray, "actions");
        int n2 = styleBuilderApplicableArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (styleBuilderApplicableArray[i2] != null) continue;
            throw new NullPointerException("actions[" + i2 + "]");
        }
        return new StylingTagImpl(Arrays.copyOf(styleBuilderApplicableArray, styleBuilderApplicableArray.length));
    }
}

