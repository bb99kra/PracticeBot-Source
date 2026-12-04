/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.tag;

import java.util.Arrays;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.format.StyleBuilderApplicable;
import nexus.libs.kyori.adventure.text.minimessage.tag.AbstractTag;
import nexus.libs.kyori.adventure.text.minimessage.tag.Inserting;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class StylingTagImpl
extends AbstractTag
implements Inserting {
    private final StyleBuilderApplicable[] styles;

    StylingTagImpl(StyleBuilderApplicable[] styleBuilderApplicableArray) {
        this.styles = styleBuilderApplicableArray;
    }

    @Override
    @NotNull
    public Component value() {
        return Component.text("", Style.style(this.styles));
    }

    public int hashCode() {
        return 31 + Arrays.hashCode(this.styles);
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof StylingTagImpl)) {
            return false;
        }
        StylingTagImpl stylingTagImpl = (StylingTagImpl)object;
        return Arrays.equals(this.styles, stylingTagImpl.styles);
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("styles", this.styles));
    }
}

